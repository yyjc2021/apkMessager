package com.facebook.privacy.e2ee;

import p000X.MHF;

/* loaded from: classes9.dex */
public interface PublicKeyUploader {

    public interface Callback {
        void onFailure(Throwable th);

        void onSuccess();
    }

    void uploadPublicKey(byte[] bArr, PublicKeyType publicKeyType, MHF mhf, int i, Callback callback);
}
