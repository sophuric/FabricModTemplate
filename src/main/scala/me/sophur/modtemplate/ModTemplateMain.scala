package me.sophur.modtemplate

import net.fabricmc.api.ModInitializer
import net.fabricmc.loader.api.FabricLoader
import net.minecraft.resources.Identifier
import org.slf4j.{ Logger, LoggerFactory }

import java.nio.file.Path

object ModTemplateMain extends ModInitializer {
    val ModId: String = "ModTemplate";
    val ModIdLower: String = "modtemplate";
    lazy val logger: Logger = LoggerFactory.getLogger(ModId);

    override def onInitialize(): Unit = {

    }

    def identifier(name: String): Identifier = Identifier.fromNamespaceAndPath(ModIdLower, name)

    @throws[RuntimeException]
    def modDirectory(): Path = {
        val directory = FabricLoader.getInstance.getConfigDir.resolve(ModId)
        directory.toFile.mkdirs()
        directory
    }
}
