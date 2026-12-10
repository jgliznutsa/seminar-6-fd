package seminar.task01

fun applyTwice(value: Int, operation: (Int) -> Int): Int {
    val first = operation(value)
    return operation(first)
}

fun <T, R> transformList(values: List<T>, transform: (T) -> R): List<R> {
    val answer = mutableListOf<R>()
    for (value in values){
        answer.add(transform(value))
    }
    return answer
}

fun normalizeName(name: String): String {
    return name.trim().lowercase()
}

fun normalizeNames(names: List<String>): List<String> {
    return transformList(names, ::normalizeName)
}
