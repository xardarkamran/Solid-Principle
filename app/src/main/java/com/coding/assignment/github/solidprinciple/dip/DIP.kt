package com.coding.assignment.github.solidprinciple.dip

import com.coding.assignment.github.solidprinciple.model.Note

/**
 * ============================================
 * WITHOUT Dependency Inversion Principle (DIP)
 * ============================================
 * 
 * Problem: High-level module directly depends on low-level module
 * 
 * Issues:
 * - NotesViewModel is tightly coupled to NoteRepository
 * - Hard to swap repository implementation (e.g., remote DB)
 * - Difficult to test (cannot mock repository)
 * - Violates the principle: "Depend on abstractions, not concretions"
 * - Changes in NoteRepository directly affect NotesViewModel
 */
class NoteRepositoryBad {
    fun saveNote(note: Note) {
        // Save locally
        println("Saving note: ${note.title} to local database")
    }
    
    fun getNote(id: String): Note? {
        // Get from local database
        println("Getting note with id: $id from local database")
        return null
    }
}

class NotesViewModelBad {
    private val repository = NoteRepositoryBad() // Direct dependency on concrete class
    
    fun saveNote(note: Note) {
        repository.saveNote(note)
    }
    
    fun getNote(id: String): Note? {
        return repository.getNote(id)
    }
}

/**
 * ============================================
 * WITH Dependency Inversion Principle (DIP)
 * ============================================
 * 
 * Solution: Both high-level and low-level modules depend on abstraction
 * 
 * Benefits:
 * - ViewModel depends on abstraction, not concrete implementation
 * - Repositories can be swapped easily (local/remote) without changing ViewModel
 * - Easy to test with mock repositories
 * - Follows the principle: "Depend on abstractions, not concretions"
 * - Flexible and maintainable architecture
 */

interface NoteRepositoryInterface {
    fun saveNote(note: Note)
    fun getNote(id: String): Note?
}

class LocalNoteRepository : NoteRepositoryInterface {
    override fun saveNote(note: Note) {
        // Save locally
        println("Saving note: ${note.title} to local database")
    }
    
    override fun getNote(id: String): Note? {
        // Get from local database
        println("Getting note with id: $id from local database")
        return null
    }
}

class RemoteNoteRepository : NoteRepositoryInterface {
    override fun saveNote(note: Note) {
        // Save remotely
        println("Saving note: ${note.title} to remote database")
    }
    
    override fun getNote(id: String): Note? {
        // Get from remote database
        println("Getting note with id: $id from remote database")
        return null
    }
}

class NotesViewModel(private val repository: NoteRepositoryInterface) {
    
    fun saveNote(note: Note) {
        repository.saveNote(note)
    }
    
    fun getNote(id: String): Note? {
        return repository.getNote(id)
    }
}

