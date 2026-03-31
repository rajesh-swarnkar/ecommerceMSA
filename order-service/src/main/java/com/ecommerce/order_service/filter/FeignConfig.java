package com.ecommerce.order_service.filter;

import feign.Capability;
import feign.RequestInterceptor;
import feign.RequestTemplate;
import io.micrometer.observation.ObservationRegistry;
import org.slf4j.MDC;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

@Component
public class FeignConfig implements RequestInterceptor {


    private static final String CORRELATION_ID = "X-Correlation-Id";

    @Override
    public void apply(RequestTemplate template) {

        String correlationId = MDC.get(CORRELATION_ID);

        if (correlationId != null) {
            template.header(CORRELATION_ID, correlationId);
        }
    }
}