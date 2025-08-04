import java.time.LocalDate
import java.time.LocalDateTime

class EmployeeManager {
    companion object {
        private var idCounter = 1
        val employeeList = EmployeeList()
        val attendanceList = AttendanceList()

        init {
            val managers = listOf(
                Employee("AM0001", "Alice", "Morgan", Role.MANAGER, Department.HUMAN_RESOURCE, ""),
                Employee("BK0002", "Brian", "Khan", Role.MANAGER, Department.DESIGN, ""),
                Employee("CJ0003", "Cathy", "Jones", Role.MANAGER, Department.IT, "")
            )
            employeeList.addAll(managers)
            idCounter = 4
        }
    }

    fun addEmployee(
        firstName: String,
        lastName: String,
        role: Role,
        department: Department,
        reportingTo: String
    ): Employee? {
        val generatedId = generateEmployeeId(firstName, lastName)
        val employee = Employee(generatedId, firstName, lastName, role, department, reportingTo)

        return if (employee.validateEmployee()) {
            employeeList.add(employee)
            idCounter++
            employee
        } else {
            null
        }
    }

    fun generateEmployeeId(first: String, last: String): String {
        val initials = first.first().uppercaseChar().toString() + last.first().uppercaseChar().toString()
        return initials + "%04d".format(idCounter)
    }

    fun updateEmployee(
        employeeId: String,
        firstName: String,
        lastName: String,
        role: Role,
        department: Department,
        reportingTo: String
    ): Boolean {
        val oldEmployee = employeeList.find { it.employeeId == employeeId }
        if (oldEmployee == null) {
            println("Employee with ID $employeeId not found.")
            return false
        }

        val updatedEmployee = Employee(employeeId, firstName, lastName, role, department, reportingTo)

        return if (updatedEmployee.validateEmployee()) {
            employeeList.remove(oldEmployee)
            employeeList.add(updatedEmployee)
            println("Employee $employeeId updated.")
            true
        } else {
            println("Invalid update data.")
            false
        }
    }

    fun deleteEmployee(employeeId: String): Boolean {
        val employee = employeeList.find { it.employeeId == employeeId }

        return if (employee != null) {
            employeeList.remove(employee)
            println("Employee with ID $employeeId deleted.")
            idCounter-=1
            true
        } else {
            println("Employee with ID $employeeId not found.")
            false
        }
    }

    fun getAllEmployees(): List<Employee> = employeeList

    fun checkIn(employeeId: String, dateTime: LocalDateTime): Boolean {
        val checkInDate = dateTime.toLocalDate()
        if (attendanceList.hasAlreadyCheckedIn(employeeId, checkInDate)) {
            println("Employee $employeeId has already checked in on $checkInDate.")
            return false
        }
        else{
            val attendance = Attendance(employeeId, dateTime)
            attendanceList.add(attendance)
            println("Employee checked in at $checkInDate")
            return true
        }

    }

    fun checkOut(employeeId: String, dateTime: LocalDateTime): Boolean {
        val date = dateTime.toLocalDate()

        if (attendanceList.hasAlreadyCheckedOut(employeeId, date)) {
            println("Employee $employeeId has already checked out on $date.")
            return false
        }

        val record = attendanceList.find {
            it.employeeId == employeeId &&
                    it.dateTimeOfCheckIn.toLocalDate() == date &&
                    it.dateTimeOfCheckOut == null
        }

        return if (record != null) {
            record.dateTimeOfCheckOut = dateTime
            record.calculateWorkedHours()
            println("Employee Successfully checked-out!!")
            true
        }
        else {
            println("Check-out failed: No check-in found for Employee $employeeId on $date.")
            false
        }
    }

    fun getAllAttendance(): List<Attendance> = attendanceList

    fun showWorkingHoursBetweenDates(start: LocalDate, end: LocalDate) {
        val filteredSorted = attendanceList
            .filter { it.dateTimeOfCheckIn.toLocalDate() in start..end }
            .sortedBy { it.employeeId }

        if (filteredSorted.isEmpty()) {
            println("No attendance records found between $start and $end.")
            return
        }

        println("Total Working Hours Between $start and $end:")
        var tempEmp = filteredSorted[0].employeeId
        var sum = toDoubleHours(filteredSorted[0].workedHours)

        for (i in 1 until filteredSorted.size) {
            val record = filteredSorted[i]
            val empId = record.employeeId
            val hours = toDoubleHours(record.workedHours)

            if (empId == tempEmp) {
                sum += hours
            } else {
                println("Employee ID: $tempEmp - Total Hours: %.2f".format(sum))
                tempEmp = empId
                sum = hours
            }
        }
        println("Employee ID: $tempEmp - Total Hours: %.2f".format(sum))
    }




    fun toDoubleHours(time: String?): Double {
        if (time == null) return 0.0
        val parts = time.split(":")
        val hours = parts[0].toIntOrNull() ?: return 0.0
        val minutes = parts[1].toIntOrNull() ?: return 0.0
        return hours + (minutes / 60.0)
    }


}
