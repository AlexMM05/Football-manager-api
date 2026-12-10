# Football Manager API

Autor: Alejandro Martínez Mora · 2º DAW · DWES · Proyecto 1

## Tema

API REST para gestionar clubes de fútbol y sus plantillas, inspirada en el juego Football Manager.
El recurso principal es el **equipo** (`Team`) y el secundario, el **jugador** (`Player`), que pertenece a un equipo porque guarda su id en el campo `teamId`.

## Cómo arrancarla

```
./mvnw spring-boot:run           (en PowerShell: .\mvnw.cmd spring-boot:run)
```

La API queda en http://localhost:8080. Al arrancar se cargan 5 equipos y 10 jugadores de ejemplo; he dejado Crystal Palace sin jugadores para poder probar el borrado con 204.
Los datos están en memoria, así que al reiniciar vuelven a ser los de ejemplo.

Las peticiones de prueba están en la carpeta `bruno/`. Hay que lanzarlas en orden y con la API recién arrancada.

## Endpoints

| Método | Ruta | Qué hace | Respuestas |
|---|---|---|---|
| GET | /api/v1/teams | Lista todos los equipos | 200 |
| GET | /api/v1/teams/{id} | Devuelve un equipo | 200 · 404 |
| POST | /api/v1/teams | Crea un equipo | 201 + Location · 409 |
| PUT | /api/v1/teams/{id} | Reemplaza todos los datos de un equipo | 200 · 404 · 409 |
| DELETE | /api/v1/teams/{id} | Borra un equipo | 204 · 404 · 409 |
| GET | /api/v1/teams/{id}/players | Jugadores de un equipo | 200 · 404 |
| GET | /api/v1/players?position=FORWARD | Lista los jugadores, con filtro opcional por posición | 200 |
| GET | /api/v1/players/{id} | Devuelve un jugador | 200 · 404 |
| POST | /api/v1/players | Crea un jugador (el `teamId` va en el cuerpo) | 201 + Location · 400 · 404 · 409 |
| DELETE | /api/v1/players/{id} | Borra un jugador | 204 · 404 |
| PATCH | /api/v1/players/{id} | Cambia solo el estado del jugador (ampliación) | 200 · 400 · 404 |
| GET | /api/v1/teams/{id}/stats | Estadísticas del equipo (ampliación) | 200 · 404 |

Valores de los enums:
- `league`: `PREMIER_LEAGUE`, `LA_LIGA`, `BUNDESLIGA`, `SERIE_A`, `LIGUE_1`
- `position`: `GOALKEEPER`, `DEFENDER`, `MIDFIELDER`, `FORWARD`
- `status`: `ACTIVE`, `INJURED`, `SUSPENDED`, `LOANED`

Ejemplo de alta de jugador:

```json
POST /api/v1/players
{
  "name": "Arda Güler",
  "position": "MIDFIELDER",
  "shirtNumber": 15,
  "age": 21,
  "nationality": "Turquía",
  "status": "ACTIVE",
  "teamId": 1
}
```

## Reglas de negocio

- 404 cuando se pide, modifica o borra un equipo o jugador que no existe.
- 404 cuando se crea un jugador con un `teamId` que no existe.
- 409 cuando se crea un equipo con un nombre que ya existe, o se le pone a un equipo el nombre de otro.
- 409 cuando se intenta borrar un equipo que todavía tiene jugadores.
- 409 cuando se crea un jugador con un dorsal que ya lleva otro jugador del mismo equipo.
- 400 cuando el dorsal no está entre 1 y 99.
- 400 cuando la edad no está entre 16 y 50.
- 400 cuando se crea un jugador sin `teamId`.

## Ampliaciones hechas

- **PATCH del estado del jugador**: `PATCH /api/v1/players/{id}` con `{"status": "INJURED"}`.
  Cambia solo el estado y deja el resto de datos igual. Da 404 si el jugador no existe y 400 si no se manda el estado o no es válido.
- **Estadísticas del equipo con Streams**: `GET /api/v1/teams/{id}/stats` devuelve el número de jugadores,
  cuántos hay en cada posición y la edad media. No se guardan: se calculan cada vez que se piden.

## Decisiones

- Parto del proyecto `solucion-06.06` del módulo 06. He cambiado los socios por equipos y los préstamos por jugadores, y he borrado todo lo de la biblioteca.
- Los modelos `Team` y `Player` son `record`. Como no se pueden modificar, en el PUT y en el PATCH creo un objeto nuevo con el mismo id y lo guardo encima del anterior.
- Los ids se generan con `AtomicLong` en `nextId()` y no con `count() + 1`, para que no se repitan aunque se borren elementos o lleguen dos peticiones a la vez.
- El nombre del equipo se compara sin distinguir mayúsculas, así que "real madrid" cuenta como repetido de "Real Madrid".
- `PlayerResponse` incluye `teamName`, que no está en el modelo `Player`: lo añade el servicio buscando el equipo.
- Si al crear un jugador no se manda `status`, empieza como `ACTIVE`.
- En el alta de un jugador compruebo primero los datos (400), luego que el equipo exista (404) y al final el dorsal repetido (409).
