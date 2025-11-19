package org.student.allcoaching.business.util

import org.student.allcoaching.data.network.main.responses.Question
import org.student.allcoaching.data.network.main.responses.VideoMetadata
import kotlinx.serialization.*
import kotlinx.serialization.builtins.ListSerializer
import kotlinx.serialization.builtins.serializer
import kotlinx.serialization.descriptors.*
import kotlinx.serialization.encoding.*
import kotlinx.serialization.json.*
import org.student.allcoaching.data.network.main.responses.FaqJson
import org.student.allcoaching.data.network.main.responses.ResultItem
import org.student.allcoaching.data.network.main.responses.TestSolutions

object VideoMetadataSerializer : KSerializer<VideoMetadata> {
    private val json = Json { ignoreUnknownKeys = true }

    override val descriptor: SerialDescriptor = VideoMetadata.serializer().descriptor

    override fun deserialize(decoder: Decoder): VideoMetadata {
        val jsonString = decoder.decodeString()
        return json.decodeFromString(VideoMetadata.serializer(), jsonString)
    }

    override fun serialize(encoder: Encoder, value: VideoMetadata) {
        encoder.encodeString(json.encodeToString(VideoMetadata.serializer(), value))
    }
}

object QuestionSerializer : KSerializer<List<Question>> {
    private val json = Json { ignoreUnknownKeys = true }

    override val descriptor: SerialDescriptor = ListSerializer(Question.serializer()).descriptor

    override fun deserialize(decoder: Decoder): List<Question> {
        val jsonString = decoder.decodeString()
        return json.decodeFromString(ListSerializer(Question.serializer()), jsonString)
    }

    override fun serialize(encoder: Encoder, value: List<Question>) {
        encoder.encodeString(json.encodeToString(ListSerializer(Question.serializer()), value))
    }
}

object QuestionTypeSerializer : KSerializer<List<String>> {
    override val descriptor: SerialDescriptor = ListSerializer(String.serializer()).descriptor

    override fun deserialize(decoder: Decoder): List<String> {
        val jsonDecoder = decoder as? JsonDecoder ?: throw SerializationException("Expected JsonDecoder")

        // Read the JSON element
        val element = jsonDecoder.decodeJsonElement()

        return when (element) {
            is JsonArray -> element.map { it.jsonPrimitive.content }  // Case: List<String>
            is JsonPrimitive -> listOf(element.content)               // Case: Single String -> Convert to List
            else -> throw SerializationException("Unexpected JSON type for 'Type'")
        }
    }

    override fun serialize(encoder: Encoder, value: List<String>) {
        if (value.size == 1) {
            encoder.encodeString(value.first())  // Convert List<String> with one item to a single String
        } else {
            encoder.encodeSerializableValue(ListSerializer(String.serializer()), value)  // Encode as List<String>
        }
    }
}


object TestResultSerializer : KSerializer<List<ResultItem>> {
    private val json = Json { ignoreUnknownKeys = true }

    override val descriptor: SerialDescriptor = ListSerializer(ResultItem.serializer()).descriptor

    override fun deserialize(decoder: Decoder): List<ResultItem> {
        val jsonString = decoder.decodeString()
        return json.decodeFromString(ListSerializer(ResultItem.serializer()), jsonString)
    }

    override fun serialize(encoder: Encoder, value: List<ResultItem>) {
        encoder.encodeString(json.encodeToString(ListSerializer(ResultItem.serializer()), value))
    }
}

object TestAnswerSerializer : KSerializer<List<TestSolutions>> {
    private val json = Json { ignoreUnknownKeys = true }

    override val descriptor: SerialDescriptor = ListSerializer(TestSolutions.serializer()).descriptor

    override fun deserialize(decoder: Decoder): List<TestSolutions> {
        val jsonString = decoder.decodeString()
        return json.decodeFromString(ListSerializer(TestSolutions.serializer()), jsonString)
    }

    override fun serialize(encoder: Encoder, value: List<TestSolutions>) {
        encoder.encodeString(json.encodeToString(ListSerializer(TestSolutions.serializer()), value))
    }
}


object FaqsSerializer : KSerializer<List<FaqJson>?> {
    override val descriptor: SerialDescriptor =
        ListSerializer(FaqJson.serializer()).descriptor

    override fun deserialize(decoder: Decoder): List<FaqJson>? {
        val input = decoder as? JsonDecoder ?: error("Can only be used with Json")
        return when (val element = input.decodeJsonElement()) {
            is JsonNull -> null

            is JsonArray -> input.json.decodeFromJsonElement(ListSerializer(FaqJson.serializer()), element)

            is JsonObject -> {
                // Handles `Faqs: {}` case
                if (element.isEmpty()) null else throw SerializationException("Expected array or null for Faqs, but got non-empty object.")
            }

            is JsonPrimitive -> {
                val content = element.content
                if (content.isBlank() || content == "{}") {
                    null
                } else {
                    try {
                        val parsed = Json.parseToJsonElement(content)
                        when (parsed) {
                            is JsonArray -> input.json.decodeFromJsonElement(ListSerializer(FaqJson.serializer()), parsed)
                            is JsonObject -> {
                                if (parsed.isEmpty()) null
                                else throw SerializationException("Expected array or null for Faqs, but got object: $parsed")
                            }
                            else -> throw SerializationException("Unexpected JSON content for Faqs: $parsed")
                        }
                    } catch (e: Exception) {
                        throw SerializationException("Invalid primitive for Faqs: $content", e)
                    }
                }
            }

            else -> throw SerializationException("Unexpected JSON element for Faqs: $element")
        }
    }

    @OptIn(ExperimentalSerializationApi::class)
    override fun serialize(encoder: Encoder, value: List<FaqJson>?) {
        val jsonEncoder = encoder as? JsonEncoder ?: error("Can only be used with Json")
        if (value == null) {
            jsonEncoder.encodeNull()
        } else {
            jsonEncoder.encodeSerializableValue(ListSerializer(FaqJson.serializer()), value)
        }
    }
}