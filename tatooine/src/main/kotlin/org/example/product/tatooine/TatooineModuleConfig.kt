package org.example.product.tatooine

import org.springframework.boot.context.properties.ConfigurationProperties
import org.springframework.stereotype.Component

@Component
@ConfigurationProperties(prefix = "tatooine.module")
class TatooineModuleConfig {
    var val1: String? = null
    var val2: Int = 0
}
