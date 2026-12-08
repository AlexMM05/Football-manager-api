# Pruebas del PATCH y de /stats. Arrancar la API antes y ejecutar:
#   powershell -ExecutionPolicy Bypass -File requests\probar-ampliaciones.ps1
$api = "http://localhost:8080/api/v1"
$json = "Content-Type: application/json"

function Probar($titulo, $esperado, [string[]]$curlArgs) {
    Write-Host ""
    Write-Host "=== $titulo (esperado: $esperado) ===" -ForegroundColor Cyan
    curl.exe -s -i @curlArgs
    Write-Host ""
}

# primero creo datos para poder probar
Probar "POST Real Madrid"        "201" @("-X", "POST", "$api/teams", "-H", $json, "--data", "@requests/new-team.json")
Probar "POST Liverpool"          "201" @("-X", "POST", "$api/teams", "-H", $json, "--data", "@requests/new-team-2.json")
Probar "POST Bellingham"         "201" @("-X", "POST", "$api/players", "-H", $json, "--data", "@requests/new-player.json")
Probar "POST Mbappe"             "201" @("-X", "POST", "$api/players", "-H", $json, "--data", "@requests/new-player-2.json")

# PATCH
Probar "PATCH jugador 1 a INJURED"     "200 y status INJURED" @("-X", "PATCH", "$api/players/1", "-H", $json, "--data", "@requests/patch-status.json")
Probar "GET jugador 1 (resto igual)"   "200 y status INJURED" @("$api/players/1")
Probar "PATCH jugador 99"              "404" @("-X", "PATCH", "$api/players/99", "-H", $json, "--data", "@requests/patch-status.json")
Probar "PATCH sin status"              "400" @("-X", "PATCH", "$api/players/1", "-H", $json, "--data", "@requests/patch-status-empty.json")
Probar "PATCH status RETIRED"          "400" @("-X", "PATCH", "$api/players/1", "-H", $json, "--data", "@requests/patch-status-invalid.json")

# stats
Probar "STATS equipo 1"     "200, 2 jugadores, 1 medio, 1 delantero, edad 24.5" @("$api/teams/1/stats")
Probar "STATS equipo 2"     "200, todo a 0" @("$api/teams/2/stats")
Probar "STATS equipo 99"    "404" @("$api/teams/99/stats")
