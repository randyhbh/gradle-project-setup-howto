package org.example.product.tatooine

import org.apache.zookeeper.ZooKeeper
import org.springframework.stereotype.Service

@Service
class TatooineModule {
    fun twinSunState(): String {
        return ZooKeeper.States.CONNECTED.toString()
    }
}
