package com.example.kotlin_console

fun main(){
    var userInput: String?
    var studentList: MutableList<Student> = mutableListOf()
    var courseList: MutableList<Course> = mutableListOf()
    var enrollmentList: MutableList<Enrollment> = mutableListOf()
    do{
        println()
        println("=== Student Course Registration System ===")
        println("1. Register new Student")
        println("2. Create new Course")
        println("3. Enroll student in course")
        println("4. View each course students")
        println("5. View all students")
        println("6. View all courses")
        println("7. Exit")
        println()
        println("HOW TO USE:")
        println(". Type a number (1-7) to select an option")
        println(". Press Enter to confirm your choice")
        println(". Type 7 or 'exit' to quit the application")
        print("Your selection: ")
        userInput = readln()
        when(userInput){
            in "1" -> studentList = registerNewStudent(studentList)
            in "2" -> courseList = registerNewCourse(courseList)
            in "3" -> enrollmentList = enrollment(studentList,courseList,enrollmentList)
            in "4" -> viewEachCourseStudent(enrollmentList,studentList,courseList)
            in "5" -> viewStudents(studentList)
            in "6" -> viewCourses(courseList)
            in "7" -> println("Good Bye!!!")
        }
    }while (!userInput.equals("7")  && !userInput.equals("exit"))
}

fun  registerNewStudent(studentList: MutableList<Student>): MutableList<Student>{
    var name: String
    var email: String?
    var major: String
    do {
        println("=== Register New Student ===:")
        println("Please Enter name,email(optional),major!!")
        print("Enter student name: ")
        name = readln()
        print("Enter student email(optional): ")
        val input = readlnOrNull()
        email = if (input.isNullOrBlank()) null else input
        print("Enter student major: ")
        major = readln()
    }while (name.isEmpty() && major.isEmpty())
    var length = studentList.size
    length++
    val id = "ST" + length.toString().padStart(3, '0')
    val newStudent: Student = Student(id,name,email,major)
    studentList.add(newStudent)

    val ANSI_RESET = "\u001B[0m"
    val ANSI_GREEN = "\u001B[32m"
    println("${ANSI_GREEN}Student gets registered!!${ANSI_RESET}")
    return studentList
}
fun viewStudents(studentList: List<Student>) {
    if (studentList.isEmpty()) {
        println("No students found.")
        return
    }

    println("There are ${studentList.size} students in the list.\n")

    // Print header
    println(String.format("%-10s %-20s %-25s %-15s", "ID", "Name", "Email", "Major"))
    println("-".repeat(70))

    // Print rows
    for (student in studentList) {
        val email = student.email ?: "Did not enter"
        println(String.format("%-10s %-20s %-25s %-15s",
            student.id, student.name, email, student.major))
    }
    println()
}


fun  registerNewCourse(courseList: MutableList<Course>): MutableList<Course>{
    var courseName: String
    var credits: String
    do {
        println("=== Register New Course ===:")
        println("Please Enter courseName, credits!!")
        print("Enter course name: ")
         courseName = readln()
        print("Enter course credits: ")
         credits = readln()

    }while (courseName.isEmpty() && credits.isEmpty())
    var length = courseList.size
    length++;
    val id = courseName + ( length*100 + 1)
    val newCourse: Course = Course(id, courseName,credits.toInt() )
    courseList.add(newCourse)

    val ANSI_RESET = "\u001B[0m"
    val ANSI_GREEN = "\u001B[32m"
    println("${ANSI_GREEN}Course gets created!!${ANSI_RESET}")
    return courseList
}
fun viewCourses(courseList: List<Course>) {
    if (courseList.isEmpty()) {
        println("No courses found.")
        return
    }

    println("There are ${courseList.size} courses in the list.\n")

    // Print header
    println(String.format("%-15s %-10s %-5s ", "ID", "Name","Credits"))
    println("-".repeat(40))

    // Print rows
    for (course in courseList) {

        println(String.format("%-15s %-10s %-5s",
            course.courseId, course.courseName,  course.credits))
    }
    println()
}



fun enrollment(studentList: MutableList<Student>, courseList: MutableList<Course>,enrollmentList: MutableList<Enrollment>): MutableList<Enrollment>{

    var courseId: String
    var studentId: String
    do {
        println("=== Enrollment student in course ===:")
        println("Please Enter Student ID, Course ID!!")
        print("Enter Student ID: ")
        studentId = readln()
        print("Enter Course ID: ")
        courseId = readln()
        val studentIdExits = studentList.find { it.id == studentId }
        val courseIdExits = courseList.find { it.courseId == courseId }
        if (studentIdExits == null){
            println("Student ID: $studentId doesn't exits.")
        }
        if (courseIdExits == null){
            println("Course ID: $courseId doesn't exits")
        }

    }while (studentIdExits == null || courseIdExits == null)
    val newCourse = Enrollment(studentId,courseId )
    enrollmentList.add(newCourse)

    val ANSI_RESET = "\u001B[0m"
    val ANSI_GREEN = "\u001B[32m"
    println("${ANSI_GREEN}Student enrollment created!!${ANSI_RESET}")
    return enrollmentList
}
fun viewEachCourseStudent(enrollmentList: MutableList<Enrollment>,studentList: MutableList<Student>,courseList: MutableList<Course>){
    var courseId: String

    do {
        println("=== View students of each course ===:")
        println("Please Enter Student ID, Course ID!!")
        print("Enter Course ID: ")
        courseId = readln()

        val courseIdExits = courseList.find { it.courseId == courseId }
        var wantedEnrollment: List<Enrollment>
        if (courseIdExits == null){
            println("Course ID: $courseId doesn't exits")
        }else{
            wantedEnrollment = enrollmentList.filter { it.courseId == courseId }
            if (wantedEnrollment.isEmpty()){
                println("There no enrollment for this course")
            }else{
                println(String.format("%-10s %-20s %-25s %-15s", "ID", "Name", "Email", "Major"))
                println("-".repeat(70))
                for(enrollment in wantedEnrollment){
                    val student = studentList.find { it.id == enrollment.studentId }
                    val email = student!!.email ?: "Did not enter"
                    println(String.format("%-10s %-20s %-25s %-15s",
                        student.id, student.name, email, student.major))
                }
                println()
            }

        }

    }while (courseIdExits == null)


}