package kk.dev.limit_req.api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/demo")
public class SimpleController {
    @GetMapping()
    public Mono<Double> get() {
        return Mono.just(Math.random());
    }
}
