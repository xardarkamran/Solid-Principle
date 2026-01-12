package com.coding.assignment.github.solidprinciple.srp

import com.coding.assignment.github.solidprinciple.model.Note

/**
 * ============================================
 * WITHOUT Single Responsibility Principle (SRP)
 * ============================================
 * 
 * Problem: This class violates SRP by handling multiple responsibilities:
 * - Database operations (save, delete)
 * - Sharing functionality
 * - Printing functionality
 * 
 * Issues:
 * - If printing logic changes, the entire class is affected
 * - If sharing logic changes, the entire class is affected
 * - Hard to test individual functionalities
 * - Difficult to maintain and extend
 */
class NotesManager {
    
    fun saveNote(note: Note) {
        // Save to database
        println("Saving note: ${note.title} to database")
    }
    
    fun deleteNote(note: Note) {
        // Delete from database
        println("Deleting note: ${note.title} from database")
    }
    
    fun shareNote(note: Note) {
        // Share via email/social media
        println("Sharing note: ${note.title} via email/social media")
    }
    
    fun printNote(note: Note) {
        // Print note
        println("Printing note: ${note.title}")
    }
}

/**
 * ============================================
 * WITH Single Responsibility Principle (SRP)
 * ============================================
 * 
 * Solution: Each class has a single, well-defined responsibility
 * 
 * Benefits:
 * - Each class has only one reason to change
 * - Easier to test individual components
 * - Better maintainability and readability
 * - Changes to one functionality don't affect others
 */

class NoteRepository {
    
    fun saveNote(note: Note) {
        // Save to database
        println("Saving note: ${note.title} to database")
    }
    
    fun deleteNote(note: Note) {
        // Delete from database
        println("Deleting note: ${note.title} from database")
    }
}

class NoteSharingService {
    
    fun shareNote(note: Note) {
        // Share via email/social media
        println("Sharing note: ${note.title} via email/social media")
    }
}

class NotePrinter {
    
    fun printNote(note: Note) {
        // Print note
        println("Printing note: ${note.title}")
    }
}


