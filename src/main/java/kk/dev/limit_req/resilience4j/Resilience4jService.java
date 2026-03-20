package kk.dev.limit_req.resilience4j;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.resilience.annotation.Retryable;
import org.springframework.stereotype.Service;

import java.util.Random;
import java.util.random.RandomGenerator;

@Service
public class Resilience4jService {

    private final Logger logger = LoggerFactory.getLogger(Resilience4jService.class);

    @Retryable(
            includes = {RuntimeException.class},
            maxRetries = 1
    )
//    @CircuitBreaker(name = "Resilience4jService")
    public String testRetry() {
        int rm = new Random().nextInt(100);
        logger.error("service rm {}", rm);
        if (rm < 50) throw new RuntimeException();
        return String.valueOf(rm);
    }

    public String fallback(RuntimeException e) {
        logger.error("fallback", e);
        return "fallback";
    }

}
