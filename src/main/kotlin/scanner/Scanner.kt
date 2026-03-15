package dev.nilptr.scanner

import dev.nilptr.tokens.getTokenType
import java.io.File

class Scanner {
    private val buffer = ByteArray(1024)

    fun tokenize(sourcePath: String) {
        try {
            File(sourcePath).inputStream().buffered().use { src ->
                while (true) {
                    val n = src.read(buffer)
                    if (n == -1) break
                    var i = 0
                    while (i < n) {
                        val start = i
                        val type = getTokenType(buffer[i])
                        while (i < n && getTokenType(buffer[i]) == type) {
                            i++
                        }
                        val token = buffer.copyOfRange(start, i)
                        println("token: ${String(token, Charsets.US_ASCII)}")
                    }
                }
            }
        } catch (e: Exception) {
            println("error reading from source file $sourcePath: ${e.message}")
        }
    }
}