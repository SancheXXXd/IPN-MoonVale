/*
 * Inventory Profiles Next
 *
 *   Copyright (c) 2023 Plamen K. Kosseff <p.kosseff@gmail.com>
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

package org.anti_ad.mc.ipnext.event.villagers

import net.minecraft.client.gui.screens.inventory.MerchantScreen
import org.anti_ad.mc.alias.client.gui.screen.ingame.`(indexStartOffset)`
import org.anti_ad.mc.alias.client.gui.screen.ingame.`(offers)`

import org.anti_ad.mc.alias.client.gui.widget.`(isHovered)`
import org.anti_ad.mc.ipnext.Log

val MerchantScreen.hoveredIndex: Int?
    get() {
        Log.trace("offers: ${this.`(offers)`}")
        return this.`(offers)`.indexOfFirst { offer ->
            Log.trace("index: ${offer.`(isHovered)`}")
            offer.`(isHovered)`
        }.takeIf { it >= 0 }?.let { buttonIndex ->
            buttonIndex + this.`(indexStartOffset)`
        }
    }

