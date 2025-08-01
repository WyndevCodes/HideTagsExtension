package me.wyndev.extension;

import org.geysermc.event.subscribe.Subscribe;
import org.geysermc.geyser.api.event.bedrock.SessionLoginEvent;
import org.geysermc.geyser.api.event.lifecycle.GeyserPostInitializeEvent;
import org.geysermc.geyser.api.extension.Extension;
import org.geysermc.geyser.session.GeyserSession;

/**
 * The main class of your extension - must implement extension, and be in the extension.yml file.
 * See {@link Extension} for available methods - for example to get the path to the configuration folder.
 */
public class HideTagsExtension implements Extension {

    @Subscribe
    public void onPostInitialize(GeyserPostInitializeEvent event) {
        this.logger().info("Loading the Geyser HideTagsExtension...");
    }

    @Subscribe
    public void onLogin(SessionLoginEvent event) {
        if (!(event.connection() instanceof GeyserSession geyserSession)) return;

        this.logger().info("User with name " + event.connection().javaUsername() + " has a valid geyser session! Hiding item tags.");

        // Do not show item tags in item descriptions
        geyserSession.sendGameRule("showtags", false);
    }

}
