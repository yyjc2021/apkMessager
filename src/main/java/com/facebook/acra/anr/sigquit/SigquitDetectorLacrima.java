package com.facebook.acra.anr.sigquit;

import android.os.Build;
import android.os.Handler;
import p000X.AnonymousClass041;
import p000X.C18960nH;

/* loaded from: classes.dex */
public class SigquitDetectorLacrima implements SigquitDetector {
    public static final String TAG = "SigquitDetectorLacrima";
    public static SigquitDetector sInstance;
    public static boolean sIsArt;
    public SigquitDetectorListener mListener;
    public Handler mMainThreadHandler;
    public boolean mNotifyJavaOnSigquit;

    public static native void nativeAddSignalHandler();

    public static native void nativeCleanupAppStateFile();

    public static native boolean nativeHookMethods();

    public static native void nativeInit(Object obj, boolean z, int i, String str, String str2, String str3, String str4, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, String str5, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11);

    public static native void nativeSendNextSigquitTraceUnconditionally();

    public static native void nativeStartDetector();

    public static native void nativeStopDetector();

    public static native void nativeWaitForSignal();

    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    static {
        boolean z;
        String property = System.getProperty("java.vm.version");
        if (property == null || property.startsWith("1.")) {
            z = false;
        } else {
            z = true;
            if (property.startsWith("0.")) {
            }
        }
        sIsArt = z;
    }

    public static SigquitDetector getInstance(SigquitDetectorListener sigquitDetectorListener) {
        SigquitDetector sigquitDetector = sInstance;
        if (sigquitDetector != null) {
            return sigquitDetector;
        }
        SigquitDetectorLacrima sigquitDetectorLacrima = new SigquitDetectorLacrima(sigquitDetectorListener);
        sInstance = sigquitDetectorLacrima;
        return sigquitDetectorLacrima;
    }

    private void onSigquit(boolean z, long j, long j2, long j3) {
        this.mListener.onSigquit(z, j, j2, j3);
    }

    private void onSigquitTracesAvailable(String str, String str2, boolean z, boolean z2) {
        C18960nH.A0O(TAG, "sigquitDetected inFgV1: %b inFgV2: %b", Boolean.valueOf(z), Boolean.valueOf(z2));
        this.mListener.onSigquitTracesAvailable(str, str2, z, z2);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0032  */
    @Override // com.facebook.acra.anr.sigquit.SigquitDetector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void init(AnonymousClass041 anonymousClass041, boolean z) {
        boolean z2;
        C18960nH.A0F(TAG, "nativeInit");
        this.mMainThreadHandler = anonymousClass041.A05;
        boolean z3 = anonymousClass041.A0F;
        this.mNotifyJavaOnSigquit = z3;
        boolean z4 = sIsArt;
        int i = Build.VERSION.SDK_INT;
        String str = anonymousClass041.A08;
        String str2 = anonymousClass041.A09;
        String str3 = anonymousClass041.A0C;
        String str4 = anonymousClass041.A0B;
        String str5 = anonymousClass041.A0A;
        if (str5.contains(":")) {
            z2 = str5.endsWith(":browser");
        }
        nativeInit(this, z4, i, str, str2, str3, str4, z2, z, anonymousClass041.A0J, anonymousClass041.A0H, anonymousClass041.A0G, anonymousClass041.A00(), anonymousClass041.A0I, z3, false, false, false);
    }

    @Override // com.facebook.acra.anr.sigquit.SigquitDetector
    public void installSignalHandler(final Handler handler, final boolean z) {
        final Runnable runnable = new Runnable() { // from class: com.facebook.acra.anr.sigquit.SigquitDetectorLacrima.1
            @Override // java.lang.Runnable
            public void run() {
                boolean zNativeHookMethods = SigquitDetectorLacrima.nativeHookMethods();
                SigquitDetectorLacrima.this.mListener.onHookedMethods(zNativeHookMethods);
                if (zNativeHookMethods && z) {
                    SigquitDetectorLacrima.this.startDetector();
                }
            }
        };
        if (this.mNotifyJavaOnSigquit) {
            new Thread("LacrimaSigquitNotifier") { // from class: com.facebook.acra.anr.sigquit.SigquitDetectorLacrima.2
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    SigquitDetectorLacrima.nativeWaitForSignal();
                }
            }.start();
        }
        this.mMainThreadHandler.post(new Runnable() { // from class: com.facebook.acra.anr.sigquit.SigquitDetectorLacrima.3
            @Override // java.lang.Runnable
            public void run() {
                SigquitDetectorLacrima.nativeAddSignalHandler();
                handler.post(runnable);
            }
        });
    }

    public SigquitDetectorLacrima(SigquitDetectorListener sigquitDetectorListener) {
        this.mListener = sigquitDetectorListener;
    }

    @Override // com.facebook.acra.anr.sigquit.SigquitDetector
    public void cleanupAppStateFile() {
        nativeCleanupAppStateFile();
    }

    @Override // com.facebook.acra.anr.sigquit.SigquitDetector
    public void doNotIgnoreNextSiguit() {
        nativeSendNextSigquitTraceUnconditionally();
    }

    @Override // com.facebook.acra.anr.sigquit.SigquitDetector
    public void startDetector() {
        nativeStartDetector();
    }

    @Override // com.facebook.acra.anr.sigquit.SigquitDetector
    public void stopDetector() {
        nativeStopDetector();
    }
}
