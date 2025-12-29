package ma.education.gateway_service.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import reactor.core.publisher.Mono;

@Configuration
public class LoggingFilter {

    private static final Logger log = LoggerFactory.getLogger(LoggingFilter.class);

    @Bean
    public GlobalFilter simpleLogFilter() {
        return (exchange, chain) -> {
            var req = exchange.getRequest();
            log.info("GW IN  {} {}", req.getMethod(), req.getURI());

            return chain.filter(exchange)
                    .then(Mono.fromRunnable(() -> {
                        var res = exchange.getResponse();
                        log.info("GW OUT status={}", res.getStatusCode());
                    }));
        };
    }
}