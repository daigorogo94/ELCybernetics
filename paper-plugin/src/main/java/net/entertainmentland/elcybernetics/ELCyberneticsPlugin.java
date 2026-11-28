package net.entertainmentland.elcybernetics;
import org.bukkit.plugin.java.JavaPlugin;
public final class ELCyberneticsPlugin extends JavaPlugin {
 @Override public void onEnable() {
  saveDefaultConfig();
  getLogger().info("ELCybernetics scaffold cargado; funciones deshabilitadas.");
  getLogger().warning("No habilites implantes hasta implementar persistencia y firma.");
 }
 @Override public void onDisable() { getLogger().info("ELCybernetics detenido."); }
}