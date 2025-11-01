package com.meta.trusteddevice.attestation.credentialstore;

import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p000X.AbstractC165637oT;
import p000X.AbstractC33497Fqa;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C47R;
import p000X.C5IV;
import p000X.MNK;
import p000X.OJD;
import p000X.OJF;
import p000X.OZ0;

@Serializable
/* loaded from: classes9.dex */
public final class ExternalUser {
    public static final Companion Companion = new Companion();
    public final AttestedCredential attestedCredential;
    public final String externalUserId;
    public final String externalUserName;
    public final String externalUserOrigin;

    public final class Companion {
        public final C47R serializer() {
            return OJF.A00;
        }
    }

    public ExternalUser(String str, String str2, String str3, AttestedCredential attestedCredential) {
        AbstractC165637oT.A11(1, str, str2, attestedCredential);
        this.externalUserOrigin = str;
        this.externalUserId = str2;
        this.externalUserName = str3;
        this.attestedCredential = attestedCredential;
    }

    public static /* synthetic */ ExternalUser copy$default(ExternalUser externalUser, String str, String str2, String str3, AttestedCredential attestedCredential, int i, Object obj) {
        if ((i & 1) != 0) {
            str = externalUser.externalUserOrigin;
        }
        if ((i & 2) != 0) {
            str2 = externalUser.externalUserId;
        }
        if ((i & 4) != 0) {
            str3 = externalUser.externalUserName;
        }
        if ((i & 8) != 0) {
            attestedCredential = externalUser.attestedCredential;
        }
        return externalUser.copy(str, str2, str3, attestedCredential);
    }

    public static /* synthetic */ void getAttestedCredential$annotations() {
    }

    public static /* synthetic */ void getExternalUserId$annotations() {
    }

    public static /* synthetic */ void getExternalUserName$annotations() {
    }

    public static /* synthetic */ void getExternalUserOrigin$annotations() {
    }

    /* renamed from: write$Self$fbandroid_java_com_meta_trusteddevice_attestation_credentialstore_credentialstore */
    public static final /* synthetic */ void m466xeec9b416(ExternalUser externalUser, OZ0 oz0, SerialDescriptor serialDescriptor) {
        oz0.ARA(externalUser.externalUserOrigin, serialDescriptor, 0);
        oz0.ARA(externalUser.externalUserId, serialDescriptor, 1);
        oz0.AR5(externalUser.externalUserName, C5IV.A01, serialDescriptor, 2);
        oz0.AR6(externalUser.attestedCredential, OJD.A00, serialDescriptor, 3);
    }

    public final String component1() {
        return this.externalUserOrigin;
    }

    public final String component2() {
        return this.externalUserId;
    }

    public final String component3() {
        return this.externalUserName;
    }

    public final AttestedCredential component4() {
        return this.attestedCredential;
    }

    public final ExternalUser copy(String str, String str2, String str3, AttestedCredential attestedCredential) {
        C24750yX.A0I(str, str2);
        C24750yX.A0G(attestedCredential, 3);
        return new ExternalUser(str, str2, str3, attestedCredential);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ExternalUser) {
                ExternalUser externalUser = (ExternalUser) obj;
                if (!C24750yX.areEqual(this.externalUserOrigin, externalUser.externalUserOrigin) || !C24750yX.areEqual(this.externalUserId, externalUser.externalUserId) || !C24750yX.areEqual(this.externalUserName, externalUser.externalUserName) || !C24750yX.areEqual(this.attestedCredential, externalUser.attestedCredential)) {
                }
            }
            return false;
        }
        return true;
    }

    public final AttestedCredential getAttestedCredential() {
        return this.attestedCredential;
    }

    public final String getExternalUserId() {
        return this.externalUserId;
    }

    public final String getExternalUserName() {
        return this.externalUserName;
    }

    public final String getExternalUserOrigin() {
        return this.externalUserOrigin;
    }

    public int hashCode() {
        return C18N.A07(this.attestedCredential, (AnonymousClass001.A04(this.externalUserId, AbstractC93734aB.A03(this.externalUserOrigin)) + C18P.A05(this.externalUserName)) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ExternalUser(externalUserOrigin=");
        sbA0k.append(this.externalUserOrigin);
        sbA0k.append(", externalUserId=");
        sbA0k.append(this.externalUserId);
        sbA0k.append(", externalUserName=");
        sbA0k.append(this.externalUserName);
        sbA0k.append(", attestedCredential=");
        return AnonymousClass001.A0a(this.attestedCredential, sbA0k);
    }

    public /* synthetic */ ExternalUser(int i, String str, String str2, String str3, AttestedCredential attestedCredential, MNK mnk) {
        if (15 != (i & 15)) {
            AbstractC33497Fqa.A00(OJF.A01, i, 15);
            throw C0RU.createAndThrow();
        }
        this.externalUserOrigin = str;
        this.externalUserId = str2;
        this.externalUserName = str3;
        this.attestedCredential = attestedCredential;
    }
}
