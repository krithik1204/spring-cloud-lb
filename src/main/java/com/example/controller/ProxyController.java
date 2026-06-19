package com.example.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@RestController
public class ProxyController {

	private final WebClient webClient;

	public ProxyController(WebClient.Builder webClientBuilder) {
		this.webClient = webClientBuilder.build();
	}

	@GetMapping("/proxy/test")
	public Mono<String> proxyTest() {
		return webClient.get()
			.uri("http://spring-client/test")
			.retrieve()
			.bodyToMono(String.class);
	}
}
