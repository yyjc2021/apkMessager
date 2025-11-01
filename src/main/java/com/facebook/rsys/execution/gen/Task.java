package com.facebook.rsys.execution.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.msys.mci.Execution;
import com.facebook.simplejni.NativeHolder;
import p000X.AbstractC198899aa;
import p000X.C187158rI;
import p000X.C20050pB;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public abstract class Task {
    public static InterfaceC881448s CONVERTER = C187158rI.A00(33);

    public final class CProxy extends Task {
        public static long sMcfTypeId;
        public final NativeHolder mNativeHolder;

        static {
            if (AbstractC198899aa.A00) {
                return;
            }
            Execution.initialize();
            C20050pB.loadLibrary("jniperflogger");
            C20050pB.loadLibrary("rsysexecutionjni");
            AbstractC198899aa.A00 = true;
        }

        public CProxy(NativeHolder nativeHolder) {
            this.mNativeHolder = nativeHolder;
        }

        public static native Task createFromMcfType(McfReference mcfReference);

        private native boolean nativeEquals(Object obj);

        public static native long nativeGetMcfTypeId();

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !(obj instanceof Task)) {
                return false;
            }
            return nativeEquals(obj);
        }

        public native int hashCode();

        @Override // com.facebook.rsys.execution.gen.Task
        public native void run();
    }

    public abstract void run();
}
