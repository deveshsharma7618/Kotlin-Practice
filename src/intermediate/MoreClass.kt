package intermediate

//abstract class Product(val name: String, var price: Double) {
//    // Abstract property for the product category
//    abstract val category: String
//
//    // A function that can be shared by all products
//    fun productInfo(): String {
//        return "Product: $name, Category: $category, Price: $price"
//    }
//
//}
//class Electronic(name: String, price: Double, val warranty: Int) : Product(name, price) {
//    override val category = "Electronic"
//}
//
//interface PaymentMethod {
//    // Functions are inheritable by default
//    fun initiatePayment(amount: Double): String
//}
//
//class CreditCardPayment(val cardNumber: String, val cardHolderName: String, val expiryDate: String) : PaymentMethod {
//    override fun initiatePayment(amount: Double): String {
//        // Simulate processing payment with credit card
//        return "Payment of $$amount initiated using Credit Card ending in ${cardNumber.takeLast(4)}."
//    }
//}


//fun main() {
////    // Creates an instance of the Electronic class
////    val laptop = Electronic(name = "Laptop", price = 1000.0, warranty = 2)
////
////    println(laptop.productInfo())
////    // Product: Laptop, Category: Electronic, Price: 1000.0
//    val paymentMethod = CreditCardPayment("1234 5678 9012 3456", "John Doe", "12/25")
//    println(paymentMethod.initiatePayment(100.0))
//
//}
//
//interface DrawingTool {
//    val color: String
//    fun draw(shape: String)
//    fun erase(area: String)
//    fun getToolInfo(): String
//}
//
//class PenTool : DrawingTool {
//    override val color: String = "black"
//
//    override fun draw(shape: String) {
//        println("Drawing $shape using a pen in $color")
//    }
//
//    override fun erase(area: String) {
//        println("Erasing $area with pen tool")
//    }
//
//    override fun getToolInfo(): String {
//        return "PenTool(color=$color)"
//    }
//}
//
//class CanvasSession(val tool: DrawingTool) : DrawingTool by tool {
//    override val color: String = "blue"
//}
//
//
//
//
//abstract class SmartDevice(val name : String){
//    abstract fun turnOn()
//    abstract fun turnOff()
//}
//
//class SmartLight(name: String) : SmartDevice(name) {
//    override fun turnOn() {
//        println("$name is now ON.")
//    }
//
//    override fun turnOff() {
//        println("$name is now OFF.")
//    }
//
//    fun adjustBrightness(level: Int) {
//        println("Adjusting $name brightness to $level%.")
//    }
//}
//
//class SmartThermostat(name : String) : SmartDevice(name) {
//    override fun turnOn() {
//        println("$name thermostat is now on.")
//    }
//
//    override fun turnOff() {
//        println("$name thermostat is now off.")
//    }
//
//    fun adjustTemperature(level: Int) {
//        println("$name thermostat set to $level°C.")
//    }
//
//}
//
//fun main() {
//    val livingRoomLight = SmartLight("Living Room Light")
//    val bedroomThermostat = SmartThermostat("Bedroom Thermostat")
//
//    livingRoomLight.turnOn()
//    // Living Room Light is now ON.
//    livingRoomLight.adjustBrightness(10)
//    // Adjusting Living Room Light brightness to 10%.
//    livingRoomLight.turnOff()
//    // Living Room Light is now OFF.
//
//    bedroomThermostat.turnOn()
//    // Bedroom Thermostat is now heating.
//    bedroomThermostat.adjustTemperature(5)
//    // Bedroom Thermostat thermostat set to 5°C.
//    bedroomThermostat.turnOff()
//    // Bedroom Thermostat thermostat is now off.
//}

//interface Media{
//    val title: String
//    fun play()
//}
//
//class Audio(override val title : String, val composer : String) : Media {
//    override fun play() {
//        println("Playing audio: $title, composed by $composer")
//    }
//}
//
//fun main() {
//    val audio = Audio("Symphony No. 5", "Beethoven")
//    audio.play()
//    // Playing audio: Symphony No. 5, composed by Beethoven
//}

//interface Refundable {
//    fun refund(amount: Double)
//}
//
//abstract class PaymentMethod(val name: String) {
//    // Write your code here
//    fun authorize(amount: Double) {
//        println("Authorizing payment of $$amount.")
//    }
//
//    abstract fun processPayment(amount: Double)
//}
//
//class CreditCard(name: String) : PaymentMethod(name), Refundable {
//    override fun refund(amount: Double) {
//        println("Refunding $$amount to the credit card.")
//    }
//
//    override fun processPayment(amount: Double) {
//        println("Processing credit card payment of $$amount.")
//    }
//
//}
//
//fun main() {
//    val visa = CreditCard("Visa")
//
//    visa.authorize(100.0)
//    // Authorizing payment of $100.0.
//    visa.processPayment(100.0)
//    // Processing credit card payment of $100.0.
//    visa.refund(50.0)
//    // Refunding $50.0 to the credit card.
//}
//


interface Messenger {
    fun sendMessage(message: String)
    fun receiveMessage(): String
}

class BasicMessenger : Messenger {
    override fun sendMessage(message: String) {
        println("Sending message: $message")
    }

    override fun receiveMessage(): String {
        return "You've got a new message!"
    }
}

class SmartMessenger(val basicMessenger: BasicMessenger) : Messenger by basicMessenger {
    override fun sendMessage(message: String) {
        println("Sending a smart message: $message")
        print("[smart] ")
        basicMessenger.sendMessage(message)
    }
}

fun main() {
    val basicMessenger = BasicMessenger()
    val smartMessenger = SmartMessenger(basicMessenger)

    basicMessenger.sendMessage("Hello!")
    // Sending message: Hello!
    println(smartMessenger.receiveMessage())
    // You've got a new message!
    smartMessenger.sendMessage("Hello from SmartMessenger!")
    // Sending a smart message: Hello from SmartMessenger!
    // Sending message: [smart] Hello from SmartMessenger!
}



