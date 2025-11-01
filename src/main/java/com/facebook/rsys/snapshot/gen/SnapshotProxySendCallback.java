package com.facebook.rsys.snapshot.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.simplejni.NativeHolder;
import p000X.InterfaceC881448s;
import p000X.S1J;
import p000X.T80;

/* loaded from: classes11.dex */
public abstract class SnapshotProxySendCallback {
    public static InterfaceC881448s CONVERTER = S1J.A00(95);

    public final class CProxy extends SnapshotProxySendCallback {
        public static long sMcfTypeId;
        public final NativeHolder mNativeHolder;

        static {
            T80.A00();
        }

        public CProxy(NativeHolder nativeHolder) {
            this.mNativeHolder = nativeHolder;
        }

        public static native SnapshotProxySendCallback createFromMcfType(McfReference mcfReference);

        private native boolean nativeEquals(Object obj);

        public static native long nativeGetMcfTypeId();

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !(obj instanceof SnapshotProxySendCallback)) {
                return false;
            }
            return nativeEquals(obj);
        }

        public native int hashCode();

        @Override // com.facebook.rsys.snapshot.gen.SnapshotProxySendCallback
        public native void savePhotoComplete(boolean z);

        @Override // com.facebook.rsys.snapshot.gen.SnapshotProxySendCallback
        public native void sendPhotoComplete(String str, boolean z);
    }

    public abstract void savePhotoComplete(boolean z);

    public abstract void sendPhotoComplete(String str, boolean z);
}
