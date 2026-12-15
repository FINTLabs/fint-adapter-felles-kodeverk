package no.fint

import org.springframework.beans.factory.annotation.Value
import org.springframework.context.annotation.Bean
import org.springframework.stereotype.Component
import org.springframework.web.client.RestClient

@Component
class RestClientConfig {

    @Value("\${fint.adapter.ssb-klass.root-url:https://data.ssb.no/api/klass/v1/classifications}")
    lateinit var rootUrl: String

    val restclient = RestClient.builder()
        .baseUrl(rootUrl)
        .build()

    @Bean(name = ["ssbClient"])
    fun ssbClient(): RestClient {
        return restclient
    }


}