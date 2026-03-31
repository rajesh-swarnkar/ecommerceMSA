package com.ecommerce.product_service.filter;

import feign.RequestInterceptor;
import feign.RequestTemplate;
import org.slf4j.MDC;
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