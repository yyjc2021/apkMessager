package com.meta.mfa.credentials;

import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p000X.AbstractC33497Fqa;
import p000X.C0RU;
import p000X.C18Q;
import p000X.C47R;
import p000X.MNK;
import p000X.OJ8;
import p000X.OZ0;

@Serializable
/* loaded from: classes9.dex */
public final class Response {
    public static final Companion Companion = new Companion();
    public final String authenticatorData;
    public final String clientDataJSON;
    public final String signature;

    public final class Companion {
        public final C47R serializer() {
            return OJ8.A00;
        }
    }

    public Response(String str, String str2, String str3) {
        C18Q.A0W(str, str2, str3);
        this.clientDataJSON = str;
        this.authenticatorData = str2;
        this.signature = str3;
    }

    public static /* synthetic */ void getAuthenticatorData$annotations() {
    }

    public static /* synthetic */ void getClientDataJSON$annotations() {
    }

    public static /* synthetic */ void getSignature$annotations() {
    }

    public static final /* synthetic */ void write$Self$fbandroid_java_com_meta_mfa_credentials_credentials(Response response, OZ0 oz0, SerialDescriptor serialDescriptor) {
        oz0.ARA(response.clientDataJSON, serialDescriptor, 0);
        oz0.ARA(response.authenticatorData, serialDescriptor, 1);
        oz0.ARA(response.signature, serialDescriptor, 2);
    }

    public final String getAuthenticatorData() {
        return this.authenticatorData;
    }

    public final String getClientDataJSON() {
        return this.clientDataJSON;
    }

    public final String getSignature() {
        return this.signature;
    }

    public /* synthetic */ Response(int i, String str, String str2, String str3, MNK mnk) {
        if (7 != (i & 7)) {
            AbstractC33497Fqa.A00(OJ8.A01, i, 7);
            throw C0RU.createAndThrow();
        }
        this.clientDataJSON = str;
        this.authenticatorData = str2;
        this.signature = str3;
    }
}
