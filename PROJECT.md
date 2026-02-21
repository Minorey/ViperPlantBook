# 🐍 ViperPlantBook

Sistema multiplataforma (Android + Web) para gestión y análisis de scrims en equipos amateur de Valorant.

---

## 🎯 Objetivo MVP (Fase 1)

Validar que equipos pequeños usen la app para:

- Crear equipo
- Agregar jugadores
- Registrar scrims manualmente
- Ver winrate y historial

Sin integración Riot API en esta fase.

---

## 🧱 Stack Tecnológico

- Kotlin Multiplatform
- Compose Multiplatform (Android + Web)
- Shared domain logic
- Firebase (fase posterior)
- Manual-first data entry

---

## 🏗 Arquitectura

/shared
- domain
- data
- ui-state

/androidApp
- UI Android

/webApp
- UI Web (Compose)

---

## 🚀 Roadmap

### Fase 1 – Base funcional
- [ ] Crear modelos (Team, Player, Scrim)
- [ ] Implementar repositorios en memoria
- [ ] Pantalla crear equipo
- [ ] Pantalla agregar jugador
- [ ] Pantalla registrar scrim
- [ ] Lista de scrims
- [ ] Cálculo de winrate

### Fase 2 – Persistencia
- [ ] Conectar Firestore
- [ ] Cache local
- [ ] Autenticación

### Fase 3 – Importar match
- [ ] Backend proxy Riot
- [ ] Importación por Match ID

---

## 💰 Monetización futura

- Límite de equipos en versión free
- Estadísticas avanzadas
- Análisis automático

---

## 🎮 Filosofía del producto

Manual-first.
Valor inmediato.
Disciplina competitiva.
Estética gamer profesional.