package dev.minorey.viperplantbook

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform