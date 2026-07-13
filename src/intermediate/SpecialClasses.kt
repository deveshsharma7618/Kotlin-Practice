package intermediate

//open class Vehicle(val make: String, val model: String){
//    open val x = 5
//    open  fun displayInfo(){}
//}
//
//class Car(make: String, model: String, val numberOfDoors: Int) : Vehicle(make, model){
//    override fun displayInfo() {
//        println("Car Info: Make - $make, Model - $model, Number of Doors - $numberOfDoors")
//    }
//    override val x = 10
//}

// Define interfaces
//interface EcoFriendly {
//    val emissionLevel: String
//}
//
//interface ElectricVehicle {
//    val batteryCapacity: Double
//}
//
//// Parent class
//open class Vehicle(val make: String, val model: String)
//
//// Child class
//open class Car(make: String, model: String, val numberOfDoors: Int) : Vehicle(make, model)
//
//// New class that inherits from Car and implements two interfaces
//class ElectricCar(
//    make: String,
//    model: String,
//    numberOfDoors: Int,
//    val capacity: Double,
//    val emission: String
//) : Car(make, model, numberOfDoors), EcoFriendly, ElectricVehicle {
//    override val batteryCapacity: Double = capacity
//    override val emissionLevel: String = emission
//}
//
//
//fun main() {
//    // Creates an instance of the Car class
//    val car = Car("Toyota", "Corolla", 4)
//
//    // Car Info: Make - Toyota, Model - Corolla, Number of doors - 4
//}
//
//sealed class Mammal(val name: String)
//
//class Cat(catName: String) : Mammal(catName)
//class Human(humanName: String, val job: String) : Mammal(humanName)
//
//fun greetMammal(mammal: Mammal): String {
//    when (mammal) {
//        is Human -> return "Hello ${mammal.name}; You're working as a ${mammal.job}"
//        is Cat -> return "Hello ${mammal.name}"
//    }
//}
//
//enum class State {
//    IDLE, RUNNING, FINISHED
//}
//
//enum class Color(val rgb: Int) {
//    RED(0xFF0000),
//    GREEN(0x00FF00),
//    BLUE(0x0000FF),
//    YELLOW(0xFFFF00);
//    fun containsRed() = (this.rgb and 0xFF0000 != 0)
//    fun containsGreen() = (this.rgb and 0x00FF00 != 0)
//}
//
//
//// The address property is initialized in the class header.
//@JvmInline
//value class Email(val address: String)
//
//fun sendEmail(email: Email) {
//    println("Sending email to ${email.address}")
//}
//
//
//fun main() {
//    println(greetMammal(Cat("Snowy")))
//    // Hello Snowy
//
//    val state = State.RUNNING
//    val message = when (state) {
//        State.IDLE -> "It's idle"
//        State.RUNNING -> "It's running"
//        State.FINISHED -> "It's finished"
//    }
//    println(message)
//
//
//    val red = Color.RED
//
//    // Calls containsRed() function on enum constant
//    println(red.containsRed())
//    // true
//
//    // Calls containsRed() function on enum constants via class names
//    println(Color.BLUE.containsRed())
//    // false
//
//    println(Color.YELLOW.containsRed())
//    // true
//
//    println(Color.GREEN.containsGreen())
//
//    val myEmail = Email("example@example.com")
//    sendEmail(myEmail)
//
//}

//
//sealed class DeliveryStatus{
//    data class Pending(val sender: String) : DeliveryStatus()
//    data class InTransit(val estimatedDeliveryDate: String) : DeliveryStatus()
//    data class Delivered(val recipient: String, val deliveryDate : String) : DeliveryStatus()
//    data class Canceled(val reason: String) : DeliveryStatus()
//}
//
//
//fun printDeliveryStatus(status: DeliveryStatus) {
//    when (status) {
//        is DeliveryStatus.Pending -> {
//            println("The package is pending pickup from ${status.sender}.")
//        }
//        is DeliveryStatus.InTransit -> {
//            println("The package is in transit and expected to arrive by ${status.estimatedDeliveryDate}.")
//        }
//        is DeliveryStatus.Delivered -> {
//            println("The package was delivered to ${status.recipient} on ${status.deliveryDate}.")
//        }
//        is DeliveryStatus.Canceled -> {
//            println("The delivery was canceled due to: ${status.reason}.")
//        }
//    }
//}

//fun main() {
//    val status1: DeliveryStatus = DeliveryStatus.Pending("Alice")
//    val status2: DeliveryStatus = DeliveryStatus.InTransit("2024-11-20")
//    val status3: DeliveryStatus = DeliveryStatus.Delivered("2024-11-18", "Bob")
//    val status4: DeliveryStatus = DeliveryStatus.Canceled("Address not found")
//
//    printDeliveryStatus(status1)
//    // The package is pending pickup from Alice.
//    printDeliveryStatus(status2)
//    // The package is in transit and expected to arrive by 2024-11-20.
//    printDeliveryStatus(status3)
//    // The package was delivered to Bob on 2024-11-18.
//    printDeliveryStatus(status4)
//    // The delivery was canceled due to: Address not found.
//}

sealed class Status {
    data object Loading : Status()
    data class Error(val problem: Problem) : Status() {
        // Write your code here
        enum class Problem {
            NETWORK, TIMEOUT, UNKNOWN
        }
    }

    data class OK(val data: List<String>) : Status()
}

fun handleStatus(status: Status) {
    when (status) {
        is Status.Loading -> println("Loading...")
        is Status.OK -> println("Data received: ${status.data}")
        is Status.Error -> when (status.problem) {
            Status.Error.Problem.NETWORK -> println("Network issue")
            Status.Error.Problem.TIMEOUT -> println("Request timed out")
            Status.Error.Problem.UNKNOWN -> println("Unknown error occurred")
        }
    }
}

fun main() {
    val status1: Status = Status.Error(Status.Error.Problem.NETWORK)
    val status2: Status = Status.OK(listOf("Data1", "Data2"))

    handleStatus(status1)
    // Network issue
    handleStatus(status2)
    // Data received: [Data1, Data2]
}


