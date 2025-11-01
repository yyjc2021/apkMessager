package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01925;
import com.facebook.quicklog.reliability.UserFlowLogger;

/* renamed from: X.BaY, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24113BaY extends C1H4 {
    public FbUserSession A00;
    public C1088959k A01;

    /* JADX WARN: Removed duplicated region for block: B:16:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0121 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01b8  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        UserFlowLogger userFlowLoggerA0O;
        long j;
        String str;
        int iIntValue;
        int i;
        String str2;
        C41681s6 c41681s6;
        int i2;
        C41681s6 c41681s62;
        int i3;
        String strA0P;
        C24750yX.A0G(c479229a, 0);
        C1088959k c1088959k = this.A01;
        Integer num = c1088959k.A06;
        C27591CyC c27591CyC = c1088959k.A04;
        C24750yX.A0G(num, 0);
        int iIntValue2 = num.intValue();
        if (iIntValue2 != 0) {
            if (iIntValue2 != 1) {
                if (iIntValue2 == 2) {
                    userFlowLoggerA0O = AbstractC93744aC.A0O(c27591CyC.A02);
                    j = c27591CyC.A00;
                    str = "e2ee_was_verified";
                } else if (iIntValue2 == 3) {
                    userFlowLoggerA0O = AbstractC93744aC.A0O(c27591CyC.A02);
                    j = c27591CyC.A00;
                    str = "e2ee_could_not_verify";
                } else {
                    if (iIntValue2 != 4) {
                        throw C18N.A16();
                    }
                    userFlowLoggerA0O = AbstractC93744aC.A0O(c27591CyC.A02);
                    j = c27591CyC.A00;
                    str = "e2ee_pending_verification";
                }
            }
            C28u c28u = C28u.CENTER;
            C29Y c29y = C29X.A02;
            Integer num2 = C0RG.A00;
            C29X c29xA0L = AbstractC165637oT.A0L(AbstractC22362AkN.A0G(AbstractC165607oQ.A0d(null, AbstractC22355AkG.A0f(num2, 0)), 80.0d, 0), AbstractC165607oQ.A0r(0, C18O.A05(EnumC45451zD.A03)), 0, AbstractC22359AkK.A06());
            C41681s6 c41681s63 = c479229a.A06;
            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s63);
            iIntValue = num.intValue();
            if (iIntValue != 0) {
                boolean z = c1088959k.A08;
                i = C01925.messenger_ui_illustrations_msgr_key_transparency_verifying_ui;
                if (z) {
                    i = C01925.f3757x8c533897;
                }
            } else if (iIntValue == 1) {
                boolean z2 = c1088959k.A08;
                i = C01925.f3755xbb5f1c65;
                if (z2) {
                    i = C01925.f3756x1758310;
                }
            } else if (iIntValue == 2) {
                boolean z3 = c1088959k.A08;
                i = C01925.messenger_ui_illustrations_msgr_key_transparency_verified_ui;
                if (z3) {
                    i = C01925.f3754x732ca67e;
                }
            } else if (iIntValue == 3) {
                boolean z4 = c1088959k.A08;
                i = C01925.messenger_ui_illustrations_msgr_key_transparency_error_ui;
                if (z4) {
                    i = C01925.messenger_ui_illustrations_msgr_key_transparency_error_ui_dark;
                }
            } else {
                if (iIntValue != 4) {
                    throw C18N.A16();
                }
                boolean z5 = c1088959k.A08;
                i = C01925.messenger_ui_illustrations_msgr_key_transparency_pending_ui;
                if (z5) {
                    i = C01925.messenger_ui_illustrations_msgr_key_transparency_pending_ui_dark;
                }
            }
            Integer numValueOf = Integer.valueOf(i);
            int i4 = num == C0RG.A01 ? -1 : 0;
            DBF dbf = iIntValue != 0 ? new DBF(c1088959k, num, 2) : null;
            C29X c29xA0K = AbstractC22362AkN.A0K(AbstractC165647oU.A0P(C61692qy.A01(C61692qy.A01(null, C0RG.A0Y, C2GD.RELATIVE, 1), num2, c28u, 1), num2, 0, Double.doubleToRawLongBits(96.0d)), AbstractC165607oQ.A02(r13), 0);
            switch (iIntValue) {
                case 0:
                    str2 = "BEGIN_VERIFYING";
                    break;
                case 1:
                    str2 = "VERIFYING";
                    break;
                case 2:
                    str2 = "VERIFIED";
                    break;
                case 3:
                    str2 = "FAILED";
                    break;
                default:
                    str2 = "PENDING";
                    break;
            }
            C41681s6 c41681s6A0M = AbstractC22352AkD.A0M(new C5LK(dbf, null, c29xA0K, numValueOf, null, "key_verification", str2, 1.0f, i4, true), c2h4A0V);
            C2HE c2heA05 = C2H9.A05(c41681s6A0M, 0);
            if (iIntValue != 0 || iIntValue == 1) {
                c41681s6 = c1088959k.A01;
                i2 = 2132024567;
            } else if (iIntValue != 2) {
                c41681s6 = c1088959k.A01;
                i2 = 2132024564;
                if (iIntValue != 3) {
                    i2 = 2132024565;
                }
            } else {
                c41681s6 = c1088959k.A01;
                i2 = 2132024566;
            }
            AbstractC165607oQ.A1P(c41681s6, c2heA05, i2);
            MigColorScheme migColorScheme = c1088959k.A05;
            c2heA05.A2p(migColorScheme);
            c2heA05.A2U();
            c2heA05.A2Y();
            c2heA05.A2S();
            EnumC45451zD enumC45451zD = EnumC45451zD.A04;
            AbstractC93744aC.A1E(c2heA05, enumC45451zD);
            C2HE c2heA0e = AbstractC22360AkL.A0e(c41681s6A0M, c2h4A0V, c2heA05, 0);
            if (iIntValue != 0 || iIntValue == 1) {
                c41681s62 = c1088959k.A01;
                i3 = 2132024563;
            } else {
                if (iIntValue == 2) {
                    Long l = c1088959k.A07;
                    strA0P = l == null ? "" : AbstractC22354AkF.A0y((C78543ks) C273418w.A0D(c1088959k.A00), C0RG.A0y, l.longValue());
                    c2heA0e.A2q(strA0P);
                    c2heA0e.A2p(migColorScheme);
                    c2heA0e.A2V();
                    c2heA0e.A2c();
                    c2heA0e.A2S();
                    AbstractC93744aC.A1E(c2heA0e, enumC45451zD);
                    C2HE c2heA0e2 = AbstractC22360AkL.A0e(c41681s6A0M, c2h4A0V, c2heA0e, 0);
                    c2heA0e2.A2q((iIntValue == 0 || iIntValue == 1 || iIntValue != 2) ? "" : c1088959k.A01.A0P(2132024568));
                    c2heA0e2.A2p(migColorScheme);
                    AbstractC22352AkD.A1N(c2heA0e2);
                    c2heA0e2.A2d();
                    c2heA0e2.A2S();
                    AbstractC93744aC.A1E(c2heA0e2, enumC45451zD);
                    AbstractC22361AkM.A1H(c2h4A0V, c2heA0e2, new C29959E3a(this, 38));
                    return C2H5.A0E(c41681s63, c2h4A0V, c29xA0L);
                }
                c41681s62 = c1088959k.A01;
                i3 = 2132024561;
                if (iIntValue != 3) {
                    i3 = 2132024562;
                }
            }
            strA0P = c41681s62.A0P(i3);
            c2heA0e.A2q(strA0P);
            c2heA0e.A2p(migColorScheme);
            c2heA0e.A2V();
            c2heA0e.A2c();
            c2heA0e.A2S();
            AbstractC93744aC.A1E(c2heA0e, enumC45451zD);
            C2HE c2heA0e22 = AbstractC22360AkL.A0e(c41681s6A0M, c2h4A0V, c2heA0e, 0);
            c2heA0e22.A2q((iIntValue == 0 || iIntValue == 1 || iIntValue != 2) ? "" : c1088959k.A01.A0P(2132024568));
            c2heA0e22.A2p(migColorScheme);
            AbstractC22352AkD.A1N(c2heA0e22);
            c2heA0e22.A2d();
            c2heA0e22.A2S();
            AbstractC93744aC.A1E(c2heA0e22, enumC45451zD);
            AbstractC22361AkM.A1H(c2h4A0V, c2heA0e22, new C29959E3a(this, 38));
            return C2H5.A0E(c41681s63, c2h4A0V, c29xA0L);
        }
        userFlowLoggerA0O = AbstractC93744aC.A0O(c27591CyC.A02);
        j = c27591CyC.A00;
        str = "e2ee_verifying";
        userFlowLoggerA0O.flowMarkPoint(j, str);
        C28u c28u2 = C28u.CENTER;
        C29Y c29y2 = C29X.A02;
        Integer num22 = C0RG.A00;
        C29X c29xA0L2 = AbstractC165637oT.A0L(AbstractC22362AkN.A0G(AbstractC165607oQ.A0d(null, AbstractC22355AkG.A0f(num22, 0)), 80.0d, 0), AbstractC165607oQ.A0r(0, C18O.A05(EnumC45451zD.A03)), 0, AbstractC22359AkK.A06());
        C41681s6 c41681s632 = c479229a.A06;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s632);
        iIntValue = num.intValue();
        if (iIntValue != 0) {
        }
        Integer numValueOf2 = Integer.valueOf(i);
        if (num == C0RG.A01) {
        }
        if (iIntValue != 0) {
        }
        C29X c29xA0K2 = AbstractC22362AkN.A0K(AbstractC165647oU.A0P(C61692qy.A01(C61692qy.A01(null, C0RG.A0Y, C2GD.RELATIVE, 1), num22, c28u2, 1), num22, 0, Double.doubleToRawLongBits(96.0d)), AbstractC165607oQ.A02(r13), 0);
        switch (iIntValue) {
        }
        C41681s6 c41681s6A0M2 = AbstractC22352AkD.A0M(new C5LK(dbf, null, c29xA0K2, numValueOf2, null, "key_verification", str2, 1.0f, i4, true), c2h4A0V2);
        C2HE c2heA052 = C2H9.A05(c41681s6A0M2, 0);
        if (iIntValue != 0) {
            c41681s6 = c1088959k.A01;
            i2 = 2132024567;
        }
        AbstractC165607oQ.A1P(c41681s6, c2heA052, i2);
        MigColorScheme migColorScheme2 = c1088959k.A05;
        c2heA052.A2p(migColorScheme2);
        c2heA052.A2U();
        c2heA052.A2Y();
        c2heA052.A2S();
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A04;
        AbstractC93744aC.A1E(c2heA052, enumC45451zD2);
        C2HE c2heA0e3 = AbstractC22360AkL.A0e(c41681s6A0M2, c2h4A0V2, c2heA052, 0);
        if (iIntValue != 0) {
            c41681s62 = c1088959k.A01;
            i3 = 2132024563;
            strA0P = c41681s62.A0P(i3);
        }
        c2heA0e3.A2q(strA0P);
        c2heA0e3.A2p(migColorScheme2);
        c2heA0e3.A2V();
        c2heA0e3.A2c();
        c2heA0e3.A2S();
        AbstractC93744aC.A1E(c2heA0e3, enumC45451zD2);
        C2HE c2heA0e222 = AbstractC22360AkL.A0e(c41681s6A0M2, c2h4A0V2, c2heA0e3, 0);
        c2heA0e222.A2q((iIntValue == 0 || iIntValue == 1 || iIntValue != 2) ? "" : c1088959k.A01.A0P(2132024568));
        c2heA0e222.A2p(migColorScheme2);
        AbstractC22352AkD.A1N(c2heA0e222);
        c2heA0e222.A2d();
        c2heA0e222.A2S();
        AbstractC93744aC.A1E(c2heA0e222, enumC45451zD2);
        AbstractC22361AkM.A1H(c2h4A0V2, c2heA0e222, new C29959E3a(this, 38));
        return C2H5.A0E(c41681s632, c2h4A0V2, c29xA0L2);
    }
}
