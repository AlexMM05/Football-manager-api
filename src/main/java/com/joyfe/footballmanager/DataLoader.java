package com.joyfe.footballmanager;

import com.joyfe.footballmanager.repository.PlayerRepository;
import com.joyfe.footballmanager.repository.TeamRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

// Se ejecuta al arrancar la aplicación y carga los datos de ejemplo
@Component
public class DataLoader implements ApplicationRunner {

    private static final Logger log = LoggerFactory.getLogger(DataLoader.class);

    private final TeamRepository teams;
    private final PlayerRepository players;

    public DataLoader(TeamRepository teams, PlayerRepository players) {
        this.teams = teams;
        this.players = players;
    }

    @Override
    public void run(ApplicationArguments args) {
        SampleData.load(teams, players);
        log.info("Datos de ejemplo cargados: {} equipos y {} jugadores", teams.count(), players.count());
    }
}
