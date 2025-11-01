package com.facebook.rsys.snapshot.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.simplejni.NativeHolder;
import p000X.InterfaceC881448s;
import p000X.S1J;
import p000X.T80;

/* loaded from: classes11.dex */
public abstract class SnapshotProxyDiscardCallback {
    public static InterfaceC881448s CONVERTER = S1J.A00(93);

    public final class CProxy extends SnapshotProxyDiscardCallback {
        public static long sMcfTypeId;
        public final NativeHolder mNativeHolder;

        static {
            T80.A00();
        }

        public CProxy(NativeHolder nativeHolder) {
            this.mNativeHolder = nativeHolder;
        }

        public static native SnapshotProxyDiscardCallback createFromMcfType(McfReference mcfReference);

        private native boolean nativeEquals(Object obj);

        public static native long nativeGetMcfTypeId();

        @Override // com.facebook.rsys.snapshot.gen.SnapshotProxyDiscardCallback
        public native void discardPhotoComplete(String str, boolean z);

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !(obj instanceof SnapshotProxyDiscardCallback)) {
                return false;
            }
            return nativeEquals(obj);
        }

        public native int hashCode();
    }

    public abstract void discardPhotoComplete(String str, boolean z);
}
