package com.meta.mfa.credentials;

import java.util.List;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p000X.AbstractC33497Fqa;
import p000X.C0RU;
import p000X.C18Q;
import p000X.C2WP;
import p000X.C47R;
import p000X.C5IV;
import p000X.MNK;
import p000X.OJ9;
import p000X.OZ0;

@Serializable
/* loaded from: classes9.dex */
public final class SignalAllAcceptedCredentialsRequest {
    public final List allAcceptedCredentialIds;
    public final String rpId;
    public final String userId;
    public static final Companion Companion = new Companion();
    public static final C47R[] $childSerializers = {null, null, new C2WP(C5IV.A01)};

    public final class Companion {
        public final C47R serializer() {
            return OJ9.A00;
        }
    }

    public SignalAllAcceptedCredentialsRequest(String str, String str2, List list) {
        C18Q.A0W(str, str2, list);
        this.rpId = str;
        this.userId = str2;
        this.allAcceptedCredentialIds = list;
    }

    public static /* synthetic */ void getAllAcceptedCredentialIds$annotations() {
    }

    public static /* synthetic */ void getRpId$annotations() {
    }

    public static /* synthetic */ void getUserId$annotations() {
    }

    public static final /* synthetic */ void write$Self$fbandroid_java_com_meta_mfa_credentials_credentials(SignalAllAcceptedCredentialsRequest signalAllAcceptedCredentialsRequest, OZ0 oz0, SerialDescriptor serialDescriptor) {
        C47R[] c47rArr = $childSerializers;
        oz0.ARA(signalAllAcceptedCredentialsRequest.rpId, serialDescriptor, 0);
        oz0.ARA(signalAllAcceptedCredentialsRequest.userId, serialDescriptor, 1);
        oz0.AR6(signalAllAcceptedCredentialsRequest.allAcceptedCredentialIds, c47rArr[2], serialDescriptor, 2);
    }

    public final List getAllAcceptedCredentialIds() {
        return this.allAcceptedCredentialIds;
    }

    public final String getRpId() {
        return this.rpId;
    }

    public final String getUserId() {
        return this.userId;
    }

    public /* synthetic */ SignalAllAcceptedCredentialsRequest(int i, String str, String str2, List list, MNK mnk) {
        if (7 != (i & 7)) {
            AbstractC33497Fqa.A00(OJ9.A01, i, 7);
            throw C0RU.createAndThrow();
        }
        this.rpId = str;
        this.userId = str2;
        this.allAcceptedCredentialIds = list;
    }
}
