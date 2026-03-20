package kk.dev.limit_req.api;

import kk.dev.limit_req.resilience4j.Resilience4jService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/resilience4j")
public class Resilience4jController {

    private final Logger logger = LoggerFactory.getLogger(Resilience4jController.class);
    private final Resilience4jService resilience4jService;

    public Resilience4jController(Resilience4jService resilience4jService) {
        this.resilience4jService = resilience4jService;
    }

    @GetMapping
    public Mono<String> retry() {
        logger.info("start retry");
        return Mono.fromSupplier(resilience4jService::testRetry);
    }
}
