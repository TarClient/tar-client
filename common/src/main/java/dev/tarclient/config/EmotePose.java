package dev.tarclient.config;
/** Model-only animation, in radians and model units. Never changes world movement. */
public final class EmotePose {
    public float head,body,leftArm,rightArm,leftLeg,rightLeg,leftRoll,rightRoll,leftYaw,rightYaw;
    public float tilt,turn,lift,lean,roll,leftLegRoll,rightLegRoll,headRoll,pivot;
    public float dog,bed,pizza,block,bubble,seconds;
    public static EmotePose at(String id,double seconds){
        var p=new EmotePose();double t=Double.isFinite(seconds)?Math.clamp(seconds,0,120):0,s=Math.sin(t*6),c=Math.cos(t*6);p.seconds=(float)t;
        switch(id){
            case "lean" -> {p.tilt=-.65f*(float)Math.min(1,t);p.leftArm=.15f;p.rightArm=.15f;}
            case "moonwalk" -> {p.leftLeg=(float)s*.5f;p.rightLeg=-p.leftLeg;p.leftArm=-p.leftLeg*.3f;p.rightArm=-p.rightLeg*.3f;p.turn=(float)Math.sin(t*.8)*.2f;p.lift=(float)Math.abs(s)*.035f;}
            case "backflip" -> {double cycle=t%2.2;p.tilt=cycle<1.4?(float)(-Math.PI*2*cycle/1.4):0;p.lift=cycle<1.4?(float)Math.sin(Math.PI*cycle/1.4)*.95f:0;p.leftLeg=p.rightLeg=cycle<1.4?-.8f:0;p.leftArm=p.rightArm=-1.7f;}
            case "ironman" -> {p.lift=.6f+(float)Math.sin(t*3)*.08f;p.leftArm=p.rightArm=.15f;p.leftRoll=-.18f;p.rightRoll=.18f;p.leftLeg=.12f;p.rightLeg=-.12f;}
            case "ratdance" -> {p.leftRoll=-1.2f+(float)s*.3f;p.rightRoll=1.2f-(float)s*.3f;p.leftArm=(float)c;p.rightArm=-p.leftArm;p.leftLeg=(float)s*.45f;p.rightLeg=-p.leftLeg;p.roll=(float)s*.15f;}
            case "worm" -> {p.tilt=(float)Math.PI/2;p.lift=.12f+(float)(s+1)*.12f;p.lean=-.75f;p.body=(float)s*.3f;p.leftLeg=p.rightLeg=(float)c*.6f;p.leftArm=p.rightArm=-1.3f+(float)s*.4f;}
            case "sit" -> {p.lift=-.72f;p.leftLeg=p.rightLeg=-(float)Math.PI/2;p.leftArm=p.rightArm=-.2f;}
            case "lay" -> {p.tilt=-(float)Math.PI/2;p.lean=.05f;p.lift=.05f;}
            case "dab" -> {p.head=.5f;p.leftArm=-1.5f;p.leftRoll=-1.3f;p.rightArm=-1.7f;p.rightRoll=-.8f;}
            case "wave" -> {p.rightArm=-(float)Math.PI;p.rightRoll=.35f+(float)s*.35f;}
            case "animerun" -> {p.tilt=.45f;p.leftArm=p.rightArm=1.15f;p.leftRoll=-.2f;p.rightRoll=.2f;p.leftLeg=(float)Math.sin(t*12)*.9f;p.rightLeg=-p.leftLeg;}
            case "tpose" -> {p.leftRoll=-(float)Math.PI/2;p.rightRoll=(float)Math.PI/2;}
            case "clap" -> {p.leftArm=p.rightArm=-1.35f;p.leftYaw=-(float)(.5+.35*s);p.rightYaw=-p.leftYaw;}
            case "ascend" -> {p.lift=.6f+(float)Math.sin(t*2)*.1f;p.tilt=-.2f;p.head=-.4f;p.leftRoll=-1.2f;p.rightRoll=1.2f;p.turn=(float)t*.15f;}
            case "griddy" -> {p.leftLeg=(float)s*.85f;p.rightLeg=-p.leftLeg;p.leftArm=(float)c*.7f;p.rightArm=-p.leftArm;p.tilt=.15f;p.head=.25f;p.lift=(float)Math.abs(s)*.08f;}
            case "o7" -> {p.rightArm=-2.5f;p.rightRoll=-.5f;p.rightYaw=-.45f;}
            case "floss" -> {
                float swing=(float)Math.sin(t*7),behind=(float)Math.sin(t*3.5);
                p.leftRoll=p.rightRoll=swing*.9f;p.leftArm=p.rightArm=behind*.65f;
                p.roll=-swing*.12f;p.leftLegRoll=-.13f;p.rightLegRoll=.13f;p.headRoll=swing*.08f;
            }
            case "facepalm" -> {float reach=ease(t/.45);p.rightArm=-2.65f*reach;p.rightRoll=-.32f*reach;p.rightYaw=-.2f*reach;p.head=.25f*reach;p.headRoll=(float)Math.sin(t*2)*.06f;}
            case "frontflip" -> {
                double cycle=t%3;float flight=(float)Math.clamp((cycle-.35)/1.15,0,1);
                p.pivot=.95f;p.tilt=flight*(float)(Math.PI*2);p.lift=cycle<.35?-.12f*ease(cycle/.35):(float)Math.sin(flight*Math.PI)*1.05f;
                float tuck=(float)Math.sin(flight*Math.PI);p.leftLeg=p.rightLeg=-1.15f*tuck;p.leftArm=p.rightArm=-2.6f*tuck;
            }
            case "breakdance" -> {
                p.pivot=.85f;p.lift=-.48f;p.tilt=1.25f;p.turn=(float)(t*5);p.roll=(float)Math.sin(t*5)*.18f;
                p.leftLegRoll=-1.1f;p.rightLegRoll=1.1f;p.leftLeg=(float)s*.5f;p.rightLeg=-p.leftLeg;
                p.leftArm=-2.6f;p.rightArm=-1.7f;p.leftRoll=-.4f;p.rightRoll=.55f;
            }
            case "handstand" -> {
                p.pivot=1.25f;p.tilt=(float)Math.PI;p.leftArm=p.rightArm=-(float)Math.PI;
                p.leftRoll=-.08f;p.rightRoll=.08f;p.leftLegRoll=-.18f;p.rightLegRoll=.18f;
                p.roll=(float)Math.sin(t*2)*.045f;p.head=-.15f;
            }
            case "nosepicking" -> {p.rightArm=-2.25f+(float)Math.sin(t*9)*.035f;p.rightYaw=-.42f;p.rightRoll=-.38f;p.head=.12f;p.headRoll=.08f;}
            case "twerking" -> {p.body=.65f;p.head=-.3f;p.leftLeg=p.rightLeg=-.2f;p.leftLegRoll=-.24f;p.rightLegRoll=.24f;p.leftArm=p.rightArm=-.55f;p.lift=-.15f+(float)Math.sin(t*10)*.06f;p.roll=(float)Math.sin(t*5)*.09f;}
            case "helicopter" -> {p.leftRoll=-(float)Math.PI/2;p.rightRoll=(float)Math.PI/2;p.turn=(float)(t*9);p.leftLegRoll=-.15f;p.rightLegRoll=.15f;p.lift=.08f+(float)Math.sin(t*6)*.05f;}
            case "carameldance" -> {p.leftArm=p.rightArm=-2.9f;p.leftRoll=-.28f+(float)s*.2f;p.rightRoll=.28f+(float)s*.2f;p.roll=(float)s*.16f;p.headRoll=-p.roll;p.leftLeg=(float)c*.16f;p.rightLeg=-p.leftLeg;p.lift=(float)Math.abs(c)*.06f;}
            case "dog" -> {p.dog=1;}
            case "trip" -> {
                double cycle=t%4.5;p.pivot=.85f;
                if(cycle<.65){p.leftLeg=(float)Math.sin(cycle*9)*.6f;p.rightLeg=-p.leftLeg;p.leftArm=-p.leftLeg*.5f;p.rightArm=-p.leftArm;}
                else if(cycle<1.25){float fall=ease((cycle-.65)/.6);p.tilt=fall*1.5f;p.lift=-fall*.58f;p.leftArm=p.rightArm=-fall*1.7f;}
                else if(cycle<2.7){p.tilt=1.5f;p.lift=-.58f;p.leftArm=p.rightArm=-1.7f;}
                else{float recovery=1-ease((cycle-2.7)/1.2);p.tilt=recovery*1.5f;p.lift=-recovery*.58f;p.leftArm=p.rightArm=-recovery*1.7f;}
            }
            case "bed" -> {p.bed=1;p.pivot=.9f;p.tilt=-(float)Math.PI/2;p.lift=-.4f;p.leftArm=p.rightArm=-.03f;p.headRoll=(float)Math.sin(t*1.6)*.025f;}
            case "pizza" -> {float bite=(float)(.5+.5*Math.sin(t*2.5));p.pizza=1;p.rightArm=-1.35f-bite*.85f;p.rightYaw=-.25f;p.rightRoll=-.15f;p.head=.1f*bite;}
            case "block" -> {p.block=1;p.leftArm=-1.2f;p.leftYaw=.45f;p.rightArm=-.85f;p.rightYaw=-.35f;p.leftLeg=-.15f;p.rightLeg=.2f;p.body=.08f;p.head=-.08f;}
            case "bubblegum" -> {double cycle=t%4.5;p.bubble=cycle<3.4?ease((cycle-.5)/2.9):cycle<3.6?(float)((3.6-cycle)/.2):0;p.head=-.06f;p.rightArm=cycle<.45?-2.1f:0;}
        }
        return p;
    }
    private static float ease(double value){float x=(float)Math.clamp(value,0,1);return x*x*(3-2*x);}
}
