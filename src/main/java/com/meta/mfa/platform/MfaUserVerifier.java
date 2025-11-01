package com.meta.mfa.platform;

import android.content.Context;
import android.content.res.Resources;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import java.util.Map;
import javax.crypto.NoSuchPaddingException;
import p000X.AbstractC44813L6s;
import p000X.AbstractC46994MZq;
import p000X.AbstractC47451MiL;
import p000X.AbstractC57294Skh;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0X0;
import p000X.C18N;
import p000X.C18O;
import p000X.C22712AqD;
import p000X.C24750yX;
import p000X.C46531MEd;
import p000X.C46532MEe;
import p000X.C47872Mph;
import p000X.C48701NLn;
import p000X.C62112rg;
import p000X.C78243kI;
import p000X.EnumC56835SXy;
import p000X.InterfaceC09350Kg;
import p000X.MGA;
import p000X.MMG;
import p000X.MNI;
import p000X.N6V;
import p000X.NDO;
import p000X.NKm;
import p000X.S8P;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class MfaUserVerifier {
    public Context A00;
    public NKm A01;
    public C47872Mph A02;
    public NDO A03;
    public Integer A04;

    /* JADX WARN: Removed duplicated region for block: B:121:0x0167 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0179  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Enum A00(MfaUserVerifier mfaUserVerifier, Boolean bool, Boolean bool2, String str, InterfaceC09350Kg interfaceC09350Kg) throws NoSuchPaddingException, Resources.NotFoundException, NoSuchAlgorithmException, UnrecoverableKeyException, IOException, InvalidKeyException, KeyStoreException, CertificateException, NoSuchProviderException, MMG, InvalidAlgorithmParameterException {
        C22712AqD c22712AqD;
        Map mapA10;
        FragmentActivity fragmentActivity;
        MfaUserVerifier mfaUserVerifier2 = mfaUserVerifier;
        String str2 = str;
        if (C22712AqD.A02(46, interfaceC09350Kg)) {
            c22712AqD = (C22712AqD) interfaceC09350Kg;
            int i = c22712AqD.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22712AqD.A00 = i - Integer.MIN_VALUE;
            } else {
                c22712AqD = new C22712AqD(mfaUserVerifier, interfaceC09350Kg, 46);
            }
        }
        Object objClB = c22712AqD.A04;
        C0AY c0ay = C0AY.A02;
        int i2 = c22712AqD.A00;
        if (i2 == 0) {
            C0AX.A01(objClB);
            mapA10 = C18N.A10();
            if (C18O.A1Y(bool, true)) {
                mapA10.put("mediation_option", "immediate");
            }
            if (bool2 != null) {
                AbstractC93734aB.A1S(bool2, "is_allowcredentialIds_empty", mapA10);
            }
            NKm nKm = mfaUserVerifier2.A01;
            if (nKm != null) {
                String str3 = nKm.A02;
                N6V.A01(str3);
                EnumC56835SXy enumC56835SXy = EnumC56835SXy.A0M;
                N6V.A00(enumC56835SXy);
                C62112rg c62112rgA0A = C18O.A0A(nKm.A00, "client_verify_mfaauthentication_init");
                if (c62112rgA0A.isSampled()) {
                    AbstractC93734aB.A1L(c62112rgA0A, str3);
                    AbstractC44813L6s.A0x(enumC56835SXy, c62112rgA0A);
                    AbstractC44813L6s.A0y(NKm.A00(nKm, str2), c62112rgA0A, mapA10);
                }
            }
            NDO ndo = mfaUserVerifier2.A03;
            Context context = mfaUserVerifier2.A00;
            C22712AqD.A00(mfaUserVerifier2, str2, mapA10, c22712AqD, 1);
            C24750yX.A0G(context, 0);
            if (!(context instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context) == null) {
                MMG mmg = new MMG("ConstraintError", null, false);
                C46531MEd c46531MEd = new C46531MEd();
                c46531MEd.A00 = mmg;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                objClB = c46531MEd;
                if (objClB == c0ay) {
                    return c0ay;
                }
            } else {
                C47872Mph c47872Mph = new C47872Mph();
                int i3 = ndo.A00;
                if (((C78243kI) c47872Mph.A00.invoke(fragmentActivity)).A04(i3) == 0) {
                    AbstractC57294Skh abstractC57294Skh = ndo.A01;
                    C48701NLn c48701NLn = new C48701NLn();
                    if (abstractC57294Skh == null) {
                        throw AnonymousClass001.A0L("AuthenticationCallback must not be null.");
                    }
                    C0X0 c0x0BH4 = fragmentActivity.BH4();
                    S8P s8p = (S8P) new ViewModelProvider(fragmentActivity).get(S8P.class);
                    c48701NLn.A00 = c0x0BH4;
                    if (s8p != null) {
                        s8p.A04 = abstractC57294Skh;
                    }
                    String string = null;
                    String string2 = context.getResources().getString(2132026877);
                    String string3 = context.getResources().getString(2132026876);
                    if ((32768 & i3) == 0) {
                        string = context.getResources().getString(2132026875);
                    }
                    C48701NLn.A00(null, AbstractC46994MZq.A00(string3, string, null, string2, i3, false), c48701NLn);
                    objClB = ndo.A02.ClB(c22712AqD);
                }
                if (objClB == c0ay) {
                }
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            mapA10 = (Map) c22712AqD.A03;
            str2 = (String) c22712AqD.A02;
            mfaUserVerifier2 = (MfaUserVerifier) c22712AqD.A01;
            C0AX.A01(objClB);
        }
        MNI mni = (MNI) objClB;
        NKm nKm2 = mfaUserVerifier2.A01;
        if (nKm2 != null) {
            C24750yX.A0G(mapA10, 2);
            String str4 = nKm2.A02;
            N6V.A01(str4);
            EnumC56835SXy enumC56835SXy2 = EnumC56835SXy.A0M;
            N6V.A00(enumC56835SXy2);
            C62112rg c62112rgA0A2 = C18O.A0A(nKm2.A00, "client_verify_mfaauthentication_display");
            if (c62112rgA0A2.isSampled()) {
                AbstractC93734aB.A1L(c62112rgA0A2, str4);
                AbstractC44813L6s.A0x(enumC56835SXy2, c62112rgA0A2);
                AbstractC44813L6s.A0y(NKm.A00(nKm2, str2), c62112rgA0A2, mapA10);
            }
        }
        if (mni instanceof C46532MEe) {
            MGA mga = ((C46532MEe) mni).A00;
            NKm nKm3 = mfaUserVerifier2.A01;
            if (nKm3 != null) {
                C24750yX.A0G(mapA10, 2);
                String str5 = nKm3.A02;
                N6V.A01(str5);
                EnumC56835SXy enumC56835SXy3 = EnumC56835SXy.A0M;
                N6V.A00(enumC56835SXy3);
                C62112rg c62112rgA0A3 = C18O.A0A(nKm3.A00, "client_verify_mfaauthentication_success");
                if (c62112rgA0A3.isSampled()) {
                    AbstractC93734aB.A1L(c62112rgA0A3, str5);
                    AbstractC44813L6s.A0x(enumC56835SXy3, c62112rgA0A3);
                    AbstractC44813L6s.A0y(NKm.A00(nKm3, str2), c62112rgA0A3, mapA10);
                }
            }
            return mga;
        }
        if (!(mni instanceof C46531MEd)) {
            throw C18N.A16();
        }
        MMG mmg2 = ((C46531MEd) mni).A00;
        NKm nKm4 = mfaUserVerifier2.A01;
        if (nKm4 == null) {
            throw mmg2;
        }
        C24750yX.A0G(mapA10, 2);
        String str6 = nKm4.A02;
        N6V.A01(str6);
        EnumC56835SXy enumC56835SXy4 = EnumC56835SXy.A0M;
        N6V.A00(enumC56835SXy4);
        C62112rg c62112rgA0A4 = C18O.A0A(nKm4.A00, "client_verify_mfaauthentication_fail");
        if (!c62112rgA0A4.isSampled()) {
            throw mmg2;
        }
        AbstractC93734aB.A1L(c62112rgA0A4, str6);
        AbstractC44813L6s.A0x(enumC56835SXy4, c62112rgA0A4);
        AbstractC44813L6s.A0y(NKm.A00(nKm4, str2), c62112rgA0A4, mapA10);
        throw mmg2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x001b, code lost:
    
        if (r7.equals("required") != false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0021, code lost:
    
        return A00(r4, r5, r6, r8, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0044, code lost:
    
        if (((p000X.C78243kI) r3.A00.invoke(r2)).A04(r1) == 0) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x004d, code lost:
    
        if (r7.equals("discouraged") != false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0051, code lost:
    
        return p000X.MGA.A03;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Enum A01(Boolean bool, Boolean bool2, String str, String str2, InterfaceC09350Kg interfaceC09350Kg) throws MMG {
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -1294005119) {
                if (iHashCode != -533315236) {
                    if (iHashCode == -393139297) {
                    }
                }
            } else if (str.equals("preferred")) {
                C47872Mph c47872Mph = this.A02;
                Context context = this.A00;
                int iA00 = AbstractC47451MiL.A00(this.A04);
                C24750yX.A0G(context, 0);
            }
        }
        throw new MMG("NotAllowedError", null, false);
    }
}
