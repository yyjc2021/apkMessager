package com.meta.mfa.credentials;

import kotlinx.serialization.Serializable;
import p000X.AbstractC33497Fqa;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C47R;
import p000X.C50262OIy;
import p000X.MNK;

@Serializable
/* loaded from: classes9.dex */
public final class CreatePublicKeyCredentialRequest {
    public static final Companion Companion = new Companion();
    public final CreatePublicKeyCredentialRequestData publicKey;

    public final class Companion {
        public final C47R serializer() {
            return C50262OIy.A00;
        }
    }

    public CreatePublicKeyCredentialRequest(CreatePublicKeyCredentialRequestData createPublicKeyCredentialRequestData) {
        C24750yX.A0G(createPublicKeyCredentialRequestData, 1);
        this.publicKey = createPublicKeyCredentialRequestData;
    }

    public static /* synthetic */ void getPublicKey$annotations() {
    }

    public final CreatePublicKeyCredentialRequestData getPublicKey() {
        return this.publicKey;
    }

    public /* synthetic */ CreatePublicKeyCredentialRequest(int i, CreatePublicKeyCredentialRequestData createPublicKeyCredentialRequestData, MNK mnk) {
        if (1 != (i & 1)) {
            AbstractC33497Fqa.A00(C50262OIy.A01, i, 1);
            throw C0RU.createAndThrow();
        }
        this.publicKey = createPublicKeyCredentialRequestData;
    }
}
