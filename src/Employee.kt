//class Employee(
//    val employeeId : String ="",
//    val firstName: String,
//    val lastName: String,
//    val role: Role,
//    val department: Department,
//    val reportingTo: String
//)
//{
//    fun validateEmployee(): Boolean {
//        var flag=true
//        if (firstName.isBlank() || firstName.any { it.isDigit() }){
//            flag=false
//        }
//        if (flag==false){(fnameError())}
//        if (lastName.isBlank() || lastName.any { it.isDigit() }){
//            flag=false
//        }
//        if (flag==false){(lnameError())}
//        if (role != Role.MANAGER) {
//            val manager = employeeList.find { it.employeeId == reportTo && it.role == Role.MANAGER }
//            if (manager == null || reportTo == id) {
//                println("Invalid manager ID. Must report to an existing manager.")
//                return false
//            }
//        }
//
//
//    }
//    fun fnameError(): Boolean {
//        print("Invalid First Name !!")
//        return false
//    }
//    fun lnameError(): Boolean{
//        print("Invalid Last Name !!")
//        return false
//    }
//
////}
//class Employee(
//    val employeeId: String = "",
//    val firstName: String,
//    val lastName: String,
//    val role: Role,
//    val department: Department,
//    val reportingTo: String
//)
//{
//    fun validateEmployee(): Boolean {
//        var flag = true
//        if (firstName.isBlank() || firstName.any { it.isDigit() }) {
//            flag = false
//            fnameError()
//        }
//        if (lastName.isBlank() || lastName.any { it.isDigit() }) {
//            flag = false
//            lnameError()
//        }
//        if (role != Role.MANAGER) {
//            val manager = EmployeeManager.employeeList.find {
//                it.employeeId == reportingTo && it.role == Role.MANAGER
//            }
//            if (manager == null || reportingTo == employeeId) {
//               reportToError()
//                flag = false
//            }
//        }
//        return flag
//    }
//}
//fun fnameError() {
//        println("Invalid First Name !!")
//}
//
//fun lnameError(){
//        println("Invalid Last Name !!")
//}
//
//fun reportToError(){
//    println("Invalid Manager ID . Please enter exisitng Manager ID")
//}

data class Employee(
    val employeeId: String,
    val firstName: String,
    val lastName: String,
    val role: Role,
    val department: Department,
    val reportingTo: String
) {
    fun validateEmployee(): Boolean {
        if (firstName.isBlank() || lastName.isBlank()) {
            println("First and Last names cannot be blank.")
            return false
        }

        if (role != Role.MANAGER) {
            val manager = EmployeeManager.employeeList.find {
                it.employeeId == reportingTo && it.role == Role.MANAGER
            }

            if (manager == null || reportingTo == employeeId) {
                println("Invalid manager ID. Must report to an existing manager.")
                return false
            }
        }

        return true
    }
}
