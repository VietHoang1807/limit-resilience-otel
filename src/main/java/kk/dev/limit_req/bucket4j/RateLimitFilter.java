/*
filtering bucket4j for starter-web
 */
//package kk.dev.limit_req.bucket4j;
//
//import io.github.bucket4j.Bandwidth;
//import io.github.bucket4j.Bucket;
//import jakarta.servlet.*;
//import jakarta.servlet.annotation.WebFilter;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import org.springframework.http.HttpStatus;
//
//import java.io.IOException;
//import java.time.Duration;
//import java.util.Map;
//import java.util.concurrent.ConcurrentHashMap;
//
//@WebFilter(urlPatterns = "/*")
//public class RateLimitFilter implements Filter {
//
//    private final Map<String, Bucket> ipBucketMap = new ConcurrentHashMap<>();
//
//    @Override
//    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
//        HttpServletRequest req = (HttpServletRequest) request;
//        String ip = req.getRemoteAddr();
//        System.out.println(req.getRequestURI());
//        Bucket bucket = ipBucketMap.computeIfAbsent(ip, k -> createNewBucket());
//        if (bucket.tryConsume(1)) {
//            chain.doFilter(request, response);
//        } else {
//            HttpServletResponse httpResponse = (HttpServletResponse) response;
//            httpResponse.setStatus(HttpStatus.TOO_MANY_REQUESTS.value());
//            httpResponse.getWriter().write("Rate limit exceeded. Try again later.");
//        }
//    }
//    private Bucket createNewBucket() {
//        return Bucket.builder()
//                .addLimit(Bandwidth.builder()
//                .capacity(5)
//                        .refillGreedy(5, Duration.ofMinutes(1)).build()).build();
//    }
//}
