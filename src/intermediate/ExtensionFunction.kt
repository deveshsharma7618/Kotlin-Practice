package com.deveshsharma.kotlindocspractice.intermeditate


//fun String.italic(): String = "<i>$this</i>"
//
//fun String.bold(): String = "<b>$this</b>"
//
//fun String.underline(): String = "<u>$this</u>"
//
//fun main() {
//    // "hello" is the receiver
//    println("hello".italic())
//    // <i>hello</i>
//    println("hello".bold())
//    // <b>hello</b>
//    println("hello".underline())
//    // <u>hello</u>
//}

//data class HttpResponse(val theBody: String)
//
//class HttpClient {
//    fun request(method: String, url: String, headers: Map<String, String>): HttpResponse {
//        println("Requesting $method to $url with headers: $headers")
//        return HttpResponse("Response from $url")
//    }
//}
//
//fun HttpClient.get(url: String): HttpResponse = this.request("GET", url, emptyMap())
//fun HttpClient.post(url: String, body: String): HttpResponse = request("POST", url, mapOf("Content-Type" to "text/plain"))
//
//fun main() {
//    val client = HttpClient()
//
//    // Making a GET request using request() directly
//    val getResponseWithMember = client.request("GET", "https://example.com", emptyMap())
//
//    // Making a GET request using the get() extension function
//    // The client instance is the receiver
//    val getResponseWithExtension = client.get("https://example.com")
//
//    // Making a POST request using the post() extension function
//    val postResponseWithExtension = client.post("https://example.com", "{\"key\": \"value\"}")
//
//    println("GET Response: ${getResponseWithExtension.theBody}")
//    println("POST Response: ${postResponseWithExtension.theBody}")
//}
//
//fun Int.isPositive(): Boolean = this > 0
//
//fun main() {
//    println(1.isPositive())
//    // true
//    println((-1).isPositive())
//    // false
//    println(0.isPositive())
//    // false
//
//}

//fun String.toLowercaseString() : String{
//    return this.lowercase()
//}

fun String.toLowercaseString() : String{
    var ans = ""
    for(ch in this){
        if(ch in 'A'..'Z'){
            ans += (ch - 'A' + 'a'.code).toChar()
        }else{
            ans += ch
        }
    }

    return ans
}


fun main() {
    println("Hello World!".toLowercaseString())
    // hello world!
}
