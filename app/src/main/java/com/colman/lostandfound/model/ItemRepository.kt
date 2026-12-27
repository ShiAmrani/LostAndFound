package com.colman.lostandfound.model

/** Intent extra key used by every screen to pass the selected item's internal id. */
const val EXTRA_ITEM_INTERNAL_ID = "extra_item_internal_id"

/**
 * The in-memory "database". Lives as long as the app process; data is gone when the app closes.
 */
object ItemRepository {

    private val items = mutableListOf<LostItem>()
    private var nextInternalId = 1L

    init {
        add("Blue water bottle", "A-101", "050-1234567", "Library, 2nd floor", false)
        add("Student card", "A-102", "052-7654321", "Cafeteria", false)
        add("Black umbrella", "A-103", "054-1112222", "Building B entrance", true)
    }

    /** A copy, so callers cannot change the list behind our back. */
    fun getAll(): List<LostItem> = items.toList()

    fun getByInternalId(internalId: Long): LostItem? =
        items.find { it.internalId == internalId }

    /**
     * True if another item already has this visible id.
     * [exceptInternalId] is the item being edited, so it can keep its own id.
     */
    fun isIdTaken(id: String, exceptInternalId: Long? = null): Boolean =
        items.any { it.id == id && it.internalId != exceptInternalId }

    fun add(title: String, id: String, phone: String, location: String, isReturned: Boolean): LostItem {
        val item = LostItem(nextInternalId, id, title, phone, location, isReturned)
        nextInternalId++
        items.add(item)
        return item
    }

    /** Replaces the item with this internal id. Returns false if it does not exist. */
    fun update(
        internalId: Long,
        title: String,
        id: String,
        phone: String,
        location: String,
        isReturned: Boolean
    ): Boolean {
        val index = items.indexOfFirst { it.internalId == internalId }
        if (index == -1) return false
        items[index] = LostItem(internalId, id, title, phone, location, isReturned)
        return true
    }

    fun delete(internalId: Long): Boolean =
        items.removeIf { it.internalId == internalId }

    fun toggleReturned(internalId: Long): Boolean {
        val index = items.indexOfFirst { it.internalId == internalId }
        if (index == -1) return false
        items[index] = items[index].copy(isReturned = !items[index].isReturned)
        return true
    }
}
