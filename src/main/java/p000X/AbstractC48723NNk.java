package p000X;

/* renamed from: X.NNk */
/* loaded from: classes9.dex */
public abstract class AbstractC48723NNk {
    public static final void A00(NG9 ng9, BTK btk, BTP btp, Integer num, boolean z) {
        C24750yX.A0G(btp, 3);
        Integer num2 = C0RG.A00;
        C99544kt c99544ktA00 = AbstractC47035MbF.A00(ng9, num2, num2, num2, C0RG.A01);
        AbstractC47037MbH.A00(ng9, c99544ktA00, btp);
        AbstractC47039MbJ.A00(c99544ktA00, btk, Boolean.valueOf(z), num);
        AbstractC47036MbG.A00(ng9, c99544ktA00, btp, null);
        AbstractC47038MbI.A00(c99544ktA00, btp);
        AbstractC48724NNl.A04(ng9, c99544ktA00);
        AbstractC48724NNl.A03(ng9, c99544ktA00);
        MHW mhwA00 = NQJ.A00(ng9.A07, ng9.A0D);
        if (mhwA00 == MHW.A04 || mhwA00 == MHW.A05) {
            AbstractC48724NNl.A00(ng9, c99544ktA00);
        }
        NMT.A03(ng9, c99544ktA00, null);
        NG9.A01(ng9, c99544ktA00);
    }

    public static final void A01(NG9 ng9, BTK btk, Boolean bool, Integer num, String str) {
        Integer num2 = C0RG.A0N;
        Integer num3 = C0RG.A00;
        Integer num4 = C0RG.A01;
        C99544kt c99544ktA00 = AbstractC47035MbF.A00(ng9, num2, num3, num4, num2);
        int iOrdinal = ((EnumC99524kr) btk.A01).ordinal();
        C48213Mw2 c48213Mw2 = ng9.A07;
        BTP btp = iOrdinal == 0 ? c48213Mw2.A08.A00 : c48213Mw2.A0A.A01;
        AbstractC47037MbH.A00(ng9, c99544ktA00, btp);
        AbstractC47039MbJ.A00(c99544ktA00, btk, null, num);
        MHW mhwA00 = NQJ.A00(c48213Mw2, ng9.A0D);
        if (mhwA00 == MHW.A04 || mhwA00 == MHW.A05) {
            AbstractC48724NNl.A00(ng9, c99544ktA00);
        }
        AbstractC48724NNl.A04(ng9, c99544ktA00);
        AbstractC48724NNl.A03(ng9, c99544ktA00);
        AbstractC48724NNl.A01(ng9, c99544ktA00);
        AbstractC47036MbG.A00(ng9, c99544ktA00, btp, null);
        AbstractC47038MbI.A00(c99544ktA00, btp);
        NMT.A03(ng9, c99544ktA00, str);
        if (btk.A02 == C0RG.A0j) {
            if (ng9.A07.A0N.A01) {
                num4 = num3;
            }
            c99544ktA00.A01("save_toggle_state", num4.intValue() != 0 ? "off" : "on");
        }
        N4a.A00(ng9, c99544ktA00);
        c99544ktA00.A01("is_expired", String.valueOf(bool));
        AbstractC44810L6p.A1D(c99544ktA00, ng9.A0J);
    }

    public static final void A02(NG9 ng9, BTK btk, Integer num) {
        Integer num2 = C0RG.A0Y;
        Integer num3 = C0RG.A00;
        Integer num4 = C0RG.A01;
        C99544kt c99544ktA00 = AbstractC47035MbF.A00(ng9, num2, num3, num4, C0RG.A0N);
        int iOrdinal = ((EnumC99524kr) btk.A01).ordinal();
        C48213Mw2 c48213Mw2 = ng9.A07;
        BTP btp = iOrdinal == 0 ? c48213Mw2.A08.A00 : c48213Mw2.A0A.A01;
        AbstractC47037MbH.A00(ng9, c99544ktA00, btp);
        AbstractC47039MbJ.A00(c99544ktA00, btk, null, num);
        if (btk.A03 != num4) {
            AbstractC47036MbG.A00(ng9, c99544ktA00, btp, null);
            AbstractC47038MbI.A00(c99544ktA00, btp);
        }
        MHW mhwA00 = NQJ.A00(c48213Mw2, ng9.A0D);
        if (mhwA00 == MHW.A04 || mhwA00 == MHW.A05) {
            AbstractC48724NNl.A00(ng9, c99544ktA00);
        }
        AbstractC48724NNl.A04(ng9, c99544ktA00);
        AbstractC48724NNl.A03(ng9, c99544ktA00);
        NMT.A03(ng9, c99544ktA00, null);
        NG9.A01(ng9, c99544ktA00);
    }

    public static final void A03(NG9 ng9, BTP btp, Integer num, String str) {
        C18P.A1I(num, btp);
        Integer num2 = C0RG.A00;
        C99544kt c99544ktA00 = AbstractC47035MbF.A00(ng9, num2, num2, num2, C0RG.A0C);
        c99544ktA00.A02(C18O.A0x("fail_reason", AbstractC47045MbP.A00(num)));
        AbstractC47037MbH.A00(ng9, c99544ktA00, btp);
        AbstractC47036MbG.A00(ng9, c99544ktA00, btp, str);
        AbstractC47038MbI.A00(c99544ktA00, btp);
        AbstractC48724NNl.A04(ng9, c99544ktA00);
        AbstractC48724NNl.A03(ng9, c99544ktA00);
        NMT.A03(ng9, c99544ktA00, null);
        MHW mhwA00 = NQJ.A00(ng9.A07, ng9.A0D);
        if (mhwA00 == MHW.A04 || mhwA00 == MHW.A05) {
            AbstractC48724NNl.A00(ng9, c99544ktA00);
        }
        NG9.A01(ng9, c99544ktA00);
    }

    public static final void A04(NG9 ng9, BTP btp, String str) {
        Integer num = C0RG.A00;
        C99544kt c99544ktA00 = AbstractC47035MbF.A00(ng9, num, num, num, num);
        AbstractC47037MbH.A00(ng9, c99544ktA00, btp);
        AbstractC47036MbG.A00(ng9, c99544ktA00, btp, str);
        AbstractC47038MbI.A00(c99544ktA00, btp);
        NMT.A03(ng9, c99544ktA00, null);
        MHW mhwA00 = NQJ.A00(ng9.A07, ng9.A0D);
        if (mhwA00 == MHW.A04 || mhwA00 == MHW.A05) {
            AbstractC48724NNl.A00(ng9, c99544ktA00);
        }
        NG9.A01(ng9, c99544ktA00);
    }
}
