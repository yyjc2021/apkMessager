package com.meta.trusteddevice.attestation.credentialstore;

import java.util.Map;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p000X.AbstractC33497Fqa;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C111075It;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C47R;
import p000X.C5IV;
import p000X.MNK;
import p000X.OJE;
import p000X.OJG;
import p000X.OZ0;

@Serializable
/* loaded from: classes9.dex */
public final class AttestedCredentialData {
    public final Map profiles;
    public final String userId;
    public static final Companion Companion = new Companion();
    public static final C47R[] $childSerializers = {null, new C111075It(C5IV.A01, OJG.A00)};

    public final class Companion {
        public final C47R serializer() {
            return OJE.A00;
        }
    }

    public AttestedCredentialData(String str, Map map) {
        C18P.A1I(str, map);
        this.userId = str;
        this.profiles = map;
    }

    public static /* synthetic */ AttestedCredentialData copy$default(AttestedCredentialData attestedCredentialData, String str, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            str = attestedCredentialData.userId;
        }
        if ((i & 2) != 0) {
            map = attestedCredentialData.profiles;
        }
        C24750yX.A0I(str, map);
        return new AttestedCredentialData(str, map);
    }

    public static /* synthetic */ void getProfiles$annotations() {
    }

    public static /* synthetic */ void getUserId$annotations() {
    }

    /* renamed from: write$Self$fbandroid_java_com_meta_trusteddevice_attestation_credentialstore_credentialstore */
    public static final /* synthetic */ void m465xeec9b416(AttestedCredentialData attestedCredentialData, OZ0 oz0, SerialDescriptor serialDescriptor) {
        C47R[] c47rArr = $childSerializers;
        oz0.ARA(attestedCredentialData.userId, serialDescriptor, 0);
        oz0.AR6(attestedCredentialData.profiles, c47rArr[1], serialDescriptor, 1);
    }

    public final String component1() {
        return this.userId;
    }

    public final Map component2() {
        return this.profiles;
    }

    public final AttestedCredentialData copy(String str, Map map) {
        C24750yX.A0I(str, map);
        return new AttestedCredentialData(str, map);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AttestedCredentialData) {
                AttestedCredentialData attestedCredentialData = (AttestedCredentialData) obj;
                if (!C24750yX.areEqual(this.userId, attestedCredentialData.userId) || !C24750yX.areEqual(this.profiles, attestedCredentialData.profiles)) {
                }
            }
            return false;
        }
        return true;
    }

    public final Map getProfiles() {
        return this.profiles;
    }

    public final String getUserId() {
        return this.userId;
    }

    public int hashCode() {
        return C18N.A07(this.profiles, AbstractC93734aB.A03(this.userId));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AttestedCredentialData(userId=");
        sbA0k.append(this.userId);
        sbA0k.append(", profiles=");
        return AnonymousClass001.A0a(this.profiles, sbA0k);
    }

    public /* synthetic */ AttestedCredentialData(int i, String str, Map map, MNK mnk) {
        if (3 != (i & 3)) {
            AbstractC33497Fqa.A00(OJE.A01, i, 3);
            throw C0RU.createAndThrow();
        }
        this.userId = str;
        this.profiles = map;
    }
}
