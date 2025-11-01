package p000X;

/* loaded from: classes9.dex */
public abstract class NMT {
    public static final void A00(MH5 mh5, NG9 ng9, C99544kt c99544kt) {
        if (mh5 != null) {
            c99544kt.A01("billing_autosave_type", mh5.value);
            c99544kt.A01("billing_type", NPe.A01(ng9));
            c99544kt.A02(NPe.A04(ng9.A07, ng9.A0D));
        }
    }

    public static final void A01(NG9 ng9, C99544kt c99544kt) {
        c99544kt.A01("billing_type", NPe.A01(ng9));
        C99424kh c99424kh = ng9.A0D;
        C48213Mw2 c48213Mw2 = ng9.A07;
        c99544kt.A02(NPe.A04(c48213Mw2, c99424kh));
        C24750yX.A0I(c99424kh, c48213Mw2);
        c99544kt.A02(C05A.A0E());
    }

    public static void A02(NG9 ng9, C99544kt c99544kt, BTP btp) {
        AbstractC47036MbG.A00(ng9, c99544kt, btp, null);
        AbstractC47038MbI.A00(c99544kt, btp);
        A03(ng9, c99544kt, null);
    }

    public static final void A03(NG9 ng9, C99544kt c99544kt, String str) {
        String str2;
        if (NPe.A00(ng9) == EnumC99524kr.A03) {
            str2 = null;
        } else {
            str2 = (!NPe.A03(ng9.A07, ng9.A0D).isEmpty() ? C0RG.A00 : C0RG.A01).intValue() != 0 ? "contact_supplement" : "payment_billing";
        }
        c99544kt.A01("billing_type", str2);
        C99424kh c99424kh = ng9.A0D;
        C48213Mw2 c48213Mw2 = ng9.A07;
        c99544kt.A02(NPe.A04(c48213Mw2, c99424kh));
        c99544kt.A02(NPe.A05(c48213Mw2, c99424kh, str));
    }
}
