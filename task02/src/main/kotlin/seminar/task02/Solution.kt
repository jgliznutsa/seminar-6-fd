package seminar.task02

data class Product(val name: String, val price: Int, val inStock: Boolean)

fun affordableNames(products: List<Product>, maxPrice: Int): List<String> {
    val answer = products
        .filter{it.inStock && it.price <=maxPrice}
        .map{it.name}
    return answer
}

fun validScores(raw: List<String>): List<Int> {
    val answer = raw
        .mapNotNull{it.trim().toIntOrNull()}
        .filter{it in 0..100}
    return answer 
}
