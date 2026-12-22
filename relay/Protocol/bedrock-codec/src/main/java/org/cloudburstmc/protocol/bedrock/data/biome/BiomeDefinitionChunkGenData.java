package org.cloudburstmc.protocol.bedrock.data.biome;

import lombok.AllArgsConstructor;
import lombok.Value;
import org.checkerframework.checker.nullness.qual.Nullable;

import java.util.List;

@Value
@AllArgsConstructor
public class BiomeDefinitionChunkGenData {
    @Nullable
    BiomeClimateData climate;
    @Nullable
    List<BiomeConsolidatedFeatureData> consolidatedFeatures;
    @Nullable
    BiomeMountainParamsData mountainParams;
    @Nullable
    BiomeSurfaceMaterialAdjustmentData surfaceMaterialAdjustment;
    @Nullable
    BiomeSurfaceMaterialData surfaceMaterial;
    /**
     * @since v844
     */
    boolean hasDefaultOverworldSurface;
    boolean hasSwampSurface;
    boolean hasFrozenOceanSurface;
    boolean hasTheEndSurface;
    @Nullable
    BiomeMesaSurfaceData mesaSurface;
    @Nullable
    BiomeCappedSurfaceData cappedSurface;
    @Nullable
    BiomeOverworldGenRulesData overworldGenRules;
    @Nullable
    BiomeMultinoiseGenRulesData multinoiseGenRules;
    @Nullable
    BiomeLegacyWorldGenRulesData legacyWorldGenRules;
    /**
     * @since v859
     */
    @Nullable
    BiomeReplacementData biomeReplacementData;
    @Nullable
    Number villageType;
    @Nullable
    List<BiomeReplacementData> replacementBiomes;
    @Nullable
    BiomeSurfaceBuilderData surfaceBuilderData;
    @Nullable
    BiomeSurfaceBuilderData subSurfaceBuilderData;

    public BiomeDefinitionChunkGenData(@Nullable BiomeClimateData climate,
                                       @Nullable List<BiomeConsolidatedFeatureData> consolidatedFeatures,
                                       @Nullable BiomeMountainParamsData mountainParams,
                                       @Nullable BiomeSurfaceMaterialAdjustmentData surfaceMaterialAdjustment,
                                       @Nullable BiomeSurfaceMaterialData surfaceMaterial,
                                       boolean hasDefaultOverworldSurface, boolean hasSwampSurface,
                                       boolean hasFrozenOceanSurface, boolean hasTheEndSurface,
                                       @Nullable BiomeMesaSurfaceData mesaSurface,
                                       @Nullable BiomeCappedSurfaceData cappedSurface,
                                       @Nullable BiomeOverworldGenRulesData overworldGenRules,
                                       @Nullable BiomeMultinoiseGenRulesData multinoiseGenRules,
                                       @Nullable BiomeLegacyWorldGenRulesData legacyWorldGenRules,
                                       @Nullable BiomeReplacementData biomeReplacementData,
                                       @Nullable Number villageType) {
        this(climate, consolidatedFeatures, mountainParams, surfaceMaterialAdjustment, surfaceMaterial,
                hasDefaultOverworldSurface, hasSwampSurface, hasFrozenOceanSurface, hasTheEndSurface,
                mesaSurface, cappedSurface, overworldGenRules, multinoiseGenRules, legacyWorldGenRules,
                biomeReplacementData, villageType, null, null, null);
    }

    public BiomeDefinitionChunkGenData(@Nullable BiomeClimateData climate,
                                       @Nullable List<BiomeConsolidatedFeatureData> consolidatedFeatures,
                                       @Nullable BiomeMountainParamsData mountainParams,
                                       @Nullable BiomeSurfaceMaterialAdjustmentData surfaceMaterialAdjustment,
                                       @Nullable BiomeSurfaceMaterialData surfaceMaterial,
                                       boolean hasDefaultOverworldSurface, boolean hasSwampSurface,
                                       boolean hasFrozenOceanSurface, boolean hasTheEndSurface,
                                       @Nullable BiomeMesaSurfaceData mesaSurface,
                                       @Nullable BiomeCappedSurfaceData cappedSurface,
                                       @Nullable BiomeOverworldGenRulesData overworldGenRules,
                                       @Nullable BiomeMultinoiseGenRulesData multinoiseGenRules,
                                       @Nullable BiomeLegacyWorldGenRulesData legacyWorldGenRules,
                                       @Nullable BiomeReplacementData biomeReplacementData) {
        this(climate, consolidatedFeatures, mountainParams, surfaceMaterialAdjustment, surfaceMaterial,
                hasDefaultOverworldSurface, hasSwampSurface, hasFrozenOceanSurface, hasTheEndSurface,
                mesaSurface, cappedSurface, overworldGenRules, multinoiseGenRules, legacyWorldGenRules,
                biomeReplacementData, null);
    }

    public BiomeClimateData climate() { return climate; }
    public List<BiomeConsolidatedFeatureData> consolidatedFeatures() { return consolidatedFeatures; }
    public BiomeMountainParamsData mountainParams() { return mountainParams; }
    public BiomeSurfaceMaterialAdjustmentData surfaceMaterialAdjustment() { return surfaceMaterialAdjustment; }
    public BiomeSurfaceMaterialData surfaceMaterial() { return surfaceMaterial; }
    public boolean hasDefaultOverworldSurface() { return hasDefaultOverworldSurface; }
    public boolean hasSwampSurface() { return hasSwampSurface; }
    public boolean hasFrozenOceanSurface() { return hasFrozenOceanSurface; }
    public boolean hasTheEndSurface() { return hasTheEndSurface; }
    public BiomeMesaSurfaceData mesaSurface() { return mesaSurface; }
    public BiomeCappedSurfaceData cappedSurface() { return cappedSurface; }
    public BiomeOverworldGenRulesData overworldGenRules() { return overworldGenRules; }
    public BiomeMultinoiseGenRulesData multinoiseGenRules() { return multinoiseGenRules; }
    public BiomeLegacyWorldGenRulesData legacyWorldGenRules() { return legacyWorldGenRules; }
    public BiomeReplacementData biomeReplacementData() { return biomeReplacementData; }
    public Number villageType() { return villageType; }
    public List<BiomeReplacementData> replacementBiomes() { return replacementBiomes; }
    public BiomeSurfaceBuilderData surfaceBuilderData() { return surfaceBuilderData; }
    public BiomeSurfaceBuilderData subSurfaceBuilderData() { return subSurfaceBuilderData; }
}
