package no.fint.provider.adapter.config;

import no.fint.oauth.TokenService;
import no.fint.provider.adapter.FintAdapterProps;
import no.fint.sse.FintSseConfig;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.restclient.RestTemplateBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestTemplate;

import java.util.Optional;

@Configuration
public class RestTemplateConfig {

    @Bean
    @Primary
    @ConditionalOnProperty(name = "fint.oauth.enabled", havingValue = "true")
    public RestClient fintTokenRestClient(RestClient.Builder builder) {
        // The token service supplies a form body without setting its content type.
        return builder.defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_FORM_URLENCODED_VALUE).build();
    }

    @Bean
    @Primary
    public RestTemplate restTemplate(RestTemplateBuilder builder) {
        return builder.build();
    }

    @Bean
    public RestTemplate providerRestTemplate(RestTemplateBuilder builder, FintAdapterProps props,
                                             Optional<TokenService> tokenService) {
        if (tokenService.isEmpty()) {
            return builder.build();
        }

        String tokenRequestUrl = FintSseConfig.builder().build().getAccessTokenRequestUrl(props.getSseEndpoint());
        TokenService tokens = tokenService.get();
        return builder.additionalInterceptors((request, body, execution) -> {
            request.getHeaders().setBearerAuth(tokens.getAccessToken(tokenRequestUrl));
            return execution.execute(request, body);
        }).build();
    }

}
