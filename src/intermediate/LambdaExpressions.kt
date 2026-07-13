package intermediate

//class Canvas {
//    fun drawCircle() = println("🟠 Drawing a circle")
//    fun drawSquare() = println("🟥 Drawing a square")
//    val x = 5
//}
//
//// Lambda expression with receiver definition
//fun render(block: Canvas.() -> String): Canvas {
//    val canvas = Canvas()
//    // Use the lambda expression with receiver
//    val ans = canvas.block()
//    println(ans)
//    return canvas
//}
//
//fun main() {
//    val ans = render {
//        drawCircle()
//        // 🟠 Drawing a circle
//        drawSquare()
//        // 🟥 Drawing a square
//
//        println(x)
//
//        println("Drawing complete")
//        "Hello"
//    }
//    println(ans)
//
//}

//fun fetchData(callback: StringBuilder.() -> Unit) {
//    val builder = StringBuilder("Data received")
//    builder.callback()
//}
//
//fun main() {
//    fetchData {
//        // Write your code here
//        // Data received - Processed
//        append(" - Processed")
//        println(this.toString())
//    }
//}

//class Button {
//    fun onEvent(action: ButtonEvent.() -> Unit) {
//        // Simulate a double-click event (not a right-click)
//        val event = ButtonEvent(isRightClick = false, amount = 2, position = Position(100, 200))
//        event.action() // Trigger the event callback
//    }
//}
//
//data class ButtonEvent(
//    val isRightClick: Boolean,
//    val amount: Int,
//    val position: Position
//)
//
//data class Position(
//    val x: Int,
//    val y: Int
//)
//
//fun main() {
//    val button = Button()
//
//    button.onEvent {
//        // Write your code here
//        // Double click!
//        if (!isRightClick && amount == 2) {
//            println("Double click!")
//            // Double click!
//        }
//    }
//}

fun List<Int>.incremented(): List<Int> {
    val originalList = this
    return buildList {
        // Write your code here
        for (i in 0..originalList.lastIndex) {
            add(originalList[i] + 1)
        }
    }
}

fun main() {
    val originalList = listOf(1, 2, 3)
    val newList = originalList.incremented()
    println(newList)
    // [2, 3, 4]
}

