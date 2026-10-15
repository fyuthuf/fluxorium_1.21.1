package org.fluxorium.impl.tags;

import org.fluxorium.impl.Fluxorium;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.material.Fluid;

public class FluxoriumTags {
    public static final TagKey<Fluid> RENDERS_WITH_VANILLA = TagKey.create(Registries.FLUID, ResourceLocation.fromNamespaceAndPath(Fluxorium.MODID, "is_vanilla_rendered_fluid"));
}
