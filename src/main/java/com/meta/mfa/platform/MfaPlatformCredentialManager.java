package com.meta.mfa.platform;

import android.app.KeyguardManager;
import android.content.Context;
import com.meta.mfa.credentials.AuthenticatorSelection;
import com.meta.mfa.credentials.CreatePublicKeyCredentialRequest;
import com.meta.mfa.credentials.CreatePublicKeyCredentialRequestData;
import com.meta.mfa.credentials.GetCredentialRequest;
import com.meta.mfa.credentials.PubKeyCredParams;
import com.meta.trusteddevice.attestation.credentialstore.ExternalUser;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import p000X.AbstractC104534v3;
import p000X.AbstractC12100Xa;
import p000X.AbstractC23750vr;
import p000X.AbstractC43111us;
import p000X.AbstractC47451MiL;
import p000X.AbstractC48713NMm;
import p000X.AnonymousClass001;
import p000X.AnonymousClass016;
import p000X.AnonymousClass473;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0RG;
import p000X.C17700kr;
import p000X.C18M;
import p000X.C18N;
import p000X.C18O;
import p000X.C22712AqD;
import p000X.C24750yX;
import p000X.C43308Kcq;
import p000X.C46535MEh;
import p000X.C46536MEi;
import p000X.C47872Mph;
import p000X.C47873Mpi;
import p000X.C47874Mpj;
import p000X.ECE;
import p000X.HZH;
import p000X.InterfaceC09350Kg;
import p000X.LK3;
import p000X.MFV;
import p000X.MMG;
import p000X.MXh;
import p000X.MZT;
import p000X.NBL;
import p000X.NDO;
import p000X.NGP;
import p000X.NKm;
import p000X.NM7;
import p000X.OQD;
import p000X.OQO;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class MfaPlatformCredentialManager {
    public NKm A00;
    public final Context A01;
    public final NGP A02;
    public final MXh A03;
    public final MfaUserVerifier A04;
    public final AnonymousClass473 A05;
    public final NBL A06;

    public MfaPlatformCredentialManager(Context context, NKm nKm, AnonymousClass473 anonymousClass473, NGP ngp, String str) {
        this.A05 = anonymousClass473;
        this.A01 = context;
        this.A00 = nKm;
        this.A02 = ngp;
        this.A06 = ngp.A00 ? NBL.A00 : null;
        Integer numA01 = A01(str);
        NKm nKm2 = this.A00;
        MfaUserVerifier mfaUserVerifier = new MfaUserVerifier();
        mfaUserVerifier.A00 = context;
        mfaUserVerifier.A04 = numA01;
        mfaUserVerifier.A01 = nKm2;
        NDO ndo = new NDO();
        ndo.A00 = AbstractC47451MiL.A00(numA01);
        ndo.A02 = AbstractC43111us.A00(C0RG.A00, 1);
        ndo.A01 = new LK3(ndo, 1);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        mfaUserVerifier.A03 = ndo;
        mfaUserVerifier.A02 = new C47872Mph();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A04 = mfaUserVerifier;
        Integer numA012 = A01(str);
        MXh mXh = new MXh();
        mXh.A01 = context;
        mXh.A03 = numA012;
        Object systemService = context.getSystemService("keyguard");
        mXh.A00 = systemService instanceof KeyguardManager ? (KeyguardManager) systemService : null;
        mXh.A02 = new C47872Mph();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = mXh;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ MZT A00(MfaPlatformCredentialManager mfaPlatformCredentialManager, String str, InterfaceC09350Kg interfaceC09350Kg) {
        C43308Kcq c43308Kcq;
        ExternalUser externalUser;
        if (C43308Kcq.A04(43, interfaceC09350Kg)) {
            c43308Kcq = (C43308Kcq) interfaceC09350Kg;
            int i = c43308Kcq.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43308Kcq.A00 = i - Integer.MIN_VALUE;
            } else {
                c43308Kcq = new C43308Kcq(mfaPlatformCredentialManager, interfaceC09350Kg, 43);
            }
        }
        Object obj = c43308Kcq.A01;
        int i2 = c43308Kcq.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            if (!mfaPlatformCredentialManager.A02.A00 || mfaPlatformCredentialManager.A06 == null) {
                NM7 nm7A04 = mfaPlatformCredentialManager.A04();
                C24750yX.A0G(str, 0);
                List listA06 = nm7A04.A06(str);
                if (listA06.size() == 1 && (externalUser = (ExternalUser) AbstractC12100Xa.A0U(listA06)) != null) {
                    String str2 = externalUser.externalUserId;
                    String str3 = externalUser.externalUserName;
                    if (str3 == null) {
                        str3 = "";
                    }
                    String str4 = externalUser.attestedCredential.rawId;
                    C18O.A1L(str2, 1, str4);
                    MZT mzt = new MZT();
                    mzt.A01 = str2;
                    mzt.A02 = str3;
                    mzt.A00 = str4;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mzt;
                }
                return null;
            }
            c43308Kcq.A00 = 1;
            obj = C17700kr.A00;
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        if (((List) obj).size() != 1) {
            obj = null;
        }
        List list = (List) obj;
        if (list != null) {
            AbstractC12100Xa.A0U(list);
            return null;
        }
        return null;
    }

    public static final Integer A01(String str) {
        for (Integer num : C0RG.A00(2)) {
            if ((1 - num.intValue() != 0 ? "biometric" : C18M.A00(1040)).equals(str)) {
                return num;
            }
        }
        return C0RG.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x012b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object A02(GetCredentialRequest getCredentialRequest, C47874Mpj c47874Mpj, MfaPlatformCredentialManager mfaPlatformCredentialManager, InterfaceC09350Kg interfaceC09350Kg) throws MMG {
        C22712AqD c22712AqD;
        String str;
        NBL nbl;
        if (C22712AqD.A02(42, interfaceC09350Kg)) {
            c22712AqD = (C22712AqD) interfaceC09350Kg;
            int i = c22712AqD.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22712AqD.A00 = i - Integer.MIN_VALUE;
            } else {
                c22712AqD = new C22712AqD(mfaPlatformCredentialManager, interfaceC09350Kg, 42);
            }
        }
        Object objA03 = c22712AqD.A04;
        Object obj = C0AY.A02;
        int i2 = c22712AqD.A00;
        try {
        } catch (MMG e) {
            if (!mfaPlatformCredentialManager.A02.A02) {
                throw e;
            }
            AbstractC48713NMm.A00(getCredentialRequest);
            if (!C24750yX.areEqual(getCredentialRequest.publicKey.mediation, "immediate")) {
                throw e;
            }
            if (!e.credentialNotFoundOrUVNotAllowed) {
                boolean z = C24750yX.areEqual(e.error, "NotFoundError");
                if (!z) {
                    throw e;
                }
                c22712AqD.A01 = null;
                c22712AqD.A02 = null;
                c22712AqD.A03 = null;
                c22712AqD.A00 = 4;
            }
            return objA03;
        }
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2 || i2 == 3) {
                    C0AX.A01(objA03);
                    return objA03;
                }
                if (i2 != 4) {
                    throw AnonymousClass001.A0N();
                }
            }
            C0AX.A01(objA03);
        } else {
            C0AX.A01(objA03);
            NGP ngp = mfaPlatformCredentialManager.A02;
            if (ngp.A02) {
                AbstractC48713NMm.A00(getCredentialRequest);
                if (C24750yX.areEqual(getCredentialRequest.publicKey.mediation, "immediate") && getCredentialRequest.publicKey.allowCredentials.isEmpty()) {
                    c22712AqD.A00 = 1;
                    objA03 = mfaPlatformCredentialManager.A03(getCredentialRequest, c47874Mpj, c22712AqD);
                    if (objA03 == obj) {
                        return obj;
                    }
                }
            }
            if (!ngp.A00 || (nbl = mfaPlatformCredentialManager.A06) == null) {
                Context context = mfaPlatformCredentialManager.A01;
                NM7 nm7A04 = mfaPlatformCredentialManager.A04();
                MfaUserVerifier mfaUserVerifier = mfaPlatformCredentialManager.A04;
                Function0 function0A06 = mfaPlatformCredentialManager.A06();
                MXh mXh = mfaPlatformCredentialManager.A03;
                C24750yX.A0G(mfaUserVerifier, 3);
                MfaPlatformGetCredentialHandler mfaPlatformGetCredentialHandler = new MfaPlatformGetCredentialHandler();
                mfaPlatformGetCredentialHandler.A00 = context;
                mfaPlatformGetCredentialHandler.A05 = nm7A04;
                mfaPlatformGetCredentialHandler.A04 = mfaUserVerifier;
                mfaPlatformGetCredentialHandler.A07 = function0A06;
                mfaPlatformGetCredentialHandler.A03 = mXh;
                mfaPlatformGetCredentialHandler.A02 = c47874Mpj;
                Object obj2 = c47874Mpj != null ? c47874Mpj.A00.get(MFV.A02) : null;
                if (!(obj2 instanceof String) || (str = (String) obj2) == null) {
                    str = "";
                }
                mfaPlatformGetCredentialHandler.A06 = str;
                mfaPlatformGetCredentialHandler.A08 = OQD.A00;
                mfaPlatformGetCredentialHandler.A01 = new C47873Mpi();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C22712AqD.A00(mfaPlatformCredentialManager, getCredentialRequest, c47874Mpj, c22712AqD, 3);
                objA03 = mfaPlatformGetCredentialHandler.A00(getCredentialRequest, c22712AqD);
                if (objA03 == obj) {
                    return obj;
                }
            } else {
                Context context2 = mfaPlatformCredentialManager.A01;
                MfaUserVerifier mfaUserVerifier2 = mfaPlatformCredentialManager.A04;
                MXh mXh2 = mfaPlatformCredentialManager.A03;
                C24750yX.A0G(mfaUserVerifier2, 2);
                MfaPlatformCrossAppGetCredentialHandler mfaPlatformCrossAppGetCredentialHandler = new MfaPlatformCrossAppGetCredentialHandler();
                mfaPlatformCrossAppGetCredentialHandler.A00 = context2;
                mfaPlatformCrossAppGetCredentialHandler.A05 = mfaUserVerifier2;
                mfaPlatformCrossAppGetCredentialHandler.A04 = mXh2;
                mfaPlatformCrossAppGetCredentialHandler.A02 = c47874Mpj;
                mfaPlatformCrossAppGetCredentialHandler.A03 = nbl;
                if (c47874Mpj != null) {
                    c47874Mpj.A00.get(MFV.A02);
                }
                mfaPlatformCrossAppGetCredentialHandler.A01 = new C47873Mpi();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C22712AqD.A00(mfaPlatformCredentialManager, getCredentialRequest, c47874Mpj, c22712AqD, 2);
                objA03 = mfaPlatformCrossAppGetCredentialHandler.A01(getCredentialRequest, c22712AqD);
                if (objA03 == obj) {
                    return obj;
                }
            }
        }
        return objA03;
    }

    private final Object A03(GetCredentialRequest getCredentialRequest, C47874Mpj c47874Mpj, InterfaceC09350Kg interfaceC09350Kg) {
        String strA01;
        MfaUserVerifier mfaUserVerifier = this.A04;
        MXh mXh = this.A03;
        Context context = this.A01;
        NBL nbl = NBL.A00;
        C24750yX.A0C(nbl);
        C24750yX.A0G(mfaUserVerifier, 1);
        MfaPlatformImmediateMediationGetCredentialHandler mfaPlatformImmediateMediationGetCredentialHandler = new MfaPlatformImmediateMediationGetCredentialHandler();
        mfaPlatformImmediateMediationGetCredentialHandler.A04 = mfaUserVerifier;
        mfaPlatformImmediateMediationGetCredentialHandler.A03 = mXh;
        mfaPlatformImmediateMediationGetCredentialHandler.A01 = c47874Mpj;
        mfaPlatformImmediateMediationGetCredentialHandler.A02 = nbl;
        if (c47874Mpj != null) {
            c47874Mpj.A00.get(MFV.A02);
        }
        mfaPlatformImmediateMediationGetCredentialHandler.A00 = new C47873Mpi();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        NKm nKm = this.A00;
        if (nKm == null || (strA01 = nKm.A02) == null) {
            strA01 = AbstractC104534v3.A01();
        }
        return mfaPlatformImmediateMediationGetCredentialHandler.A01(context, getCredentialRequest, strA01, interfaceC09350Kg);
    }

    public NM7 A04() {
        return this instanceof C46535MEh ? ((C46535MEh) this).A00 : ((C46536MEi) this).A00;
    }

    public Object A05(CreatePublicKeyCredentialRequest createPublicKeyCredentialRequest, C47874Mpj c47874Mpj, InterfaceC09350Kg interfaceC09350Kg) throws MMG {
        AbstractC48713NMm abstractC48713NMm = AbstractC48713NMm.$redex_init_class;
        C24750yX.A0G(createPublicKeyCredentialRequest, 0);
        CreatePublicKeyCredentialRequestData createPublicKeyCredentialRequestData = createPublicKeyCredentialRequest.publicKey;
        String str = createPublicKeyCredentialRequestData.attestation;
        if (str != null) {
            AbstractC48713NMm.A01(str, "NotSupportedError", null, C18N.A13("indirect"));
        }
        AuthenticatorSelection authenticatorSelection = createPublicKeyCredentialRequestData.authenticatorSelection;
        String str2 = authenticatorSelection.authenticatorAttachment;
        if (str2 != null) {
            AbstractC48713NMm.A01(str2, "NotSupportedError", null, C18N.A13("platform"));
        }
        String str3 = authenticatorSelection.residentKey;
        if (str3 != null) {
            AbstractC48713NMm.A01(str3, "NotSupportedError", null, C18N.A13("required"));
        }
        AbstractC48713NMm.A01(authenticatorSelection.userVerification, "NotSupportedError", null, AbstractC23750vr.A07("required", "preferred", "discouraged"));
        List list = createPublicKeyCredentialRequestData.attestationFormats;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AbstractC48713NMm.A01(it.next(), "NotSupportedError", null, AbstractC23750vr.A07("packed", "apple-appattest"));
            }
        }
        List list2 = createPublicKeyCredentialRequestData.pubKeyCredParams;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : list2) {
            PubKeyCredParams pubKeyCredParams = (PubKeyCredParams) obj;
            if (C24750yX.areEqual(pubKeyCredParams.type, "public-key") && pubKeyCredParams.alg == -257) {
                arrayListA0t.add(obj);
            }
        }
        if (arrayListA0t.isEmpty()) {
            throw new MMG("NotSupportedError", null, false);
        }
        Iterator itA12 = AnonymousClass001.A12(createPublicKeyCredentialRequestData.extensions);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            Object key = entryA13.getKey();
            Object value = entryA13.getValue();
            int length = C0RG.A00(1).length;
            ArrayList arrayListA0u = AnonymousClass001.A0u(length);
            for (int i = 0; i < length; i++) {
                arrayListA0u.add("userPreference");
            }
            AbstractC48713NMm.A01(key, "NotSupportedError", null, AbstractC12100Xa.A0x(arrayListA0u));
            if (C24750yX.areEqual(key, "userPreference")) {
                AbstractC48713NMm.A01(value, "NotSupportedError", null, AbstractC23750vr.A07("enrolled", ECE.A00(207), C18M.A00(250)));
            }
        }
        Context context = this.A01;
        NM7 nm7A04 = A04();
        MfaUserVerifier mfaUserVerifier = this.A04;
        Function0 function0A06 = A06();
        MXh mXh = this.A03;
        OQO oqo = OQO.A00;
        C18O.A1P(mfaUserVerifier, 4, oqo);
        MfaPlatformCreateCredentialHandler mfaPlatformCreateCredentialHandler = new MfaPlatformCreateCredentialHandler();
        mfaPlatformCreateCredentialHandler.A01 = context;
        mfaPlatformCreateCredentialHandler.A03 = createPublicKeyCredentialRequest;
        mfaPlatformCreateCredentialHandler.A07 = nm7A04;
        mfaPlatformCreateCredentialHandler.A06 = mfaUserVerifier;
        mfaPlatformCreateCredentialHandler.A0A = function0A06;
        mfaPlatformCreateCredentialHandler.A05 = mXh;
        mfaPlatformCreateCredentialHandler.A0B = oqo;
        mfaPlatformCreateCredentialHandler.A04 = c47874Mpj;
        Integer num = C0RG.A0C;
        mfaPlatformCreateCredentialHandler.A08 = AnonymousClass016.A00(num, new HZH(mfaPlatformCreateCredentialHandler, 11));
        mfaPlatformCreateCredentialHandler.A09 = AnonymousClass016.A00(num, new HZH(mfaPlatformCreateCredentialHandler, 12));
        mfaPlatformCreateCredentialHandler.A00 = -257;
        mfaPlatformCreateCredentialHandler.A02 = new C47873Mpi();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        NGP ngp = this.A02;
        return mfaPlatformCreateCredentialHandler.A03(interfaceC09350Kg, ngp.A03, ngp.A01);
    }

    public Function0 A06() {
        return this instanceof C46535MEh ? ((C46535MEh) this).A01 : ((C46536MEi) this).A01;
    }
}
