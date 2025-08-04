import java.time.Duration
import java.time.LocalDate
import java.time.LocalDateTime
import kotlin.collections.any

class Attendance(
    val employeeId: String,
    var dateTimeOfCheckIn: LocalDateTime,
    var dateTimeOfCheckOut: LocalDateTime? = null,
    var workedHours: String? = null
)
{
    fun calculateWorkedHours() {
        if (dateTimeOfCheckOut != null) {
            val duration = Duration.between(dateTimeOfCheckIn, dateTimeOfCheckOut)
            val hours = duration.toHours()
            val minutes = duration.toMinutes() % 60
            workedHours = String.format("%02d:%02d", hours, minutes)
        } else {
            workedHours = null
        }
    }
}