package com.facebook.rsys.turnallocation.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.msys.mci.Execution;
import com.facebook.simplejni.NativeHolder;
import p000X.C187158rI;
import p000X.C20050pB;
import p000X.C8UO;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public abstract class TurnAllocationCallback {
    public static InterfaceC881448s CONVERTER = C187158rI.A00(71);

    public final class CProxy extends TurnAllocationCallback {
        public static long sMcfTypeId;
        public final NativeHolder mNativeHolder;

        static {
            if (C8UO.A00) {
                return;
            }
            Execution.initialize();
            C20050pB.loadLibrary("jniperflogger");
            C20050pB.loadLibrary("rsysturnallocationjni");
            C8UO.A00 = true;
        }

        public CProxy(NativeHolder nativeHolder) {
            this.mNativeHolder = nativeHolder;
        }

        public static native TurnAllocationCallback createFromMcfType(McfReference mcfReference);

        private native boolean nativeEquals(Object obj);

        public static native long nativeGetMcfTypeId();

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !(obj instanceof TurnAllocationCallback)) {
                return false;
            }
            return nativeEquals(obj);
        }

        @Override // com.facebook.rsys.turnallocation.gen.TurnAllocationCallback
        public native void error(String str, int i);

        public native int hashCode();

        @Override // com.facebook.rsys.turnallocation.gen.TurnAllocationCallback
        public native void success(String str);
    }

    public abstract void error(String str, int i);

    public abstract void success(String str);
}
