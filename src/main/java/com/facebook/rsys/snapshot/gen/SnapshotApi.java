package com.facebook.rsys.snapshot.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.simplejni.NativeHolder;
import p000X.InterfaceC881448s;
import p000X.S1J;
import p000X.T80;

/* loaded from: classes11.dex */
public abstract class SnapshotApi {
    public static InterfaceC881448s CONVERTER = S1J.A00(88);

    public final class CProxy extends SnapshotApi {
        public static long sMcfTypeId;
        public final NativeHolder mNativeHolder;

        static {
            T80.A00();
        }

        public CProxy(NativeHolder nativeHolder) {
            this.mNativeHolder = nativeHolder;
        }

        public static native SnapshotApi createFromMcfType(McfReference mcfReference);

        private native boolean nativeEquals(Object obj);

        public static native long nativeGetMcfTypeId();

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !(obj instanceof SnapshotApi)) {
                return false;
            }
            return nativeEquals(obj);
        }

        public native int hashCode();

        @Override // com.facebook.rsys.snapshot.gen.SnapshotApi
        public native void snapshotCapture(int i, boolean z);

        @Override // com.facebook.rsys.snapshot.gen.SnapshotApi
        public native void snapshotCaptureWithCowatch(int i, boolean z, McfReference mcfReference);

        @Override // com.facebook.rsys.snapshot.gen.SnapshotApi
        public native void snapshotCapturedExternal(int i);

        @Override // com.facebook.rsys.snapshot.gen.SnapshotApi
        public native void snapshotDismissed(String str, boolean z);

        @Override // com.facebook.rsys.snapshot.gen.SnapshotApi
        public native void snapshotNotifyAborted();

        @Override // com.facebook.rsys.snapshot.gen.SnapshotApi
        public native void snapshotNotifyPrepareForCapture();

        @Override // com.facebook.rsys.snapshot.gen.SnapshotApi
        public native void snapshotScalePreview();

        @Override // com.facebook.rsys.snapshot.gen.SnapshotApi
        public native void snapshotSend(String str);
    }

    public abstract void snapshotCapture(int i, boolean z);

    public abstract void snapshotCaptureWithCowatch(int i, boolean z, McfReference mcfReference);

    public abstract void snapshotCapturedExternal(int i);

    public abstract void snapshotDismissed(String str, boolean z);

    public abstract void snapshotNotifyAborted();

    public abstract void snapshotNotifyPrepareForCapture();

    public abstract void snapshotScalePreview();

    public abstract void snapshotSend(String str);
}
