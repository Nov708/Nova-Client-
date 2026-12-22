package com.radiantbyte.novaclient.game.module.combat

import com.radiantbyte.novaclient.game.InterceptablePacket
import com.radiantbyte.novaclient.game.Module
import com.radiantbyte.novaclient.game.ModuleCategory
import com.radiantbyte.novaclient.game.inventory.PlayerInventory
import org.cloudburstmc.protocol.bedrock.data.inventory.ItemData
import org.cloudburstmc.protocol.bedrock.packet.PlayerAuthInputPacket

/**
 * Automatically keeps a Totem of Undying in the off-hand.
 * Re-equips a new totem right after one is used up.
 */
class AutoTotemModule : Module("auto_totem", ModuleCategory.Combat) {

    private val delay by intValue("delay_ms", 150, 0..1000)
    private val healthThreshold by floatValue("health_threshold", 0f, 0f..20f)
    private val hotbarOnly by boolValue("hotbar_only", false)
    private val closeContainerCheck by boolValue("skip_in_container", true)

    private var lastSwapTime = 0L

    override fun beforePacketBound(interceptablePacket: InterceptablePacket) {
        if (!isEnabled) return
        if (interceptablePacket.packet !is PlayerAuthInputPacket) return

        val player = session.localPlayer
        val inventory = player.inventory

        if (closeContainerCheck && player.openContainer != null) return
        if (isTotem(inventory.offhand)) return

        // health threshold: 0 = always keep totem equipped
        if (healthThreshold > 0f) {
            val health = player.attributes["minecraft:health"]?.value ?: Float.MAX_VALUE
            if (health > healthThreshold) return
        }

        val now = System.currentTimeMillis()
        if (now - lastSwapTime < delay) return

        val range = if (hotbarOnly) 0 until 9 else 0 until 36
        val slot = inventory.searchForItem(range) { isTotem(it) } ?: return

        lastSwapTime = now
        inventory.moveItem(slot, PlayerInventory.SLOT_OFFHAND, inventory, session)
    }

    private fun isTotem(item: ItemData): Boolean {
        return item != ItemData.AIR &&
                item.count > 0 &&
                item.definition?.identifier == "minecraft:totem_of_undying"
    }

    override fun onDisabled() {
        super.onDisabled()
        lastSwapTime = 0L
    }
}
