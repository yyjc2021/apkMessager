package com.facebook.mcrypto.mcc;

import com.facebook.simplejni.NativeHolder;
import p000X.C20050pB;

/* loaded from: classes11.dex */
public class AccountContext {
    public final NativeHolder mNativeHolder;

    static {
        C20050pB.loadLibrary("mcryptojni");
    }

    public AccountContext(NativeHolder nativeHolder) {
        this.mNativeHolder = nativeHolder;
    }

    public native String getFacebookUserID();
}
