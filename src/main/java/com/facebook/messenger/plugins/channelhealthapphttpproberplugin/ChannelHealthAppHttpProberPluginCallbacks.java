package com.facebook.messenger.plugins.channelhealthapphttpproberplugin;

import com.facebook.simplejni.NativeHolder;
import java.util.Map;
import p000X.C20050pB;

/* loaded from: classes11.dex */
public class ChannelHealthAppHttpProberPluginCallbacks {

    /* loaded from: classes4.dex */
    public class ChannelHealthAppHttpPerformProbeCallback {
        public final NativeHolder mNativeHolder;

        static {
            C20050pB.loadLibrary("ChannelHealthAppHttpProberPluginjni");
        }

        public ChannelHealthAppHttpPerformProbeCallback(NativeHolder nativeHolder) {
            this.mNativeHolder = nativeHolder;
        }

        private native void runJNI(Object obj, boolean z, Map map);

        public void run(Object obj, boolean z, Map map) {
            if (obj == null) {
                obj = null;
            }
            runJNI(obj, z, map);
        }
    }
}
