package p000X;

/* loaded from: classes9.dex */
public abstract class N4Z {
    public static final void A00(NG9 ng9, BTP btp) {
        C24750yX.A0G(ng9, 0);
        C46100LqB c46100LqB = ng9.A07.A02;
        if (c46100LqB.A04 == null && c46100LqB.A05 == null) {
            return;
        }
        Integer num = C0RG.A01;
        C99544kt c99544ktA00 = AbstractC47035MbF.A00(ng9, num, C0RG.A0C, num, C0RG.A0N);
        AbstractC47038MbI.A00(c99544ktA00, btp);
        AbstractC47036MbG.A00(ng9, c99544ktA00, btp, null);
        AbstractC47037MbH.A00(ng9, c99544ktA00, btp);
        NMT.A03(ng9, c99544ktA00, null);
        NG9.A01(ng9, c99544ktA00);
    }

    public static final void A01(NG9 ng9, BTP btp, String str) {
        Integer num = C0RG.A01;
        C99544kt c99544ktA00 = AbstractC47035MbF.A00(ng9, num, num, num, C0RG.A0N);
        AbstractC47038MbI.A00(c99544ktA00, btp);
        AbstractC47037MbH.A00(ng9, c99544ktA00, btp);
        AbstractC47036MbG.A00(ng9, c99544ktA00, btp, str);
        NMT.A03(ng9, c99544ktA00, null);
        NG9.A01(ng9, c99544ktA00);
    }
}
