import java.util.Scanner

fun main() {
    val scanner = Scanner(System.`in`)
    ArchiveMenu(scanner).start()
}

class MenuItem(val title: String, val action: () -> Unit)

class Menu(private val scanner: Scanner) {
    fun show(title: String, items: List<MenuItem>, backTitle: String): Boolean {
        while (true) {
            println(title)
            items.forEachIndexed { index, item ->
                println("$index. ${item.title}")
            }
            println("${items.size}. $backTitle")
            println("Введите номер пункта")

            val input = scanner.nextLine().toIntOrNull()
            if (input == null) {
                println("Введите цифру")
            } else if (input < 0 || input > items.size) {
                println("Такого пункта нет")
            } else if (input == items.size) {
                return false
            } else {
                items[input].action()
                return true
            }
        }
    }
}