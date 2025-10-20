package com.sporty.evaluation.controller;


import com.sporty.evaluation.dtos.AirportInformationResponse;
import com.sporty.evaluation.service.AirportService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Log4j2
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/airport")
@Tag(name = "Airport API", description = "Operations related to airport information")
public class AirportController {

    private final AirportService airportService;

    @Operation(summary = "Get airport information by icao code", description = "Returns airport ")
    @GetMapping(produces = {MediaType.APPLICATION_JSON_VALUE})
    public AirportInformationResponse fetchAirportInformation(@RequestParam(name = "airportCode") String airportCode) {
        log.info("Received request for fetching airport information for icao code: {} ", airportCode);
        return airportService.getAirportInformation(airportCode);
    }
}
