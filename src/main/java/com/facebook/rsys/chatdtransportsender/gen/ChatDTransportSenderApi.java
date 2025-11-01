package com.facebook.rsys.chatdtransportsender.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.mcs.SyncHandler;
import com.facebook.simplejni.NativeHolder;
import p000X.C187158rI;
import p000X.C8R1;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public abstract class ChatDTransportSenderApi {
    public static InterfaceC881448s CONVERTER = C187158rI.A00(23);

    public final class CProxy extends ChatDTransportSenderApi {
        public static long sMcfTypeId;
        public final NativeHolder mNativeHolder;

        static {
            C8R1.A00();
        }

        public CProxy(NativeHolder nativeHolder) {
            this.mNativeHolder = nativeHolder;
        }

        public static native ChatDTransportSenderApi createApiJni(AccountSession accountSession, int i, double d, int i2, int i3, boolean z, boolean z2, boolean z3, boolean z4, int i4, int i5);

        public static native ChatDTransportSenderApi createApiWithSyncJni(SyncHandler syncHandler, int i, double d, int i2, int i3, boolean z, boolean z2, boolean z3, boolean z4, int i4, int i5);

        public static native ChatDTransportSenderApi createFromMcfType(McfReference mcfReference);

        private native boolean nativeEquals(Object obj);

        public static native long nativeGetMcfTypeId();

        @Override // com.facebook.rsys.chatdtransportsender.gen.ChatDTransportSenderApi
        public native void activeConnection();

        @Override // com.facebook.rsys.chatdtransportsender.gen.ChatDTransportSenderApi
        public native void earlyConnection(int i);

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !(obj instanceof ChatDTransportSenderApi)) {
                return false;
            }
            return nativeEquals(obj);
        }

        @Override // com.facebook.rsys.chatdtransportsender.gen.ChatDTransportSenderApi
        public native boolean hasChatDSender();

        public native int hashCode();

        @Override // com.facebook.rsys.chatdtransportsender.gen.ChatDTransportSenderApi
        public native void idleConnection();

        @Override // com.facebook.rsys.chatdtransportsender.gen.ChatDTransportSenderApi
        public native void send(ChatDTransportSenderSendInput chatDTransportSenderSendInput);

        @Override // com.facebook.rsys.chatdtransportsender.gen.ChatDTransportSenderApi
        public native boolean shouldCreateMqttTransport();
    }

    public abstract void activeConnection();

    public abstract void earlyConnection(int i);

    public abstract boolean hasChatDSender();

    public abstract void idleConnection();

    public abstract void send(ChatDTransportSenderSendInput chatDTransportSenderSendInput);

    public abstract boolean shouldCreateMqttTransport();
}
