package com.facebook.omnistore;

import com.facebook.jni.HybridData;
import p000X.C20050pB;

/* loaded from: classes2.dex */
public class OmnistoreMqtt {
    public static final OmnistoreMqtt $redex_init_class = null;
    public final HybridData mHybridData;

    public class PublishCallback {
        public final HybridData mHybridData;

        static {
            C20050pB.loadLibrary("omnistore");
        }

        public PublishCallback(HybridData hybridData) {
            this.mHybridData = hybridData;
        }

        private native void onFailureNative();

        private native void onSuccessNative();

        public void onFailure() {
            onFailureNative();
        }

        public void onSuccess() {
            onSuccessNative();
        }
    }

    public interface Publisher {
        void ensureConnection();

        void publishMessage(String str, byte[] bArr, PublishCallback publishCallback);
    }

    static {
        C20050pB.loadLibrary("omnistore");
    }

    public OmnistoreMqtt(Publisher publisher, OmnistoreCustomLogger omnistoreCustomLogger) {
        this.mHybridData = initHybrid(publisher, omnistoreCustomLogger);
    }

    private native MqttProtocolProvider getProtocolProviderNative();

    private native void handleOmnistoreSyncMessageNative(byte[] bArr);

    public static native HybridData initHybrid(Publisher publisher, OmnistoreCustomLogger omnistoreCustomLogger);

    private native void onConnectionEstablishedNative();

    private native void onConnectionLostNative();

    public MqttProtocolProvider getProtocolProvider() {
        return getProtocolProviderNative();
    }

    public void handleOmnistoreSyncMessage(byte[] bArr) {
        handleOmnistoreSyncMessageNative(bArr);
    }

    public void onConnectionEstablished() {
        onConnectionEstablishedNative();
    }
}
