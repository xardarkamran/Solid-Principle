package com.coding.assignment.github.solidprinciple.isp

/**
 * ============================================
 * WITHOUT Interface Segregation Principle (ISP)
 * ============================================
 * 
 * Problem: Interface forces classes to implement methods they don't need
 * 
 * Issues:
 * - LocalNote is forced to implement share() and print() even if not needed
 * - Violates the principle: "Clients should not be forced to depend on methods they don't use"
 * - Leads to empty implementations or throwing exceptions
 * - Creates unnecessary coupling
 */
interface NoteActions {
    fun save()
    fun share()
    fun print()
}

class LocalNoteBad : NoteActions {
    override fun save() {
        // Save to database
        println("Saving note to database")
    }
    
    override fun share() {
        // Not needed - empty implementation or throw exception
        throw UnsupportedOperationException("Local notes cannot be shared")
    }
    
    override fun print() {
        // Not needed - empty implementation or throw exception
        throw UnsupportedOperationException("Local notes cannot be printed")
    }
}

class SocialNoteBad : NoteActions {
    override fun save() {
        println("Saving note to database")
    }
    
    override fun share() {
        println("Sharing note via social media")
    }
    
    override fun print() {
        // Not needed - empty implementation
        throw UnsupportedOperationException("Social notes cannot be printed")
    }
}

/**
 * ============================================
 * WITH Interface Segregation Principle (ISP)
 * ============================================
 * 
 * Solution: Split large interface into smaller, focused interfaces
 * 
 * Benefits:
 * - Classes implement only what they need
 * - No forced empty implementations or exceptions
 * - Follows the principle: "Clients should not be forced to depend on methods they don't use"
 * - Better separation of concerns and cleaner design
 */

interface Saveable {
    fun save()
}

interface Shareable {
    fun share()
}

interface Printable {
    fun print()
}

class LocalNoteGood : Saveable {
    override fun save() {
        // Save to database
        println("Saving note to database")
    }
}

class SocialNoteGood : Saveable, Shareable {
    override fun save() {
        println("Saving note to database")
    }
    
    override fun share() {
        println("Sharing note via social media")
    }
}

class PrintableNote : Saveable, Printable {
    override fun save() {
        println("Saving note to database")
    }
    
    override fun print() {
        println("Printing note")
    }
}

class FullFeaturedNote : Saveable, Shareable, Printable {
    override fun save() {
        println("Saving note to database")
    }
    
    override fun share() {
        println("Sharing note via social media")
    }
    
    override fun print() {
        println("Printing note")
    }
}

