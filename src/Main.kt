fun main (args: Array<String>) {
    println("Hello World!")

    val temperature = Temperature()

    println("Current Temperature in Celsius is: ${temperature.getTemp(TempType.Celsius)}")
}