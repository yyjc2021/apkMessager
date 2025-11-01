package com.meta.mfa.credentials;

import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p000X.AbstractC22363AkO;
import p000X.AbstractC33497Fqa;
import p000X.C0RU;
import p000X.C47R;
import p000X.MNK;
import p000X.OJA;
import p000X.OZ0;

@Serializable
/* loaded from: classes9.dex */
public final class SignalCurrentUserDetailsRequest {
    public static final Companion Companion = new Companion();
    public final String displayName;
    public final String name;
    public final String rpId;
    public final String userId;

    public final class Companion {
        public final C47R serializer() {
            return OJA.A00;
        }
    }

    public SignalCurrentUserDetailsRequest(String str, String str2, String str3, String str4) {
        AbstractC22363AkO.A1U(str, str2, str3, str4);
        this.rpId = str;
        this.userId = str2;
        this.name = str3;
        this.displayName = str4;
    }

    public static /* synthetic */ void getDisplayName$annotations() {
    }

    public static /* synthetic */ void getName$annotations() {
    }

    public static /* synthetic */ void getRpId$annotations() {
    }

    public static /* synthetic */ void getUserId$annotations() {
    }

    public static final /* synthetic */ void write$Self$fbandroid_java_com_meta_mfa_credentials_credentials(SignalCurrentUserDetailsRequest signalCurrentUserDetailsRequest, OZ0 oz0, SerialDescriptor serialDescriptor) {
        oz0.ARA(signalCurrentUserDetailsRequest.rpId, serialDescriptor, 0);
        oz0.ARA(signalCurrentUserDetailsRequest.userId, serialDescriptor, 1);
        oz0.ARA(signalCurrentUserDetailsRequest.name, serialDescriptor, 2);
        oz0.ARA(signalCurrentUserDetailsRequest.displayName, serialDescriptor, 3);
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final String getName() {
        return this.name;
    }

    public final String getRpId() {
        return this.rpId;
    }

    public final String getUserId() {
        return this.userId;
    }

    public /* synthetic */ SignalCurrentUserDetailsRequest(int i, String str, String str2, String str3, String str4, MNK mnk) {
        if (15 != (i & 15)) {
            AbstractC33497Fqa.A00(OJA.A01, i, 15);
            throw C0RU.createAndThrow();
        }
        this.rpId = str;
        this.userId = str2;
        this.name = str3;
        this.displayName = str4;
    }
}
