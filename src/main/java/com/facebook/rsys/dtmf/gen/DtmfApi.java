package com.facebook.rsys.dtmf.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.simplejni.NativeHolder;
import java.util.ArrayList;
import p000X.C187158rI;
import p000X.C8P6;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public abstract class DtmfApi {
    public static InterfaceC881448s CONVERTER = C187158rI.A00(31);

    public final class CProxy extends DtmfApi {
        public static long sMcfTypeId;
        public final NativeHolder mNativeHolder;

        static {
            C8P6.A00();
        }

        public CProxy(NativeHolder nativeHolder) {
            this.mNativeHolder = nativeHolder;
        }

        public static native DtmfApi createFromMcfType(McfReference mcfReference);

        private native boolean nativeEquals(Object obj);

        public static native long nativeGetMcfTypeId();

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !(obj instanceof DtmfApi)) {
                return false;
            }
            return nativeEquals(obj);
        }

        public native int hashCode();

        @Override // com.facebook.rsys.dtmf.gen.DtmfApi
        public native void sendDtmf(String str, ArrayList arrayList);

        @Override // com.facebook.rsys.dtmf.gen.DtmfApi
        public native void sendDtmfThroughWebrtc(String str);
    }

    public abstract void sendDtmf(String str, ArrayList arrayList);

    public abstract void sendDtmfThroughWebrtc(String str);
}
