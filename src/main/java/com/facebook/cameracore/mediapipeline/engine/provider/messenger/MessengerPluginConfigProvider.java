package com.facebook.cameracore.mediapipeline.engine.provider.messenger;

import android.content.Context;
import com.facebook.cameracore.mediapipeline.arengineservices.interfaces.PluginConfigProvider;
import com.facebook.jni.HybridData;
import p000X.C20050pB;
import p000X.C201909i5;

/* loaded from: classes5.dex */
public final class MessengerPluginConfigProvider extends PluginConfigProvider {
    public static final C201909i5 Companion = new C201909i5();

    static {
        C20050pB.loadLibrary("graphicsengine-messenger-native");
    }

    public static final native HybridData initHybrid(Context context);
}
