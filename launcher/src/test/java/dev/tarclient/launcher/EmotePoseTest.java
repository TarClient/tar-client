package dev.tarclient.launcher;
import dev.tarclient.config.EmotePose;
import dev.tarclient.config.SocialCatalog;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EmotePoseTest {
    @Test void flipLandsAndTripRecoversInsteadOfLeavingThePlayerRotated(){
        var airborne=EmotePose.at("frontflip",.925);
        assertTrue(airborne.lift>.9f);assertEquals(Math.PI,airborne.tilt,.001);
        var landed=EmotePose.at("frontflip",2.9);
        assertEquals(0,landed.lift,.001);assertEquals(0,Math.sin(landed.tilt),.001);
        var fallen=EmotePose.at("trip",2);assertTrue(fallen.tilt>1);assertTrue(fallen.lift<0);
        var recovered=EmotePose.at("trip",4.4);assertEquals(0,recovered.tilt,.001);assertEquals(0,recovered.lift,.001);
    }
    @Test void PropsAreExclusiveAndBubbleInflatesThenPops(){
        assertEquals(1,EmotePose.at("dog",1).dog);assertEquals(0,EmotePose.at("wave",1).dog);
        assertEquals(1,EmotePose.at("bed",119).bed);assertEquals(0,EmotePose.at("lay",1).bed);
        assertEquals(1,EmotePose.at("pizza",1).pizza);assertEquals(1,EmotePose.at("block",1).block);
        assertTrue(EmotePose.at("bubblegum",3.3).bubble>EmotePose.at("bubblegum",1).bubble);
        assertEquals(0,EmotePose.at("bubblegum",4).bubble);
        var stopped=EmotePose.at("",2);assertEquals(0,stopped.dog+stopped.bed+stopped.pizza+stopped.block+stopped.bubble);
    }
    @Test void ClockSkewAndMalformedTimesCannotProduceNonFiniteTransforms()throws Exception{
        for(var item:SocialCatalog.EMOTES)for(double time:new double[]{-100,Double.NaN,Double.NEGATIVE_INFINITY,Double.POSITIVE_INFINITY,Double.MAX_VALUE})
            for(var field:EmotePose.class.getFields())assertTrue(Float.isFinite(field.getFloat(EmotePose.at(item.id(),time))),item.id()+" "+field.getName());
    }
}
