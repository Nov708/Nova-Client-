package org.cloudburstmc.protocol.bedrock.data.inventory;

import lombok.Value;

import java.util.List;

@Value
public class EnchantOptionData {
    private final int cost;
    private final int primarySlot;
    private final List<EnchantData> enchants0;
    private final List<EnchantData> enchants1;
    private final List<EnchantData> enchants2;
    private final String enchantName;
    private final int enchantNetId;

    public int cost() { return cost; }
    public int primarySlot() { return primarySlot; }
    public List<EnchantData> enchants0() { return enchants0; }
    public List<EnchantData> enchants1() { return enchants1; }
    public List<EnchantData> enchants2() { return enchants2; }
    public String enchantName() { return enchantName; }
    public int enchantNetId() { return enchantNetId; }
}
