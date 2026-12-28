/*
 * Inventory Profiles Next
 *
 *   Copyright (c) 2026 Plamen K. Kosseff <p.kosseff@gmail.com>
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

package org.anti_ad.mc.ipnext.compat

import dev.isxander.controlify.api.ControlifyEntrypoint
import dev.isxander.controlify.api.screenop.ScreenBehaviour
import dev.isxander.controlify.api.screenop.ScreenBehaviourFactory
import dev.isxander.controlify.api.screenop.ScreenBehaviourRegistry
import dev.isxander.controlify.api.screenop.ScreenContext
import dev.isxander.controlify.api.screenop.ScreenopEvents
import dev.isxander.controlify.api.screenop.SnapPoint
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen
import org.anti_ad.mc.ipnext.gui.inject.ContainerScreenEventHandler
import java.util.function.Consumer

/**
 * Adds the IPN buttons as snap points for the Controlify virtual mouse (Controlify 4 and later).
 *
 * Controlify loads this class through ServiceLoader, see META-INF/services/dev.isxander.controlify.api.ControlifyEntrypoint.
 * When Controlify is not installed, nothing loads it.
 */
class IPNControlifyEntrypoint : ControlifyEntrypoint {

    override fun onControlifyInitialize() {
        ScreenopEvents.REGISTER_SCREEN_BEHAVIOURS.subscribeForever { registry: ScreenBehaviourRegistry ->
            registry.register(AbstractContainerScreen::class.java, ScreenBehaviourFactory<AbstractContainerScreen<*>> { screenContext ->
                object: ScreenBehaviour {

                    lateinit var screen: ScreenContext<*>

                    override fun collectSnapPoints(output: Consumer<SnapPoint>,
                                                   next: Runnable) {
                        next.run()
                        ContainerScreenEventHandler.getWidgetPoints().forEach { rect ->
                            output.accept(SnapPoint(rect.x + rect.width / 2,
                                                    rect.y + rect.height / 2,
                                                    8))
                        }
                    }
                }.apply {
                    screen = screenContext
                }
            })
        }
    }
}
