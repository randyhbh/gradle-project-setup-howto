package org.example.product.bespin

import java.io.FileWriter
import org.example.product.corellia.CorelliaModule
import org.example.product.coruscant.CoruscantModule
import org.springframework.stereotype.Service

@Service
class BespinModule(private  val coruscantModule: CoruscantModule, private val corelliaModule: CorelliaModule) {

    fun doThings(): CorelliaModule {
        // Replaced VelocityWriter with standard FileWriter for simple file operations
        FileWriter(System.getProperty("java.io.tmpdir") + "/dummy.out").use { writer ->
            writer.write("") // Simple file writing without templating
        }
        return corelliaModule
    }
}
