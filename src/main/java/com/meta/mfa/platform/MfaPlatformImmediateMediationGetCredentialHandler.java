package com.meta.mfa.platform;

import android.content.Context;
import com.meta.mfa.credentials.ClientData;
import com.meta.mfa.credentials.GetCredentialRequest;
import com.meta.mfa.credentials.GetCredentialRequestData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC12100Xa;
import p000X.AbstractC44812L6r;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C17700kr;
import p000X.C22712AqD;
import p000X.C24750yX;
import p000X.C29008Dky;
import p000X.C47873Mpi;
import p000X.C47874Mpj;
import p000X.C5I4;
import p000X.InterfaceC09350Kg;
import p000X.LZ1;
import p000X.MGA;
import p000X.MMG;
import p000X.MXh;
import p000X.MZ7;
import p000X.NBK;
import p000X.NBL;
import p000X.OQB;
import p000X.OQC;
import p000X.OQE;
import p000X.OQF;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class MfaPlatformImmediateMediationGetCredentialHandler {
    public C47873Mpi A00;
    public C47874Mpj A01;
    public NBL A02;
    public MXh A03;
    public MfaUserVerifier A04;

    /* JADX WARN: Removed duplicated region for block: B:13:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C0AY A00(GetCredentialRequest getCredentialRequest, MfaPlatformImmediateMediationGetCredentialHandler mfaPlatformImmediateMediationGetCredentialHandler, InterfaceC09350Kg interfaceC09350Kg) {
        C22712AqD c22712AqD;
        if (C22712AqD.A02(45, interfaceC09350Kg)) {
            c22712AqD = (C22712AqD) interfaceC09350Kg;
            int i = c22712AqD.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22712AqD.A00 = i - Integer.MIN_VALUE;
            } else {
                c22712AqD = new C22712AqD(mfaPlatformImmediateMediationGetCredentialHandler, interfaceC09350Kg, 45);
            }
        }
        Object objA01 = c22712AqD.A04;
        C0AY c0ay = C0AY.A02;
        int i2 = c22712AqD.A00;
        if (i2 == 0) {
            C0AX.A01(objA01);
            MfaUserVerifier mfaUserVerifier = mfaPlatformImmediateMediationGetCredentialHandler.A04;
            GetCredentialRequestData getCredentialRequestData = getCredentialRequest.publicKey;
            String str = getCredentialRequestData.userVerification;
            String str2 = getCredentialRequestData.rpId;
            Boolean boolValueOf = Boolean.valueOf(getCredentialRequestData.allowCredentials.isEmpty());
            c22712AqD.A01 = mfaPlatformImmediateMediationGetCredentialHandler;
            c22712AqD.A02 = getCredentialRequest;
            c22712AqD.A03 = null;
            c22712AqD.A00 = 1;
            objA01 = mfaUserVerifier.A01(true, boolValueOf, str, str2, c22712AqD);
            if (objA01 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                ClientData clientData = (ClientData) c22712AqD.A02;
                C0AX.A01(objA01);
                MZ7 mz7 = (MZ7) objA01;
                C24750yX.A0G(mz7, 0);
                mz7.A00(OQB.A00, OQC.A00);
                NBK.A00(clientData);
                throw AnonymousClass001.A0R("getAuthenticatorData");
            }
            getCredentialRequest = (GetCredentialRequest) c22712AqD.A02;
            mfaPlatformImmediateMediationGetCredentialHandler = (MfaPlatformImmediateMediationGetCredentialHandler) c22712AqD.A01;
            C0AX.A01(objA01);
        }
        mfaPlatformImmediateMediationGetCredentialHandler.A00.A00 = objA01 == MGA.A04;
        byte[] bArr = getCredentialRequest.publicKey.challenge;
        C5I4 c5i4 = NBK.A00;
        C24750yX.A0G(bArr, 0);
        AbstractC44812L6r.A16(bArr);
        throw AnonymousClass001.A0R("getCredentialType");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A01(Context context, GetCredentialRequest getCredentialRequest, String str, InterfaceC09350Kg interfaceC09350Kg) throws MMG {
        C29008Dky c29008Dky;
        MfaPlatformImmediateMediationGetCredentialHandler mfaPlatformImmediateMediationGetCredentialHandler;
        Object obj;
        if (C29008Dky.A02(32, interfaceC09350Kg)) {
            c29008Dky = (C29008Dky) interfaceC09350Kg;
            int i = c29008Dky.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29008Dky.A00 = i - Integer.MIN_VALUE;
            } else {
                c29008Dky = new C29008Dky(this, interfaceC09350Kg, 32);
            }
        }
        Object obj2 = c29008Dky.A05;
        C0AY c0ay = C0AY.A02;
        int i2 = c29008Dky.A00;
        if (i2 == 0) {
            C0AX.A01(obj2);
            c29008Dky.A01 = this;
            C29008Dky.A00(getCredentialRequest, context, str, c29008Dky, 1);
            C17700kr c17700kr = C17700kr.A00;
            C24750yX.A0G(c17700kr, 0);
            LZ1 lz1 = new LZ1();
            lz1.A00 = c17700kr;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            mfaPlatformImmediateMediationGetCredentialHandler = this;
            obj = lz1;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        List list = (List) c29008Dky.A03;
                        C0AX.A01(obj2);
                        String str2 = (String) obj2;
                        if (str2 == null || str2.length() == 0) {
                            throw new MMG("NotAllowedError", "User cancelled the credential selector", false);
                        }
                        Iterator it = list.iterator();
                        if (!it.hasNext()) {
                            throw new MMG("NotFoundError", "User selected credential not found in the list of available credentials", false);
                        }
                        it.next();
                        throw AnonymousClass001.A0R("getCredentialId");
                    }
                    if (i2 != 4) {
                        throw AnonymousClass001.A0N();
                    }
                }
                C0AX.A01(obj2);
                return obj2;
            }
            getCredentialRequest = (GetCredentialRequest) c29008Dky.A02;
            mfaPlatformImmediateMediationGetCredentialHandler = (MfaPlatformImmediateMediationGetCredentialHandler) c29008Dky.A01;
            C0AX.A01(obj2);
            obj = obj2;
        }
        List list2 = (List) ((MZ7) obj).A00(OQE.A00, OQF.A00);
        if (list2.size() == 1) {
            AbstractC12100Xa.A0U(list2);
            c29008Dky.A01 = null;
            c29008Dky.A02 = null;
            c29008Dky.A03 = null;
            c29008Dky.A04 = null;
            c29008Dky.A00 = 2;
            C0AY c0ayA00 = A00(getCredentialRequest, mfaPlatformImmediateMediationGetCredentialHandler, c29008Dky);
            return c0ayA00 == c0ay ? c0ay : c0ayA00;
        }
        if (list2.size() <= 1) {
            throw new MMG("NotFoundError", null, false);
        }
        new ArrayList(AnonymousClass177.A1Q(list2, 10));
        Iterator it2 = list2.iterator();
        if (!it2.hasNext()) {
            throw AnonymousClass001.A0q("CredentialSelectorHelper is not supported on this app yet!");
        }
        it2.next();
        throw AnonymousClass001.A0R("getCredentialId");
    }
}
