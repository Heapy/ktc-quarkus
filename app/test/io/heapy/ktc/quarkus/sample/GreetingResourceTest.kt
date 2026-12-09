package io.heapy.ktc.quarkus.sample

import io.quarkus.test.common.http.TestHTTPResource
import io.quarkus.test.junit.QuarkusTest
import java.net.URI
import java.net.http.HttpClient
import java.net.http.HttpRequest
import java.net.http.HttpResponse
import kotlin.test.Test
import kotlin.test.assertEquals

@QuarkusTest
class GreetingResourceTest {
    @TestHTTPResource("/hello")
    lateinit var helloUri: URI

    @Test
    fun hello() {
        val request = HttpRequest.newBuilder(helloUri).GET().build()
        val response = HttpClient.newHttpClient().send(request, HttpResponse.BodyHandlers.ofString())
        assertEquals(200, response.statusCode())
        assertEquals("Hello from a local Kotlin Toolchain module", response.body())
    }
}
