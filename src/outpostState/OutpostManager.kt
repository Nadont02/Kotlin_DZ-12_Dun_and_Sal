package outpostState
class OutpostManager {
    val resources = mutableListOf<ObservableResource>()

    init {
        println("Менеджер аванпоста создан")
    }
}
val manager: OutpostManager by lazy {
    println("Создаётся менеджер аванпоста...")
    OutpostManager()
}