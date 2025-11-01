package p000X;

import android.content.Context;
import android.os.IBinder;
import android.view.View;
import android.view.inputmethod.InputMethodManager;

/* loaded from: classes9.dex */
public abstract class NMP {
    public static final void A00(EnumC99524kr enumC99524kr, NG9 ng9, MTP mtp, C48389N2c c48389N2c, BTP btp) {
        Integer num;
        MTP mtp2 = ng9.A0I;
        if (mtp2 != null && mtp2.A02.A00.A05()) {
            mtp2.A02.A02();
        }
        View view = ng9.A02;
        Context context = ng9.A00;
        Object systemService = context != null ? context.getSystemService("input_method") : null;
        InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
        IBinder windowToken = view != null ? view.getWindowToken() : null;
        if (inputMethodManager != null && windowToken != null) {
            inputMethodManager.hideSoftInputFromWindow(windowToken, 0);
        }
        ng9.A0I = mtp;
        switch (mtp.A01.A03().intValue()) {
            case 0:
            case 1:
            case 2:
            case 10:
                AbstractC48413N3w abstractC48413N3w = mtp.A01;
                if (abstractC48413N3w.A09()) {
                    ng9.A07.A07.A00 = btp;
                }
                if (abstractC48413N3w.A0A()) {
                    ng9.A07.A09.A01 = btp;
                    break;
                }
                break;
            case 3:
            case 4:
            case 5:
            case 9:
            case 11:
                AbstractC48413N3w abstractC48413N3w2 = mtp.A01;
                if (abstractC48413N3w2.A09()) {
                    ng9.A07.A08.A00 = btp;
                }
                if (abstractC48413N3w2.A0A()) {
                    ng9.A07.A0A.A01 = btp;
                    break;
                }
                break;
            case 6:
            case 7:
            case 8:
            case 12:
            case 13:
                break;
            default:
                throw C18N.A16();
        }
        AbstractC48413N3w abstractC48413N3w3 = mtp.A01;
        Integer numA03 = abstractC48413N3w3.A03();
        Integer numA04 = abstractC48413N3w3.A04();
        int iA0E = AbstractC36436HSr.A0E(numA03, 0);
        switch (iA0E) {
            case 0:
            case 1:
            case 2:
            case 8:
            case 10:
            case 12:
            case 13:
                num = C0RG.A01;
                break;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 11:
                num = C0RG.A00;
                break;
            default:
                throw C18N.A16();
        }
        try {
            mtp.A02.A03();
            A03(ng9, new BTK(enumC99524kr, num, C0RG.A00, numA04), btp, numA03, false);
            if (c48389N2c != null) {
                AbstractC48422N4k.A00(ng9, c48389N2c);
            }
        } catch (IllegalStateException e) {
            NHD.A02(ng9.A0N, AnonymousClass001.A0Z(e, "fail to show bottomsheet ", AnonymousClass001.A0k()));
            switch (iA0E) {
                case 0:
                case 1:
                case 10:
                    NNj.A04(ng9, btp, C0RG.A0C);
                    return;
                case 2:
                case 7:
                default:
                    return;
                case 3:
                case 4:
                    AbstractC48723NNk.A03(ng9, btp, C0RG.A03, null);
                    return;
                case 5:
                case 9:
                    AbstractC48723NNk.A03(ng9, btp, C0RG.A03, null);
                    break;
                case 6:
                    break;
                case 8:
                    AbstractC47033MbD.A00(enumC99524kr, ng9, null, null, e.getMessage());
                    return;
            }
            Integer num2 = C0RG.A00;
            C99544kt c99544ktA00 = AbstractC47035MbF.A00(ng9, num2, C0RG.A0Y, num2, C0RG.A0C);
            BTP btpA00 = NG9.A00(ng9, c99544ktA00);
            AbstractC47039MbJ.A00(c99544ktA00, new BTK(enumC99524kr, num2, num2), null, null);
            NMT.A02(ng9, c99544ktA00, btpA00);
            NG9.A01(ng9, c99544ktA00);
        }
    }

    public static final void A01(EnumC99524kr enumC99524kr, NG9 ng9, MTP mtp, C48389N2c c48389N2c, BTP btp, Integer num) {
        C24750yX.A0G(btp, 6);
        C48213Mw2 c48213Mw2 = ng9.A07;
        Integer num2 = C0RG.A00;
        if (NNm.A03(c48213Mw2, new BTK(enumC99524kr, num2, num2)) && mtp.A01.A03() == C0RG.A0N) {
            AbstractC48723NNk.A03(ng9, btp, C0RG.A02, null);
            C48400N2s c48400N2s = ng9.A09;
            c48400N2s.A02(num, "prompt_name", "NO_PROMPTED_AUTOFILL", 772805755);
            c48400N2s.A01(num, 772805755);
            return;
        }
        if (AbstractC165637oT.A1V()) {
            A00(enumC99524kr, ng9, mtp, c48389N2c, btp);
        } else {
            N7R.A00(new OFL(enumC99524kr, ng9, mtp, c48389N2c, btp));
        }
    }

    public static final void A02(EnumC99524kr enumC99524kr, NG9 ng9, Integer num) {
        C18P.A1I(enumC99524kr, num);
        Integer num2 = C0RG.A00;
        C99544kt c99544ktA00 = AbstractC47035MbF.A00(ng9, num2, C0RG.A0Y, num2, C0RG.A01);
        BTP btpA00 = NG9.A00(ng9, c99544ktA00);
        AbstractC47039MbJ.A00(c99544ktA00, new BTK(enumC99524kr, num2, num2), null, num);
        NMT.A02(ng9, c99544ktA00, btpA00);
        NG9.A01(ng9, c99544ktA00);
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x00e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A03(NG9 ng9, BTK btk, BTP btp, Integer num, boolean z) {
        Integer num2;
        Integer num3;
        C99544kt c99544ktA00;
        boolean zA1a = AbstractC22357AkI.A1a(btp);
        C48213Mw2 c48213Mw2 = ng9.A07;
        if (!NQJ.A0G(c48213Mw2, (Integer) btp.A00) || !AbstractC44810L6p.A1T(ng9.A0D, AbstractC99644l3.A0O)) {
            N4d.A01(c48213Mw2, btk, C0RG.A01);
            NHD.A00(c48213Mw2, ng9.A0D, btk, btp, ng9.A0N, "onPromptRendered");
        }
        int iA01 = AnonymousClass001.A01(btk.A00);
        if (iA01 == 0) {
            if (num == null) {
                num2 = null;
                AbstractC48723NNk.A00(ng9, btk, btp, num2, z);
            } else {
                int iIntValue = num.intValue();
                if (iIntValue == 5) {
                    num3 = C0RG.A00;
                } else if (iIntValue == 6) {
                    A02(EnumC99524kr.A06, ng9, C0RG.A00);
                } else if (iIntValue != 9) {
                    if (iIntValue == 11) {
                        num2 = C0RG.A00;
                    }
                    AbstractC48723NNk.A00(ng9, btk, btp, num2, z);
                } else {
                    num3 = C0RG.A01;
                }
                AbstractC48723NNk.A00(ng9, btk, btp, num3, z);
                A02((EnumC99524kr) btk.A01, ng9, num3);
            }
            if (btk.A01 == EnumC99524kr.A06 && btk.A03 == C0RG.A00 && num != null) {
                C46102LqD c46102LqD = ng9.A07.A0A;
                c46102LqD.A03 = num;
                c46102LqD.A00 = 0;
                return;
            }
            return;
        }
        if (iA01 != zA1a) {
            throw C18N.A16();
        }
        if (num == null || num.intValue() != 8) {
            Integer num4 = C0RG.A00;
            c99544ktA00 = AbstractC47035MbF.A00(ng9, num4, C0RG.A0N, num4, C0RG.A01);
            AbstractC47037MbH.A00(ng9, c99544ktA00, btp);
            AbstractC48724NNl.A02(ng9, c99544ktA00);
            AbstractC47039MbJ.A00(c99544ktA00, btk, Boolean.valueOf(z), null);
            AbstractC47036MbG.A00(ng9, c99544ktA00, btp, null);
            AbstractC47038MbI.A00(c99544ktA00, btp);
            NMT.A01(ng9, c99544ktA00);
            N4a.A00(ng9, c99544ktA00);
            N4a.A01(c99544ktA00, btp);
        } else {
            EnumC99524kr enumC99524kr = (EnumC99524kr) btk.A01;
            C24750yX.A0G(enumC99524kr, zA1a ? 1 : 0);
            Integer num5 = C0RG.A00;
            Integer num6 = C0RG.A15;
            Integer num7 = C0RG.A01;
            c99544ktA00 = AbstractC47035MbF.A00(ng9, num5, num6, num5, num7);
            BTP btp2 = ng9.A07.A09.A01;
            AbstractC47037MbH.A00(ng9, c99544ktA00, btp2);
            AbstractC47039MbJ.A00(c99544ktA00, new BTK(enumC99524kr, num7, num5), false, null);
            AbstractC47038MbI.A00(c99544ktA00, btp2);
            N4a.A00(ng9, c99544ktA00);
        }
        AbstractC44810L6p.A1D(c99544ktA00, ng9.A0J);
    }
}
