package p000X;

/* loaded from: classes9.dex */
public abstract class MbB {
    public static final void A00(NG9 ng9, BTP btp, Integer num) {
        C18P.A1I(btp, num);
        Integer num2 = C0RG.A01;
        C99544kt c99544ktA00 = AbstractC47035MbF.A00(ng9, num2, C0RG.A06, num2, C0RG.A0N);
        AbstractC47037MbH.A00(ng9, c99544ktA00, btp);
        NMT.A02(ng9, c99544ktA00, btp);
        c99544ktA00.A01("clicked_component", num.intValue() != 0 ? "edit" : "add_new");
        NG9.A01(ng9, c99544ktA00);
    }
}
