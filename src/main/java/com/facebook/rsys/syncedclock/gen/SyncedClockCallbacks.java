package com.facebook.rsys.syncedclock.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.msys.mci.Execution;
import com.facebook.simplejni.NativeHolder;
import p000X.AbstractC198929ad;
import p000X.C187158rI;
import p000X.C20050pB;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public abstract class SyncedClockCallbacks {
    public static InterfaceC881448s CONVERTER = C187158rI.A00(62);

    public final class CProxy extends SyncedClockCallbacks {
        public static long sMcfTypeId;
        public final NativeHolder mNativeHolder;

        static {
            if (AbstractC198929ad.A00) {
                return;
            }
            Execution.initialize();
            C20050pB.loadLibrary("jniperflogger");
            C20050pB.loadLibrary("rsyssyncedclockjni");
            AbstractC198929ad.A00 = true;
        }

        public CProxy(NativeHolder nativeHolder) {
            this.mNativeHolder = nativeHolder;
        }

        public static native SyncedClockCallbacks createFromMcfType(McfReference mcfReference);

        private native boolean nativeEquals(Object obj);

        public static native long nativeGetMcfTypeId();

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !(obj instanceof SyncedClockCallbacks)) {
                return false;
            }
            return nativeEquals(obj);
        }

        public native int hashCode();

        @Override // com.facebook.rsys.syncedclock.gen.SyncedClockCallbacks
        public native void sendErrorCallback();

        @Override // com.facebook.rsys.syncedclock.gen.SyncedClockCallbacks
        public native void sendSuccessCallback(long j, long j2, long j3, long j4);
    }

    public abstract void sendErrorCallback();

    public abstract void sendSuccessCallback(long j, long j2, long j3, long j4);
}
