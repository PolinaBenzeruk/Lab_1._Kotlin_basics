fun trafficLightAction(color: String): String {
    return when (color.lowercase()) {
        "red" -> "Stop"
        "yellow" -> "Wait"
        "green" -> "Go"
        else -> "Error"
    }
}