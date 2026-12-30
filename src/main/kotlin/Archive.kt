import java.util.Scanner

class Archive(val name: String) {
    val notes = mutableListOf<Note>()
}

class ArchiveMenu(private val scanner: Scanner) {
    private val archives = mutableListOf<Archive>()
    private val menu = Menu(scanner)

    fun start() {
        while (true) {
            val items = mutableListOf(
                MenuItem("Создать архив") { createArchive() }
            )

            archives.forEach { archive ->
                items.add(MenuItem(archive.name) {
                    NotesMenu(scanner, archive).start()
                })
            }

            if (!menu.show("Список архивов:", items, "Выход")) {
                return
            }
        }
    }

    private fun createArchive() {
        println("Введите название архива. Пустая строка — назад")
        val name = scanner.nextLine().trim()
        if (name.isNotEmpty()) {
            archives.add(Archive(name))
        }
    }
}