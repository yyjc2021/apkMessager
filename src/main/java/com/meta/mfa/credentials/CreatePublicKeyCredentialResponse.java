package com.meta.mfa.credentials;

import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p000X.AbstractC22363AkO;
import p000X.AbstractC33497Fqa;
import p000X.C0RU;
import p000X.C47R;
import p000X.C55073RZm;
import p000X.MNK;
import p000X.OJ0;
import p000X.OJ1;
import p000X.OZ0;

@Serializable
/* loaded from: classes9.dex */
public final class CreatePublicKeyCredentialResponse {
    public static final Companion Companion = new Companion();
    public final String authenticatorAttachment;

    /* renamed from: id */
    public final String f3853id;
    public final byte[] rawId;
    public final CreatePublicKeyCredentialResponseData response;

    public final class Companion {
        public final C47R serializer() {
            return OJ0.A00;
        }
    }

    public CreatePublicKeyCredentialResponse(String str, byte[] bArr, String str2, CreatePublicKeyCredentialResponseData createPublicKeyCredentialResponseData) {
        AbstractC22363AkO.A1U(str, bArr, str2, createPublicKeyCredentialResponseData);
        this.f3853id = str;
        this.rawId = bArr;
        this.authenticatorAttachment = str2;
        this.response = createPublicKeyCredentialResponseData;
    }

    public static /* synthetic */ void getAuthenticatorAttachment$annotations() {
    }

    public static /* synthetic */ void getId$annotations() {
    }

    public static /* synthetic */ void getRawId$annotations() {
    }

    public static /* synthetic */ void getResponse$annotations() {
    }

    public static final /* synthetic */ void write$Self$fbandroid_java_com_meta_mfa_credentials_credentials(CreatePublicKeyCredentialResponse createPublicKeyCredentialResponse, OZ0 oz0, SerialDescriptor serialDescriptor) {
        oz0.ARA(createPublicKeyCredentialResponse.f3853id, serialDescriptor, 0);
        oz0.AR6(createPublicKeyCredentialResponse.rawId, C55073RZm.A00, serialDescriptor, 1);
        oz0.ARA(createPublicKeyCredentialResponse.authenticatorAttachment, serialDescriptor, 2);
        oz0.AR6(createPublicKeyCredentialResponse.response, OJ1.A00, serialDescriptor, 3);
    }

    public final String getAuthenticatorAttachment() {
        return this.authenticatorAttachment;
    }

    public final String getId() {
        return this.f3853id;
    }

    public final byte[] getRawId() {
        return this.rawId;
    }

    public final CreatePublicKeyCredentialResponseData getResponse() {
        return this.response;
    }

    public /* synthetic */ CreatePublicKeyCredentialResponse(int i, String str, byte[] bArr, String str2, CreatePublicKeyCredentialResponseData createPublicKeyCredentialResponseData, MNK mnk) {
        if (15 != (i & 15)) {
            AbstractC33497Fqa.A00(OJ0.A01, i, 15);
            throw C0RU.createAndThrow();
        }
        this.f3853id = str;
        this.rawId = bArr;
        this.authenticatorAttachment = str2;
        this.response = createPublicKeyCredentialResponseData;
    }
}
