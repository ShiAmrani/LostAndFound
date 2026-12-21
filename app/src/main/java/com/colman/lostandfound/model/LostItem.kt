package com.colman.lostandfound.model

/**
 * One reported item.
 * [internalId] is our own key: it never changes, so editing the visible [id] is safe.
 */
data class LostItem(
    val internalId: Long,
    val id: String,
    val title: String,
    val phone: String,
    val location: String,
    val isReturned: Boolean
)
