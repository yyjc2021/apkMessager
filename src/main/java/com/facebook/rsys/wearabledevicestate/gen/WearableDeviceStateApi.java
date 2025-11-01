package com.facebook.rsys.wearabledevicestate.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.simplejni.NativeHolder;
import p000X.C187158rI;
import p000X.C8PA;
import p000X.InterfaceC881448s;

/* loaded from: classes7.dex */
public abstract class WearableDeviceStateApi {
    public static InterfaceC881448s CONVERTER = new C187158rI(83);

    /* loaded from: classes5.dex */
    public final class CProxy extends WearableDeviceStateApi {
        public static long sMcfTypeId;
        public final NativeHolder mNativeHolder;

        static {
            C8PA.A00();
        }

        public CProxy(NativeHolder nativeHolder) {
            this.mNativeHolder = nativeHolder;
        }

        public static native WearableDeviceStateApi createFromMcfType(McfReference mcfReference);

        private native boolean nativeEquals(Object obj);

        public static native long nativeGetMcfTypeId();

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !(obj instanceof WearableDeviceStateApi)) {
                return false;
            }
            return nativeEquals(obj);
        }

        public native int hashCode();

        @Override // com.facebook.rsys.wearabledevicestate.gen.WearableDeviceStateApi
        public native void setWearableAudioState(boolean z);

        @Override // com.facebook.rsys.wearabledevicestate.gen.WearableDeviceStateApi
        public native void setWearableVideoState(boolean z);
    }

    public abstract void setWearableAudioState(boolean z);

    public abstract void setWearableVideoState(boolean z);
}
