package com.facebook.rsys.transport.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.simplejni.NativeHolder;
import p000X.AbstractC118495hp;
import p000X.C187158rI;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public abstract class SignalingTransportProxy {
    public static InterfaceC881448s CONVERTER = C187158rI.A00(65);

    /* loaded from: classes4.dex */
    public final class CProxy extends SignalingTransportProxy {
        public static long sMcfTypeId;
        public final NativeHolder mNativeHolder;

        static {
            AbstractC118495hp.A00();
        }

        public CProxy(NativeHolder nativeHolder) {
            this.mNativeHolder = nativeHolder;
        }

        public static native SignalingTransportProxy createFromMcfType(McfReference mcfReference);

        private native boolean nativeEquals(Object obj);

        public static native long nativeGetMcfTypeId();

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !(obj instanceof SignalingTransportProxy)) {
                return false;
            }
            return nativeEquals(obj);
        }

        @Override // com.facebook.rsys.transport.gen.SignalingTransportProxy
        public native SignalingTransportSink getTransportSink();

        public native int hashCode();

        @Override // com.facebook.rsys.transport.gen.SignalingTransportProxy
        public native void onStatusUpdate(StatusUpdate statusUpdate);

        @Override // com.facebook.rsys.transport.gen.SignalingTransportProxy
        public native void sendSignalingMessage(SignalingMessage signalingMessage, SignalingTransportCallback signalingTransportCallback, SignalingTransportCallbackExt signalingTransportCallbackExt, int i);

        @Override // com.facebook.rsys.transport.gen.SignalingTransportProxy
        public native void setSink(SignalingTransportSink signalingTransportSink);
    }

    public abstract SignalingTransportSink getTransportSink();

    public abstract void onStatusUpdate(StatusUpdate statusUpdate);

    public abstract void sendSignalingMessage(SignalingMessage signalingMessage, SignalingTransportCallback signalingTransportCallback, SignalingTransportCallbackExt signalingTransportCallbackExt, int i);

    public abstract void setSink(SignalingTransportSink signalingTransportSink);
}
