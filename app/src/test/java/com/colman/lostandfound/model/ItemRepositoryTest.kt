package com.colman.lostandfound.model

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ItemRepositoryTest {

    private fun newItem() = ItemRepository.add("Keys", "T-1", "050-0000000", "Gym", false)

    @Test
    fun add_itemIsInList() {
        val item = newItem()
        assertEquals(item, ItemRepository.getByInternalId(item.internalId))
        assertTrue(ItemRepository.getAll().contains(item))
    }

    @Test
    fun toggleReturned_flipsStatus() {
        val item = newItem()
        ItemRepository.toggleReturned(item.internalId)
        assertTrue(ItemRepository.getByInternalId(item.internalId)!!.isReturned)
        ItemRepository.toggleReturned(item.internalId)
        assertFalse(ItemRepository.getByInternalId(item.internalId)!!.isReturned)
    }

    @Test
    fun update_changesIdWithoutDuplicating() {
        val item = newItem()
        val sizeBefore = ItemRepository.getAll().size

        val ok = ItemRepository.update(item.internalId, "Car keys", "T-99", "052-1111111", "Library", true)

        assertTrue(ok)
        assertEquals(sizeBefore, ItemRepository.getAll().size)
        val updated = ItemRepository.getByInternalId(item.internalId)!!
        assertEquals("T-99", updated.id)
        assertEquals("Car keys", updated.title)
        assertEquals("052-1111111", updated.phone)
        assertEquals("Library", updated.location)
        assertTrue(updated.isReturned)
        assertTrue(ItemRepository.getAll().none { it.id == "T-1" && it.internalId == item.internalId })
    }

    @Test
    fun isIdTaken_newItem_onlyForAnExistingId() {
        ItemRepository.add("Bag", "DUP-1", "", "", false)
        assertTrue(ItemRepository.isIdTaken("DUP-1"))
        assertFalse(ItemRepository.isIdTaken("DUP-2"))
    }

    @Test
    fun isIdTaken_edit_allowsOwnIdButNotAnother() {
        val first = ItemRepository.add("Hat", "EDIT-1", "", "", false)
        ItemRepository.add("Coat", "EDIT-2", "", "", false)
        assertFalse(ItemRepository.isIdTaken("EDIT-1", exceptInternalId = first.internalId))
        assertTrue(ItemRepository.isIdTaken("EDIT-2", exceptInternalId = first.internalId))
    }

    @Test
    fun isIdTaken_afterDelete_idIsFree() {
        val item = ItemRepository.add("Book", "DEL-1", "", "", false)
        ItemRepository.delete(item.internalId)
        assertFalse(ItemRepository.isIdTaken("DEL-1"))
    }

    @Test
    fun delete_removesItem() {
        val item = newItem()
        assertTrue(ItemRepository.delete(item.internalId))
        assertNull(ItemRepository.getByInternalId(item.internalId))
    }

    @Test
    fun missingInternalId_returnsNullOrFalse() {
        val missing = -42L
        assertNull(ItemRepository.getByInternalId(missing))
        assertFalse(ItemRepository.update(missing, "x", "x", "x", "x", false))
        assertFalse(ItemRepository.toggleReturned(missing))
        assertFalse(ItemRepository.delete(missing))
    }
}
