package com.meta.mfa.credentials;

import com.facebook.tigon.tigonhuc.HucClient;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p000X.AbstractC22363AkO;
import p000X.AbstractC33497Fqa;
import p000X.C05A;
import p000X.C0RU;
import p000X.C111075It;
import p000X.C24750yX;
import p000X.C2WP;
import p000X.C47R;
import p000X.C50260OIw;
import p000X.C50263OIz;
import p000X.C55073RZm;
import p000X.C5IV;
import p000X.MNK;
import p000X.OJ2;
import p000X.OJ6;
import p000X.OJ7;
import p000X.OJC;
import p000X.OZ0;

@Serializable
/* loaded from: classes9.dex */
public final class CreatePublicKeyCredentialRequestData {
    public static final C47R[] $childSerializers;
    public static final Companion Companion = new Companion();
    public final String attestation;
    public final List attestationFormats;
    public final AuthenticatorSelection authenticatorSelection;
    public final byte[] challenge;
    public final List excludeCredentials;
    public final Map extensions;
    public final List pubKeyCredParams;

    /* renamed from: rp */
    public final RelyingParty f3852rp;
    public final User user;

    public final class Companion {
        public final C47R serializer() {
            return C50263OIz.A00;
        }
    }

    static {
        C5IV c5iv = C5IV.A01;
        $childSerializers = new C47R[]{null, null, new C2WP(c5iv), null, new C2WP(OJ6.A00), null, null, new C2WP(OJ2.A00), new C111075It(c5iv, c5iv)};
    }

    public CreatePublicKeyCredentialRequestData(AuthenticatorSelection authenticatorSelection, String str, List list, byte[] bArr, List list2, RelyingParty relyingParty, User user, List list3, Map map) {
        AbstractC22363AkO.A0u(1, authenticatorSelection, bArr, list2, relyingParty);
        C24750yX.A0G(user, 7);
        C24750yX.A0G(map, 9);
        this.authenticatorSelection = authenticatorSelection;
        this.attestation = str;
        this.attestationFormats = list;
        this.challenge = bArr;
        this.pubKeyCredParams = list2;
        this.f3852rp = relyingParty;
        this.user = user;
        this.excludeCredentials = list3;
        this.extensions = map;
    }

    public static /* synthetic */ void getAttestation$annotations() {
    }

    public static /* synthetic */ void getAttestationFormats$annotations() {
    }

    public static /* synthetic */ void getAuthenticatorSelection$annotations() {
    }

    public static /* synthetic */ void getChallenge$annotations() {
    }

    public static /* synthetic */ void getExcludeCredentials$annotations() {
    }

    public static /* synthetic */ void getExtensions$annotations() {
    }

    public static /* synthetic */ void getPubKeyCredParams$annotations() {
    }

    public static /* synthetic */ void getRp$annotations() {
    }

    public static /* synthetic */ void getUser$annotations() {
    }

    public static final /* synthetic */ void write$Self$fbandroid_java_com_meta_mfa_credentials_credentials(CreatePublicKeyCredentialRequestData createPublicKeyCredentialRequestData, OZ0 oz0, SerialDescriptor serialDescriptor) {
        C47R[] c47rArr = $childSerializers;
        boolean zD7h = oz0.D7h();
        if (zD7h || !C24750yX.areEqual(createPublicKeyCredentialRequestData.authenticatorSelection, new AuthenticatorSelection("platform", "required", null, "preferred"))) {
            oz0.AR6(createPublicKeyCredentialRequestData.authenticatorSelection, C50260OIw.A00, serialDescriptor, 0);
        }
        if (zD7h || !C24750yX.areEqual(createPublicKeyCredentialRequestData.attestation, "indirect")) {
            oz0.AR5(createPublicKeyCredentialRequestData.attestation, C5IV.A01, serialDescriptor, 1);
        }
        if (zD7h || createPublicKeyCredentialRequestData.attestationFormats != null) {
            oz0.AR5(createPublicKeyCredentialRequestData.attestationFormats, c47rArr[2], serialDescriptor, 2);
        }
        oz0.AR6(createPublicKeyCredentialRequestData.challenge, C55073RZm.A00, serialDescriptor, 3);
        oz0.AR6(createPublicKeyCredentialRequestData.pubKeyCredParams, c47rArr[4], serialDescriptor, 4);
        oz0.AR6(createPublicKeyCredentialRequestData.f3852rp, OJ7.A00, serialDescriptor, 5);
        oz0.AR6(createPublicKeyCredentialRequestData.user, OJC.A00, serialDescriptor, 6);
        if (zD7h || createPublicKeyCredentialRequestData.excludeCredentials != null) {
            oz0.AR5(createPublicKeyCredentialRequestData.excludeCredentials, c47rArr[7], serialDescriptor, 7);
        }
        if (zD7h || !C24750yX.areEqual(createPublicKeyCredentialRequestData.extensions, C05A.A0E())) {
            oz0.AR6(createPublicKeyCredentialRequestData.extensions, c47rArr[8], serialDescriptor, 8);
        }
    }

    public final String getAttestation() {
        return this.attestation;
    }

    public final List getAttestationFormats() {
        return this.attestationFormats;
    }

    public final AuthenticatorSelection getAuthenticatorSelection() {
        return this.authenticatorSelection;
    }

    public final byte[] getChallenge() {
        return this.challenge;
    }

    public final List getExcludeCredentials() {
        return this.excludeCredentials;
    }

    public final Map getExtensions() {
        return this.extensions;
    }

    public final List getPubKeyCredParams() {
        return this.pubKeyCredParams;
    }

    public final RelyingParty getRp() {
        return this.f3852rp;
    }

    public final User getUser() {
        return this.user;
    }

    public /* synthetic */ CreatePublicKeyCredentialRequestData(AuthenticatorSelection authenticatorSelection, String str, List list, byte[] bArr, List list2, RelyingParty relyingParty, User user, List list3, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new AuthenticatorSelection("platform", "required", null, "preferred") : authenticatorSelection, (i & 2) != 0 ? "indirect" : str, (i & 4) != 0 ? null : list, bArr, list2, relyingParty, user, (i & 128) != 0 ? null : list3, (i & 256) != 0 ? C05A.A0E() : map);
    }

    public /* synthetic */ CreatePublicKeyCredentialRequestData(int i, AuthenticatorSelection authenticatorSelection, String str, List list, byte[] bArr, List list2, RelyingParty relyingParty, User user, List list3, Map map, MNK mnk) {
        if (120 != (i & HucClient.BODY_UPLOAD_TIMEOUT_SECONDS)) {
            AbstractC33497Fqa.A00(C50263OIz.A01, i, HucClient.BODY_UPLOAD_TIMEOUT_SECONDS);
            throw C0RU.createAndThrow();
        }
        this.authenticatorSelection = (i & 1) == 0 ? new AuthenticatorSelection("platform", "required", null, "preferred") : authenticatorSelection;
        this.attestation = (i & 2) == 0 ? "indirect" : str;
        if ((i & 4) == 0) {
            this.attestationFormats = null;
        } else {
            this.attestationFormats = list;
        }
        this.challenge = bArr;
        this.pubKeyCredParams = list2;
        this.f3852rp = relyingParty;
        this.user = user;
        if ((i & 128) == 0) {
            this.excludeCredentials = null;
        } else {
            this.excludeCredentials = list3;
        }
        this.extensions = (i & 256) == 0 ? C05A.A0E() : map;
    }
}
