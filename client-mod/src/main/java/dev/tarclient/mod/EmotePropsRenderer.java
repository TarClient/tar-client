package dev.tarclient.mod;
import dev.tarclient.config.EmotePose;
import net.minecraft.client.model.*;
import net.minecraft.client.render.*;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.RotationAxis;

/** Local cosmetic geometry; no entities, collision boxes or inventory items are created. */
final class EmotePropsRenderer {
    private static final Identifier WHITE=Identifier.of("tarclient","textures/cosmetics/white.png");
    private static final RenderLayer SOLID=RenderLayers.entityCutoutNoCull(WHITE),TRANSLUCENT=RenderLayers.entityTranslucent(WHITE);
    private static final ModelPart CUBE=part(ModelPartBuilder.create().uv(0,0).cuboid(0,0,0,1,1,1));
    private static final ModelPart BUBBLE=bubble();
    private static ModelPart part(ModelPartBuilder shape){var data=new ModelData();data.getRoot().addChild("shape",shape,ModelTransform.NONE);return TexturedModelData.of(data,1,1).createModel();}
    private static ModelPart bubble(){
        var shape=ModelPartBuilder.create().uv(0,0);
        // Thin columns approximate a sphere instead of a flat billboard; built once.
        for(int y=0;y<16;y++)for(int z=0;z<16;z++){
            float cy=-1+(y+.5f)/8,cz=-1+(z+.5f)/8,r=1-cy*cy-cz*cz;
            if(r>0){float x=(float)Math.sqrt(r);shape.cuboid(-x,cy-.0625f,cz-.0625f,2*x,.125f,.125f);}
        }
        return part(shape);
    }
    private static void box(MatrixStack m,OrderedRenderCommandQueue q,int light,int color,float x,float y,float z,float w,float h,float d){
        m.push();m.translate(x/16f,y/16f,z/16f);m.scale(w,h,d);
        q.submitModelPart(CUBE,m,SOLID,light,OverlayTexture.DEFAULT_UV,null,color,null);m.pop();
    }
    static void render(MatrixStack m,OrderedRenderCommandQueue q,int light,PlayerEntityModel model,EmotePose pose){
        if(pose.dog>0){dog(m,q,light,pose.seconds);return;}
        if(pose.bed>0)bed(m,q,light);
        if(pose.pizza>0){m.push();model.rightArm.applyTransform(m);m.translate(0,10/16f,-2/16f);m.multiply(RotationAxis.POSITIVE_X.rotation(-.4f));pizza(m,q,light);m.pop();}
        if(pose.block>0){m.push();model.leftArm.applyTransform(m);shield(m,q,light);m.pop();}
        if(pose.bubble>0){
            m.push();model.head.applyTransform(m);float radius=.3f+pose.bubble*3.2f;
            m.translate(0,-1.7f/16f,(-4.1f-radius)/16f);m.scale(radius,radius,radius);
            q.submitModelPart(BUBBLE,m,TRANSLUCENT,light,OverlayTexture.DEFAULT_UV,null,0xDDF19CC8,null);
            box(m,q,light,0xFFFFDDEF,-.45f,-.55f,-.91f,.23f,.32f,.05f);m.pop();
        }
    }
    private static void dog(MatrixStack m,OrderedRenderCommandQueue q,int light,float t){
        int fur=0xFFAB784C,dark=0xFF68452E,cream=0xFFE5C99C;
        box(m,q,light,fur,-4,11,-6,8,7,13);box(m,q,light,cream,-3,15,-6.1f,6,2,9);
        for(int side:new int[]{-1,1})for(int end:new int[]{-1,1}){
            m.push();m.translate(side*2.7f/16,17/16f,end*4.5f/16);m.multiply(RotationAxis.POSITIVE_X.rotation((float)Math.sin(t*4+side*end)*.12f));
            box(m,q,light,fur,-1.2f,0,-1.2f,2.4f,5.5f,2.4f);box(m,q,light,cream,-1.35f,5,-1.65f,2.7f,1.5f,3.1f);m.pop();
        }
        m.push();m.translate(0,10/16f,-6/16f);m.multiply(RotationAxis.POSITIVE_Z.rotation((float)Math.sin(t*1.7)*.09f));
        box(m,q,light,fur,-3.5f,-3,-6,7,6,6);box(m,q,light,cream,-2.3f,.2f,-8.6f,4.6f,2.7f,3.2f);
        box(m,q,light,0xFF211D20,-1.25f,.05f,-8.85f,2.5f,1.3f,.5f);
        for(int side:new int[]{-1,1}){
            box(m,q,light,0xFFFFF5E8,side*2.1f-.7f,-1.9f,-6.06f,1.4f,1.4f,.12f);
            box(m,q,light,0xFF211D20,side*2.1f-.33f,-1.65f,-6.15f,.66f,.95f,.15f);
            m.push();m.translate(side*3/16f,-2.5f/16f,-3/16f);m.multiply(RotationAxis.POSITIVE_Z.rotation(side*(.25f+(float)Math.sin(t*3)*.05f)));
            box(m,q,light,dark,-1,0,-1.3f,2,5.5f,2.5f);m.pop();
        }
        box(m,q,light,0xFFE68B93,-.6f,2.8f,-8.2f,1.2f,.25f+(float)(Math.sin(t*4)+1)*.15f,1.1f);m.pop();
        box(m,q,light,0xFFE78336,-4.1f,11,-5.5f,8.2f,1.3f,1.2f);box(m,q,light,0xFFFFD36D,-.6f,12.2f,-6.1f,1.2f,1.3f,.35f);
        m.push();m.translate(0,12.5f/16f,6/16f);m.multiply(RotationAxis.POSITIVE_Y.rotation((float)Math.sin(t*8)*.6f));m.multiply(RotationAxis.POSITIVE_X.rotation(.5f));
        box(m,q,light,fur,-1,-1,0,2,2,5);box(m,q,light,cream,-.8f,-.8f,4.5f,1.6f,1.6f,2.4f);m.pop();
    }
    private static void bed(MatrixStack m,OrderedRenderCommandQueue q,int light){
        // The sleeping pose turns local -Z downward, so the bed lies beneath the player.
        box(m,q,light,0xFF63442F,-7,-10,-5,14,36,1.5f);
        box(m,q,light,0xFFEEE7DC,-6.5f,-9.5f,-3.5f,13,35,1.2f);
        box(m,q,light,0xFFF9F6EE,-5.5f,-8.5f,-2.3f,11,7,1.3f);
        box(m,q,light,0xFFBE4E34,-6.5f,-.5f,-2.3f,13,26,1.1f);
        box(m,q,light,0xFFE99057,-6.6f,-.5f,-1.2f,13.2f,2,.2f);
        for(int side:new int[]{-1,1})for(int end:new int[]{-9,23})box(m,q,light,0xFF453021,side*5.5f-1,end,-8,2,2,3.5f);
        box(m,q,light,0xFF80563B,-7,-10.5f,-5,14,1.5f,7);
    }
    private static void pizza(MatrixStack m,OrderedRenderCommandQueue q,int light){
        // Tapered slice with crust, tomato edge, cheese and pepperoni.
        for(int i=0;i<10;i++){float w=5.5f*(1-i/10f),z=-i*.5f;
            box(m,q,light,0xFFC88339,-w/2,0,z,w,.6f,.6f);
            box(m,q,light,0xFFD05232,-w/2,-.12f,z,w,.15f,.6f);
            box(m,q,light,0xFFFFD673,-w*.46f,-.28f,z,w*.92f,.18f,.6f);
        }
        box(m,q,light,0xFFE9AA54,-2.9f,-.45f,.2f,5.8f,1,.7f);
        for(float[] p:new float[][]{{-1,-.7f},{1,-.9f},{0,-2.4f}})box(m,q,light,0xFFA93D32,p[0]-.4f,-.38f,p[1],.8f,.12f,.7f);
    }
    private static void shield(MatrixStack m,OrderedRenderCommandQueue q,int light){
        box(m,q,light,0xFF424958,-4,1,-3.8f,8,11,.8f);box(m,q,light,0xFF95643E,-3.3f,1.7f,-4,6.6f,9.6f,.4f);
        box(m,q,light,0xFFE78336,-.6f,1.8f,-4.5f,1.2f,9.4f,.5f);box(m,q,light,0xFFE78336,-3.2f,4.4f,-4.5f,6.4f,1.2f,.5f);
        box(m,q,light,0xFFBDC2CF,-.8f,5,-4.7f,1.6f,1.6f,.5f);
    }
}
