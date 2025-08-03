package org.example.product.coruscant

import com.fasterxml.jackson.core.JsonGenerator
import com.fasterxml.jackson.core.JsonParser
import com.fasterxml.jackson.databind.ObjectMapper
import com.fasterxml.jackson.datatype.jsonorg.JsonOrgModule
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule
import com.google.common.collect.ImmutableSet
import java.io.BufferedReader
import java.io.InputStreamReader
import java.io.StringWriter
import java.io.Writer
import java.util.regex.Pattern
import javax.activation.DataHandler
import javax.activation.DataSource
import javax.mail.internet.AddressException
import javax.mail.internet.InternetAddress
import javax.mail.util.ByteArrayDataSource
import org.springframework.web.reactive.function.client.WebClient
import org.json.JSONArray
import org.reflections.Reflections
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service

/** I am published and therefore I have Javadoc! */
@Service
class CoruscantModule {
    /** Does fancy stuff. */
    init {
        LOGGER.info("Coruscant Module created")
        CoruscantModule::class.java.getResourceAsStream("hello.txt").use { hello ->
            println(BufferedReader(InputStreamReader(hello)).readLine())
        }
    }

    /**
     * @param mailAddress address to check
     * @return true is address is valid
     * @throws IOException if data handler creation fails
     */
    fun isValidEmailAddress(mailAddress: String?): Boolean {
        try {
            val emailAddress = InternetAddress(mailAddress)
            emailAddress.validate()
        } catch (e: AddressException) {
            LOGGER.debug(e.message, e)
            return false
        }
        createDataHandler()
        return true
    }

    private fun createDataHandler(): DataHandler {
        // Note: If HTTP functionality is needed, use WebClient:
        // val webClient = WebClient.create()
        // val response = webClient.get().uri("url").retrieve().bodyToMono(String::class.java).block()
        val dataSource: DataSource = ByteArrayDataSource("", "")
        return DataHandler(dataSource)
    }

    /** @return new Json mapper */
    fun createMapper(): ObjectMapper {
        val mapper = ObjectMapper()
        mapper.configure(JsonGenerator.Feature.AUTO_CLOSE_TARGET, false)
        mapper.configure(JsonParser.Feature.ALLOW_COMMENTS, true)
        mapper.registerModule(JsonOrgModule())
        mapper.registerModule(JavaTimeModule())
        return mapper
    }

    /**
     * @param objectToSerialize some object
     * @return as json
     */
    fun toJSONArray(objectToSerialize: Any?): JSONArray? {
        val w: Writer = StringWriter()
        val jsonArray: JSONArray =
            try {
                createMapper().writeValue(w, objectToSerialize)
                JSONArray(w.toString())
            } catch (e: Exception) {
                LOGGER.error("Boom", e)
                return null
            }
        return jsonArray
    }

    companion object {
        private val LOGGER = LoggerFactory.getLogger(CoruscantModule::class.java)

        /**
         * @param pattern pattern to match
         * @return all matching resources
         */
        fun getResources(pattern: String): ImmutableSet<String> {
            val reflection = Reflections()
            return ImmutableSet.copyOf(reflection.getResources(Pattern.compile(pattern)))
        }
    }
}
