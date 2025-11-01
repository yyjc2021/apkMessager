package com.facebook.mediaplatform.nativeplugins.messenger;

import com.facebook.msys.mcf.MsysError;
import com.facebook.simplejni.NativeHolder;
import p000X.C20050pB;

/* loaded from: classes11.dex */
public class MessengerMediaPlatformHelpersPluginCallbacks {

    /* loaded from: classes5.dex */
    public class MediaPlatformHelpersCompactVideoChunksCompletion {
        public final NativeHolder mNativeHolder;

        static {
            C20050pB.loadLibrary("MessengerMediaPlatformHelpersPluginjni");
        }

        public MediaPlatformHelpersCompactVideoChunksCompletion(NativeHolder nativeHolder) {
            this.mNativeHolder = nativeHolder;
        }

        private native void runJNI(MsysError msysError);

        public void run(MsysError msysError) {
            if (msysError == null) {
                msysError = null;
            }
            runJNI(msysError);
        }
    }
}
