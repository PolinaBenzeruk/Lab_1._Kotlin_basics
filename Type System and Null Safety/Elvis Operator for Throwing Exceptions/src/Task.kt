fun requireValidString(text: String?): String {
    return text ?: throw IllegalArgumentException("Текст не може бути null")
}