package com.meta.mfa.credentials;

import kotlinx.serialization.Serializable;
import p000X.AbstractC33497Fqa;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C47R;
import p000X.MNK;
import p000X.OJ3;

@Serializable
/* loaded from: classes9.dex */
public final class GetCredentialRequest {
    public static final Companion Companion = new Companion();
    public final GetCredentialRequestData publicKey;

    public final class Companion {
        public final C47R serializer() {
            return OJ3.A00;
        }
    }

    public GetCredentialRequest(GetCredentialRequestData getCredentialRequestData) {
        C24750yX.A0G(getCredentialRequestData, 1);
        this.publicKey = getCredentialRequestData;
    }

    public static /* synthetic */ void getPublicKey$annotations() {
    }

    public final GetCredentialRequestData getPublicKey() {
        return this.publicKey;
    }

    public /* synthetic */ GetCredentialRequest(int i, GetCredentialRequestData getCredentialRequestData, MNK mnk) {
        if (1 != (i & 1)) {
            AbstractC33497Fqa.A00(OJ3.A01, i, 1);
            throw C0RU.createAndThrow();
        }
        this.publicKey = getCredentialRequestData;
    }
}
