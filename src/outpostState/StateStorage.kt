package outpostState
import java.io.File
object StateStorage {
    private const val FILE_NAME = "resources.txt"
    fun save(resources: List<ObservableResource>) {
        val file = File(FILE_NAME)
        val lines = resources.map { "${it.name};${it.amount}" }
        file.writeText(lines.joinToString("\n"))
        println("Состояние сохранено в файл '$FILE_NAME'")
    }
    fun load(): List<ObservableResource> {
        val file = File(FILE_NAME)
        if (!file.exists()) {
            println("Файл '$FILE_NAME' не найден")
            return emptyList()
        }
        val resources = mutableListOf<ObservableResource>()
        file.readLines().forEach { line ->
            val parts = line.split(";")
            if (parts.size == 2) {
                val name = parts[0]
                val amount = parts[1].toInt()
                resources.add(ObservableResource(name, amount))
            }
        }
        println("Состояние загружено из файла '$FILE_NAME'")
        return resources
    }
}