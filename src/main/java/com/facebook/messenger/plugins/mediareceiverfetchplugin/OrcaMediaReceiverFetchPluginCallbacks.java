package com.facebook.messenger.plugins.mediareceiverfetchplugin;

import com.facebook.simplejni.NativeHolder;
import p000X.C20050pB;

/* loaded from: classes11.dex */
public class OrcaMediaReceiverFetchPluginCallbacks {

    public class MediaReceiverFetchExecutionCallback {
        public final NativeHolder mNativeHolder;

        static {
            C20050pB.loadLibrary("OrcaMediaReceiverFetchPluginjni");
        }

        public MediaReceiverFetchExecutionCallback(NativeHolder nativeHolder) {
            this.mNativeHolder = nativeHolder;
        }

        private native void runJNI(String str, String str2, String str3, Number number, Number number2, Number number3, String str4, Number number4, Number number5, Number number6);

        public void run(String str, String str2, String str3, Number number, Number number2, Number number3, String str4, Number number4, Number number5, Number number6) {
            if (str == null) {
                str = null;
            }
            if (str2 == null) {
                str2 = null;
            }
            if (str3 == null) {
                str3 = null;
            }
            if (number == null) {
                number = null;
            }
            if (number2 == null) {
                number2 = null;
            }
            if (number3 == null) {
                number3 = null;
            }
            if (str4 == null) {
                str4 = null;
            }
            if (number4 == null) {
                number4 = null;
            }
            if (number5 == null) {
                number5 = null;
            }
            if (number6 == null) {
                number6 = null;
            }
            runJNI(str, str2, str3, number, number2, number3, str4, number4, number5, number6);
        }
    }
}
