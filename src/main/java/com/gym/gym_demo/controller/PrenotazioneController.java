package com.gym.gym_demo.controller;

import com.gym.gym_demo.dto.PrenotazioneRequest;
import com.gym.gym_demo.model.Prenotazione;
import com.gym.gym_demo.service.PrenotazioneService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bookings")
@RequiredArgsConstructor
public class PrenotazioneController {

    private final PrenotazioneService prenotazioneService;

    @GetMapping
    public ResponseEntity<List<Prenotazione>> getBookings() {
        List<Prenotazione> bookings = prenotazioneService.getAllPrenotazioni();
        return new ResponseEntity<>(bookings, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<?> createBooking(@RequestBody PrenotazioneRequest request) {
        if (request.getIdUtente() == null || request.getIdCorso() == null || request.getDataPrenotazione() == null) {
            return new ResponseEntity<>("Errore: Dati mancanti nella richiesta.", HttpStatus.BAD_REQUEST);
        }

        try {
            Prenotazione p = prenotazioneService.createPrenotazione(request);
            return new ResponseEntity<>(p, HttpStatus.CREATED);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }
}