package com.meta.mfa.credentials;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p000X.AbstractC33497Fqa;
import p000X.C0RU;
import p000X.C18P;
import p000X.C47R;
import p000X.C5IV;
import p000X.MNK;
import p000X.OIH;
import p000X.OJ1;
import p000X.OZ0;

@Serializable
/* loaded from: classes9.dex */
public final class CreatePublicKeyCredentialResponseData {
    public static final Companion Companion = new Companion();
    public final String attestationObject;
    public final String clientDataJSON;
    public final String publicKey;
    public final Integer publicKeyAlgorithm;

    public final class Companion {
        public final C47R serializer() {
            return OJ1.A00;
        }
    }

    public CreatePublicKeyCredentialResponseData(String str, String str2, Integer num, String str3) {
        C18P.A1I(str, str2);
        this.clientDataJSON = str;
        this.attestationObject = str2;
        this.publicKeyAlgorithm = num;
        this.publicKey = str3;
    }

    public static /* synthetic */ void getAttestationObject$annotations() {
    }

    public static /* synthetic */ void getClientDataJSON$annotations() {
    }

    public static /* synthetic */ void getPublicKey$annotations() {
    }

    public static /* synthetic */ void getPublicKeyAlgorithm$annotations() {
    }

    public static final /* synthetic */ void write$Self$fbandroid_java_com_meta_mfa_credentials_credentials(CreatePublicKeyCredentialResponseData createPublicKeyCredentialResponseData, OZ0 oz0, SerialDescriptor serialDescriptor) {
        oz0.ARA(createPublicKeyCredentialResponseData.clientDataJSON, serialDescriptor, 0);
        oz0.ARA(createPublicKeyCredentialResponseData.attestationObject, serialDescriptor, 1);
        boolean zD7h = oz0.D7h();
        if (zD7h || createPublicKeyCredentialResponseData.publicKeyAlgorithm != null) {
            oz0.AR5(createPublicKeyCredentialResponseData.publicKeyAlgorithm, OIH.A01, serialDescriptor, 2);
        }
        if (zD7h || createPublicKeyCredentialResponseData.publicKey != null) {
            oz0.AR5(createPublicKeyCredentialResponseData.publicKey, C5IV.A01, serialDescriptor, 3);
        }
    }

    public final String getAttestationObject() {
        return this.attestationObject;
    }

    public final String getClientDataJSON() {
        return this.clientDataJSON;
    }

    public final String getPublicKey() {
        return this.publicKey;
    }

    public final Integer getPublicKeyAlgorithm() {
        return this.publicKeyAlgorithm;
    }

    public /* synthetic */ CreatePublicKeyCredentialResponseData(String str, String str2, Integer num, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? null : num, (i & 8) != 0 ? null : str3);
    }

    public /* synthetic */ CreatePublicKeyCredentialResponseData(int i, String str, String str2, Integer num, String str3, MNK mnk) {
        if (3 != (i & 3)) {
            AbstractC33497Fqa.A00(OJ1.A01, i, 3);
            throw C0RU.createAndThrow();
        }
        this.clientDataJSON = str;
        this.attestationObject = str2;
        if ((i & 4) == 0) {
            this.publicKeyAlgorithm = null;
        } else {
            this.publicKeyAlgorithm = num;
        }
        if ((i & 8) == 0) {
            this.publicKey = null;
        } else {
            this.publicKey = str3;
        }
    }
}
