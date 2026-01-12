package com.coding.assignment.github.solidprinciple.lsp

import com.coding.assignment.github.solidprinciple.model.Note

/**
 * ============================================
 * WITHOUT Liskov Substitution Principle (LSP)
 * ============================================
 * 
 * Problem: Derived class violates the contract of the base class
 * 
 * Issues:
 * - EncryptedNote cannot be used as a substitute for Note
 * - Code expecting Note might break with EncryptedNote
 * - Throwing exception breaks the expected behavior
 * - Violates the principle: "Subtypes must be substitutable for their base types"
 */
open class NoteBase {
    open fun save() {
        // Save to local database
        println("Saving note to local database")
    }
}

class EncryptedNoteBad : NoteBase() {
    override fun save() {
        // This breaks the contract - cannot save encrypted note here
        throw Exception("Cannot save encrypted note here")
    }
}

// Usage example that would break:
// fun saveAnyNote(note: NoteBase) {
//     note.save() // This will throw exception for EncryptedNoteBad
// }

/**
 * ============================================
 * WITH Liskov Substitution Principle (LSP)
 * ============================================
 * 
 * Solution: Use interface to define contract, all implementations follow it
 * 
 * Benefits:
 * - Any Savable object can be used interchangeably
 * - No runtime errors when substituting implementations
 * - Follows the principle: "Subtypes must be substitutable for their base types"
 * - Safe polymorphism and code reusability
 */

interface Savable {
    fun save()
}

class PlainNote(private val note: Note) : Savable {
    override fun save() {
        // Save to local database
        println("Saving plain note: ${note.title} to local database")
    }
}

class EncryptedNoteGood(private val note: Note) : Savable {
    override fun save() {
        // Save encrypted note to database
        println("Saving encrypted note: ${note.title} to database with encryption")
    }
}

// Usage example that works correctly:
// fun saveAnyNote(savable: Savable) {
//     savable.save() // Works for both PlainNote and EncryptedNoteGood
// }

