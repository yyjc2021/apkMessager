package com.facebook.crypto.module;

import com.facebook.cipher.jni.CipherHybrid;
import com.facebook.crypto.keychain.KeyChain;
import com.facebook.jni.HybridData;
import p000X.C20050pB;

/* loaded from: classes2.dex */
public class LoggedInUserCryptoHybrid {
    public static LoggedInUserCryptoHybrid sInstance;
    public final HybridData mHybridData = initHybrid();

    static {
        C20050pB.loadLibrary("cryptojni");
    }

    public static native HybridData initHybrid();

    private native void setKeyChainNative(KeyChain keyChain);

    public native CipherHybrid createCipher();

    public void setKeyChain(KeyChain keyChain) {
        setKeyChainNative(keyChain);
    }

    public native void unsetKeyChain();
}
