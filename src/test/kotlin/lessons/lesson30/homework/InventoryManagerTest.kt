package lessons.lesson30.homework

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class InventoryManagerTest {

    @Test
    fun `getItemCount returns 0 for missing item`() {
        val entity = InventoryManager(10)
        assertEquals(0, entity.getItemCount("test"))
    }

    @Test
    fun `getItemCount returns stored quantity`() {
        val entity = InventoryManager(10)
        entity.addItem("one", 3)
        assertEquals(3, entity.getItemCount("one"))
    }

    @Test
    fun `addItem stores new item`() {
        val entity = InventoryManager(10)
        entity.addItem("one", 2)
        assertEquals(2, entity.getItemCount("one"))
    }

    @Test
    fun `addItem accumulates quantity for existing item`() {
        val entity = InventoryManager(10)
        entity.addItem("one", 2)
        entity.addItem("one", 3)
        assertEquals(5, entity.getItemCount("one"))
    }

    @Test
    fun `addItem exceeding capacity throws IllegalStateException`() {
        val entity = InventoryManager(10)
        assertThrows<IllegalStateException> {
            entity.addItem("one", 11)
        }
        assertEquals(0, entity.getItemCount("one"))
    }

    @Test
    fun `addItem exactly filling capacity succeeds`() {
        val entity = InventoryManager(10)
        entity.addItem("one", 6)
        entity.addItem("two", 4)
        assertEquals(6, entity.getItemCount("one"))
        assertEquals(4, entity.getItemCount("two"))
    }

    @Test
    fun `addItem non-positive quantity throws IllegalArgumentException`() {
        val entity = InventoryManager(10)
        assertThrows<IllegalArgumentException> { entity.addItem("one", 0) }
        assertThrows<IllegalArgumentException> { entity.addItem("one", -5) }
    }

    @Test
    fun `removeItem returns false when item missing`() {
        val entity = InventoryManager(10)
        assertFalse(entity.removeItem("ghost", 1))
    }

    @Test
    fun `removeItem returns false when quantity exceeds available`() {
        val entity = InventoryManager(10)
        entity.addItem("one", 3)
        assertFalse(entity.removeItem("one", 5))
        assertEquals(3, entity.getItemCount("one"))
    }

    @Test
    fun `removeItem returns true and decreases quantity`() {
        val entity = InventoryManager(10)
        entity.addItem("one", 5)
        assertTrue(entity.removeItem("one", 2))
        assertEquals(3, entity.getItemCount("one"))
    }

    @Test
    fun `removeItem full quantity removes item from storage`() {
        val entity = InventoryManager(10)
        entity.addItem("one", 5)
        assertTrue(entity.removeItem("one", 5))
        assertEquals(0, entity.getItemCount("one"))
        // после полного удаления можно снова занять весь capacity
        entity.addItem("two", 10)
        assertEquals(10, entity.getItemCount("two"))
    }

    @Test
    fun `removeItem with non-positive quantity returns false`() {
        val entity = InventoryManager(10)
        entity.addItem("one", 5)
        assertFalse(entity.removeItem("one", 0))
        assertFalse(entity.removeItem("one", -1))
        assertEquals(5, entity.getItemCount("one"))
    }

    @Test
    fun `capacity is freed after removal allowing new additions`() {
        val entity = InventoryManager(5)
        entity.addItem("one", 5)
        assertThrows<IllegalStateException> { entity.addItem("two", 1) }
        assertTrue(entity.removeItem("one", 3))
        entity.addItem("two", 3)
        assertEquals(3, entity.getItemCount("two"))
    }
}