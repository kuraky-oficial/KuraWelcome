package com.kuraky.welcomeK

import com.kuraky.api.KuraAPI
import com.kuraky.commands.v1.SenderType
import org.bukkit.Bukkit
import org.bukkit.ChatColor
import org.bukkit.entity.Player
import org.bukkit.event.entity.PlayerDeathEvent
import org.bukkit.event.player.PlayerJoinEvent
import org.bukkit.event.player.PlayerQuitEvent
import org.bukkit.plugin.java.JavaPlugin

class KuraWelcome : JavaPlugin() {
    val prefix = "&8[&cKura&bWelcome&8]"


    override fun onEnable() {


        saveDefaultConfig()

        Bukkit.getConsoleSender().sendMessage(ChatColor.translateAlternateColorCodes('&', "\n${prefix} &aIniciado Correctamente\nVersion: &b${description.version}"))

        KuraAPI.events.v1.listen<PlayerJoinEvent> { event ->
            if (config.getBoolean("mensaje.join-enable")) {
                val textoOriginal = config.getString("mensaje.join") ?: ""
                val textoConNombre = textoOriginal.replace("%jugador%", event.player.name)
                event.joinMessage = ChatColor.translateAlternateColorCodes('&', textoConNombre)
            } else {
                event.joinMessage = ""
            }
        }

        // EVENTO QUIT
        KuraAPI.events.v1.listen<PlayerQuitEvent> { event ->
            if (config.getBoolean("mensaje.quit-enable")) {
                val textoOriginal = config.getString("mensaje.quit") ?: ""
                val textoConNombre = textoOriginal.replace("%jugador%", event.player.name)
                event.quitMessage = ChatColor.translateAlternateColorCodes('&', textoConNombre)
            } else {
                event.quitMessage = ""
            }
        }

        // EVENTO DEATH
        KuraAPI.events.v1.listen<PlayerDeathEvent> { event ->
            if (config.getBoolean("mensaje.death-enable")) {
                val textoOriginal = config.getString("mensaje.death") ?: ""
                val textoConNombre = textoOriginal.replace("%jugador%", event.entity.name)
                event.deathMessage = ChatColor.translateAlternateColorCodes('&', textoConNombre)
            } else {
                event.deathMessage = ""
            }
        }

        KuraAPI.commands.v1.command("wkreload", "KuraWelcome.reload", SenderType.BOTH) { sender, _ ->
            reloadConfig()

            val mensajeExito = ChatColor.translateAlternateColorCodes('&', "${prefix} &aSe recargó correctamente!")

            if (sender is Player) {
                sender.sendMessage(mensajeExito)
            } else {
                sender.sendMessage(mensajeExito)
            }
        }


    }

    override fun onDisable() {
        Bukkit.getConsoleSender().sendMessage(ChatColor.translateAlternateColorCodes('&', "\n${prefix} &cSe Deshabilitó Correctamente\n&aVersion: &b${description.version}"))
    }
}
