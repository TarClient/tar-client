package dev.tarclient.mod.mixin;
import dev.tarclient.mod.SocialRuntime;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.RotationAxis;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
@Mixin(PlayerEntityRenderer.class)
public class EmoteTransformMixin {
    @Inject(method="setupTransforms(Lnet/minecraft/client/render/entity/state/PlayerEntityRenderState;Lnet/minecraft/client/util/math/MatrixStack;FF)V",at=@At("TAIL"))
    private void tar$pose(PlayerEntityRenderState state,MatrixStack matrices,float bodyYaw,float scale,CallbackInfo ci){
        var p=SocialRuntime.pose(state);if(p==null)return;
        // Render-state copies only: equipment in the player's actual inventory is untouched.
        if(p.dog>0||p.pizza>0||p.block>0||p.bubble>0){state.rightHandItemState.clear();state.leftHandItemState.clear();state.spyglassState.clear();}
        if(p.dog>0){
            state.equippedHeadStack=state.equippedChestStack=state.equippedLegsStack=state.equippedFeetStack=net.minecraft.item.ItemStack.EMPTY;
            state.headItemRenderState.clear();state.wearingSkullType=null;state.wearingSkullProfile=null;
            state.capeVisible=false;state.extraEars=false;state.leftShoulderParrotVariant=null;state.rightShoulderParrotVariant=null;
        }
        matrices.translate(0,p.lift+p.pivot,p.lean);matrices.multiply(RotationAxis.POSITIVE_Y.rotation(p.turn));matrices.multiply(RotationAxis.POSITIVE_X.rotation(p.tilt));matrices.multiply(RotationAxis.POSITIVE_Z.rotation(p.roll));matrices.translate(0,-p.pivot,0);
    }
}
