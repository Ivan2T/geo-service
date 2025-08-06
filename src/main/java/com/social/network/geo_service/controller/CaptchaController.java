package com.social.network.geo_service.controller;

import com.github.cage.Cage;
import com.github.cage.GCage;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.core.io.buffer.DataBufferFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.io.ByteArrayOutputStream;

@SecurityRequirement(name = "basicAuth")
@RestController
@RequestMapping("/api/captcha")
public class CaptchaController {

    private final Cage cage = new GCage();

    @GetMapping
    public Mono<Void> getCaptcha(ServerHttpResponse response) {
        try {
            String token = cage.getTokenGenerator().next();
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            cage.draw(token, baos);
            byte[] captchaBytes = baos.toByteArray();

            response.setStatusCode(HttpStatus.OK);
            response.getHeaders().setContentType(MediaType.IMAGE_PNG);

            DataBufferFactory bufferFactory = response.bufferFactory();
            DataBuffer buffer = bufferFactory.wrap(captchaBytes);

            return response.writeWith(Mono.just(buffer));
        } catch (Exception e) {
            response.setStatusCode(HttpStatus.INTERNAL_SERVER_ERROR);
            return response.setComplete();
        }
    }
}