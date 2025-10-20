package com.sporty.evaluation.configuration.client;

import com.sporty.evaluation.dtos.AviationAirportResponse;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.List;
import java.util.Map;

@FeignClient(name="aviation-api-feign-client", url = "https://api.aviationapi.com/v1")
public interface AviationAPIFeignClient {

    @GetMapping(value = "/airports", consumes = "application/json", produces = "application/json")
    @Retry(name = "aviationRetry")
    Map<String, List<AviationAirportResponse>> getAirportInformation(@RequestParam("apt") String code);

}
