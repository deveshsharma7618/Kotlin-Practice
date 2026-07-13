package beginner
//
//class Contact(val id: Int, var email: String = "example@gmail.com") {
//    val category: String = "work"
//}
//
//data class User(var name: String, val id: Int)
//
//fun changeUserName(user: User, name: String): User {
//    user.name = user.name
//    return user
//}
//
//
//fun main(){
////    val contact = Contact(1, "devesh@devesh.com")
////    println(contact)
////
////    val user = User("Devesh", 1)
////    println(user)
////
////    val user2 = user
////    changeUserName(user2, "hack")
////    println(user2)
////    println(user)
//
//    val user = User("Alex", 1)
//    val secondUser = User("Alex", 1)
//    val thirdUser = User("Max", 2)
//
//// Compares user to second user
//    println("user == secondUser: ${user == secondUser}")
//// user == secondUser: true
//
//// Compares user to third user
//    println("user == thirdUser: ${user == thirdUser}")
//// user == thirdUser: false
//}

// Write your code here

//data class Employee(val name: String, var salary: Int)
//
//fun main() {
//    val emp = Employee("Mary", 20)
//    println(emp)
//    emp.salary += 10
//    println(emp)
//}


//data class Person(val name: Name, val address: Address, val ownsAPet: Boolean = true)
//// Write your code here
//// data class Name(...)
//data class Name(val firstName: String, val lastName: String)
//
//data class City(val city : String , val country: String)
//
//data class Address(val street: String, val city: City)
//
//
//fun main() {
//    val person = Person(
//        Name("John", "Smith"),
//        Address("123 Fake Street", City("Springfield", "US")),
//        ownsAPet = false
//    )
//    print(person)
//}

import kotlin.random.Random

//data class Employee(val name: String, var salary: Int)

class RandomEmployeeGenerator(var minSalary: Int, var maxSalary: Int) {
    val names = listOf("A", "B", "C", "D", "X", "Y")
    fun generateEmployee(): Employee {
        val salary = Random.nextInt(from = minSalary, until = maxSalary)
        val employeeName = names[Random.nextInt(names.size)]
        val employee = Employee(employeeName, salary)
        return employee
    }
}

// Write your code here

fun main() {
    val empGen = RandomEmployeeGenerator(10, 30)
    println(empGen.generateEmployee())
    println(empGen.generateEmployee())
    println(empGen.generateEmployee())
    empGen.minSalary = 50
    empGen.maxSalary = 100
    println(empGen.generateEmployee())
}
