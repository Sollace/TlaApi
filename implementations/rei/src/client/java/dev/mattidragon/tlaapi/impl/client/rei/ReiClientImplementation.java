package dev.mattidragon.tlaapi.impl.client.rei;

import me.shedaniel.rei.api.client.registry.screen.ScreenRegistry;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.screen.ScreenHandler;
import java.util.*;
import java.util.function.Function;

import dev.mattidragon.tlaapi.api.plugin.PluginContext;
import dev.mattidragon.tlaapi.api.recipe.TlaCategory;
import dev.mattidragon.tlaapi.api.client.StackDragHandler;
import dev.mattidragon.tlaapi.api.client.gui.TlaBounds;
import dev.mattidragon.tlaapi.api.client.plugin.ClientPluginContextBackend;

import dev.mattidragon.tlaapi.impl.client.rei.ReiClientImplementation;
import dev.mattidragon.tlaapi.impl.client.rei.util.ClickAreaTuple;
import dev.mattidragon.tlaapi.impl.client.rei.util.TlaDragHandler;
import dev.mattidragon.tlaapi.impl.client.rei.util.TlaExclusionZoneProvider;
import dev.mattidragon.tlaapi.impl.client.rei.util.TlaScreenSizeProvider;
import dev.mattidragon.tlaapi.impl.rei.ReiImplementation;

class ReiClientImplementation implements ClientPluginContextBackend {
    static ReiClientImplementation INSTANCE;

    public final List<TlaDragHandler<?>> stackDragHandlers = new ArrayList<>();
    public final List<TlaScreenSizeProvider<?>> screenSizeProviders = new ArrayList<>();
    public final List<TlaExclusionZoneProvider<?>> exclusionZoneProviders = new ArrayList<>();
    public final List<ClickAreaTuple<?>> clickAreas = new ArrayList<>();

    public ReiClientImplementation() {
        INSTANCE = this;
    }

    @Override
    public PluginContext getContext() {
        return ReiImplementation.INSTANCE;
    }

    @Override
    public <T extends Screen> void addClickArea(Class<T> clazz, TlaCategory category, Function<T, TlaBounds> boundsFunction) {
        clickAreas.add(new ClickAreaTuple<>(clazz, category, boundsFunction, ScreenRegistry::registerClickArea));
    }

    @Override
    public <C extends ScreenHandler, T extends HandledScreen<C>> void addScreenHandlerClickArea(Class<T> clazz, TlaCategory category, Function<T, TlaBounds> boundsFunction) {
        clickAreas.add(new ClickAreaTuple<>(clazz, category, boundsFunction, ScreenRegistry::registerContainerClickArea));
    }

    @Override
    public <T extends Screen> void addStackDragHandler(Class<T> clazz, StackDragHandler<T> handler) {
        stackDragHandlers.add(new TlaDragHandler<>(handler, clazz));
    }

    @Override
    public <T extends Screen> void addScreenSizeProvider(Class<T> clazz, Function<T, TlaBounds> provider) {
        screenSizeProviders.add(new TlaScreenSizeProvider<>(clazz, provider));
    }

    @Override
    public <T extends Screen> void addExclusionZoneProvider(Class<T> clazz, Function<T, ? extends Iterable<TlaBounds>> provider) {
        exclusionZoneProviders.add(new TlaExclusionZoneProvider<>(clazz, provider::apply));
    }

    @Override
    public String toString() {
        return "REI plugin handler";
    }
}
