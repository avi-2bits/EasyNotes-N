package com.kin.easynotes.domain.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "notes-table")
data class Note(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    @ColumnInfo(name = "note-name")
    val name: String,

    @ColumnInfo(name = "note-description")
    val description: String,

    @ColumnInfo(name = "pinned")
    val pinned: Boolean = false,

    @ColumnInfo(name = "encrypted")
    val encrypted: Boolean = false,

    @ColumnInfo(name = "created_at")
    val createdAt: Long = System.currentTimeMillis(),

    @ColumnInfo(name = "color", defaultValue = "0")
    val color: Int = 0,

    @ColumnInfo(name = "cover", defaultValue = "''")
    val cover: String = "",

    @ColumnInfo(name = "modified-at", defaultValue = "0")
    val modifiedAt: Long = 0
)