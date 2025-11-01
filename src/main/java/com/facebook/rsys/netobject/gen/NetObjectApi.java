package com.facebook.rsys.netobject.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.rsys.execution.gen.TaskExecutor;
import com.facebook.rsys.realtimesession.gen.RealtimeSessionCreateParams;
import com.facebook.simplejni.NativeHolder;
import p000X.AbstractC58288T7z;
import p000X.C36502HVw;
import p000X.InterfaceC881448s;

/* loaded from: classes8.dex */
public abstract class NetObjectApi {
    public static InterfaceC881448s CONVERTER = new C36502HVw(19);

    public final class CProxy extends NetObjectApi {
        public static long sMcfTypeId;
        public final NativeHolder mNativeHolder;

        static {
            AbstractC58288T7z.A00();
        }

        public CProxy(NativeHolder nativeHolder) {
            this.mNativeHolder = nativeHolder;
        }

        public static native NetObjectApi createFromMcfType(McfReference mcfReference);

        private native boolean nativeEquals(Object obj);

        public static native long nativeGetMcfTypeId();

        @Override // com.facebook.rsys.netobject.gen.NetObjectApi
        public native void createSession(TaskExecutor taskExecutor, RealtimeSessionCreateParams realtimeSessionCreateParams, NetObjectSessionCreationConfig netObjectSessionCreationConfig, NetObjectSessionCallback netObjectSessionCallback);

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !(obj instanceof NetObjectApi)) {
                return false;
            }
            return nativeEquals(obj);
        }

        public native int hashCode();
    }

    public abstract void createSession(TaskExecutor taskExecutor, RealtimeSessionCreateParams realtimeSessionCreateParams, NetObjectSessionCreationConfig netObjectSessionCreationConfig, NetObjectSessionCallback netObjectSessionCallback);
}
