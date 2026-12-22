package org.cloudburstmc.protocol.bedrock.data.definitions;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.util.UUID;

@Getter
@ToString
@EqualsAndHashCode
@AllArgsConstructor
public class DimensionDefinition {
    private final String id;
    private final int maximumHeight;
    private final int minimumHeight;
    private final int generatorType;
    /** @since v975 */
    private final int dimensionType;
    private final UUID packId;
    private final String defaultBiome;
    private final int cloudHeight;
    private final boolean renderClouds;

    public DimensionDefinition(String id, int maximumHeight, int minimumHeight, int generatorType,
                               int dimensionType, UUID packId, String defaultBiome) {
        this(id, maximumHeight, minimumHeight, generatorType, dimensionType, packId, defaultBiome, 0, false);
    }

    public DimensionDefinition(String id, int maximumHeight, int minimumHeight, int generatorType,
                               int dimensionType, UUID packId) {
        this(id, maximumHeight, minimumHeight, generatorType, dimensionType, packId, null);
    }

    public DimensionDefinition(String id, int maximumHeight, int minimumHeight, int generatorType,
                               int dimensionType) {
        this(id, maximumHeight, minimumHeight, generatorType, dimensionType, new UUID(0, 0));
    }

    public DimensionDefinition(String id, int maximumHeight, int minimumHeight, int generatorType) {
        this(id, maximumHeight, minimumHeight, generatorType, 0);
    }

    public String id() { return id; }
    public int maximumHeight() { return maximumHeight; }
    public int minimumHeight() { return minimumHeight; }
    public int generatorType() { return generatorType; }
    public int dimensionType() { return dimensionType; }
    public UUID packId() { return packId; }
    public String defaultBiome() { return defaultBiome; }
    public int cloudHeight() { return cloudHeight; }
    public boolean renderClouds() { return renderClouds; }
}
