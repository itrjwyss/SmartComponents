package com.gioconda.electricity

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class ElectricityApplication

fun main(args: Array<String>) {
    runApplication<ElectricityApplication>(*args)
}
