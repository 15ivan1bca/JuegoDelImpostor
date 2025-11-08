# 🎭 Juego del Impostor

Una aplicación Android del popular juego de TikTok "Encuentra al Impostor" donde los jugadores deben identificar quién no conoce la palabra secreta.

## 📱 Características

### 🎮 **Modos de Juego**
- ✅ **Modo Local**: Para 3-10 jugadores en el mismo dispositivo
- 🚧 **Modo Online**: Próximamente (estructura preparada)

### 🌍 **Multiidioma**
- 🇪🇸 **Español** - Completamente traducido
- 🇺🇸 **English** - Full translation
- 🔄 Cambio de idioma en tiempo real

### 📚 **12 Categorías Incluidas**
1. **⚽ Futbolistas** - Messi, Cristiano, Neymar, y más
2. **🎬 Películas** - Títulos famosos en ambos idiomas
3. **🎭 Actores** - Estrellas de Hollywood
4. **🎌 Personajes de Anime** - Goku, Naruto, Luffy, etc.
5. **📺 Series de Anime** - Dragon Ball, Attack on Titan, etc.
6. **🏃 Deportes** - Diferentes disciplinas deportivas
7. **🌍 Países** - Naciones del mundo
8. **🍕 Comida** - Platos internacionales
9. **🎮 Videojuegos** - Títulos populares
10. **🎵 Músicos** - Artistas famosos
11. **🚗 Marcas de Coches** - Fabricantes automotrices
12. **🏷️ Marcas** - Empresas reconocidas mundialmente

### 👥 **Personalización de Jugadores**
- ✨ **Nombres personalizados** (opcional)
- 🎯 Si no se especifica, usa "Player 1", "Player 2", etc.
- 📝 Límite de 15 caracteres por nombre

### 🎯 **Mecánicas del Juego**
- 🎲 Selección automática y aleatoria del impostor
- 📝 El impostor no conoce la palabra secreta
- 🗳️ Sistema de votación completo
- 🏆 Detección automática del ganador
- 📊 Pantalla de resultados con revelación

## 🎮 Cómo Jugar

1. **🔴 Setup**: Un jugador es elegido secretamente como impostor
2. **📝 Distribución**: Todos reciben la misma palabra EXCEPTO el impostor
3. **💬 Rondas**: Los jugadores dicen palabras relacionadas con la categoría
4. **🤔 Estrategia**: El impostor debe adivinar e intentar pasar desapercibido
5. **🗳️ Votación**: Todos votan por quien creen que es el impostor
6. **🏆 Victoria**: Si el impostor recibe más votos, ¡los inocentes ganan!

## 🛠️ Tecnologías Utilizadas

- **📱 Android Studio** - IDE de desarrollo
- **☕ Java** - Lenguaje principal
- **🎨 Material Design** - UI/UX moderna
- **♻️ RecyclerView** - Listas eficientes
- **🏗️ Gradle** - Sistema de build

## 📦 Instalación

### Requisitos
- Android Studio Arctic Fox o superior
- SDK mínimo: API 26 (Android 8.0)
- SDK objetivo: API 36

### Pasos
1. Clona este repositorio
```bash
git clone https://github.com/[usuario]/JuegoDelImpostor.git
```

2. Abre el proyecto en Android Studio

3. Sincroniza las dependencias Gradle

4. Ejecuta la app en tu dispositivo o emulador

## 🎯 Estructura del Proyecto

```
app/src/main/java/com/example/juegodelimpostor/
├── 📁 adapter/          # Adaptadores para RecyclerView
├── 📁 data/            # Gestión de datos y categorías
├── 📁 model/           # Modelos del juego (Player, Game, Category)
├── 🏠 MainActivity     # Pantalla principal
├── ⚙️ GameSetupActivity # Configuración del juego
├── 🎮 GameActivity     # Pantalla principal del juego
├── 📊 GameResultsActivity # Resultados y ganador
├── ❓ HowToPlayActivity  # Instrucciones
└── ⚙️ SettingsActivity   # Configuración de idioma
```

## 🎨 Características de UI

- 🌙 **Tema oscuro** - Diseño moderno y atractivo
- 🎨 **Colores diferenciados**:
  - 🔴 Rojo para impostor
  - 🔵 Azul para inocentes
  - 🟢 Verde para categorías
  - 🟠 Naranja para votación
- 📱 **Responsive** - Se adapta a diferentes tamaños de pantalla
- ✨ **Animaciones fluidas** - Transiciones suaves

## 🚀 Funcionalidades Futuras

- 🌐 **Modo Online completo** con salas
- 📊 **Estadísticas** de partidas jugadas
- 🎵 **Efectos de sonido** y música
- 🎨 **Más temas visuales**
- 📋 **Categorías personalizadas** por usuarios
- 🤖 **Modo vs IA**

## 🤝 Contribuir

¡Las contribuciones son bienvenidas! Por favor:

1. Fork el proyecto
2. Crea tu rama de funcionalidad (`git checkout -b feature/AmazingFeature`)
3. Commit tus cambios (`git commit -m 'Add some AmazingFeature'`)
4. Push a la rama (`git push origin feature/AmazingFeature`)
5. Abre un Pull Request

## 📝 Licencia

Este proyecto está bajo la Licencia MIT - ve el archivo [LICENSE.md](LICENSE.md) para más detalles.

## 🎮 Créditos

Inspirado en el popular trend de TikTok "Encuentra al Impostor" donde grupos de amigos juegan a descubrir quién no conoce la palabra secreta.

---

**¡Diviértete jugando y que gane el mejor impostor!** 🎭✨