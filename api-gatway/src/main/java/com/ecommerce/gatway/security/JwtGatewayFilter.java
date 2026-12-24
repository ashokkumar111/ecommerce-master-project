package com.ecommerce.gatway.security;

import org.apache.http.HttpHeaders;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.core.Ordered;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Map;

/**
 * GatewayFilter:- ye spring cloud gateway ka ek filter h, jo hame API gateway pr
 * incoming request and outgoing response ke beech me logic lgane ki facility deta h Ordered:- ye spring ka ek interface h, ye decide krta h multiple filter ya
 * component kis order pr execute honge, meaning ye order bata ta h, ki  konsa sa filter
 * pahale chalega and konsa filter baad me chalega
 * Ordered:- ye spring ka ek interface h, ye decide krta h multiple filter ya
 * component kis order pr execute honge, meaning ye order bata ta h, ki  konsa sa filter
 * pahale chalega and konsa filter baad me chalega
 * Ordered:- ye spring ka ek interface h, ye decide krta h multiple filter ya
 * component kis order pr execute honge, meaning ye order bata ta h, ki  konsa sa filter
 * pahale chalega and konsa filter baad me chalega
 * Ordered:- ye spring ka ek interface h, ye decide krta h multiple filter ya
 * component kis order pr execute honge, meaning ye order bata ta h, ki  konsa sa filter
 * pahale chalega and konsa filter baad me chalega
 * Ordered:- ye spring ka ek interface h, ye decide krta h multiple filter ya
 * component kis order pr execute honge, meaning ye order bata ta h, ki  konsa sa filter
 * pahale chalega and konsa filter baad me chalega
 * Ordered:- ye spring ka ek interface h, ye decide krta h multiple filter ya
 * component kis order pr execute honge, meaning ye order bata ta h, ki  konsa sa filter
 * pahale chalega and konsa filter baad me chalega
 **/
/**Ordered:- ye spring ka ek interface h, ye decide krta h multiple filter ya
 * component kis order pr execute honge, meaning ye order bata ta h, ki  konsa sa filter
 * pahale chalega and konsa filter baad me chalega**/

/**
 * Question:-"User Service" me jb filter laga tha tb hum OncePrRequest filter ka use kiya tha, yaha pr q nhi kr rhe?????
 *Answer:- "Api Gateway Service" reactive pr work krta h, meaning ye webflux pr work krta h,
 User micro service , bo servlate base tha, waha pr hum HttpServlate request use kr rhe the but yaha pr Server wave exchange use
 krna h**/

@Component
public class JwtGatewayFilter implements GatewayFilter, Ordered {
    @Autowired
    private JwtUtils jwtUtils;
    private static final List<String> PUBLIC_URLS = List.of("/api/users/register", "/api/users/login");


    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        String path = exchange.getRequest().getURI().getPath();
        String method = exchange.getRequest().getMethod().name();

        if (PUBLIC_URLS.stream().anyMatch(data -> path.contains(data))) {
            return chain.filter(exchange);
        }
        String authHeader = exchange.getRequest().getHeaders().getFirst(HttpHeaders.AUTHORIZATION);
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return unauthorized(exchange);
        }
        String token = authHeader.substring(7);
        if (!jwtUtils.validateToken(token)) {
            return unauthorized(exchange);
        }
        String role = jwtUtils.getRoll(token);

        if (!isAuthorized(role, path, method)) {
            return forbidden(exchange);
        }
        String userId = jwtUtils.getUserId(token);

        /**client se jo request ati h bo immutable rahti h usko change nhi kr sakte but yaha
         * pr "exchange" ko ye facility hoti h kisi bhi request ko modify kr skte ho,esliye
         * mutate() ka use kiya h.
         * haya pr header ko modify kiya h, header me userId and Role add kiye h.
         * **/
        ServerHttpRequest modifyRequest = exchange.getRequest().mutate()
                .header("X-User-Id", userId)
                .header("X-User-Role", role)
                .build();

        return chain.filter(exchange.mutate().request(modifyRequest).build());
         // tata mg
        // rainbow-->
    }


    @Override
    public int getOrder() {
        /**
         * -1 priority high
         * 1 priority medium
         * 10 (any other number)  priority low
         **/
        return -1;
    }


    private static final Map<String, Map<String, List<String>>> ROLE_API_PERMISSION =
            Map.of(
                    "ADMIN", Map.of(
                            "GET", List.of("/api/products"),
                            "POST", List.of("/api/products"),
                            "PUT", List.of("/api/products"),
                            "DELETE", List.of("/api/products")),


                    "USER", Map.of(
                            "GET", List.of("/api/products"))
            );

    private boolean isAuthorized(String role, String path, String method) {
        Map<String, List<String>> permission = ROLE_API_PERMISSION.get(role);
        if (permission == null) return false;
        List<String> allowPath = permission.get(method);
        if (allowPath == null) return false;
        return allowPath.stream().anyMatch(endPointPath -> path.startsWith(endPointPath));
    }


    /**if UNAUTHORIZED so will be return 401**/
    private Mono<Void> unauthorized(ServerWebExchange exchange) {
        exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
        return exchange.getResponse().setComplete();
    }

    /**if Token valid h and permission nhi h to use case me, hum return karenge 403
     * jo ki  FORBIDDEN ke through return hota h **/
    private Mono<Void> forbidden(ServerWebExchange exchange) {
        exchange.getResponse().setStatusCode(HttpStatus.FORBIDDEN);
        return exchange.getResponse().setComplete();
    }


}
