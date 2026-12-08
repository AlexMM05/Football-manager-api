package com.joyfe.footballmanager;

import com.joyfe.footballmanager.model.League;
import com.joyfe.footballmanager.model.Player;
import com.joyfe.footballmanager.model.PlayerStatus;
import com.joyfe.footballmanager.model.Position;
import com.joyfe.footballmanager.model.Team;
import com.joyfe.footballmanager.repository.PlayerRepository;
import com.joyfe.footballmanager.repository.TeamRepository;

// Datos de prueba: 5 equipos y 10 jugadores.
// Los ids los saca el repositorio con nextId(), y el teamId de cada jugador
// lo cojo del equipo ya guardado para que las relaciones cuadren.
// Crystal Palace se queda sin jugadores para poder probar el DELETE con 204.
public final class SampleData {

    private SampleData() {
    }

    public static void load(TeamRepository teams, PlayerRepository players) {
        Team realMadrid = teams.save(new Team(teams.nextId(), "Real Madrid", "Madrid",
                "Santiago Bernabéu", 1902, League.LA_LIGA, true));
        Team barcelona = teams.save(new Team(teams.nextId(), "FC Barcelona", "Barcelona",
                "Spotify Camp Nou", 1899, League.LA_LIGA, true));
        Team atletico = teams.save(new Team(teams.nextId(), "Atlético de Madrid", "Madrid",
                "Metropolitano", 1903, League.LA_LIGA, true));
        Team liverpool = teams.save(new Team(teams.nextId(), "Liverpool FC", "Liverpool",
                "Anfield", 1892, League.PREMIER_LEAGUE, true));
        teams.save(new Team(teams.nextId(), "Crystal Palace", "Londres",
                "Selhurst Park", 1905, League.PREMIER_LEAGUE, true));

        players.save(new Player(players.nextId(), "Thibaut Courtois", Position.GOALKEEPER, 1, 34,
                "Bélgica", PlayerStatus.ACTIVE, realMadrid.id()));
        players.save(new Player(players.nextId(), "Jude Bellingham", Position.MIDFIELDER, 5, 23,
                "Inglaterra", PlayerStatus.ACTIVE, realMadrid.id()));
        players.save(new Player(players.nextId(), "Kylian Mbappé", Position.FORWARD, 10, 27,
                "Francia", PlayerStatus.ACTIVE, realMadrid.id()));

        players.save(new Player(players.nextId(), "Ronald Araújo", Position.DEFENDER, 4, 27,
                "Uruguay", PlayerStatus.INJURED, barcelona.id()));
        players.save(new Player(players.nextId(), "Pedri", Position.MIDFIELDER, 8, 24,
                "España", PlayerStatus.ACTIVE, barcelona.id()));
        players.save(new Player(players.nextId(), "Lamine Yamal", Position.FORWARD, 10, 19,
                "España", PlayerStatus.ACTIVE, barcelona.id()));

        players.save(new Player(players.nextId(), "Jan Oblak", Position.GOALKEEPER, 13, 33,
                "Eslovenia", PlayerStatus.ACTIVE, atletico.id()));
        players.save(new Player(players.nextId(), "Antoine Griezmann", Position.FORWARD, 7, 35,
                "Francia", PlayerStatus.ACTIVE, atletico.id()));

        players.save(new Player(players.nextId(), "Virgil van Dijk", Position.DEFENDER, 4, 35,
                "Países Bajos", PlayerStatus.ACTIVE, liverpool.id()));
        players.save(new Player(players.nextId(), "Mohamed Salah", Position.FORWARD, 11, 34,
                "Egipto", PlayerStatus.SUSPENDED, liverpool.id()));
    }
}
