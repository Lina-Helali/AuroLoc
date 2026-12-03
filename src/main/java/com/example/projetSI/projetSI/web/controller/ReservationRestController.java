package com.example.projetSI.projetSI.web.controller;

import com.example.projetSI.projetSI.domain.Reservation;
import com.example.projetSI.projetSI.dto.ReservationDTO;
import com.example.projetSI.projetSI.mapper.ReservationMapper;
import com.example.projetSI.projetSI.service.IClientService;
import com.example.projetSI.projetSI.service.IReservationService;
import com.example.projetSI.projetSI.service.IVehiculeService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Tag(name = "Gestion Réservations")
@RestController
@AllArgsConstructor
@RequestMapping("/reservation")
public class ReservationRestController {

    private final IReservationService reservationService;
    private final ReservationMapper reservationMapper;
    private final IClientService clientService;
    private final IVehiculeService vehiculeService;

    @GetMapping({"/retrieve-all-reservations", ""})
    public List<ReservationDTO> getReservations() {
        return reservationMapper.toDtoList(reservationService.retrieveAllReservations());
    }

    @GetMapping({"/retrieve-reservation/{reservation-id}", "/{reservation-id}"})
    public ReservationDTO retrieveReservation(@PathVariable("reservation-id") Long reservationId) {
        return reservationMapper.toDto(reservationService.retrieveReservation(reservationId));
    }

    @PostMapping({"/add-reservation", ""})
    public ReservationDTO addReservation(@RequestBody ReservationDTO dto) {
        Reservation reservation = reservationMapper.toEntity(dto);
        linkRelations(dto, reservation);
        return reservationMapper.toDto(reservationService.addReservation(reservation));
    }

    @PutMapping({"/modify-reservation", ""})
    public ReservationDTO modifyReservation(@RequestBody ReservationDTO dto) {
        Reservation existing = reservationService.retrieveReservation(dto.idReservation());
        reservationMapper.updateEntity(dto, existing);
        linkRelations(dto, existing);
        return reservationMapper.toDto(reservationService.modifyReservation(existing));
    }

    @DeleteMapping({"/remove-reservation/{reservation-id}", "/{reservation-id}"})
    public void removeReservation(@PathVariable("reservation-id") Long reservationId) {
        reservationService.removeReservation(reservationId);
    }

    @DeleteMapping("/remove-reservation")
    public void removeReservationByParam(
            @RequestParam(value = "reservationId", required = false) Long paramId,
            @RequestParam(value = "reservation-id", required = false) Long pathParamId,
            @RequestParam(value = "id", required = false) Long genericId) {
        Optional.ofNullable(paramId)
                .or(() -> Optional.ofNullable(pathParamId))
                .or(() -> Optional.ofNullable(genericId))
                .ifPresent(reservationService::removeReservation);
    }

    @GetMapping("/recherche/debut-apres")
    public List<ReservationDTO> rechercherDebutApres(
            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return reservationMapper.toDtoList(reservationService.rechercherDebutApres(date));
    }

    @GetMapping("/recherche/fin-avant")
    public List<ReservationDTO> rechercherFinAvant(
            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return reservationMapper.toDtoList(reservationService.rechercherFinAvant(date));
    }

    @GetMapping("/client/{idClient}")
    public List<ReservationDTO> getReservationsByClient(@PathVariable Long idClient) {
        return reservationMapper.toDtoList(reservationService.getReservationsByClient(idClient));
    }

    @GetMapping("/count-by-client")
    public List<Object[]> countReservationsByClient() {
        return reservationService.countReservationsByClient();
    }

    private void linkRelations(ReservationDTO dto, Reservation reservation) {
        if (dto.clientId() != null) {
            reservation.setClient(clientService.retrieveClient(dto.clientId()));
        }
        if (dto.vehiculeId() != null) {
            reservation.setVehicule(vehiculeService.retrieveVehicule(dto.vehiculeId()));
        }
    }
}