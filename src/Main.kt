import java.time.LocalDate
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.time.format.DateTimeParseException
fun main() {
    val manager = EmployeeManager()
    while (true) {
        println("Enter an option:")
        println("1. Add Employee\n2. View Employees\n3. Update Employee\n4. Delete Employee\n5. Check In\n6. Check Out\n7. View Attendance\n8. View Worked Hours by Employee\n9. View Working Hours of all Employees\n10. Exit")
        when (readln().trim()) {
            "1" -> addEmployee(manager)
            "2" -> viewEmployees(manager)
            "3" -> updateEmployee(manager)
            "4" -> deleteEmployee(manager)
            "5" -> checkIn(manager)
            "6" -> checkOut(manager)
            "7" -> viewAttendance(manager)
            "8" -> viewWorkedHours(manager)
            "9" -> displayhours(manager)
            "10"->break
        }
    }
}

fun addEmployee(manager: EmployeeManager){
    println("Enter First Name:")
    val firstName = readln()
    println("Enter Last Name:")
    val lastName = readln()
    println("Select Role:\n1. INTERN\n2. EMPLOYEE\n3. MANAGER")
    val roleInput = readln().toInt()
    val role = when (roleInput) {
        1 -> Role.INTERN
        2 -> Role.EMPLOYEE
        3 -> Role.MANAGER
        else -> {
            println("Invalid role selection.")
            return
        }
    }
    println("Select Department:\n1.HUMAN RESOURCE\n2. DESIGN\n3. IT")
    val deptInput = readln().toInt()
    val department = when (deptInput) {
        1 -> Department.HUMAN_RESOURCE
        2 -> Department.DESIGN
        3 -> Department.IT
        else -> {
            println("Invalid department selection.")
            return
        }
    }
    println("Reporting To:")
    val reportingTo = readln()

    val employee = manager.addEmployee(firstName, lastName, role, department, reportingTo)
    if (employee != null) {
        println(" Employee successfully added with ID: ${employee.employeeId}")
    }
    else {
        println(" Failed to add employee. Invalid data.")
    }
}

fun viewEmployees(manager: EmployeeManager) {
    println(" All Employees:")
    println(manager.getAllEmployees())
}

fun updateEmployee(manager: EmployeeManager) {
    println("Enter Employee ID to Update:")
    val id = readln()

    val existing = manager.getAllEmployees().find { it.employeeId == id }
    if (existing == null) {
        println("Employee ID $id not found.")
        return
    }

    println("Enter New First Name:")
    val firstName = readln()
    println("Enter New Last Name:")
    val lastName = readln()

    println("Select Role:\n1. INTERN\n2. EMPLOYEE\n3. MANAGER")
    val roleInput = readln().toIntOrNull()
    val role = when (roleInput) {
        1 -> Role.INTERN
        2 -> Role.EMPLOYEE
        3 -> Role.MANAGER
        else -> {
            println("Invalid role selection.")
            return
        }
    }

    println("Select Department:\n1. HUMAN RESOURCE\n2. DESIGN\n3. IT")
    val deptInput = readln().toIntOrNull()
    val department = when (deptInput) {
        1 -> Department.HUMAN_RESOURCE
        2 -> Department.DESIGN
        3 -> Department.IT
        else -> {
            println("Invalid department selection.")
            return
        }
    }

    println("Enter New Reporting To (Manager ID):")
    val reportingTo = readln()

    val updated = manager.updateEmployee(id, firstName, lastName, role, department, reportingTo)
    println(if (updated) "Employee updated." else "Update failed.")
}

fun deleteEmployee(manager: EmployeeManager) {
    println("Enter Employee ID to Delete:")
    val id = readln()
    val deleted = manager.deleteEmployee(id)
    println(if (deleted) " Employee deleted." else " Employee not found.")
}

fun checkIn(manager: EmployeeManager) {
    println("Enter Employee ID:")
    val id = readln()
    val existing = manager.getAllEmployees().find { it.employeeId == id }
    if (existing == null) {
        println("Employee ID $id not found.")
        return
    }
    println("Enter Check-in Time (yyyy-MM-dd HH:mm) or press Enter to use current time:")
    val input = readln()
    val time = if (input.isBlank()) LocalDateTime.now() else parseDateTime(input)
    if (time != null) manager.checkIn(id, time)
}

fun checkOut(manager: EmployeeManager) {
    println("Enter Employee ID:")
    val id = readln()
    val existing = manager.getAllEmployees().find { it.employeeId == id }
    if (existing == null) {
        println("Employee ID $id not found.")
        return
    }
    println("Enter Check-out Time (yyyy-MM-dd HH:mm) or press Enter to use current time:")
    val input = readln()
    val time = if (input.isBlank()) LocalDateTime.now() else parseDateTime(input)
    if (time != null) manager.checkOut(id, time)
}

fun parseDateTime(input: String?): LocalDateTime? {
    if (input.isNullOrBlank()) return null
    val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")

    return try {
        val parsed = LocalDateTime.parse(input.trim(), formatter)

        if (parsed.isAfter(LocalDateTime.now())) {
            println("Date-time cannot be in the future.")
            null
        } else {
            parsed
        }
    } catch (_: DateTimeParseException) {
        println("Invalid date-time format. Use yyyy-MM-dd HH:mm")
        null
    }
}

fun viewAttendance(manager: EmployeeManager) {
    println(" Attendance Records:")
    println(manager.getAllAttendance())
}

fun viewWorkedHours(manager: EmployeeManager) {
    println("Enter Employee ID:")
    val id = readln()
    val records = manager.getAllAttendance().filter { it.employeeId == id }

    if (records.isEmpty()) {
        println("No attendance records found for $id.")
    }
    else {
        println("Worked Hours for $id:")
        records.forEach {
            val date = it.dateTimeOfCheckIn.toLocalDate()
            val hours = it.workedHours ?: "N/A"
            println("$date: $hours")
        }
    }
}

fun displayhours(manager: EmployeeManager){
    println("Enter Start Date (yyyy-MM-dd):")
    val start = LocalDate.parse(readln())

    println("Enter End Date (yyyy-MM-dd):")
    val end = LocalDate.parse(readln())

    manager.showWorkingHoursBetweenDates(start, end)

}
