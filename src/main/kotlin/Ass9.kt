
data class Book(val title: String, val author: String, val price: Double)

class Library {
    private val books = mutableListOf<Book>()

    fun add(book: Book) = books.add(book)

    fun printBooks() {
        if (books.isEmpty()) {
            println("Library is empty.")
            return
        }
        println("Library Catalog:")
        books.forEachIndexed { i, b ->
            println("${i + 1}. ${b.title} — ${b.author} — ₹${"%.2f".format(b.price)}")
        }
    }
}

fun main() {
    val library = Library()
    library.add(Book("Clean Code", "Robert C. Martin", 650.0))
    library.add(Book("Kotlin in Action", "Dmitry Jemerov", 799.0))
    library.add(Book("Effective Java", "Joshua Bloch", 720.0))

    library.printBooks()
}