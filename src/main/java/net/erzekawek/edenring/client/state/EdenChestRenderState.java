package net.erzekawek.edenring.client.state;

import net.minecraft.resources.Identifier;
import org.jspecify.annotations.Nullable;

public interface EdenChestRenderState {
    @Nullable Identifier edenring$getTexture();

    void edenring$setTexture(@Nullable Identifier texture);
}
