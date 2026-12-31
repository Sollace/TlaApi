package dev.mattidragon.tlaapi.impl.eiv;

import de.crafty.eiv.common.api.IExtendedItemViewIntegration;
import dev.mattidragon.tlaapi.api.client.plugin.ClientPluginLoader;
import dev.mattidragon.tlaapi.api.plugin.PluginLoader;
import dev.mattidragon.tlaapi.api.plugin.RecipeViewer;

public class TlaApiEivPlugin implements IExtendedItemViewIntegration {
    @Override
    public void onIntegrationInitialize() {
        ClientPluginLoader.loadPlugins(PluginLoader.loadPlugins(RecipeViewer.EIV, bootstrapContext -> new EivImplementation(bootstrapContext)));
    }
}
