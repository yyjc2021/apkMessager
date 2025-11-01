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
import p000X.OJF;
import p000X.OJG;
import p000X.OZ0;

@Serializable
/* loaded from: classes9.dex */
public final class Profile {
    public final Map boundExternalUsers;
    public final String profileId;
    public static final Companion Companion = new Companion();
    public static final C47R[] $childSerializers = {null, new C111075It(C5IV.A01, OJF.A00)};

    public final class Companion {
        public final C47R serializer() {
            return OJG.A00;
        }
    }

    public Profile(String str, Map map) {
        C18P.A1I(str, map);
        this.profileId = str;
        this.boundExternalUsers = map;
    }

    public static /* synthetic */ Profile copy$default(Profile profile, String str, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            str = profile.profileId;
        }
        if ((i & 2) != 0) {
            map = profile.boundExternalUsers;
        }
        C24750yX.A0I(str, map);
        return new Profile(str, map);
    }

    public static /* synthetic */ void getBoundExternalUsers$annotations() {
    }

    public static /* synthetic */ void getProfileId$annotations() {
    }

    /* renamed from: write$Self$fbandroid_java_com_meta_trusteddevice_attestation_credentialstore_credentialstore */
    public static final /* synthetic */ void m467xeec9b416(Profile profile, OZ0 oz0, SerialDescriptor serialDescriptor) {
        C47R[] c47rArr = $childSerializers;
        oz0.ARA(profile.profileId, serialDescriptor, 0);
        oz0.AR6(profile.boundExternalUsers, c47rArr[1], serialDescriptor, 1);
    }

    public final String component1() {
        return this.profileId;
    }

    public final Map component2() {
        return this.boundExternalUsers;
    }

    public final Profile copy(String str, Map map) {
        C24750yX.A0I(str, map);
        return new Profile(str, map);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof Profile) {
                Profile profile = (Profile) obj;
                if (!C24750yX.areEqual(this.profileId, profile.profileId) || !C24750yX.areEqual(this.boundExternalUsers, profile.boundExternalUsers)) {
                }
            }
            return false;
        }
        return true;
    }

    public final Map getBoundExternalUsers() {
        return this.boundExternalUsers;
    }

    public final String getProfileId() {
        return this.profileId;
    }

    public int hashCode() {
        return C18N.A07(this.boundExternalUsers, AbstractC93734aB.A03(this.profileId));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Profile(profileId=");
        sbA0k.append(this.profileId);
        sbA0k.append(", boundExternalUsers=");
        return AnonymousClass001.A0a(this.boundExternalUsers, sbA0k);
    }

    public /* synthetic */ Profile(int i, String str, Map map, MNK mnk) {
        if (3 != (i & 3)) {
            AbstractC33497Fqa.A00(OJG.A01, i, 3);
            throw C0RU.createAndThrow();
        }
        this.profileId = str;
        this.boundExternalUsers = map;
    }
}
