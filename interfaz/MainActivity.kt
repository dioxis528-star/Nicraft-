
package com.clonecraft

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.view.View
import android.widget.*

class MainActivity : Activity() {

    private lateinit var root: LinearLayout
    private val worlds = mutableListOf<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        showMainMenu()
    }

    private fun setupScreen(title: String) {
        root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(24, 24, 24, 24)
            setBackgroundColor(Color.rgb(30, 30, 30))
        }

        val heading = TextView(this).apply {
            text = title
            textSize = 28f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            setPadding(0, 0, 0, 30)
        }

        root.addView(heading)
        setContentView(root)
    }

    private fun addButton(label: String, action: () -> Unit) {
        val button = Button(this).apply {
            text = label
            textSize = 17f
            setOnClickListener { action() }
        }

        root.addView(
            button,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                60
            ).apply {
                setMargins(0, 8, 0, 8)
            }
        )
    }

    private fun showMainMenu() {
        setupScreen("MI MINECRAFT")

        addButton("Jugar") { showWorlds() }
        addButton("Ajustes") { showSettings() }
        addButton("Skin") { showSkin() }
        addButton("Salir") { finish() }
    }

    private fun showWorlds() {
        setupScreen("Seleccionar mundo")

        if (worlds.isEmpty()) {
            val empty = TextView(this).apply {
                text = "Todavía no hay mundos"
                textSize = 16f
                setTextColor(Color.LTGRAY)
                gravity = Gravity.CENTER
            }
            root.addView(empty)
        }

        worlds.forEach { world ->
            addButton(world) { showGame(world) }
        }

        addButton("Crear mundo nuevo") {
            showCreateWorld()
        }

        addButton("Volver") { showMainMenu() }
    }

    private fun showCreateWorld() {
        setupScreen("Crear mundo")

        val nameInput = EditText(this).apply {
            hint = "Nombre del mundo"
            setTextColor(Color.WHITE)
            setHintTextColor(Color.LTGRAY)
        }
        root.addView(nameInput)

        val mode = Spinner(this)
        mode.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            listOf("Supervivencia", "Creativo", "Espectador", "Hardcore")
        )
        root.addView(mode)

        val difficulty = Spinner(this)
        difficulty.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            listOf("Pacífico", "Fácil", "Normal", "Difícil")
        )
        root.addView(difficulty)

        addButton("Crear") {
            val name = nameInput.text.toString().trim()

            if (name.isEmpty()) {
                nameInput.error = "Escribe un nombre"
            } else {
                worlds.add(name)
                showWorlds()
            }
        }

        addButton("Volver") { showWorlds() }
    }

    private fun showGame(world: String) {
        setupScreen(world)

        addButton("Inventario") { showInventory(world) }
        addButton("Pausa") { showPause(world) }
    }

    private fun showInventory(world: String) {
        setupScreen("Inventario")

        val slots = TextView(this).apply {
            text = "□  □  □  □  □\n\n□  □  □  □  □\n\n□  □  □  □  □"
            textSize = 30f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }
        root.addView(slots)

        addButton("Volver") { showGame(world) }
    }

    private fun showPause(world: String) {
        setupScreen("Menú de pausa")

        addButton("Continuar") { showGame(world) }
        addButton("Inventario") { showInventory(world) }
        addButton("Salir al menú") { showMainMenu() }
    }

    private fun showSettings() {
        setupScreen("Ajustes")

        addButton("Gráficos") { showOption("Gráficos") }
        addButton("Sonido") { showOption("Sonido") }
        addButton("Controles") { showOption("Controles") }
        addButton("Volver") { showMainMenu() }
    }

    private fun showSkin() {
        setupScreen("Seleccionar skin")

        val preview = TextView(this).apply {
            text = "PERSONAJE\n\n⚫"
            textSize = 30f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }
        root.addView(preview)

        addButton("Volver") { showMainMenu() }
    }

    private fun showOption(option: String) {
        setupScreen(option)

        val message = TextView(this).apply {
            text = "Opciones de $option próximamente"
            textSize = 18f
            setTextColor(Color.WHITE)
        }
        root.addView(message)

        addButton("Volver") { showSettings() }
    }
}
