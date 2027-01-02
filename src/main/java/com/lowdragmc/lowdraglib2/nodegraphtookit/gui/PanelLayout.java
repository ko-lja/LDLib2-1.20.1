package com.lowdragmc.lowdraglib2.nodegraphtookit.gui;

import com.lowdragmc.lowdraglib2.compat.codec.LDCodecs;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import java.util.List;

/**
 * One {@link GraphPanel} as it was left: where it is, what is in it and how large somebody made it.
 *
 * @param x        of a floating panel; the corner says it for the others
 * @param width    0 while nobody has given the panel a size of its own
 * @param tools    the {@link IGraphTool#getToolId() ids}, in the order of the tabs
 * @param selected index into {@code tools}
 */
public record PanelLayout(DockSlot slot, float x, float y, float width, float height, boolean collapsed, List<String> tools, int selected) {
    private static final Codec<DockSlot> SLOT = Codec.STRING.xmap(name -> {
        for (var slot : DockSlot.values()) {
            if (slot.name().equals(name)) return slot;
        }
        return DockSlot.CENTER;
    }, Enum::name);

    public static final Codec<PanelLayout> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            SLOT.fieldOf("slot").forGetter(PanelLayout::slot),
            LDCodecs.optionalFieldOf(Codec.FLOAT, "x", 0f).forGetter(PanelLayout::x),
            LDCodecs.optionalFieldOf(Codec.FLOAT, "y", 0f).forGetter(PanelLayout::y),
            LDCodecs.optionalFieldOf(Codec.FLOAT, "width", 0f).forGetter(PanelLayout::width),
            LDCodecs.optionalFieldOf(Codec.FLOAT, "height", 0f).forGetter(PanelLayout::height),
            LDCodecs.optionalFieldOf(Codec.BOOL, "collapsed", false).forGetter(PanelLayout::collapsed),
            Codec.STRING.listOf().fieldOf("tools").forGetter(PanelLayout::tools),
            LDCodecs.optionalFieldOf(Codec.INT, "selected", 0).forGetter(PanelLayout::selected)
    ).apply(instance, PanelLayout::new));

    public PanelLayout {
        tools = List.copyOf(tools);
    }
}
