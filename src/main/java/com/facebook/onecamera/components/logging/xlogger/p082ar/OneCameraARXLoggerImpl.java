package com.facebook.onecamera.components.logging.xlogger.p082ar;

import android.os.Build;
import android.os.SystemClock;
import com.facebook.jni.HybridData;
import p000X.C20050pB;
import p000X.InterfaceC22173Ah1;

/* loaded from: classes5.dex */
public class OneCameraARXLoggerImpl implements InterfaceC22173Ah1 {
    public static final String TAG = "OneCameraARXLoggerImpl";
    public HybridData mHybridData;

    public OneCameraARXLoggerImpl() {
        HybridData hybridDataInitHybrid;
        if ("robolectric".equals(Build.FINGERPRINT)) {
            hybridDataInitHybrid = null;
        } else {
            loadSoLibrary();
            hybridDataInitHybrid = initHybrid();
        }
        this.mHybridData = hybridDataInitHybrid;
    }

    private native void createStandaloneOneCameraARXLoggerInternal();

    public static long getElapsedRealtimeNanos() {
        return SystemClock.elapsedRealtimeNanos();
    }

    public static native HybridData initHybrid();

    public static void loadSoLibrary() {
        SystemClock.elapsedRealtimeNanos();
        C20050pB.loadLibrary("spark-ocarxlogger-native");
        SystemClock.elapsedRealtimeNanos();
    }

    private native boolean onEventInternal(int i, String str, boolean z);

    private native boolean onFailureEventInternal(int i, String str, String str2, int i2, String str3);

    private native boolean onStartEventInternal(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7);

    private native void updateAnnotationInternal(String str, String str2, String str3);

    public void createStandaloneOneCameraARXLogger() {
        createStandaloneOneCameraARXLoggerInternal();
    }

    @Override // p000X.InterfaceC22173Ah1
    public boolean onEvent(int i, String str, boolean z) {
        return onEventInternal(i, str, z);
    }

    @Override // p000X.InterfaceC22173Ah1
    public boolean onFailureEvent(int i, String str, String str2, int i2, String str3) {
        return onFailureEventInternal(i, str, str2, i2, str3);
    }

    public boolean onStartEvent(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        return onStartEventInternal(i, str, str2, str3, str4, str5, str6, str7);
    }

    @Override // p000X.InterfaceC22173Ah1
    public void updateAnnotation(String str, String str2, String str3) {
        updateAnnotationInternal(str, str2, str3);
    }
}
