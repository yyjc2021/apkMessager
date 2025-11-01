package p000X;

/* renamed from: X.TFe */
/* loaded from: classes11.dex */
public final class C58433TFe {
    public final C51741Ozj A00;
    public final /* synthetic */ TE9 A01;

    public C58433TFe(TE9 te9, C45843Ll8 c45843Ll8) {
        this.A01 = te9;
        UB1 ub1NewCopyBuilder = C58482jf.A00().newCopyBuilder(C51741Ozj.class, 1788857129, c45843Ll8);
        C24750yX.A0C(ub1NewCopyBuilder);
        this.A00 = (C51741Ozj) ub1NewCopyBuilder;
    }

    public C46115Lqi A00() throws NumberFormatException {
        HT4 ht4 = (HT4) this.A00.getResult(C45843Ll8.class, 1788857129);
        String strA0m = ht4.A0m();
        if (strA0m == null) {
            strA0m = "";
        }
        String strA0t = ht4.A0t(-719065162);
        if (strA0t == null) {
            strA0t = "";
        }
        long j = Long.parseLong(strA0t);
        Enum enumA0h = ht4.A0h(SXV.A02, -1268966290);
        C24750yX.A0C(enumA0h);
        return new C46115Lqi(ht4, strA0m, C24750yX.A04(((SXV) enumA0h).name()), j);
    }

    public void A01(long j) {
        this.A00.setString(AbstractC44809L6o.A00(23), String.valueOf(j));
    }
}
