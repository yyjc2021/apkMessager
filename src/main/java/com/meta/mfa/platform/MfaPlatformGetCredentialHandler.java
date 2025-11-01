package com.meta.mfa.platform;

import android.content.Context;
import com.meta.mfa.credentials.AllowCredential;
import com.meta.mfa.credentials.ClientData;
import com.meta.mfa.credentials.GetCredentialRequest;
import com.meta.mfa.credentials.GetCredentialRequestData;
import com.meta.mfa.credentials.GetCredentialResponse;
import com.meta.mfa.credentials.Response;
import com.meta.trusteddevice.attestation.credentialstore.ExternalUser;
import java.security.PublicKey;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC165617oR;
import p000X.AbstractC44812L6r;
import p000X.AbstractC44813L6s;
import p000X.AbstractC47453MiN;
import p000X.AbstractC48713NMm;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C14O;
import p000X.C22712AqD;
import p000X.C24750yX;
import p000X.C47873Mpi;
import p000X.C47874Mpj;
import p000X.C48150Muj;
import p000X.C48366N0i;
import p000X.C50261OIx;
import p000X.C5I4;
import p000X.InterfaceC09350Kg;
import p000X.M7W;
import p000X.MGA;
import p000X.MMG;
import p000X.MXh;
import p000X.NBK;
import p000X.NM7;
import p000X.OQB;
import p000X.OQC;

/* loaded from: classes9.dex */
public final class MfaPlatformGetCredentialHandler {
    public Context A00;
    public C47873Mpi A01;
    public C47874Mpj A02;
    public MXh A03;
    public MfaUserVerifier A04;
    public NM7 A05;
    public String A06;
    public Function0 A07;
    public Function1 A08;

    /* JADX WARN: Removed duplicated region for block: B:48:0x01cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(GetCredentialRequest getCredentialRequest, InterfaceC09350Kg interfaceC09350Kg) {
        C22712AqD c22712AqD;
        ExternalUser externalUser;
        MfaPlatformGetCredentialHandler mfaPlatformGetCredentialHandler;
        Object obj;
        GetCredentialRequest getCredentialRequest2 = getCredentialRequest;
        if (C22712AqD.A02(44, interfaceC09350Kg)) {
            c22712AqD = (C22712AqD) interfaceC09350Kg;
            int i = c22712AqD.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22712AqD.A00 = i - Integer.MIN_VALUE;
            } else {
                c22712AqD = new C22712AqD(this, interfaceC09350Kg, 44);
            }
        }
        Object obj2 = c22712AqD.A04;
        C0AY c0ay = C0AY.A02;
        int i2 = c22712AqD.A00;
        if (i2 == 0) {
            C0AX.A01(obj2);
            if (getCredentialRequest2.publicKey.allowCredentials.isEmpty()) {
                throw new MMG("NotFoundError", "Allowed credential ids are empty", false);
            }
            List list = getCredentialRequest2.publicKey.allowCredentials;
            ArrayList arrayListA1R = AnonymousClass177.A1R(list);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                byte[] bArr = ((AllowCredential) it.next()).f3851id;
                C5I4 c5i4 = NBK.A00;
                C24750yX.A0G(bArr, 0);
                arrayListA1R.add(AbstractC44812L6r.A16(bArr));
            }
            externalUser = (ExternalUser) this.A05.A02(this.A06, getCredentialRequest2.publicKey.userId, arrayListA1R, false).A00(OQB.A00, OQC.A00);
            String str = externalUser.attestedCredential.userVerificationType;
            if (C24750yX.areEqual(str, "required")) {
                if (!C24750yX.areEqual(getCredentialRequest2.publicKey.userVerification, "required")) {
                    throw new MMG("NotAllowedError", "Get request input parameter incorrect: user verification", true);
                }
            } else if (C24750yX.areEqual(str, "preferred") && !AbstractC165617oR.A0y("required", "preferred").contains(getCredentialRequest2.publicKey.userVerification)) {
                throw new MMG("NotAllowedError", "Get request input parameter incorrect: user verification", true);
            }
            MfaUserVerifier mfaUserVerifier = this.A04;
            GetCredentialRequestData getCredentialRequestData = getCredentialRequest2.publicKey;
            String str2 = getCredentialRequestData.userVerification;
            String str3 = getCredentialRequestData.rpId;
            Boolean boolValueOf = Boolean.valueOf(getCredentialRequestData.allowCredentials.isEmpty());
            c22712AqD.A01 = this;
            c22712AqD.A02 = getCredentialRequest2;
            c22712AqD.A03 = externalUser;
            c22712AqD.A00 = 1;
            Enum enumA01 = mfaUserVerifier.A01(null, boolValueOf, str2, str3, c22712AqD);
            if (enumA01 == c0ay) {
                return c0ay;
            }
            mfaPlatformGetCredentialHandler = this;
            obj = enumA01;
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            externalUser = (ExternalUser) c22712AqD.A03;
            getCredentialRequest2 = (GetCredentialRequest) c22712AqD.A02;
            mfaPlatformGetCredentialHandler = (MfaPlatformGetCredentialHandler) c22712AqD.A01;
            C0AX.A01(obj2);
            obj = obj2;
        }
        mfaPlatformGetCredentialHandler.A01.A00 = obj == MGA.A04;
        M7W m7w = (M7W) mfaPlatformGetCredentialHandler.A08.invoke(externalUser.attestedCredential.keyAlias);
        if (C24750yX.areEqual(externalUser.attestedCredential.registrationStatus, "failed")) {
            C48366N0i c48366N0i = (C48366N0i) mfaPlatformGetCredentialHandler.A07.invoke();
            String str4 = getCredentialRequest2.publicKey.userId;
            AbstractC47453MiN.A00(m7w, c48366N0i, mfaPlatformGetCredentialHandler.A05, mfaPlatformGetCredentialHandler.A06, str4 != null ? AbstractC44812L6r.A1Z(str4) : null, -257);
        }
        byte[] bArrA02 = m7w.A02();
        AbstractC48713NMm abstractC48713NMm = AbstractC48713NMm.$redex_init_class;
        byte[] bArrA1a = AbstractC44813L6s.A1a(bArrA02);
        C24750yX.A0C(bArrA1a);
        String str5 = getCredentialRequest2.publicKey.rpId;
        byte b = (byte) (((mfaPlatformGetCredentialHandler.A01.A00 ? 1 : 0) << 2) | 64);
        byte[] bArrA1a2 = AbstractC44813L6s.A1a(m7w.A02());
        C24750yX.A0C(bArrA1a2);
        PublicKey publicKey = m7w.A01.getPublic();
        C24750yX.A0C(publicKey);
        C48150Muj c48150Muj = new C48150Muj(str5, publicKey, bArrA1a2, b);
        byte[] bArr2 = getCredentialRequest2.publicKey.challenge;
        C5I4 c5i42 = NBK.A00;
        C24750yX.A0G(bArr2, 0);
        String strA16 = AbstractC44812L6r.A16(bArr2);
        String str6 = mfaPlatformGetCredentialHandler.A06;
        String str7 = externalUser.attestedCredential.credentialType;
        MXh mXh = mfaPlatformGetCredentialHandler.A03;
        ClientData clientData = new ClientData("webauthn.get", strA16, str6, mXh != null ? Boolean.valueOf(mXh.A00()) : null, str7, "fdc39538-ce6c-421a-b0be-8d5558467a8f", "Android", AbstractC44812L6r.A16(bArrA1a), null, null, null, null);
        byte[] bArr3 = c48150Muj.A04;
        byte[] bArrA1Z = AbstractC44812L6r.A1Z(NBK.A00.A01(clientData, C50261OIx.A00));
        C24750yX.A0G(bArrA1Z, 0);
        byte[] bArrA1a3 = AbstractC44813L6s.A1a(bArrA1Z);
        C24750yX.A0C(bArrA1a3);
        return new GetCredentialResponse(AbstractC44812L6r.A16(bArrA1a), bArrA1a, "platform", new Response(NBK.A00(clientData), AbstractC44812L6r.A16(bArr3), m7w.A01(C14O.A0R(bArr3, bArrA1a3))));
    }
}
