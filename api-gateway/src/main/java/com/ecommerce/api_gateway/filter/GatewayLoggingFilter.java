package com.ecommerce.api_gateway.filter;

import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Component
public class GatewayLoggingFilter implements GlobalFilter {

    private static final String CORRELATION_ID = "X-Correlation-Id";

    @Override
    public Mono<Void> filter(org.springframework.web.server.ServerWebExchange exchange,
                             org.springframework.cloud.gateway.filter.GatewayFilterChain chain) {

        String correlationId = exchange.getRequest()
                .getHeaders()
                .getFirst(CORRELATION_ID);

        if (correlationId == null) {
            correlationId = UUID.randomUUID().toString();
        }

        String finalCorrelationId = correlationId;

        exchange.getRequest().mutate()
                .header(CORRELATION_ID, correlationId)
                .build();

        System.out.println("➡️ [GATEWAY] Request: " +
                exchange.getRequest().getURI() +
                " correlationId=" + correlationId);

        return chain.filter(exchange)
                .doFinally(signalType ->
                        System.out.println("⬅️ [GATEWAY] Response correlationId=" + finalCorrelationId)
                );
    }
}