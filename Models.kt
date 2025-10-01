package com.example.kotlin_console

data class Student(val id: String, val name: String, val email: String?, val major: String)

data class Course(val courseId: String, val courseName: String ,val credits: Int)

data class Enrollment(val studentId: String, val courseId: String)


fun main() {
    val ANSI_RESET = "\u001B[0m"
    val ANSI_RED = "\u001B[31m"
    val ANSI_GREEN = "\u001B[32m"
    val ANSI_BLUE = "\u001B[34m"

    println("${ANSI_RED}This text is red!${ANSI_RESET}")
    println("${ANSI_GREEN}This text is green!${ANSI_RESET}")
    println("${ANSI_BLUE}This text is blue!${ANSI_RESET}")
}