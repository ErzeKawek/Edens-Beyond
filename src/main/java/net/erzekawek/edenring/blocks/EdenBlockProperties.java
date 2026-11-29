package net.erzekawek.edenring.blocks;

import net.minecraft.util.StringRepresentable;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;

public class EdenBlockProperties extends BlockStateProperties {

    public static final EnumProperty<EdenPortalState> EDEN_PORTAL = EnumProperty.create("shape", EdenPortalState.class);
    public static final BooleanProperty NATURAL = BooleanProperty.create("natural");
    public static final BooleanProperty[] DIRECTIONS = new BooleanProperty[] {
            BlockStateProperties.DOWN,
            BlockStateProperties.UP,
            BlockStateProperties.NORTH,
            BlockStateProperties.SOUTH,
            BlockStateProperties.WEST,
            BlockStateProperties.EAST
    };
    public static final BooleanProperty[] DIRECTIONS_HORIZONTAL = new BooleanProperty[] {
            BlockStateProperties.NORTH,
            BlockStateProperties.EAST,
            BlockStateProperties.SOUTH,
            BlockStateProperties.WEST
    };

    public enum EdenPortalState implements StringRepresentable {
        PILLAR_TOP("pillar_top"),
        PILLAR_BOTTOM("pillar_bottom"),
        CENTER_NW("center_nw"),
        CENTER_N("center_n"),
        CENTER_NE("center_ne"),
        CENTER_W("center_w"),
        CENTER_MIDDLE("center_middle"),
        CENTER_E("center_e"),
        CENTER_SW("center_sw"),
        CENTER_S("center_s"),
        CENTER_SE("center_se");

        private final String name;

        EdenPortalState(String name) {
            this.name = name;
        }

        @Override
        public String getSerializedName() {
            return this.name;
        }

        @Override
        public String toString() {
            return this.name;
        }
    }
}
