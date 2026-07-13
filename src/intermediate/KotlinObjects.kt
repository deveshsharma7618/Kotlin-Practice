package intermediate
//
//interface Auth {
//    fun takeParams(username: String, password: String)
//}
//
//
//
//object DoAuth : Auth {
//    override fun takeParams(username: String, password: String) {
//        println("input Auth parameters = $username:$password")
//    }
//}
//data object AppConfig {
//    var appName: String = "My Application"
//    var version: String = "1.0.0"
//}
//
//class BigBen {
//    companion object {
//        fun getBongs(nTimes: Int) {
//            repeat(nTimes) { print("BONG ") }
//        }
//    }
//}
//
//
//fun main(){
//    // The object is created when the takeParams() function is called
//    DoAuth.takeParams("coding_ninja", "N1njaC0ding!")
//    // input Auth parameters = coding_ninja:N1njaC0ding!
//
//    println(AppConfig)
//    println(AppConfig.appName)
//    BigBen.getBongs(12)
//
//}
//
//interface Order {
//    val orderId: String
//    val customerName: String
//    val orderTotal: Double
//}
//
//data object OrderOne: Order {
//    override val orderId = "001"
//    override val customerName = "Alice"
//    override val orderTotal = 15.50
//}
//
//data object OrderTwo: Order {
//    override val orderId = "002"
//    override val customerName = "Bob"
//    override val orderTotal = 1005.50
//}
//
//fun main() {
//    // Print the name of each data object
//    println("Order name: $OrderOne")
//    // Order name: OrderOne
//    println("Order name: $OrderTwo")
//    // Order name: OrderTwo
//
//    // Check if the orders are identical
//    println("Are the two orders identical? ${OrderOne == OrderTwo}")
//    // Are the two orders identical? false
//
//    if (OrderOne == OrderTwo) {
//        println("The orders are identical.")
//    } else {
//        println("The orders are unique.")
//        // The orders are unique.
//    }
//
//    println("Do the orders have the same customer name? ${OrderOne.customerName == OrderTwo.customerName}")
//    // Do the orders have the same customer name? false
//}


//interface Vehicle {
//    val name: String
//    fun move(): String
//}
//
//object FlyingSkateboard : Vehicle {
//    override val name: String = "FlyingSkateboard"
//    override fun move(): String {
//        return "Glides through the air with a hover engine"
//    }
//
//    fun fly() : String{
//        return "Woooooooo"
//    }
//}
//
//fun main() {
//    println("${FlyingSkateboard.name}: ${FlyingSkateboard.move()}")
//    // Flying Skateboard: Glides through the air with a hover engine
//    println("${FlyingSkateboard.name}: ${FlyingSkateboard.fly()}")
//    // Flying Skateboard: Woooooooo
//}

data class Temperature(val celsius: Double) {
    val fahrenheit: Double = celsius * 9 / 5 + 32
    companion object {
        fun fromFahrenheit(f: Double): Temperature {
            val celsius = (f - 32)*5/9
            return Temperature(celsius)
        }
    }
    // Write your code here
}

fun main() {
    val fahrenheit = 90.0
    val temp = Temperature.fromFahrenheit(fahrenheit)
    println("${temp.celsius}°C is $fahrenheit °F")
    // 32.22222222222222°C is 90.0 °F
}




