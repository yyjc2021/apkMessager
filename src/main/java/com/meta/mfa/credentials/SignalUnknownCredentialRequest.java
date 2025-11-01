package com.meta.mfa.credentials;

import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p000X.AbstractC33497Fqa;
import p000X.C0RU;
import p000X.C18P;
import p000X.C47R;
import p000X.MNK;
import p000X.OJB;
import p000X.OZ0;

@Serializable
/* loaded from: classes9.dex */
public final class SignalUnknownCredentialRequest {
    public static final Companion Companion = new Companion();
    public final String credentialId;
    public final String rpId;

    public final class Companion {
        public final C47R serializer() {
            return OJB.A00;
        }
    }

    public SignalUnknownCredentialRequest(String str, String str2) {
        C18P.A1I(str, str2);
        this.rpId = str;
        this.credentialId = str2;
    }

    public static /* synthetic */ void getCredentialId$annotations() {
    }

    public static /* synthetic */ void getRpId$annotations() {
    }

    public static final /* synthetic */ void write$Self$fbandroid_java_com_meta_mfa_credentials_credentials(SignalUnknownCredentialRequest signalUnknownCredentialRequest, OZ0 oz0, SerialDescriptor serialDescriptor) {
        oz0.ARA(signalUnknownCredentialRequest.rpId, serialDescriptor, 0);
        oz0.ARA(signalUnknownCredentialRequest.credentialId, serialDescriptor, 1);
    }

    public final String getCredentialId() {
        return this.credentialId;
    }

    public final String getRpId() {
        return this.rpId;
    }

    public /* synthetic */ SignalUnknownCredentialRequest(int i, String str, String str2, MNK mnk) {
        if (3 != (i & 3)) {
            AbstractC33497Fqa.A00(OJB.A01, i, 3);
            throw C0RU.createAndThrow();
        }
        this.rpId = str;
        this.credentialId = str2;
    }
}
