package net.bunten.enderscape.item.component;

import net.bunten.enderscape.Enderscape;
import net.minecraft.resources.ResourceLocation;

import java.util.ArrayList;
import java.util.List;

public class RubbleShieldVariant {

    public static final List<ResourceLocation> VARIANTS = new ArrayList<>();

    public static final ResourceLocation END_STONE = create("end_stone");
    public static final ResourceLocation MIRESTONE = create("mirestone");
    public static final ResourceLocation VERADITE = create("veradite");
    public static final ResourceLocation KURODITE = create("kurodite");

    private static ResourceLocation create(String name) {
        ResourceLocation id = Enderscape.id(name);
        VARIANTS.add(id);
        return id;
    }

    public static int indexOf(ResourceLocation id) {
        return Math.max(0, VARIANTS.indexOf(id));
    }
}
