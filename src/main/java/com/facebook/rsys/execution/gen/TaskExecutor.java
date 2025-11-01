package com.facebook.rsys.execution.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.msys.mci.Execution;
import com.facebook.simplejni.NativeHolder;
import p000X.AbstractC198899aa;
import p000X.C187158rI;
import p000X.C20050pB;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public abstract class TaskExecutor {
    public static InterfaceC881448s CONVERTER = C187158rI.A00(34);

    public final class CProxy extends TaskExecutor {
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

        public static native TaskExecutor createFromMcfType(McfReference mcfReference);

        private native boolean nativeEquals(Object obj);

        public static native long nativeGetMcfTypeId();

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !(obj instanceof TaskExecutor)) {
                return false;
            }
            return nativeEquals(obj);
        }

        @Override // com.facebook.rsys.execution.gen.TaskExecutor
        public native void execute(Task task, long j);

        public native int hashCode();

        @Override // com.facebook.rsys.execution.gen.TaskExecutor
        public native boolean isCurrent();
    }

    public abstract void execute(Task task, long j);

    public abstract boolean isCurrent();
}
