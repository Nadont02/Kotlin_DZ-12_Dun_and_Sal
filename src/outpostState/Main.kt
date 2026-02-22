package outpostState

fun main() {
    val outpostManager = manager
    val minerals = ObservableResource("Minerals", 142)
    val gas = ObservableResource("Gas", 30)
    val energy = ObservableResource("Energy", 85)
    outpostManager.resources.add(minerals)
    outpostManager.resources.add(gas)
    outpostManager.resources.add(energy)
    println("Изменяем кол-во ресурсов")
    minerals.amount = 120
    gas.amount = 60
    energy.amount = 80
    println("Сохранение состояния")
    StateStorage.save(outpostManager.resources)
    println("Загружаем состояние из файла")
    val loadedResources = StateStorage.load()
    println("Выводим загруженные ресурсы")
    loadedResources.forEach { resource ->
        println("${resource.name}: ${resource.amount}")
    }
}