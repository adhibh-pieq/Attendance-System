class EmployeeList : ArrayList<Employee>() {
    override fun add(element: Employee): Boolean {
        return super.add(element)
    }
    override fun toString(): String {
        if (this.isEmpty()) return "No employees found."
        return this.joinToString(separator = "\n") {
            val baseInfo = "ID:${it.employeeId} | Name:${it.firstName} ${it.lastName} | Role:${it.role} | Department:${it.department}"
            if (it.role == Role.MANAGER) baseInfo
            else "$baseInfo | Reporting to:${it.reportingTo}"
        }
    }

}
