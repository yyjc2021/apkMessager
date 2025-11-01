package com.facebook.cameracore.musiceffect;

import android.os.Build;
import com.facebook.jni.HybridData;
import p000X.C20050pB;
import p000X.C201919i6;

/* loaded from: classes5.dex */
public final class AudioServiceConfigurationAnnouncer {
    public static final C201919i6 Companion = new C201919i6();
    public HybridData mHybridData;

    static {
        C20050pB.loadLibrary("musiceffect-native");
    }

    public AudioServiceConfigurationAnnouncer() {
        if ("robolectric".equals(Build.FINGERPRINT)) {
            return;
        }
        this.mHybridData = initHybrid();
    }

    private final native boolean announce(String str, String str2, String str3, String str4, long j, long j2, String str5);

    public static final native HybridData initHybrid();

    public final native float audioClipProgress();

    public final native boolean pause();

    public final native boolean resume();
}
