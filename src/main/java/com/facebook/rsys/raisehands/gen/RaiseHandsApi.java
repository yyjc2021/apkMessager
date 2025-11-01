package com.facebook.rsys.raisehands.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.simplejni.NativeHolder;
import p000X.C187158rI;
import p000X.C8OB;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public abstract class RaiseHandsApi {
    public static InterfaceC881448s CONVERTER = C187158rI.A00(54);

    public final class CProxy extends RaiseHandsApi {
        public static long sMcfTypeId;
        public final NativeHolder mNativeHolder;

        static {
            C8OB.A00();
        }

        public CProxy(NativeHolder nativeHolder) {
            this.mNativeHolder = nativeHolder;
        }

        public static native RaiseHandsApi createFromMcfType(McfReference mcfReference);

        private native boolean nativeEquals(Object obj);

        public static native long nativeGetMcfTypeId();

        @Override // com.facebook.rsys.raisehands.gen.RaiseHandsApi
        public native void dismissLowerHandReminder();

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !(obj instanceof RaiseHandsApi)) {
                return false;
            }
            return nativeEquals(obj);
        }

        public native int hashCode();

        @Override // com.facebook.rsys.raisehands.gen.RaiseHandsApi
        public native void setIsRaised(boolean z);
    }

    public abstract void dismissLowerHandReminder();

    public abstract void setIsRaised(boolean z);
}
