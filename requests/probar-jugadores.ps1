# Prueba los endpoints de equipos y jugadores en orden. Lanzar con la API recién arrancada:
#   powershell -ExecutionPolicy Bypass -File requests\probar-jugadores.ps1
$api = "http://localhost:8080/api/v1"
$json = "Content-Type: application/json"

function Probar($titulo, $esperado, [string[]]$curlArgs) {
    Write-Host ""
    Write-Host "=== $titulo (esperado: $esperado) ===" -ForegroundColor Cyan
    curl.exe -s -i @curlArgs
    Write-Host ""
}

Probar "POST Real Madrid"            "201" @("-X", "POST", "$api/teams", "-H", $json, "--data", "@requests/new-team.json")
Probar "POST Liverpool"              "201" @("-X", "POST", "$api/teams", "-H", $json, "--data", "@requests/new-team-2.json")
Probar "POST Bellingham"             "201" @("-X", "POST", "$api/players", "-H", $json, "--data", "@requests/new-player.json")
Probar "POST Mbappe sin status"      "201 y ACTIVE" @("-X", "POST", "$api/players", "-H", $json, "--data", "@requests/new-player-2.json")
Probar "POST dorsal 100"             "400" @("-X", "POST", "$api/players", "-H", $json, "--data", "@requests/player-bad-shirt.json")
Probar "POST edad 12"                "400" @("-X", "POST", "$api/players", "-H", $json, "--data", "@requests/player-bad-age.json")
Probar "POST equipo 99"              "404" @("-X", "POST", "$api/players", "-H", $json, "--data", "@requests/player-unknown-team.json")
Probar "POST dorsal 5 repetido"      "409" @("-X", "POST", "$api/players", "-H", $json, "--data", "@requests/player-duplicate-shirt.json")
Probar "GET todos los jugadores"     "200 (2)" @("$api/players")
Probar "GET ?position=FORWARD"       "200 (Mbappe)" @("$api/players?position=FORWARD")
Probar "GET jugador 1"               "200" @("$api/players/1")
Probar "GET jugador 99"              "404" @("$api/players/99")
Probar "GET jugadores equipo 1"      "200 (2)" @("$api/teams/1/players")
Probar "GET jugadores equipo 2"      "200 []" @("$api/teams/2/players")
Probar "GET jugadores equipo 99"     "404" @("$api/teams/99/players")
Probar "DELETE equipo 1 con jugadores" "409" @("-X", "DELETE", "$api/teams/1")
Probar "DELETE jugador 2"            "204" @("-X", "DELETE", "$api/players/2")
Probar "DELETE jugador 2 otra vez"   "404" @("-X", "DELETE", "$api/players/2")
Probar "DELETE equipo 2 sin jugadores" "204" @("-X", "DELETE", "$api/teams/2")
