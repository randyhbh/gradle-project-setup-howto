package org.example.product.app

import org.example.product.bespin.BespinModule
import org.slf4j.LoggerFactory
import org.springframework.context.annotation.Scope
import org.springframework.stereotype.Service

@Service
@Scope("session")
class MainModule(private var bespinModule: BespinModule) {

    fun run() {
        LOGGER.info("Running application...")
        bespinModule.doThings().parse()
    }

    companion object {
        private val LOGGER = LoggerFactory.getLogger(MainModule::class.java)
    }
}
