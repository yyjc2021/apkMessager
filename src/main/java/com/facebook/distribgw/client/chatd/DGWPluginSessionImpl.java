package com.facebook.distribgw.client.chatd;

import com.facebook.distribgw.client.DGWClient;
import java.util.concurrent.ScheduledExecutorService;
import p000X.C20050pB;
import p000X.C32681aV;

/* loaded from: classes2.dex */
public final class DGWPluginSessionImpl {
    public static final C32681aV Companion = new C32681aV();

    static {
        C20050pB.loadLibrary("chatddgw-jni");
    }

    public static final native void registerSessionNative(DGWClient dGWClient, ScheduledExecutorService scheduledExecutorService, String str, DGWPluginSessionConfig dGWPluginSessionConfig);
}
