package com.gym.gym_demo.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class PrenotazioneRequest {
    private Integer idUtente;
    private Integer idCorso;
    private LocalDate dataPrenotazione;
}