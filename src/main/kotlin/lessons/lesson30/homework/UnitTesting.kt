package lessons.lesson30.homework

// Скопируй к себе класс и напиши по несколько unit тестов на каждый метод, чтобы проверить его работоспособность.
// Найди с помощью тестов ошибки в коде и исправь их.
// Должно получиться по меньшей мере 12 тестов.

class InventoryManager(private val capacity: Int) {

    private val items = mutableMapOf<String, Int>()

    /**
     * Метод возвращает количество инвентаря. Если наименования нет, возвращает 0
     */
    fun getItemCount(itemName: String): Int {
        // return items.getValue(itemName)
        return items[itemName] ?: 0
    }

    /**
     * Добавляет инвентарь в хранилище к существующему.
     * @param itemName название инвентаря
     * @param quantity количество инвентаря
     * @throws IllegalStateException в случае, если допустимое количество может быть превышено
     */
    fun addItem(itemName: String, quantity: Int) {
        // items[itemName] = quantity
        require(quantity > 0) { "Количество должно быть положительным" }
        checkCapacity(quantity)
        items[itemName] = (items[itemName] ?: 0) + quantity
    }

    /**
     * Удаляет инвентарь из хранилища
     * @param itemName название инвентаря
     * @param quantity количество инвентаря для удаления
     * @return true если удаление произошло и false если удаление невозможно, например нет наименования или нужного количества
     */
    fun removeItem(itemName: String, quantity: Int): Boolean {
//        val currentQuantity = items[itemName]
//        if (currentQuantity == null || quantity < currentQuantity) {
//            return true
//        }
//        items[itemName] = quantity - currentQuantity
//        return false
        val currentQuantity = items[itemName] ?: return false
        if (quantity <= 0 || quantity > currentQuantity) {
            return false
        }
        val remaining = currentQuantity - quantity
        if (remaining == 0) {
            items.remove(itemName)
        } else {
            items[itemName] = remaining
        }
        return true
    }

    /**
     * Проверяет, что количество объектов в инвентаре с учётом добавляющихся не превысит допустимого количества
     * @param itemsForAdding количество объектов для добавления
     * @throws IllegalStateException в случае, если допустимое количество может быть превышено
     */
    private fun checkCapacity(itemsForAdding: Int) {
        check(capacity - items.values.sum() >= itemsForAdding) {
            "Количество инвентаря не должно превышать $capacity единиц"
        }
    }
}
