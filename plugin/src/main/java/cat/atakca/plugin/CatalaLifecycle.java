package cat.atakca.plugin;

import android.content.Context;

import com.atak.plugins.impl.AbstractPluginLifecycle;

/** Punto de entrada que ATAK carga desde assets/plugin.xml. */
public class CatalaLifecycle extends AbstractPluginLifecycle {

    public CatalaLifecycle(Context ctx) {
        super(ctx, new CatalaMapComponent());
    }
}
