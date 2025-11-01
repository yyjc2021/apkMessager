package com.facebook.rsys.cowatch.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.simplejni.NativeHolder;
import p000X.AbstractC56310S0c;
import p000X.InterfaceC881448s;
import p000X.S1J;

/* loaded from: classes11.dex */
public abstract class CowatchLiveClockProxy {
    public static InterfaceC881448s CONVERTER = S1J.A00(24);

    public final class CProxy extends CowatchLiveClockProxy {
        public static long sMcfTypeId;
        public final NativeHolder mNativeHolder;

        static {
            AbstractC56310S0c.A00();
        }

        public CProxy(NativeHolder nativeHolder) {
            this.mNativeHolder = nativeHolder;
        }

        public static native CowatchLiveClockProxy createFromMcfType(McfReference mcfReference);

        private native boolean nativeEquals(Object obj);

        public static native long nativeGetMcfTypeId();

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !(obj instanceof CowatchLiveClockProxy)) {
                return false;
            }
            return nativeEquals(obj);
        }

        @Override // com.facebook.rsys.cowatch.gen.CowatchLiveClockProxy
        public native long getCurrentTimeMs();

        public native int hashCode();

        @Override // com.facebook.rsys.cowatch.gen.CowatchLiveClockProxy
        public native void start();

        @Override // com.facebook.rsys.cowatch.gen.CowatchLiveClockProxy
        public native void stop();
    }

    public abstract long getCurrentTimeMs();

    public abstract void start();

    public abstract void stop();
}
