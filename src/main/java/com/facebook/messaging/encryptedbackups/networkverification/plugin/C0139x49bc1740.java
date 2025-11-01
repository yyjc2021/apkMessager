package com.facebook.messaging.encryptedbackups.networkverification.plugin;

import com.facebook.simplejni.NativeHolder;
import p000X.C20050pB;

/* renamed from: com.facebook.messaging.encryptedbackups.networkverification.plugin.MSGEncryptedBackupsNetworkVerificationKeyPersistencePluginCallbacks */
/* loaded from: classes11.dex */
public class C0139x49bc1740 {

    /* renamed from: com.facebook.messaging.encryptedbackups.networkverification.plugin.MSGEncryptedBackupsNetworkVerificationKeyPersistencePluginCallbacks$MEBNetworkVerificationPersistKeyCallback */
    /* loaded from: classes9.dex */
    public class MEBNetworkVerificationPersistKeyCallback {
        public final NativeHolder mNativeHolder;

        static {
            C20050pB.loadLibrary("MSGEncryptedBackupsNetworkVerificationKeyPersistencePluginjni");
        }

        public MEBNetworkVerificationPersistKeyCallback(NativeHolder nativeHolder) {
            this.mNativeHolder = nativeHolder;
        }

        private native void runJNI(boolean z);

        public void run(boolean z) {
            runJNI(z);
        }
    }
}
