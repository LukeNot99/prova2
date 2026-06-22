package com.gym.gym_demo.service;

import com.gym.gym_demo.dto.PrenotazioneRequest;
import com.gym.gym_demo.model.Corso;
import com.gym.gym_demo.model.Prenotazione;
import com.gym.gym_demo.model.Utente;
import com.gym.gym_demo.repository.CorsoRepository;
import com.gym.gym_demo.repository.PrenotazioneRepository;
import com.gym.gym_demo.repository.UtenteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PrenotazioneService {

    private final PrenotazioneRepository prenotazioneRepository;
    private final UtenteRepository utenteRepository;
    private final CorsoRepository corsoRepository;

    public List<Prenotazione> getAllPrenotazioni() {
        return prenotazioneRepository.findAll();
    }

    public Prenotazione createPrenotazione(PrenotazioneRequest request) {
        Utente utente = utenteRepository.findById(request.getIdUtente())
                .orElseThrow(() -> new RuntimeException("Utente non trovato"));

        Corso corso = corsoRepository.findById(request.getIdCorso())
                .orElseThrow(() -> new RuntimeException("Corso non trovato"));

        Prenotazione nuovaPrenotazione = new Prenotazione();
        nuovaPrenotazione.setUtente(utente);
        nuovaPrenotazione.setCorso(corso);
        nuovaPrenotazione.setDataPrenotazione(request.getDataPrenotazione());

        return prenotazioneRepository.save(nuovaPrenotazione);
    }
}