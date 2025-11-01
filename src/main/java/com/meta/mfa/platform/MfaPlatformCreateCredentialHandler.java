package com.meta.mfa.platform;

import android.content.Context;
import com.meta.mfa.credentials.AttestationObject;
import com.meta.mfa.credentials.AttestationStatement;
import com.meta.mfa.credentials.AuthDataFlags;
import com.meta.mfa.credentials.ClientData;
import com.meta.mfa.credentials.CreatePublicKeyCredentialRequest;
import com.meta.mfa.credentials.CreatePublicKeyCredentialRequestData;
import com.meta.mfa.credentials.CreatePublicKeyCredentialResponse;
import com.meta.mfa.credentials.CreatePublicKeyCredentialResponseData;
import com.meta.mfa.credentials.ExcludeCredentialParams;
import com.meta.trusteddevice.attestation.credentialstore.AttestedCredential;
import com.meta.trusteddevice.attestation.credentialstore.ExternalUser;
import java.nio.charset.Charset;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC18140lj;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44811L6q;
import p000X.AbstractC44812L6r;
import p000X.AbstractC44813L6s;
import p000X.AbstractC44814L6t;
import p000X.AbstractC47453MiN;
import p000X.AbstractC47551MkH;
import p000X.AbstractC48713NMm;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.AnonymousClass062;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0K4;
import p000X.C14O;
import p000X.C17700kr;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C43768Kkq;
import p000X.C47873Mpi;
import p000X.C47874Mpj;
import p000X.C48150Muj;
import p000X.C48366N0i;
import p000X.C48460N6a;
import p000X.C50261OIx;
import p000X.C50307OLc;
import p000X.C5I4;
import p000X.InterfaceC09350Kg;
import p000X.LZ1;
import p000X.LZ2;
import p000X.M7W;
import p000X.MFV;
import p000X.MGA;
import p000X.MMG;
import p000X.MXh;
import p000X.MZ7;
import p000X.NBK;
import p000X.NGK;
import p000X.NM7;
import p000X.OP6;

/* loaded from: classes9.dex */
public final class MfaPlatformCreateCredentialHandler {
    public int A00;
    public Context A01;
    public C47873Mpi A02;
    public CreatePublicKeyCredentialRequest A03;
    public C47874Mpj A04;
    public MXh A05;
    public MfaUserVerifier A06;
    public NM7 A07;
    public C0K4 A08;
    public C0K4 A09;
    public Function0 A0A;
    public Function2 A0B;

    private final C48150Muj A00() throws NoSuchAlgorithmException {
        String str = this.A03.publicKey.f3852rp.f3856id;
        byte b = (byte) (((this.A02.A00 ? 1 : 0) << 2) | 64);
        byte[] bArrA02 = A02(this);
        AbstractC48713NMm abstractC48713NMm = AbstractC48713NMm.$redex_init_class;
        C24750yX.A0G(bArrA02, 0);
        byte[] bArrA1a = AbstractC44813L6s.A1a(bArrA02);
        C24750yX.A0C(bArrA1a);
        PublicKey publicKey = ((NGK) this.A09.getValue()).A01.getPublic();
        C24750yX.A0C(publicKey);
        return new C48150Muj(str, publicKey, bArrA1a, b);
    }

    private final ClientData A01() throws NoSuchAlgorithmException {
        String str;
        CreatePublicKeyCredentialRequest createPublicKeyCredentialRequest = this.A03;
        byte[] bArr = createPublicKeyCredentialRequest.publicKey.challenge;
        C5I4 c5i4 = NBK.A00;
        C24750yX.A0G(bArr, 0);
        String strA16 = AbstractC44812L6r.A16(bArr);
        C47874Mpj c47874Mpj = this.A04;
        Object obj = c47874Mpj != null ? c47874Mpj.A00.get(MFV.A02) : null;
        if (!(obj instanceof String) || (str = (String) obj) == null) {
            str = "";
        }
        String strA0c = createPublicKeyCredentialRequest.publicKey.extensions.containsKey("userPreference") ? AnonymousClass001.A0c("userPreference", createPublicKeyCredentialRequest.publicKey.extensions) : null;
        MXh mXh = this.A05;
        Boolean boolValueOf = mXh != null ? Boolean.valueOf(mXh.A00()) : null;
        byte[] bArrA02 = A02(this);
        AbstractC48713NMm abstractC48713NMm = AbstractC48713NMm.$redex_init_class;
        C24750yX.A0G(bArrA02, 0);
        byte[] bArrA1a = AbstractC44813L6s.A1a(bArrA02);
        C24750yX.A0C(bArrA1a);
        String strA162 = AbstractC44812L6r.A16(bArrA1a);
        byte[] bArrA022 = A02(this);
        C24750yX.A0G(bArrA022, 0);
        String strA163 = AbstractC44812L6r.A16(bArrA022);
        AuthDataFlags authDataFlags = new AuthDataFlags(false, this.A02.A00, false, false);
        byte[] bArrA023 = A02(this);
        C24750yX.A0G(bArrA023, 0);
        byte[] bArrA1a2 = AbstractC44813L6s.A1a(bArrA023);
        C24750yX.A0C(bArrA1a2);
        return new ClientData("webauthn.create", strA16, str, boolValueOf, strA0c, "fdc39538-ce6c-421a-b0be-8d5558467a8f", "Android", strA162, strA163, -257, authDataFlags, AbstractC18140lj.A0Y(AbstractC44811L6q.A0n(bArrA1a2, 0), "\n", ""));
    }

    public static byte[] A02(MfaPlatformCreateCredentialHandler mfaPlatformCreateCredentialHandler) {
        return ((NGK) mfaPlatformCreateCredentialHandler.A09.getValue()).A02();
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0117  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A03(InterfaceC09350Kg interfaceC09350Kg, boolean z, boolean z2) throws NoSuchAlgorithmException, KeyStoreException, CertificateEncodingException, MMG {
        C50307OLc c50307OLc;
        boolean z3;
        boolean z4 = z;
        MfaPlatformCreateCredentialHandler mfaPlatformCreateCredentialHandler = this;
        if (C50307OLc.A00(4, interfaceC09350Kg)) {
            c50307OLc = (C50307OLc) interfaceC09350Kg;
            int i = c50307OLc.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c50307OLc.A00 = i - Integer.MIN_VALUE;
            } else {
                c50307OLc = new C50307OLc(mfaPlatformCreateCredentialHandler, interfaceC09350Kg, 4);
            }
        }
        Object objA01 = c50307OLc.A02;
        Object obj = C0AY.A02;
        int i2 = c50307OLc.A00;
        if (i2 == 0) {
            C0AX.A01(objA01);
            if (z2) {
                List<ExternalUser> listA06 = mfaPlatformCreateCredentialHandler.A07.A06(mfaPlatformCreateCredentialHandler.A01().origin);
                if (!(listA06 instanceof Collection) || !listA06.isEmpty()) {
                    for (ExternalUser externalUser : listA06) {
                        String str = externalUser.externalUserId;
                        CreatePublicKeyCredentialRequest createPublicKeyCredentialRequest = mfaPlatformCreateCredentialHandler.A03;
                        boolean zAreEqual = C24750yX.areEqual(str, AbstractC44810L6p.A0v(createPublicKeyCredentialRequest.publicKey.user.f3857id));
                        List<ExcludeCredentialParams> list = createPublicKeyCredentialRequest.publicKey.excludeCredentials;
                        if (list == null || ((list instanceof Collection) && list.isEmpty())) {
                            z3 = false;
                        } else {
                            for (ExcludeCredentialParams excludeCredentialParams : list) {
                                String str2 = externalUser.attestedCredential.credentialId;
                                byte[] bArr = excludeCredentialParams.f3854id;
                                C5I4 c5i4 = NBK.A00;
                                C24750yX.A0G(bArr, 0);
                                if (C24750yX.areEqual(str2, AbstractC44812L6r.A16(bArr))) {
                                    z3 = true;
                                    break;
                                }
                            }
                            z3 = false;
                        }
                        if (zAreEqual && z3) {
                            throw new MMG("InvalidStateError", null, false);
                        }
                    }
                }
            }
            MfaUserVerifier mfaUserVerifier = mfaPlatformCreateCredentialHandler.A06;
            CreatePublicKeyCredentialRequestData createPublicKeyCredentialRequestData = mfaPlatformCreateCredentialHandler.A03.publicKey;
            String str3 = createPublicKeyCredentialRequestData.authenticatorSelection.userVerification;
            String str4 = createPublicKeyCredentialRequestData.f3852rp.f3856id;
            c50307OLc.A01 = mfaPlatformCreateCredentialHandler;
            c50307OLc.A04 = z4;
            c50307OLc.A00 = 1;
            objA01 = mfaUserVerifier.A01(null, null, str3, str4, c50307OLc);
            if (objA01 == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            z4 = c50307OLc.A04;
            mfaPlatformCreateCredentialHandler = (MfaPlatformCreateCredentialHandler) c50307OLc.A01;
            C0AX.A01(objA01);
        }
        mfaPlatformCreateCredentialHandler.A02.A00 = objA01 == MGA.A04;
        C48366N0i c48366N0i = (C48366N0i) mfaPlatformCreateCredentialHandler.A0A.invoke();
        if (z4) {
            String strA0v = AbstractC44810L6p.A0v(mfaPlatformCreateCredentialHandler.A03.publicKey.user.f3857id);
            List listA05 = mfaPlatformCreateCredentialHandler.A07.A05();
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            for (Object obj2 : listA05) {
                AbstractC44814L6t.A1Q(((ExternalUser) obj2).externalUserOrigin, mfaPlatformCreateCredentialHandler.A01().origin, obj2, arrayListA0t);
            }
            if (!(arrayListA0t instanceof Collection) || !arrayListA0t.isEmpty()) {
                Iterator it = arrayListA0t.iterator();
                while (it.hasNext()) {
                    if (!C24750yX.areEqual(((ExternalUser) it.next()).externalUserId, strA0v)) {
                        return null;
                    }
                }
            }
        }
        CreatePublicKeyCredentialRequest createPublicKeyCredentialRequest2 = mfaPlatformCreateCredentialHandler.A03;
        byte[] bArr2 = createPublicKeyCredentialRequest2.publicKey.user.f3857id;
        String str5 = mfaPlatformCreateCredentialHandler.A01().origin;
        int i3 = mfaPlatformCreateCredentialHandler.A00;
        C43768Kkq c43768Kkq = new C43768Kkq(mfaPlatformCreateCredentialHandler, 0);
        NM7 nm7 = mfaPlatformCreateCredentialHandler.A07;
        boolean zA0Q = C24750yX.A0Q(0, c48366N0i, bArr2);
        C18O.A1N(str5, 2, nm7);
        Charset charset = AnonymousClass062.A05;
        MZ7 mz7A02 = nm7.A02(str5, new String(bArr2, charset), C17700kr.A00, zA0Q);
        OP6 op6 = new OP6(nm7, bArr2, c48366N0i, c43768Kkq, str5, i3, 2);
        if (!(mz7A02 instanceof LZ2)) {
            op6.invoke(((LZ1) mz7A02).A00);
        }
        NGK ngk = (NGK) mfaPlatformCreateCredentialHandler.A09.getValue();
        byte[] bArr3 = mfaPlatformCreateCredentialHandler.A00().A04;
        ClientData clientDataA01 = mfaPlatformCreateCredentialHandler.A01();
        AbstractC48713NMm abstractC48713NMm = AbstractC48713NMm.$redex_init_class;
        C5I4 c5i42 = NBK.A00;
        C24750yX.A0G(clientDataA01, 0);
        byte[] bArrA1Z = AbstractC93744aC.A1Z(NBK.A00.A01(clientDataA01, C50261OIx.A00), charset);
        C24750yX.A0G(bArrA1Z, 0);
        byte[] bArrA1a = AbstractC44813L6s.A1a(bArrA1Z);
        C24750yX.A0C(bArrA1a);
        byte[] bArrA1Z2 = AbstractC93744aC.A1Z(ngk.A01(C14O.A0R(bArr3, bArrA1a)), charset);
        int i4 = mfaPlatformCreateCredentialHandler.A00;
        Certificate[] certificateChain = C48460N6a.A00().getCertificateChain(((NGK) mfaPlatformCreateCredentialHandler.A09.getValue()).A00);
        C24750yX.A0C(certificateChain);
        ArrayList arrayListA0u = AnonymousClass001.A0u(certificateChain.length);
        for (Certificate certificate : certificateChain) {
            arrayListA0u.add(certificate.getEncoded());
        }
        byte[] bArrA0Z = AbstractC47551MkH.A00.A0Z(new AttestationObject("packed", new AttestationStatement(i4, bArrA1Z2, arrayListA0u), mfaPlatformCreateCredentialHandler.A00().A04));
        C24750yX.A0C(bArrA0Z);
        String strA16 = AbstractC44812L6r.A16(bArrA0Z);
        byte[] bArrA02 = A02(mfaPlatformCreateCredentialHandler);
        C24750yX.A0G(bArrA02, 0);
        byte[] bArrA1a2 = AbstractC44813L6s.A1a(bArrA02);
        C24750yX.A0C(bArrA1a2);
        String strA0c = AnonymousClass001.A0c("userPreference", createPublicKeyCredentialRequest2.publicKey.extensions);
        if (strA0c == null) {
            strA0c = createPublicKeyCredentialRequest2.publicKey.authenticatorSelection.userVerification;
        }
        String strA162 = AbstractC44812L6r.A16(bArrA1a2);
        String str6 = createPublicKeyCredentialRequest2.publicKey.authenticatorSelection.authenticatorAttachment;
        if (str6 == null) {
            str6 = "platform";
        }
        String strA00 = NBK.A00(mfaPlatformCreateCredentialHandler.A01());
        Integer numValueOf = Integer.valueOf(mfaPlatformCreateCredentialHandler.A00);
        byte[] bArrA022 = A02(mfaPlatformCreateCredentialHandler);
        C24750yX.A0G(bArrA022, 0);
        CreatePublicKeyCredentialResponse createPublicKeyCredentialResponse = new CreatePublicKeyCredentialResponse(strA162, bArrA1a2, str6, new CreatePublicKeyCredentialResponseData(strA00, strA16, numValueOf, AbstractC44812L6r.A16(bArrA022)));
        NM7 nm72 = mfaPlatformCreateCredentialHandler.A07;
        String str7 = mfaPlatformCreateCredentialHandler.A01().origin;
        CreatePublicKeyCredentialRequest createPublicKeyCredentialRequest3 = mfaPlatformCreateCredentialHandler.A03;
        String str8 = new String(createPublicKeyCredentialRequest3.publicKey.user.f3857id, charset);
        String str9 = createPublicKeyCredentialRequest3.publicKey.user.name;
        String str10 = createPublicKeyCredentialResponse.f3853id;
        String str11 = (String) mfaPlatformCreateCredentialHandler.A08.getValue();
        String str12 = createPublicKeyCredentialResponse.f3853id;
        String str13 = createPublicKeyCredentialRequest3.publicKey.authenticatorSelection.userVerification;
        byte[] bArr4 = createPublicKeyCredentialResponse.rawId;
        C24750yX.A0G(bArr4, 0);
        NM7.A01(nm72, str7, str8, str9, new C43768Kkq(new AttestedCredential(str10, AbstractC18140lj.A0Y(AbstractC44811L6q.A0n(bArr4, 0), "\n", ""), str11, str12, strA0c, "unregistered", str13), 4));
        AbstractC47453MiN.A00((M7W) mfaPlatformCreateCredentialHandler.A09.getValue(), c48366N0i, nm7, mfaPlatformCreateCredentialHandler.A01().origin, createPublicKeyCredentialRequest2.publicKey.user.f3857id, i3);
        return createPublicKeyCredentialResponse;
    }
}
