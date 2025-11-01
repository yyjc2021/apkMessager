package com.meta.mfa.credentials;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p000X.C24750yX;
import p000X.C47R;
import p000X.C50260OIw;
import p000X.C55081RZu;
import p000X.C5IV;
import p000X.MNK;
import p000X.OZ0;

@Serializable
/* loaded from: classes9.dex */
public final class AuthenticatorSelection {
    public static final Companion Companion = new Companion();
    public final String authenticatorAttachment;
    public final Boolean requireResidentKey;
    public final String residentKey;
    public final String userVerification;

    public final class Companion {
        public final C47R serializer() {
            return C50260OIw.A00;
        }
    }

    public AuthenticatorSelection(String str, String str2, Boolean bool, String str3) {
        C24750yX.A0G(str3, 4);
        this.authenticatorAttachment = str;
        this.residentKey = str2;
        this.requireResidentKey = bool;
        this.userVerification = str3;
    }

    public static /* synthetic */ void getAuthenticatorAttachment$annotations() {
    }

    public static /* synthetic */ void getRequireResidentKey$annotations() {
    }

    public static /* synthetic */ void getResidentKey$annotations() {
    }

    public static /* synthetic */ void getUserVerification$annotations() {
    }

    public static final /* synthetic */ void write$Self$fbandroid_java_com_meta_mfa_credentials_credentials(AuthenticatorSelection authenticatorSelection, OZ0 oz0, SerialDescriptor serialDescriptor) {
        boolean zD7h = oz0.D7h();
        if (zD7h || !C24750yX.areEqual(authenticatorSelection.authenticatorAttachment, "platform")) {
            oz0.AR5(authenticatorSelection.authenticatorAttachment, C5IV.A01, serialDescriptor, 0);
        }
        if (zD7h || !C24750yX.areEqual(authenticatorSelection.residentKey, "required")) {
            oz0.AR5(authenticatorSelection.residentKey, C5IV.A01, serialDescriptor, 1);
        }
        if (zD7h || authenticatorSelection.requireResidentKey != null) {
            oz0.AR5(authenticatorSelection.requireResidentKey, C55081RZu.A01, serialDescriptor, 2);
        }
        if (zD7h || !C24750yX.areEqual(authenticatorSelection.userVerification, "preferred")) {
            oz0.ARA(authenticatorSelection.userVerification, serialDescriptor, 3);
        }
    }

    public final String getAuthenticatorAttachment() {
        return this.authenticatorAttachment;
    }

    public final Boolean getRequireResidentKey() {
        return this.requireResidentKey;
    }

    public final String getResidentKey() {
        return this.residentKey;
    }

    public final String getUserVerification() {
        return this.userVerification;
    }

    public /* synthetic */ AuthenticatorSelection(String str, String str2, Boolean bool, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "platform" : str, (i & 2) != 0 ? "required" : str2, (i & 4) != 0 ? null : bool, (i & 8) != 0 ? "preferred" : str3);
    }

    public /* synthetic */ AuthenticatorSelection(int i, String str, String str2, Boolean bool, String str3, MNK mnk) {
        this.authenticatorAttachment = (i & 1) == 0 ? "platform" : str;
        if ((i & 2) == 0) {
            this.residentKey = "required";
        } else {
            this.residentKey = str2;
        }
        if ((i & 4) == 0) {
            this.requireResidentKey = null;
        } else {
            this.requireResidentKey = bool;
        }
        if ((i & 8) == 0) {
            this.userVerification = "preferred";
        } else {
            this.userVerification = str3;
        }
    }

    public AuthenticatorSelection() {
        this("platform", "required", null, "preferred");
    }
}
