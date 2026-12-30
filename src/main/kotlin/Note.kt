import java.util.Scanner

data class Note(val name: String, val text: String)

class NotesMenu(private val scanner: Scanner, private val archive: Archive) {
    private val menu = Menu(scanner)

    fun start() {
        while (true) {
            val items = mutableListOf(
                MenuItem("Создать заметку") { createNote() }
            )

            archive.notes.forEach { note ->
                items.add(MenuItem(note.name) {
                    showNote(note)
                })
            }

            if (!menu.show("Список заметок в архиве «${archive.name}»:", items, "Назад")) {
                return
            }
        }
    }

    private fun createNote() {
        println("Введите название заметки. Пустая строка — назад")
        val name = scanner.nextLine().trim()
        if (name.isEmpty()) {
            return
        }

        println("Введите текст заметки. Пустая строка — назад")
        val text = scanner.nextLine().trim()
        if (text.isEmpty()) {
            return
        }

        archive.notes.add(Note(name, text))
    }

    private fun showNote(note: Note) {
        println(note.name)
        println(note.text)
        println("Нажмите Enter, чтобы вернуться к списку заметок")
        scanner.nextLine()
    }
}