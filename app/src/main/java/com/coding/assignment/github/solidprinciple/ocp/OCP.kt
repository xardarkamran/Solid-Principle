package com.coding.assignment.github.solidprinciple.ocp

import com.coding.assignment.github.solidprinciple.model.Note

/**
 * ============================================
 * WITHOUT Open/Closed Principle (OCP)
 * ============================================
 * 
 * Problem: This class violates OCP by requiring modification
 * to add new export formats
 * 
 * Issues:
 * - Every new export type requires editing this class
 * - Risk of breaking existing functionality when adding new features
 * - Violates the principle: "Open for extension, closed for modification"
 * - Hard to maintain as the number of formats grows
 */
class NoteExporterBad {
    
    fun export(note: Note, type: String) {
        when (type) {
            "PDF" -> {
                // Export to PDF
                println("Exporting note: ${note.title} to PDF format")
            }
            "TXT" -> {
                // Export to TXT
                println("Exporting note: ${note.title} to TXT format")
            }
            "DOCX" -> {
                // Export to DOCX
                println("Exporting note: ${note.title} to DOCX format")
            }
            else -> {
                throw IllegalArgumentException("Unsupported export type: $type")
            }
        }
    }
}

/**
 * ============================================
 * WITH Open/Closed Principle (OCP)
 * ============================================
 * 
 * Solution: Use strategy pattern to allow extension without modification
 * 
 * Benefits:
 * - New export types can be added without modifying existing code
 * - Existing code remains unchanged and stable
 * - Follows the principle: "Open for extension, closed for modification"
 * - Easy to add new formats by implementing the interface
 */

interface NoteExportStrategy {
    fun export(note: Note)
}

class PdfExport : NoteExportStrategy {
    override fun export(note: Note) {
        println("Exporting note: ${note.title} to PDF format")
    }
}

class TxtExport : NoteExportStrategy {
    override fun export(note: Note) {
        println("Exporting note: ${note.title} to TXT format")
    }
}

class DocxExport : NoteExportStrategy {
    override fun export(note: Note) {
        println("Exporting note: ${note.title} to DOCX format")
    }
}

class NoteExporter(private val strategy: NoteExportStrategy) {
    
    fun export(note: Note) {
        strategy.export(note)
    }
}

