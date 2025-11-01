package com.facebook.acra.anr.sigquit;

import android.os.Handler;
import p000X.AnonymousClass041;

/* loaded from: classes.dex */
public interface SigquitDetector {
    void cleanupAppStateFile();

    void doNotIgnoreNextSiguit();

    void init(AnonymousClass041 anonymousClass041, boolean z);

    void installSignalHandler(Handler handler, boolean z);

    void startDetector();

    void stopDetector();
}
