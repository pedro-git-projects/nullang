package dev.nilptr

import dev.nilptr.scanner.Scanner

fun main() {
    val scanner = Scanner()
    scanner.tokenize("src/main/resources/first.nil")
}