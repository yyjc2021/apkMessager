package com.mapbox.mapboxsdk;

import android.content.Context;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import com.mapbox.mapboxsdk.exceptions.MapboxConfigurationException;
import com.mapbox.mapboxsdk.log.Logger;
import com.mapbox.mapboxsdk.maps.TelemetryDefinition;
import com.mapbox.mapboxsdk.net.ConnectivityReceiver;
import com.mapbox.mapboxsdk.storage.FileSource;
import com.mapbox.mapboxsdk.utils.ThreadUtils;
import p000X.AbstractC50865Og0;

/* loaded from: classes10.dex */
public final class Mapbox {
    public static Mapbox INSTANCE = null;
    public static final String TAG = "Mbgl-Mapbox";
    public static ModuleProvider moduleProvider;
    public String accessToken;
    public AccountsManager accounts;
    public Context context;
    public TelemetryDefinition telemetry;

    public Mapbox(Context context, String str) {
        this.context = context;
        this.accessToken = str;
    }

    public static String getAccessToken() {
        validateMapbox();
        return INSTANCE.accessToken;
    }

    public static Context getApplicationContext() {
        return AbstractC50865Og0.A0M();
    }

    public static synchronized Mapbox getInstance(Context context) {
        return getInstance(context, null);
    }

    public static ModuleProvider getModuleProvider() {
        ModuleProvider moduleProvider2 = moduleProvider;
        if (moduleProvider2 != null) {
            return moduleProvider2;
        }
        ModuleProviderImpl moduleProviderImpl = new ModuleProviderImpl();
        moduleProvider = moduleProviderImpl;
        return moduleProviderImpl;
    }

    public static String getSkuToken() {
        return INSTANCE.accounts.getSkuToken();
    }

    public static TelemetryDefinition getTelemetry() {
        return INSTANCE.telemetry;
    }

    public static boolean hasInstance() {
        return INSTANCE != null;
    }

    public static void initializeTelemetry() {
        try {
            INSTANCE.telemetry = getModuleProvider().obtainTelemetry();
        } catch (Exception e) {
            Logger.m432e(TAG, "Error occurred while initializing telemetry", e);
            MapStrictMode.strictModeViolation("Error occurred while initializing telemetry", e);
        }
    }

    public static boolean isAccessTokenValid(String str) {
        if (str == null) {
            return false;
        }
        String lowerCase = str.trim().toLowerCase(MapboxConstants.MAPBOX_LOCALE);
        if (lowerCase.length() != 0) {
            return lowerCase.startsWith("pk.") || lowerCase.startsWith("sk.");
        }
        return false;
    }

    public static synchronized Boolean isConnected() {
        return Boolean.valueOf(ConnectivityReceiver.instance(AbstractC50865Og0.A0M()).isConnected());
    }

    public static void setAccessToken(String str) {
        validateMapbox();
        Mapbox mapbox = INSTANCE;
        mapbox.accessToken = str;
        validateMapbox();
        FileSource.getInstance(mapbox.context).setAccessToken(str);
    }

    public static synchronized void setConnected(Boolean bool) {
        ConnectivityReceiver.instance(AbstractC50865Og0.A0M()).setConnected(bool);
    }

    public static void validateMapbox() {
        if (INSTANCE == null) {
            throw new MapboxConfigurationException();
        }
    }

    @Deprecated
    public static synchronized Mapbox getInstance(Context context, String str) {
        ThreadUtils.init(context);
        ThreadUtils.checkThread(TAG);
        if (INSTANCE == null) {
            Context applicationContext = context.getApplicationContext();
            FileSource.initializeFileDirsPaths(applicationContext);
            INSTANCE = new Mapbox(applicationContext, str);
            if (isAccessTokenValid(str)) {
                initializeTelemetry();
                INSTANCE.accounts = new AccountsManager();
            }
            ConnectivityReceiver.instance(applicationContext);
        }
        return INSTANCE;
    }
}
