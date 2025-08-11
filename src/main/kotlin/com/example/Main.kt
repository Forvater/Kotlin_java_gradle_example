package com.example

fun main(args: Array<String>) {
    val name = if (args.isNotEmpty()) args[0] else "World"
    val greeter = Greeter(name) // calling Java class from Kotlin
    println(greeter.greet())

    // call Java static method
    println(Greeter.staticGreet("Kotlin Caller"))

    // show Kotlin function that Java could call (if needed)
    println(kotlinHello(name))
}

fun kotlinHello(name: String): String = "Hello, $name (from Kotlin)"

