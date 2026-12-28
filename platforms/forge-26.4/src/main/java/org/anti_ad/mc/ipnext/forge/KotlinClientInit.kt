/*
 * Inventory Profiles Next
 *
 *   Copyright (c) 2022 Plamen K. Kosseff <p.kosseff@gmail.com>
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Affero General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU Affero General Public License for more details.
 *
 * You should have received a copy of the GNU Affero General Public License
 *     along with this program.  If not, see <https://www.gnu.org/licenses/>.
 */

package org.anti_ad.mc.ipnext.forge

import net.minecraft.client.Minecraft
import net.minecraft.client.gui.screens.Screen
import net.minecraftforge.eventbus.api.bus.BusGroup
import net.minecraftforge.fml.IExtensionPoint
import net.minecraftforge.client.ConfigScreenHandler
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext
import org.anti_ad.mc.common.gui.screen.ConfigScreenBase
import org.anti_ad.mc.ipnext.config.ConfigScreenSettings
import org.anti_ad.mc.ipnext.init as inventoryProfilesInit
import java.lang.invoke.MethodHandles

class KotlinClientInit(val context: FMLJavaModLoadingContext): Runnable {

    override fun run() {

        context.registerExtensionPoint(IExtensionPoint.DisplayTest::class.java) {
            IExtensionPoint.DisplayTest({ context.container.modInfo.version.toString() }) {
                    _: String?, _: Boolean? -> true
            }
        }

        BusGroup.DEFAULT.register(MethodHandles.lookup(), ForgeEventHandler())

        context.registerExtensionPoint(ConfigScreenHandler.ConfigScreenFactory::class.java) {
            ConfigScreenHandler.ConfigScreenFactory { _: Minecraft?, p: Screen? ->
                ConfigScreenBase(ConfigScreenSettings).apply {
                    parent = p
                    dumpWidgetTree()
                }
            }
        }
        inventoryProfilesInit()
    }
}
