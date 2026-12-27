package com.maksz42.periscope;

import android.app.Application;
import android.content.ComponentName;
import android.content.pm.PackageManager;
import android.os.Build;

import com.maksz42.periscope.frigate.Client;
import com.maksz42.periscope.helper.Settings;
import com.maksz42.periscope.utils.Net;

import java.net.MalformedURLException;

public class Periscope extends Application {
  public enum AutostartMode {
    OFF, STANDARD, LAUNCHER
  }

  public static final boolean HWUI = (Build.VERSION.SDK_INT >= Build.VERSION_CODES.HONEYCOMB);
  private static Periscope instance;

  public static Periscope getInstance() {
    return instance;
  }

  public static void setLauncherModeEnabled(boolean enable) {
    ComponentName componentName = new ComponentName(instance, BuildConfig.APPLICATION_ID + ".Launcher");
    int newState = enable
        ? PackageManager.COMPONENT_ENABLED_STATE_ENABLED
        : PackageManager.COMPONENT_ENABLED_STATE_DISABLED;
    instance.getPackageManager()
        .setComponentEnabledSetting(
            componentName,
            newState,
            PackageManager.DONT_KILL_APP
        );
  }

  public static boolean getLauncherModeEnabled() {
    ComponentName componentName = new ComponentName(instance, BuildConfig.APPLICATION_ID + ".Launcher");
    int state = instance.getPackageManager().getComponentEnabledSetting(componentName);
    return state == PackageManager.COMPONENT_ENABLED_STATE_ENABLED;
  }

  @Override
  public void onCreate() {
    super.onCreate();
    instance = this;

    Settings settings = Settings.getInstance();
    Client.Protocol protocol = settings.getProtocol();
    String host = settings.getHost();
    int port = settings.getPort();
    try {
      Client.setup(protocol, host, port);
    } catch (MalformedURLException | NullPointerException ignored) { }
    String user = settings.getUser();
    String password = settings.getPassword();
    Client.setCredentials(user, password);

    if (settings.getProtocol() == Client.Protocol.HTTPS) {
      Net.configureSSLSocketFactory(this, settings.getDisableCertVerification());
    }
  }
}
