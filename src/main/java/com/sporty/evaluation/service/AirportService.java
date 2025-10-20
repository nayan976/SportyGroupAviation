package com.sporty.evaluation.service;

import com.sporty.evaluation.configuration.client.AviationAPIFeignClient;
import com.sporty.evaluation.dtos.AirportInformationResponse;
import com.sporty.evaluation.dtos.AviationAirportResponse;
import com.sporty.evaluation.exception.ResourceNotFoundException;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;
import java.util.*;

@Log4j2
@Service
@RequiredArgsConstructor
public class AirportService {

    private final AviationAPIFeignClient aviationAPIFeignClient;

    /**
     * This method calls aviation api for provided airport code and sends information back.
     *
     * @param airportCode - icao code
     * @return - AirportInformationResponse
     */
    public AirportInformationResponse getAirportInformation(String airportCode) {
        Map<String, List<AviationAirportResponse>> airportInformation = fetchAirportInformation(airportCode);
        if (Objects.nonNull(airportInformation)) {
            List<AviationAirportResponse> airportInformationResponses = airportInformation.get(airportCode);
            if (Objects.nonNull(airportInformationResponses) && !airportInformationResponses.isEmpty()) {
                AirportInformationResponse response = new AirportInformationResponse();
                response.setAirportInformation(airportInformation.get(airportCode).getFirst());
                response.setMessage("SUCCESS");
                response.setStatus(200);
                log.info("Airport information found for icao code: {}, response: {}" , airportCode, response);
                return response;
            } else {
                if (airportInformation.containsKey("ServiceUnavailable")) {
                    log.error("Aviation Service is not available. Please try after some time.");
                    throw new RuntimeException("Aviation Service is not available. Please try after some time.");
                } else {
                    log.warn("No airport information found from aviation response for icao code: {}", airportCode);
                    throw new ResourceNotFoundException("No airport information found from aviation response for icao code: " + airportCode);
                }
            }
        } else {
            log.warn("No response found from aviation for icao code: {}" , airportCode);
            throw new ResourceNotFoundException("No response found from aviation for icao code: " + airportCode);
        }
    }

    /**
     * This method calls aviation api feign and gets airport information for supplied airport code.
     * @param airportCode - airportCode
     * @return - airport information map
     */
    @CircuitBreaker(name = "aviationCircuitBreaker", fallbackMethod = "aviationFallBack")
    public Map<String, List<AviationAirportResponse>> fetchAirportInformation(String airportCode){
        return aviationAPIFeignClient.getAirportInformation(airportCode);
    }

    /**
     * This method will be called from service method when there will be failure at external api.
     * @param airportCode - airportCode
     * @param exception - exception
     * @return - AirportInformationMapResponse
     */
    public Map<String, List<AviationAirportResponse>> aviationFallBack(String airportCode, Throwable exception){
        log.error("Aviation API is not available currently. Please try later. AirportCode Requested: {}", airportCode);
        Map<String, List<AviationAirportResponse>> responseMap = new HashMap<>();
        responseMap.put("ServiceUnavailable", new ArrayList<>());
        return responseMap;
    }
}
