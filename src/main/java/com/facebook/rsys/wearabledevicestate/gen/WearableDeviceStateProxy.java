package com.facebook.rsys.wearabledevicestate.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.simplejni.NativeHolder;
import p000X.C8PA;
import p000X.InterfaceC881448s;
import p000X.S1J;

/* loaded from: classes11.dex */
public abstract class WearableDeviceStateProxy {
    public static InterfaceC881448s CONVERTER = S1J.A00(122);

    public final class CProxy extends WearableDeviceStateProxy {
        public static long sMcfTypeId;
        public final NativeHolder mNativeHolder;

        static {
            C8PA.A00();
        }

        public CProxy(NativeHolder nativeHolder) {
            this.mNativeHolder = nativeHolder;
        }

        public static native WearableDeviceStateProxy createFromMcfType(McfReference mcfReference);

        private native boolean nativeEquals(Object obj);

        public static native long nativeGetMcfTypeId();

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !(obj instanceof WearableDeviceStateProxy)) {
                return false;
            }
            return nativeEquals(obj);
        }

        public native int hashCode();

        @Override // com.facebook.rsys.wearabledevicestate.gen.WearableDeviceStateProxy
        public native void setApi(WearableDeviceStateApi wearableDeviceStateApi);
    }

    public abstract void setApi(WearableDeviceStateApi wearableDeviceStateApi);
}
