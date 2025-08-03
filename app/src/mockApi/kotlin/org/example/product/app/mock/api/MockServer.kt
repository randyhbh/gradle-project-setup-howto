package org.example.product.app.mock.api

import com.google.common.collect.ImmutableList

class MockServer() {
    fun get(): ImmutableList<String> = ImmutableList.of("a", "b", "x", "y")
}
