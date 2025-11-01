package com.messagingclient.deliverykit.mdcore.syncengine;

/* loaded from: classes11.dex */
public class MDCoreSyncEngineMCFBridgeCallbacks {

    public abstract class MDCoreSyncEngineDidIrisSubscribeCallback {
        private boolean callbackJNI(int i, long j, long j2) {
            return callback(i, j, j2);
        }

        public abstract boolean callback(int i, long j, long j2);
    }

    public abstract class MDCoreSyncEngineDidIrisUnsubscribeCallback {
        private boolean callbackJNI(boolean z, int i, boolean z2) {
            return callback(z, i, z2);
        }

        public abstract boolean callback(boolean z, int i, boolean z2);
    }

    public abstract class MDCoreSyncEngineDidReceiveDeltaCallback {
        private boolean callbackJNI(int i, byte[] bArr) {
            return callback(i, bArr);
        }

        public abstract boolean callback(int i, byte[] bArr);
    }

    public abstract class MDCoreSyncEngineDidReceiveResnapshotCallback {
        private boolean callbackJNI(int i, int i2, String str) {
            return callback(i, i2, str);
        }

        public abstract boolean callback(int i, int i2, String str);
    }

    public abstract class MDCoreSyncEngineFatalErrorHandler {
        private void callbackJNI(String str) {
            callback(str);
        }

        public abstract void callback(String str);
    }

    public abstract class MDCoreSyncEngineRequestCallback {
        private void callbackJNI(long j, int i) {
            callback(j, i);
        }

        public abstract void callback(long j, int i);
    }

    public abstract class MDCoreSyncEngineShouldExecuteSyncCallback {
        private boolean callbackJNI(int i) {
            return callback(i);
        }

        public abstract boolean callback(int i);
    }
}
