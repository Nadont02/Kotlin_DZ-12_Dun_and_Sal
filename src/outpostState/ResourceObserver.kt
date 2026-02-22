package outpostState
class ResourceObserver {
    fun onResourceChanged(name: String, oldValue: Int, newValue: Int) {
        println("Ресурс '$name' изменён: $oldValue → $newValue")
    }
}