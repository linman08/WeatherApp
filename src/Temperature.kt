class Temperature {
    private var currentTemperature : Double = 0.0

    fun getTemp(type: TempType) = when (type) {
            TempType.Celsius -> getTempInCel()
            TempType.Fahrenheit ->  getTempInFar()
            else -> getTempInKel()
        }

    private fun getTempInCel() = currentTemperature - 273.15

    private fun getTempInFar() = (getTempInCel() - 32) * 5.0 / 9.0

    private fun getTempInKel() = currentTemperature
}
