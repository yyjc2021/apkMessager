package com.meta.mfa.platform;

import android.content.Context;
import com.meta.mfa.credentials.AllowCredential;
import com.meta.mfa.credentials.ClientData;
import com.meta.mfa.credentials.GetCredentialRequest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC44812L6r;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.C0AX;
import p000X.C0RU;
import p000X.C22712AqD;
import p000X.C24750yX;
import p000X.C28997Dkn;
import p000X.C47873Mpi;
import p000X.C47874Mpj;
import p000X.C5I4;
import p000X.InterfaceC09350Kg;
import p000X.LZ2;
import p000X.MGA;
import p000X.MMG;
import p000X.MXh;
import p000X.MZ7;
import p000X.NBK;
import p000X.NBL;
import p000X.OQB;
import p000X.OQC;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class MfaPlatformCrossAppGetCredentialHandler {
    public Context A00;
    public C47873Mpi A01;
    public C47874Mpj A02;
    public NBL A03;
    public MXh A04;
    public MfaUserVerifier A05;

    /* JADX WARN: Removed duplicated region for block: B:12:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(GetCredentialRequest getCredentialRequest, MfaPlatformCrossAppGetCredentialHandler mfaPlatformCrossAppGetCredentialHandler, InterfaceC09350Kg interfaceC09350Kg) {
        C28997Dkn c28997Dkn;
        if (C28997Dkn.A00(41, interfaceC09350Kg)) {
            c28997Dkn = (C28997Dkn) interfaceC09350Kg;
            int i = c28997Dkn.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28997Dkn.A00 = i - Integer.MIN_VALUE;
            } else {
                c28997Dkn = new C28997Dkn(mfaPlatformCrossAppGetCredentialHandler, interfaceC09350Kg, 41);
            }
        }
        Object obj = c28997Dkn.A03;
        int i2 = c28997Dkn.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            byte[] bArr = getCredentialRequest.publicKey.challenge;
            C5I4 c5i4 = NBK.A00;
            C24750yX.A0G(bArr, 0);
            AbstractC44812L6r.A16(bArr);
            throw AnonymousClass001.A0R("getCredentialType");
        }
        if (i2 != 1) {
            throw AnonymousClass001.A0N();
        }
        ClientData clientData = (ClientData) c28997Dkn.A02;
        C0AX.A01(obj);
        MZ7 mz7 = (MZ7) obj;
        C24750yX.A0G(mz7, 0);
        mz7.A00(OQB.A00, OQC.A00);
        NBK.A00(clientData);
        throw AnonymousClass001.A0R("getAuthenticatorData");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A01(GetCredentialRequest getCredentialRequest, InterfaceC09350Kg interfaceC09350Kg) {
        C22712AqD c22712AqD;
        Object obj;
        if (C22712AqD.A02(43, interfaceC09350Kg)) {
            c22712AqD = (C22712AqD) interfaceC09350Kg;
            int i = c22712AqD.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22712AqD.A00 = i - Integer.MIN_VALUE;
            } else {
                c22712AqD = new C22712AqD(this, interfaceC09350Kg, 43);
            }
        }
        Object obj2 = c22712AqD.A04;
        int i2 = c22712AqD.A00;
        if (i2 == 0) {
            C0AX.A01(obj2);
            if (getCredentialRequest.publicKey.allowCredentials.isEmpty()) {
                throw new MMG("NotFoundError", "Allowed credential ids are empty", false);
            }
            List list = getCredentialRequest.publicKey.allowCredentials;
            ArrayList arrayListA1R = AnonymousClass177.A1R(list);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                byte[] bArr = ((AllowCredential) it.next()).f3851id;
                C5I4 c5i4 = NBK.A00;
                C24750yX.A0G(bArr, 0);
                arrayListA1R.add(AbstractC44812L6r.A16(bArr));
            }
            c22712AqD.A01 = this;
            c22712AqD.A02 = getCredentialRequest;
            c22712AqD.A00 = 1;
            MMG mmg = new MMG("NotSupportedError", "Not implemented", false);
            LZ2 lz2 = new LZ2();
            lz2.A00 = mmg;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            obj = lz2;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj2);
                    return obj2;
                }
                GetCredentialRequest getCredentialRequest2 = (GetCredentialRequest) c22712AqD.A02;
                MfaPlatformCrossAppGetCredentialHandler mfaPlatformCrossAppGetCredentialHandler = (MfaPlatformCrossAppGetCredentialHandler) c22712AqD.A01;
                C0AX.A01(obj2);
                mfaPlatformCrossAppGetCredentialHandler.A01.A00 = obj2 == MGA.A04;
                c22712AqD.A01 = null;
                c22712AqD.A02 = null;
                c22712AqD.A03 = null;
                c22712AqD.A00 = 3;
                A00(getCredentialRequest2, mfaPlatformCrossAppGetCredentialHandler, c22712AqD);
                throw C0RU.createAndThrow();
            }
            C0AX.A01(obj2);
            obj = obj2;
        }
        MZ7 mz7 = (MZ7) obj;
        C24750yX.A0G(mz7, 0);
        mz7.A00(OQB.A00, OQC.A00);
        throw AnonymousClass001.A0R("getUserVerificationType");
    }
}
