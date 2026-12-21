package dev.tarclient.mod;

import dev.tarclient.config.SocialCatalog;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.text.Text;
import java.util.ArrayList;

/** Hold the assigned key, point at an emote, then release to play it. */
public final class EmoteWheelScreen extends Screen {
    private final KeyBinding key;
    private int page,selected=-1;
    private boolean closing;
    private double mouseX,mouseY;
    public EmoteWheelScreen(KeyBinding key){super(Text.literal("Emote wheel"));this.key=key;}
    private ArrayList<SocialCatalog.Item> entries(){
        var list=new ArrayList<>(SocialCatalog.EMOTES);
        return new ArrayList<>(list.subList(page*8,Math.min(list.size(),page*8+8)));
    }
    private int pages(){return (SocialCatalog.EMOTES.size()+7)/8;}
    private double radius(){return Math.max(30,Math.min(110,Math.min(width,height)*.30));}
    private void select(double x,double y){
        mouseX=x;mouseY=y;double dx=x-width/2.0,dy=y-height/2.0;
        if(Math.hypot(dx,dy)<radius()*.32){selected=-1;return;}
        double angle=Math.atan2(dx,-dy);if(angle<0)angle+=Math.PI*2;
        int index=(int)Math.floor((angle+Math.PI/8)/(Math.PI/4))%8;
        selected=index<entries().size()?index:-1;
    }
    private void finish(){
        if(closing)return;closing=true;
        var item=selected>=0&&selected<entries().size()?entries().get(selected):null;
        client.setScreen(null);
        if(item!=null&&client.player!=null)SocialRuntime.emote(item.id(),s->{if(client.player!=null)client.player.sendMessage(Text.literal(s),true);});
    }
    @Override public void tick(){
        if(!key.isPressed())finish();
    }
    @Override public boolean keyReleased(KeyInput input){
        if(key.matchesKey(input)){key.setPressed(false);finish();}return true;
    }
    @Override public boolean mouseReleased(Click click){
        if(key.matchesMouse(click)){key.setPressed(false);finish();}return true;
    }
    @Override public void mouseMoved(double x,double y){select(x,y);}
    @Override public boolean mouseScrolled(double x,double y,double horizontal,double vertical){
        if(vertical!=0){page=Math.floorMod(page+(vertical<0?1:-1),pages());select(x,y);}return true;
    }
    @Override public boolean mouseClicked(Click click,boolean doubled){
        if(click.button()==0){select(click.x(),click.y());finish();}return true;
    }
    @Override public boolean keyPressed(KeyInput input){
        if(input.key()==256){closing=true;close();return true;}
        if(input.key()==263||input.key()==262){page=Math.floorMod(page+(input.key()==262?1:-1),pages());select(mouseX,mouseY);return true;}
        return true;
    }
    @Override public boolean shouldPause(){return false;}
    @Override public void render(DrawContext c,int mx,int my,float delta){
        select(mx,my);c.fill(0,0,width,height,0x99000000);
        var items=entries();int cx=width/2,cy=height/2;double r=radius();
        for(int i=0;i<8;i++){
            double a=i*Math.PI/4;int x=cx+(int)(Math.sin(a)*r),y=cy-(int)(Math.cos(a)*r);
            String label=i<items.size()?items.get(i).name():"";
            int w=Math.min(112,Math.max(52,textRenderer.getWidth(label)+14));
            int h=22;x=Math.clamp(x-w/2,0,Math.max(0,width-w));y=Math.clamp(y-h/2,0,Math.max(0,height-h));
            TarButton.rounded(c,x,y,w,h,UiTheme.color(i==selected?0xFFB9F47A:0xFF252E3B));
            c.drawCenteredTextWithShadow(textRenderer,textRenderer.trimToWidth(label,w-6),x+w/2,y+7, i==selected?0xFF101010:0xFFFFFFFF);
        }
        String title=selected<0?"Emotes":items.get(selected).name();
        c.drawCenteredTextWithShadow(textRenderer,title,cx,cy-5,0xFFFFFFFF);
        c.drawCenteredTextWithShadow(textRenderer,"Page "+(page+1)+"/"+pages()+" · Scroll to change · Release to play",cx,Math.min(height-12,cy+(int)r+24),0xFFCCCCCC);
    }
}
