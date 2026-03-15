package dev.nilptr.tokens

fun getTokenType(byte: Byte): TokenType {
    return when {
        byte in '0'.code.toByte()..'9'.code.toByte() -> TokenType.DIGIT
        else -> TokenType.TEXT
    }
}

class Token {
    val tokenType: TokenType = TokenType.TEXT
    val lexeme: String = "Lexeme"

    override fun toString(): String {
        return ("'${this.tokenType}, ${this.lexeme}'")
    }
}