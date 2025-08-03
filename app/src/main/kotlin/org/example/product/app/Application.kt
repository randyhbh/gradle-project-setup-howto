package org.example.product.app

import org.springframework.boot.SpringApplication
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.context.properties.EnableConfigurationProperties
import org.springframework.context.annotation.ComponentScan

fun main(args: Array<String>) {
    SpringApplication.run(Application::class.java, *args)
}

@SpringBootApplication
@ComponentScan(
    basePackages =
        [
            "org.example.product.app",
            "org.example.product.bespin",
            "org.example.product.corellia",
            "org.example.product.coruscant",
            "org.example.product.kamino",
            "org.example.product.kashyyyk",
            "org.example.product.naboo",
            "org.example.product.tatooine",
        ]
)
@EnableConfigurationProperties
open class Application
