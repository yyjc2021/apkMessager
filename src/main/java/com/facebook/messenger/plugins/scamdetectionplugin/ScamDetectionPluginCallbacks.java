package com.facebook.messenger.plugins.scamdetectionplugin;

import com.facebook.simplejni.NativeHolder;
import p000X.C20050pB;

/* loaded from: classes11.dex */
public class ScamDetectionPluginCallbacks {

    /* loaded from: classes9.dex */
    public class ODIEScamPredictionCallback {
        public final NativeHolder mNativeHolder;

        static {
            C20050pB.loadLibrary("ScamDetectionPluginjni");
        }

        public ODIEScamPredictionCallback(NativeHolder nativeHolder) {
            this.mNativeHolder = nativeHolder;
        }

        private native void runJNI(Number number);

        public void run(Number number) {
            if (number == null) {
                number = null;
            }
            runJNI(number);
        }
    }
}
