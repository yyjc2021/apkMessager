package com.facebook.rsys.livevideo.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.simplejni.NativeHolder;
import p000X.AbstractC58284T7v;
import p000X.InterfaceC881448s;
import p000X.S1J;

/* loaded from: classes11.dex */
public abstract class LiveVideoBroadcastLifecycleCallback {
    public static InterfaceC881448s CONVERTER = S1J.A00(44);

    public final class CProxy extends LiveVideoBroadcastLifecycleCallback {
        public static long sMcfTypeId;
        public final NativeHolder mNativeHolder;

        static {
            AbstractC58284T7v.A00();
        }

        public CProxy(NativeHolder nativeHolder) {
            this.mNativeHolder = nativeHolder;
        }

        public static native LiveVideoBroadcastLifecycleCallback createFromMcfType(McfReference mcfReference);

        private native boolean nativeEquals(Object obj);

        public static native long nativeGetMcfTypeId();

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !(obj instanceof LiveVideoBroadcastLifecycleCallback)) {
                return false;
            }
            return nativeEquals(obj);
        }

        public native int hashCode();

        @Override // com.facebook.rsys.livevideo.gen.LiveVideoBroadcastLifecycleCallback
        public native void roomsBroadcastCancelled(boolean z);

        @Override // com.facebook.rsys.livevideo.gen.LiveVideoBroadcastLifecycleCallback
        public native void roomsBroadcastCreated(boolean z);

        @Override // com.facebook.rsys.livevideo.gen.LiveVideoBroadcastLifecycleCallback
        public native void roomsBroadcastEnded(boolean z);

        @Override // com.facebook.rsys.livevideo.gen.LiveVideoBroadcastLifecycleCallback
        public native void roomsBroadcastStarted(boolean z);
    }

    public abstract void roomsBroadcastCancelled(boolean z);

    public abstract void roomsBroadcastCreated(boolean z);

    public abstract void roomsBroadcastEnded(boolean z);

    public abstract void roomsBroadcastStarted(boolean z);
}
