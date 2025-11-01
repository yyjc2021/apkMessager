package com.meta.mfa.credentials;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p000X.AbstractC33497Fqa;
import p000X.AbstractC93764aE;
import p000X.C0RU;
import p000X.C17700kr;
import p000X.C24750yX;
import p000X.C2WP;
import p000X.C47R;
import p000X.C50256OIs;
import p000X.C55073RZm;
import p000X.C5IV;
import p000X.MNK;
import p000X.OJ4;
import p000X.OZ0;

@Serializable
/* loaded from: classes9.dex */
public final class GetCredentialRequestData {
    public final List allowCredentials;
    public final byte[] challenge;
    public final String mediation;
    public final String rpId;
    public final String userId;
    public final String userVerification;
    public static final Companion Companion = new Companion();
    public static final C47R[] $childSerializers = {null, null, null, null, new C2WP(C50256OIs.A00), null};

    public final class Companion {
        public final C47R serializer() {
            return OJ4.A00;
        }
    }

    public /* synthetic */ GetCredentialRequestData(int i, String str, String str2, String str3, byte[] bArr, List list, String str4, MNK mnk) {
        if (11 != (i & 11)) {
            AbstractC33497Fqa.A00(OJ4.A01, i, 11);
            throw C0RU.createAndThrow();
        }
        this.rpId = str;
        this.userId = str2;
        if ((i & 4) == 0) {
            this.userVerification = "preferred";
        } else {
            this.userVerification = str3;
        }
        this.challenge = bArr;
        if ((i & 16) == 0) {
            this.allowCredentials = C17700kr.A00;
        } else {
            this.allowCredentials = list;
        }
        if ((i & 32) == 0) {
            this.mediation = null;
        } else {
            this.mediation = str4;
        }
    }

    public static /* synthetic */ void getAllowCredentials$annotations() {
    }

    public static /* synthetic */ void getChallenge$annotations() {
    }

    public static /* synthetic */ void getMediation$annotations() {
    }

    public static /* synthetic */ void getRpId$annotations() {
    }

    public static /* synthetic */ void getUserId$annotations() {
    }

    public static /* synthetic */ void getUserVerification$annotations() {
    }

    public static final /* synthetic */ void write$Self$fbandroid_java_com_meta_mfa_credentials_credentials(GetCredentialRequestData getCredentialRequestData, OZ0 oz0, SerialDescriptor serialDescriptor) {
        C47R[] c47rArr = $childSerializers;
        oz0.ARA(getCredentialRequestData.rpId, serialDescriptor, 0);
        C5IV c5iv = C5IV.A01;
        oz0.AR5(getCredentialRequestData.userId, c5iv, serialDescriptor, 1);
        boolean zD7h = oz0.D7h();
        if (zD7h || !C24750yX.areEqual(getCredentialRequestData.userVerification, "preferred")) {
            oz0.ARA(getCredentialRequestData.userVerification, serialDescriptor, 2);
        }
        oz0.AR6(getCredentialRequestData.challenge, C55073RZm.A00, serialDescriptor, 3);
        if (zD7h || !C24750yX.areEqual(getCredentialRequestData.allowCredentials, C17700kr.A00)) {
            oz0.AR6(getCredentialRequestData.allowCredentials, c47rArr[4], serialDescriptor, 4);
        }
        if (zD7h || getCredentialRequestData.mediation != null) {
            oz0.AR5(getCredentialRequestData.mediation, c5iv, serialDescriptor, 5);
        }
    }

    public final List getAllowCredentials() {
        return this.allowCredentials;
    }

    public final byte[] getChallenge() {
        return this.challenge;
    }

    public final String getMediation() {
        return this.mediation;
    }

    public final String getRpId() {
        return this.rpId;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final String getUserVerification() {
        return this.userVerification;
    }

    public GetCredentialRequestData(String str, String str2, String str3, byte[] bArr, List list, String str4) {
        AbstractC93764aE.A0k(1, str, str3, bArr);
        C24750yX.A0G(list, 5);
        this.rpId = str;
        this.userId = str2;
        this.userVerification = str3;
        this.challenge = bArr;
        this.allowCredentials = list;
        this.mediation = str4;
    }

    public /* synthetic */ GetCredentialRequestData(String str, String str2, String str3, byte[] bArr, List list, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? "preferred" : str3, bArr, (i & 16) != 0 ? C17700kr.A00 : list, (i & 32) != 0 ? null : str4);
    }
}
