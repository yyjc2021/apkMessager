package com.meta.trusteddevice.attestation.credentialstore;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p000X.AbstractC22360AkL;
import p000X.AbstractC22363AkO;
import p000X.AbstractC33497Fqa;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C47R;
import p000X.MNK;
import p000X.OJD;
import p000X.OZ0;

@Serializable
/* loaded from: classes9.dex */
public final class AttestedCredential {
    public static final Companion Companion = new Companion();
    public final String credentialId;
    public final String credentialType;
    public final String fingerprint;
    public final String keyAlias;
    public final String rawId;
    public final String registrationStatus;
    public final String userVerificationType;

    public final class Companion {
        public final C47R serializer() {
            return OJD.A00;
        }
    }

    public /* synthetic */ AttestedCredential(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, MNK mnk) {
        if (95 != (i & 95)) {
            AbstractC33497Fqa.A00(OJD.A01, i, 95);
            throw C0RU.createAndThrow();
        }
        this.credentialId = str;
        this.rawId = str2;
        this.keyAlias = str3;
        this.fingerprint = str4;
        this.credentialType = str5;
        if ((i & 32) == 0) {
            this.registrationStatus = "unregistered";
        } else {
            this.registrationStatus = str6;
        }
        this.userVerificationType = str7;
    }

    public static /* synthetic */ AttestedCredential copy$default(AttestedCredential attestedCredential, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, Object obj) {
        if ((i & 1) != 0) {
            str = attestedCredential.credentialId;
        }
        if ((i & 2) != 0) {
            str2 = attestedCredential.rawId;
        }
        if ((i & 4) != 0) {
            str3 = attestedCredential.keyAlias;
        }
        if ((i & 8) != 0) {
            str4 = attestedCredential.fingerprint;
        }
        if ((i & 16) != 0) {
            str5 = attestedCredential.credentialType;
        }
        if ((i & 32) != 0) {
            str6 = attestedCredential.registrationStatus;
        }
        if ((i & 64) != 0) {
            str7 = attestedCredential.userVerificationType;
        }
        return attestedCredential.copy(str, str2, str3, str4, str5, str6, str7);
    }

    public static /* synthetic */ void getCredentialId$annotations() {
    }

    public static /* synthetic */ void getCredentialType$annotations() {
    }

    public static /* synthetic */ void getFingerprint$annotations() {
    }

    public static /* synthetic */ void getKeyAlias$annotations() {
    }

    public static /* synthetic */ void getRawId$annotations() {
    }

    public static /* synthetic */ void getRegistrationStatus$annotations() {
    }

    public static /* synthetic */ void getUserVerificationType$annotations() {
    }

    /* renamed from: write$Self$fbandroid_java_com_meta_trusteddevice_attestation_credentialstore_credentialstore */
    public static final /* synthetic */ void m464xeec9b416(AttestedCredential attestedCredential, OZ0 oz0, SerialDescriptor serialDescriptor) {
        oz0.ARA(attestedCredential.credentialId, serialDescriptor, 0);
        oz0.ARA(attestedCredential.rawId, serialDescriptor, 1);
        oz0.ARA(attestedCredential.keyAlias, serialDescriptor, 2);
        oz0.ARA(attestedCredential.fingerprint, serialDescriptor, 3);
        oz0.ARA(attestedCredential.credentialType, serialDescriptor, 4);
        if (oz0.D7h() || !C24750yX.areEqual(attestedCredential.registrationStatus, "unregistered")) {
            oz0.ARA(attestedCredential.registrationStatus, serialDescriptor, 5);
        }
        oz0.ARA(attestedCredential.userVerificationType, serialDescriptor, 6);
    }

    public final String component1() {
        return this.credentialId;
    }

    public final String component2() {
        return this.rawId;
    }

    public final String component3() {
        return this.keyAlias;
    }

    public final String component4() {
        return this.fingerprint;
    }

    public final String component5() {
        return this.credentialType;
    }

    public final String component6() {
        return this.registrationStatus;
    }

    public final String component7() {
        return this.userVerificationType;
    }

    public final AttestedCredential copy(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        C24750yX.A0I(str, str2);
        AbstractC22363AkO.A1V(str3, str4, str5, str6, str7);
        return new AttestedCredential(str, str2, str3, str4, str5, str6, str7);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AttestedCredential) {
                AttestedCredential attestedCredential = (AttestedCredential) obj;
                if (!C24750yX.areEqual(this.credentialId, attestedCredential.credentialId) || !C24750yX.areEqual(this.rawId, attestedCredential.rawId) || !C24750yX.areEqual(this.keyAlias, attestedCredential.keyAlias) || !C24750yX.areEqual(this.fingerprint, attestedCredential.fingerprint) || !C24750yX.areEqual(this.credentialType, attestedCredential.credentialType) || !C24750yX.areEqual(this.registrationStatus, attestedCredential.registrationStatus) || !C24750yX.areEqual(this.userVerificationType, attestedCredential.userVerificationType)) {
                }
            }
            return false;
        }
        return true;
    }

    public final String getCredentialId() {
        return this.credentialId;
    }

    public final String getCredentialType() {
        return this.credentialType;
    }

    public final String getFingerprint() {
        return this.fingerprint;
    }

    public final String getKeyAlias() {
        return this.keyAlias;
    }

    public final String getRawId() {
        return this.rawId;
    }

    public final String getRegistrationStatus() {
        return this.registrationStatus;
    }

    public final String getUserVerificationType() {
        return this.userVerificationType;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.userVerificationType, AnonymousClass001.A04(this.registrationStatus, AnonymousClass001.A04(this.credentialType, AnonymousClass001.A04(this.fingerprint, AnonymousClass001.A04(this.keyAlias, AnonymousClass001.A04(this.rawId, AbstractC93734aB.A03(this.credentialId)))))));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AttestedCredential(credentialId=");
        sbA0k.append(this.credentialId);
        sbA0k.append(", rawId=");
        sbA0k.append(this.rawId);
        sbA0k.append(", keyAlias=");
        sbA0k.append(this.keyAlias);
        sbA0k.append(", fingerprint=");
        sbA0k.append(this.fingerprint);
        sbA0k.append(", credentialType=");
        sbA0k.append(this.credentialType);
        sbA0k.append(", registrationStatus=");
        sbA0k.append(this.registrationStatus);
        sbA0k.append(", userVerificationType=");
        return AbstractC22360AkL.A0t(this.userVerificationType, sbA0k);
    }

    public AttestedCredential(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        C24750yX.A0G(str, 1);
        AbstractC22363AkO.A1V(str2, str3, str4, str5, str6);
        C24750yX.A0G(str7, 7);
        this.credentialId = str;
        this.rawId = str2;
        this.keyAlias = str3;
        this.fingerprint = str4;
        this.credentialType = str5;
        this.registrationStatus = str6;
        this.userVerificationType = str7;
    }

    public /* synthetic */ AttestedCredential(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, (i & 32) != 0 ? "unregistered" : str6, str7);
    }
}
