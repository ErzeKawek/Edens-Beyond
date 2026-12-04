package net.erzekawek.edenring.mixin;


import net.erzekawek.edenring.client.state.EdenChestRenderState;
import net.minecraft.client.renderer.blockentity.state.ChestRenderState;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(ChestRenderState.class)
public class ChestRenderStateMixin implements EdenChestRenderState {
    @Unique
    private Identifier edenring$texture;

    @Override
    public @Nullable Identifier edenring$getTexture() {
        return this.edenring$texture;
    }

    @Override
    public void edenring$setTexture(@Nullable Identifier texture) {
        this.edenring$texture = texture;
    }
}
