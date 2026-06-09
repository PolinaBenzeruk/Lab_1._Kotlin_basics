class Worker(val name: String, val hourlyRate: Int) {

    init {
        if (hourlyRate <= 0) {
            throw IllegalArgumentException("Ставка має бути більше нуля!")
        }
    }

    var hoursWorked: Int = 0
        set(value) {
            if (value >= 0) {
                field = value
            }
        }

    val salary: Int
        get() = hoursWorked * hourlyRate
}