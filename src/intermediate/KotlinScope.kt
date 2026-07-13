package intermediate
//
//fun sendNotification(recipientAddress: String): String {
//    println("Yo $recipientAddress!")
//    return "Notification sent!"
//}
//
//fun getNextAddress(): String {
//    return "sebastian@jetbrains.com"
//}
//
//fun main() {
//    val address: String? = getNextAddress()
//    val status = address?.let { sendNotification(it) }
//    println(status)
//}

class Client() {
    var token: String? = null
    fun connect() = println("connected!")
    fun authenticate() = println("authenticated!")
    fun getData() : String {
        println("getting data!")
        return "Mock data"
    }
}

val client: Client = Client().apply {
    token = "asdf"
}

//fun main() {
//    val result: String = client.run {
//        connect()
//        // connected!
//        authenticate()
//        // authenticated!
//        getData()
//        // getting data!
//    }
//
//    println(result)
//}

//
//val client = Client().apply {
//    token = "asdf"
//    connect()
//    // connected!
//    authenticate()
//    // authenticated!
//}
//
//fun main() {
//    client.getData()
//    // getting data!
//}
//
//fun main() {
//    val medals: List<String> = listOf("Gold", "Silver", "Bronze")
//    val reversedLongUppercaseMedals: List<String> =
//        medals
//            .map { it.uppercase() }
//            .also { println(it) }
//            // [GOLD, SILVER, BRONZE]
//            .filter { it.length > 4 }
//            .also { println(it) }
//            // [SILVER, BRONZE]
//            .reversed()
//    println(reversedLongUppercaseMedals)
//    // [BRONZE, SILVER]
//}

//class Canvas {
//    fun rect(x: Int, y: Int, w: Int, h: Int): Unit = println("$x, $y, $w, $h")
//    fun circ(x: Int, y: Int, rad: Int): Unit = println("$x, $y, $rad")
//    fun text(x: Int, y: Int, str: String): Unit = println("$x, $y, $str")
//    val temp = "Hello World"
//}
//
//fun main(){
//    val mainMonitorSecondaryBufferBackedCanvas = Canvas()
//    with(mainMonitorSecondaryBufferBackedCanvas) {
//        text(10, 10, "Foo")
//        rect(20, 30, 100, 50)
//        circ(40, 60, 25)
//        text(15, 45, "Hello")
//        rect(70, 80, 150, 100)
//        circ(90, 110, 40)
//        text(35, 55, "World")
//        rect(120, 140, 200, 75)
//        circ(160, 180, 55)
//        text(50, 70, "Kotlin")
//        println(temp)
//    }
//}

//data class ProductInfo(val priceInDollars: Double?)
//
//class Product {
//    fun getProductInfo(): ProductInfo? {
//        return ProductInfo(100.0)
//    }
//}
//
//// Rewrite this function
//fun Product.getPriceInEuros(): Double? {
//    val info = getProductInfo()
//    return info?.let {
//        val price = it.priceInDollars
//        price?.let { convertToEuros(it) }
//    }
//}
//
//fun convertToEuros(dollars: Double): Double {
//    return dollars * 0.85
//}
//
//fun main() {
//    val product = Product()
//    val priceInEuros = product.getPriceInEuros()
//
//    if (priceInEuros != null) {
//        println("Price in Euros: €$priceInEuros")
//        // Price in Euros: €85.0
//    } else {
//        println("Price information is not available.")
//    }
//}

//data class User(val id: Int, var email: String)

//fun updateEmail(user: User, newEmail: String): User{
//    user.email = newEmail
//    return user
//}

//fun main() {
//    val user = User(1, "old_email@example.com")
//    val updatedUser = updateEmail(user, "new_email@example.com")
//    // Updating email for user with ID: 1
//
//    println("Updated User: $updatedUser")
//    // Updated User: User(id=1, email=new_email@example.com)
//}