package intermediate

import kotlin.math.abs
import kotlin.properties.Delegates.observable

//
//import java.util.Locale.getDefault
//import kotlin.reflect.KProperty
//import kotlin.properties.Delegates.observable
//
//
//class Contact(val id: Int, var email: String) {
//    var category: String = "friend"
//        get() = field
//        set(value) {
//            field = value.replaceFirstChar { if (it.isLowerCase()) it.titlecase(getDefault()) else it.toString() }
//        }
//}
//data class Person(val firstName: String, val lastName: String)
//
//// Extension property to get the full name
//val Person.fullName: String
//    get() = "$firstName $lastName"
//
//
//class CachedStringDelegate {
//    var cachedValue: String? = null
//
//    operator fun getValue(thisRef: User, property: Any?): String {
//        if (cachedValue == null) {
//            cachedValue = "${thisRef.firstName} ${thisRef.lastName}"
//            println("Computed and cached: $cachedValue")
//        } else {
//            println("Accessed from cache: $cachedValue")
//        }
//        return cachedValue ?: "Unknown"
//    }
//
//    operator fun setValue(thisRef: User, property: KProperty<*>, value: String) {
//        cachedValue = value
//        println("Computed and cache: $cachedValue")
//    }
//
//}
//
//class User(val firstName: String, val lastName: String) {
//    var displayName: String by CachedStringDelegate()
//}
//
//class Database {
//    fun connect() {
//        println("Connecting to the database...")
//    }
//
//    fun query(sql: String): List<String> {
//        return listOf("Data1", "Data2", "Data3")
//    }
//}
//
//val databaseConnection: Database by lazy {
//    val db = Database()
//    db.connect()
//    db
//}
//
//fun fetchData() {
//    val data = databaseConnection.query("SELECT * FROM data")
//    println("Data: $data")
//}
//
//
//
//class Thermostat {
//    var temperature: Double by observable(20.0) { temp, old, new ->
//        println(temp)
//        if (new > 25) {
//            println("Warning: Temperature is too high! ($old°C -> $new°C)")
//        } else {
//            println("Temperature updated: $old°C -> $new°C")
//        }
//    }
//}
//
//fun main(){
////    val contact = Contact(id = 1, email = "intermediate@intermediate")
////    contact.category = "FAMILY"
////    println(contact.category)
////
////    val person = Person(firstName = "Devesh", lastName = "Sharma")
////    println(person.fullName)
////
////
////    val user = User("John", "Doe")
////
////    println(user.displayName)
////    println(user.displayName)
////
////    user.displayName = "Devesh Sharma"
////    println(user.displayName)
//
////    // First time accessing databaseConnection
////    fetchData()
////    // Connecting to the database...
////    // Data: [Data1, Data2, Data3]
////
////    // Subsequent access uses the existing connection
////    fetchData()
////    // Data: [Data1, Data2, Data3]
//
//    val thermostat = Thermostat()
//    thermostat.temperature = 22.5
//    // Temperature updated: 20.0°C -> 22.5°C
//
//    thermostat.temperature = 27.0
//
//}

//
//fun findOutOfStockBooks(inventory: List<Int>): List<Int> {
//    // Write your code here
//    val ans = mutableListOf<Int>()
//    val n = inventory.size
//    for (i in 0..<n){
//        if(inventory[i] == 0){
//            ans.add(i)
//        }
//    }
//    return ans.toList()
//}
//
//fun main() {
//    val inventory = listOf(3, 0, 7, 0, 5)
//    println(findOutOfStockBooks(inventory))
//    // [1, 3]
//}

//val Double.asMiles : Double
//    get() = this * 0.621371
//
//fun main() {
//    val distanceKm = 5.0
//    println("$distanceKm km is ${distanceKm.asMiles} miles")
//    // 5.0 km is 3.106855 miles
//
//    val marathonDistance = 42.195
//    println("$marathonDistance km is ${marathonDistance.asMiles} miles")
//    // 42.195 km is 26.218757 miles
//}

//fun checkAppServer(): Boolean {
//    println("Performing application server health check...")
//    return true
//}
//
//fun checkDatabase(): Boolean {
//    println("Performing database health check...")
//    return false
//}
//
//fun main() {
//    // Write your code here
//    val isAppServerHealthy by lazy { checkAppServer() }
//    val isDatabaseHealthy by lazy { checkDatabase() }
//    when {
//        isAppServerHealthy -> println("Application server is online and healthy")
//        isDatabaseHealthy -> println("Database is healthy")
//        else -> println("System is offline")
//    }
//    // Performing application server health check...
//    // Application server is online and healthy
//}

fun percentage(initalValue: Int, finalValue: Int): Int {
    return (finalValue - initalValue)/initalValue * 100
}

class Budget(val totalBudget: Int) {
    var remainingBudget: Int by observable(totalBudget) { _, oldValue, newValue ->
        if (newValue < totalBudget * 0.2) {
            println("Warning: Your remaining budget ($newValue) is below 20% of your total budget.")
        } else if (newValue > oldValue) {
            println("Good news: Your remaining budget increased to $newValue.")
        }
    }
}

fun main() {
    val myBudget = Budget(totalBudget = 1000)
    myBudget.remainingBudget = 800
    myBudget.remainingBudget = 150
    // Warning: Your remaining budget (150) is below 20% of your total budget.
    myBudget.remainingBudget = 50
    // Warning: Your remaining budget (50) is below 20% of your total budget.
    myBudget.remainingBudget = 300
    // Good news: Your remaining budget increased to 300.
}




















