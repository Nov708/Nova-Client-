package org.cloudburstmc.protocol.bedrock.data.inventory.transaction;

import lombok.AllArgsConstructor;
import lombok.Value;
import org.cloudburstmc.protocol.bedrock.data.inventory.ItemData;

@Value
@AllArgsConstructor
public class InventoryActionData {
    private final InventorySource source;
    private final int slot;
    private final ItemData fromItem;
    private final ItemData toItem;
    private final int stackNetworkId;

    public InventoryActionData(InventorySource source, int slot, ItemData fromItem, ItemData toItem) {
        this(source, slot, fromItem, toItem, 0);
    }

    public InventorySource source() { return source; }

    public int slot() { return slot; }

    public ItemData fromItem() { return fromItem; }

    public ItemData toItem() { return toItem; }

    public int stackNetworkId() { return stackNetworkId; }

    public InventoryActionData reverse() {
        return new InventoryActionData(source, slot, toItem, fromItem, stackNetworkId);
    }
}
