package com.ecommerce.gatway.filter;

import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Component
public class CustomGlobalFilter implements GlobalFilter {
    /**Work of GlobalFilter
     * 1. Request ko intercept(/stop/prevent) krta h, all incoming request pass through this filter
     * 2. Response ko bhi intercept krta h, Service response send krti h to bo bhi GlobalFilter se hoker jaati h.
     */


    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        System.out.println("Global filter ==="+exchange.getRequest().getURI());
        return chain.filter(exchange).then(Mono.fromRunnable(()-> {
            System.out.println("Global filter: Response Completed");
        }));
    }
 }

//780000
//3KG 12-15 unit //5KG 20-25 unit
//3KG 450   //5KG 600-700
//3KG 2010000// 5KG 301000
//indore sunlighte //adani+havals


