fun main() {
    println(agoToText(30))
    println(agoToText(61))
    println(agoToText(120))
    println(agoToText(300))
    println(agoToText(660))
    println(agoToText(1260))
    println(agoToText(3601))
    println(agoToText(7200))
    println(agoToText(18000))
    println(agoToText(90000))
    println(agoToText(200000))
    println(agoToText(300000))
}

fun agoToText(seconds: Int): String {
    return when {
        seconds in 0..60 -> "был(а) только что"
        seconds in 61..3600 -> "был(а) ${minutesToText(seconds / 60)} назад"
        seconds in 3601..86400 -> "был(а) в сети ${hoursToText(seconds / 3600)} назад"
        seconds in 86401..172800 -> "был(а) вчера"
        seconds in 172801..259200 -> "был(а) позавчера"
        else -> "был(а) давно"
    }
}

fun minutesToText(minutes: Int): String {
    return when {
        minutes % 10 == 1 && minutes % 100 != 11 -> "$minutes минуту"
        minutes % 10 in 2..4 && minutes % 100 !in 12..14 -> "$minutes минуты"
        else -> "$minutes минут"
    }
}

fun hoursToText(hours: Int): String {
    return when {
        hours % 10 == 1 && hours % 100 != 11 -> "$hours час"
        hours % 10 in 2..4 && hours % 100 !in 12..14 -> "$hours часа"
        else -> "$hours часов"
    }
}
