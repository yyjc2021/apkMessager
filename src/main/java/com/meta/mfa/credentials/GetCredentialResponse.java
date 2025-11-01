package com.meta.mfa.credentials;

import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p000X.AbstractC22363AkO;
import p000X.AbstractC33497Fqa;
import p000X.C0RU;
import p000X.C47R;
import p000X.C55073RZm;
import p000X.MNK;
import p000X.OJ5;
import p000X.OJ8;
import p000X.OZ0;

@Serializable
/* loaded from: classes9.dex */
public final class GetCredentialResponse {
    public static final Companion Companion = new Companion();
    public final String authenticatorAttachment;

    /* renamed from: id */
    public final String f3855id;
    public final byte[] rawId;
    public final Response response;

    public final class Companion {
        public final C47R serializer() {
            return OJ5.A00;
        }
    }

    public GetCredentialResponse(String str, byte[] bArr, String str2, Response response) {
        AbstractC22363AkO.A1U(str, bArr, str2, response);
        this.f3855id = str;
        this.rawId = bArr;
        this.authenticatorAttachment = str2;
        this.response = response;
    }

    public static /* synthetic */ void getAuthenticatorAttachment$annotations() {
    }

    public static /* synthetic */ void getId$annotations() {
    }

    public static /* synthetic */ void getRawId$annotations() {
    }

    public static /* synthetic */ void getResponse$annotations() {
    }

    public static final /* synthetic */ void write$Self$fbandroid_java_com_meta_mfa_credentials_credentials(GetCredentialResponse getCredentialResponse, OZ0 oz0, SerialDescriptor serialDescriptor) {
        oz0.ARA(getCredentialResponse.f3855id, serialDescriptor, 0);
        oz0.AR6(getCredentialResponse.rawId, C55073RZm.A00, serialDescriptor, 1);
        oz0.ARA(getCredentialResponse.authenticatorAttachment, serialDescriptor, 2);
        oz0.AR6(getCredentialResponse.response, OJ8.A00, serialDescriptor, 3);
    }

    public final String getAuthenticatorAttachment() {
        return this.authenticatorAttachment;
    }

    public final String getId() {
        return this.f3855id;
    }

    public final byte[] getRawId() {
        return this.rawId;
    }

    public final Response getResponse() {
        return this.response;
    }

    public /* synthetic */ GetCredentialResponse(int i, String str, byte[] bArr, String str2, Response response, MNK mnk) {
        if (15 != (i & 15)) {
            AbstractC33497Fqa.A00(OJ5.A01, i, 15);
            throw C0RU.createAndThrow();
        }
        this.f3855id = str;
        this.rawId = bArr;
        this.authenticatorAttachment = str2;
        this.response = response;
    }
}
