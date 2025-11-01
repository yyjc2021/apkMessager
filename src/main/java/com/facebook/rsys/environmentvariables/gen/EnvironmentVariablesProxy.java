package com.facebook.rsys.environmentvariables.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.msys.mci.Execution;
import com.facebook.simplejni.NativeHolder;
import p000X.C187158rI;
import p000X.C20050pB;
import p000X.C8S3;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public abstract class EnvironmentVariablesProxy {
    public static InterfaceC881448s CONVERTER = C187158rI.A00(32);

    public final class CProxy extends EnvironmentVariablesProxy {
        public static long sMcfTypeId;
        public final NativeHolder mNativeHolder;

        static {
            if (C8S3.A00) {
                return;
            }
            Execution.initialize();
            C20050pB.loadLibrary("jniperflogger");
            C20050pB.loadLibrary("rsysenvvarsjni");
            C8S3.A00 = true;
        }

        public CProxy(NativeHolder nativeHolder) {
            this.mNativeHolder = nativeHolder;
        }

        public static native EnvironmentVariablesProxy createFromMcfType(McfReference mcfReference);

        public static native EnvironmentVariablesProxy createWithOverrides(EnvironmentVariablesProxy environmentVariablesProxy);

        private native boolean nativeEquals(Object obj);

        public static native long nativeGetMcfTypeId();

        @Override // com.facebook.rsys.environmentvariables.gen.EnvironmentVariablesProxy
        public native String copyValue(int i);

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !(obj instanceof EnvironmentVariablesProxy)) {
                return false;
            }
            return nativeEquals(obj);
        }

        public native int hashCode();
    }

    public abstract String copyValue(int i);
}
