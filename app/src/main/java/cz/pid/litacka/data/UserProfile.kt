package cz.pid.litacka.data

data class UserProfile(
    val email: String = "kain@duck.com",
    val name: String = "Pavel Winkler",
    val dateOfBirth: String = "23/11/1991",
    val isic: String = "-",
    val phoneNumber: String = "-",
    val verificationCode: String = "723949",
    val tariffType: String = "Adult",
    val tariffValidFrom: String = "20/12/2024",
    val tariffValidTo: String = "20/12/2074"
)

object UserRepository {
    val currentUser = UserProfile()
}
