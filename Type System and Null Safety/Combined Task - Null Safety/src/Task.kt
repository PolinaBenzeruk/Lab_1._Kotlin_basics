fun generateGreeting(name: String?): String {
    val finalName = if (name.isNullOrEmpty()) "Guest" else name
    return "Welcome, $finalName!"
}