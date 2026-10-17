package dev.tarclient.mod.mixin;
import dev.tarclient.mod.SocialRuntime;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.client.render.entity.state.BipedEntityRenderState;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.model.ModelPart;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
@Mixin(BipedEntityModel.class)
public class EmoteModelMixin {
    @Unique private boolean tar$dogHidden;
    @Unique private boolean[] tar$visibility;
    @Inject(method="setAngles(Lnet/minecraft/client/render/entity/state/BipedEntityRenderState;)V",at=@At("HEAD"))
    private void tar$restore(BipedEntityRenderState input,CallbackInfo ci){
        if(!tar$dogHidden)return;
        var m=(BipedEntityModel<?>)(Object)this;var parts=new ModelPart[]{m.head,m.body,m.leftArm,m.rightArm,m.leftLeg,m.rightLeg};
        for(int i=0;i<parts.length;i++){
            // PlayerEntityModel sets spectator visibility before calling this base method.
            parts[i].visible=i>0&&m instanceof net.minecraft.client.render.entity.model.PlayerEntityModel&&input instanceof PlayerEntityRenderState player
                ?!player.spectator:tar$visibility[i];
        }
        tar$dogHidden=false;
    }
    @Inject(method="setAngles(Lnet/minecraft/client/render/entity/state/BipedEntityRenderState;)V",at=@At("TAIL"))
    private void tar$emote(BipedEntityRenderState input,CallbackInfo ci){
        if(!(input instanceof PlayerEntityRenderState state))return;
        var p=SocialRuntime.pose(state);if(p==null)return;var m=(BipedEntityModel<?>)(Object)this;
        m.head.pitch=p.head;m.head.yaw=0;m.head.roll=p.headRoll;m.body.pitch=p.body;m.body.yaw=0;m.body.roll=0;
        tar$angles(m.leftArm,p.leftArm,p.leftYaw,p.leftRoll);tar$angles(m.rightArm,p.rightArm,p.rightYaw,p.rightRoll);
        tar$angles(m.leftLeg,p.leftLeg,0,p.leftLegRoll);tar$angles(m.rightLeg,p.rightLeg,0,p.rightLegRoll);
        if(p.dog>0){
            var parts=new ModelPart[]{m.head,m.body,m.leftArm,m.rightArm,m.leftLeg,m.rightLeg};tar$visibility=new boolean[parts.length];
            for(int i=0;i<parts.length;i++){tar$visibility[i]=parts[i].visible;parts[i].visible=false;}tar$dogHidden=true;
        }
        // 1.21.11 overlay parts are children and inherit their parent's pose.
    }
    private static void tar$angles(ModelPart part,float pitch,float yaw,float roll){part.pitch=pitch;part.yaw=yaw;part.roll=roll;}
}
