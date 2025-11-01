package com.meta.mfa.credentials;

import androidx.core.view.inputmethod.EditorInfoCompat;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p000X.AbstractC33497Fqa;
import p000X.C0RU;
import p000X.C18Q;
import p000X.C24750yX;
import p000X.C47R;
import p000X.C50259OIv;
import p000X.C50261OIx;
import p000X.C55081RZu;
import p000X.C5IV;
import p000X.MNK;
import p000X.OIH;
import p000X.OZ0;

@Serializable
/* loaded from: classes9.dex */
public final class ClientData {
    public static final Companion Companion = new Companion();
    public final String aaguid;
    public final String challenge;
    public final String credentialId;
    public final AuthDataFlags flags;
    public final String origin;
    public final String osType;
    public final String publicKey;
    public final Integer publicKeyAlgorithm;
    public final String rawId;
    public final String type;
    public final String userPreference;
    public final Boolean uvpaa;

    public final class Companion {
        public final C47R serializer() {
            return C50261OIx.A00;
        }
    }

    public /* synthetic */ ClientData(int i, String str, String str2, String str3, Boolean bool, String str4, String str5, String str6, String str7, String str8, Integer num, AuthDataFlags authDataFlags, String str9, MNK mnk) {
        if (7 != (i & 7)) {
            AbstractC33497Fqa.A00(C50261OIx.A01, i, 7);
            throw C0RU.createAndThrow();
        }
        this.type = str;
        this.challenge = str2;
        this.origin = str3;
        if ((i & 8) == 0) {
            this.uvpaa = null;
        } else {
            this.uvpaa = bool;
        }
        if ((i & 16) == 0) {
            this.userPreference = null;
        } else {
            this.userPreference = str4;
        }
        if ((i & 32) == 0) {
            this.aaguid = null;
        } else {
            this.aaguid = str5;
        }
        if ((i & 64) == 0) {
            this.osType = "Android";
        } else {
            this.osType = str6;
        }
        if ((i & 128) == 0) {
            this.credentialId = null;
        } else {
            this.credentialId = str7;
        }
        if ((i & 256) == 0) {
            this.publicKey = null;
        } else {
            this.publicKey = str8;
        }
        if ((i & 512) == 0) {
            this.publicKeyAlgorithm = null;
        } else {
            this.publicKeyAlgorithm = num;
        }
        if ((i & 1024) == 0) {
            this.flags = null;
        } else {
            this.flags = authDataFlags;
        }
        if ((i & EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH) == 0) {
            this.rawId = null;
        } else {
            this.rawId = str9;
        }
    }

    public static /* synthetic */ void getAaguid$annotations() {
    }

    public static /* synthetic */ void getChallenge$annotations() {
    }

    public static /* synthetic */ void getCredentialId$annotations() {
    }

    public static /* synthetic */ void getFlags$annotations() {
    }

    public static /* synthetic */ void getOrigin$annotations() {
    }

    public static /* synthetic */ void getOsType$annotations() {
    }

    public static /* synthetic */ void getPublicKey$annotations() {
    }

    public static /* synthetic */ void getPublicKeyAlgorithm$annotations() {
    }

    public static /* synthetic */ void getRawId$annotations() {
    }

    public static /* synthetic */ void getType$annotations() {
    }

    public static /* synthetic */ void getUserPreference$annotations() {
    }

    public static /* synthetic */ void getUvpaa$annotations() {
    }

    public static final /* synthetic */ void write$Self$fbandroid_java_com_meta_mfa_credentials_credentials(ClientData clientData, OZ0 oz0, SerialDescriptor serialDescriptor) {
        oz0.ARA(clientData.type, serialDescriptor, 0);
        oz0.ARA(clientData.challenge, serialDescriptor, 1);
        oz0.ARA(clientData.origin, serialDescriptor, 2);
        boolean zD7h = oz0.D7h();
        if (zD7h || clientData.uvpaa != null) {
            oz0.AR5(clientData.uvpaa, C55081RZu.A01, serialDescriptor, 3);
        }
        if (zD7h || clientData.userPreference != null) {
            oz0.AR5(clientData.userPreference, C5IV.A01, serialDescriptor, 4);
        }
        if (zD7h || clientData.aaguid != null) {
            oz0.AR5(clientData.aaguid, C5IV.A01, serialDescriptor, 5);
        }
        if (zD7h || !C24750yX.areEqual(clientData.osType, "Android")) {
            oz0.ARA(clientData.osType, serialDescriptor, 6);
        }
        if (zD7h || clientData.credentialId != null) {
            oz0.AR5(clientData.credentialId, C5IV.A01, serialDescriptor, 7);
        }
        if (zD7h || clientData.publicKey != null) {
            oz0.AR5(clientData.publicKey, C5IV.A01, serialDescriptor, 8);
        }
        if (zD7h || clientData.publicKeyAlgorithm != null) {
            oz0.AR5(clientData.publicKeyAlgorithm, OIH.A01, serialDescriptor, 9);
        }
        if (zD7h || clientData.flags != null) {
            oz0.AR5(clientData.flags, C50259OIv.A00, serialDescriptor, 10);
        }
        if (zD7h || clientData.rawId != null) {
            oz0.AR5(clientData.rawId, C5IV.A01, serialDescriptor, 11);
        }
    }

    public final String getAaguid() {
        return this.aaguid;
    }

    public final String getChallenge() {
        return this.challenge;
    }

    public final String getCredentialId() {
        return this.credentialId;
    }

    public final AuthDataFlags getFlags() {
        return this.flags;
    }

    public final String getOrigin() {
        return this.origin;
    }

    public final String getOsType() {
        return this.osType;
    }

    public final String getPublicKey() {
        return this.publicKey;
    }

    public final Integer getPublicKeyAlgorithm() {
        return this.publicKeyAlgorithm;
    }

    public final String getRawId() {
        return this.rawId;
    }

    public final String getType() {
        return this.type;
    }

    public final String getUserPreference() {
        return this.userPreference;
    }

    public final Boolean getUvpaa() {
        return this.uvpaa;
    }

    public ClientData(String str, String str2, String str3, Boolean bool, String str4, String str5, String str6, String str7, String str8, Integer num, AuthDataFlags authDataFlags, String str9) {
        C18Q.A0W(str, str2, str3);
        C24750yX.A0G(str6, 7);
        this.type = str;
        this.challenge = str2;
        this.origin = str3;
        this.uvpaa = bool;
        this.userPreference = str4;
        this.aaguid = str5;
        this.osType = str6;
        this.credentialId = str7;
        this.publicKey = str8;
        this.publicKeyAlgorithm = num;
        this.flags = authDataFlags;
        this.rawId = str9;
    }

    public /* synthetic */ ClientData(String str, String str2, String str3, Boolean bool, String str4, String str5, String str6, String str7, String str8, Integer num, AuthDataFlags authDataFlags, String str9, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i & 8) != 0 ? null : bool, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? "Android" : str6, (i & 128) != 0 ? null : str7, (i & 256) != 0 ? null : str8, (i & 512) != 0 ? null : num, (i & 1024) != 0 ? null : authDataFlags, (i & EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH) != 0 ? null : str9);
    }
}
