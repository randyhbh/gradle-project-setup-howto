package org.example.product.app

import org.example.product.bespin.BespinModule
import org.example.product.coruscant.CoruscantModule
import org.example.product.kamino.KaminoModule
import org.example.product.kashyyyk.KashyyykModule
import org.example.product.naboo.NabooModule
import org.example.product.tatooine.TatooineModule
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
open class ModuleConfiguration {

    @Bean open fun bespinModule(): BespinModule = BespinModule()

    @Bean open fun coruscantModule(): CoruscantModule = CoruscantModule()

    @Bean open fun kaminoModule(): KaminoModule = KaminoModule()

    @Bean open fun kashyyykModule(): KashyyykModule = KashyyykModule()

    @Bean open fun nabooModule(): NabooModule = NabooModule()

    @Bean open fun tatooineModule(): TatooineModule = TatooineModule()
}
