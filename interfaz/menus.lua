
Menus = {}

Menus.main = {
    title = "MI MINECRAFT",
    buttons = {
        { text = "Jugar", action = "worlds" },
        { text = "Ajustes", action = "settings" },
        { text = "Skin", action = "skin" },
        { text = "Salir", action = "exit" }
    }
}

Menus.worlds = {
    title = "Seleccionar mundo",
    buttons = {
        { text = "Crear mundo nuevo", action = "create_world" },
        { text = "Volver", action = "main" }
    }
}

Menus.create_world = {
    title = "Crear mundo",
    fields = {
        { name = "world_name", label = "Nombre del mundo" }
    },
    selectors = {
        {
            name = "mode",
            label = "Modo de juego",
            options = {
                "Supervivencia",
                "Creativo",
                "Espectador",
                "Hardcore"
            }
        },
        {
            name = "difficulty",
            label = "Dificultad",
            options = {
                "Pacífico",
                "Fácil",
                "Normal",
                "Difícil"
            }
        }
    },
    buttons = {
        { text = "Crear", action = "save_world" },
        { text = "Volver", action = "worlds" }
    }
}

Menus.settings = {
    title = "Ajustes",
    buttons = {
        { text = "Gráficos", action = "graphics" },
        { text = "Sonido", action = "sound" },
        { text = "Controles", action = "controls" },
        { text = "Volver", action = "main" }
    }
}

Menus.skin = {
    title = "Seleccionar skin",
    buttons = {
        { text = "Volver", action = "main" }
    }
}

Menus.game = {
    title = "En el mundo",
    buttons = {
        { text = "Inventario", action = "inventory" },
        { text = "Pausa", action = "pause" }
    }
}

Menus.inventory = {
    title = "Inventario",
    buttons = {
        { text = "Volver", action = "game" }
    }
}

Menus.pause = {
    title = "Menú de pausa",
    buttons = {
        { text = "Continuar", action = "game" },
        { text = "Inventario", action = "inventory" },
        { text = "Salir al menú", action = "main" }
    }
}

return Menus
