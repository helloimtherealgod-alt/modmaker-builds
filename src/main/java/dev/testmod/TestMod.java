package dev.testmod;
import net.fabricmc.api.ClientModInitializer;
public class TestMod implements ClientModInitializer {
    @Override public void onInitializeClient() { System.out.println("hi"); }
}
