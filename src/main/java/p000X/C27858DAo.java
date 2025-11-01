package p000X;

/* renamed from: X.DAo */
/* loaded from: classes6.dex */
public final class C27858DAo {
    public E7D A00;
    public SkO A01;
    public UBW A02;
    public InterfaceC165347no A03;
    public String A08;
    public boolean A09;
    public boolean A0A;
    public CharSequence A06 = "";
    public CharSequence A05 = "";
    public CJ8 A04 = CJ8.REGULAR;
    public Integer A07 = C0RG.A00;
    public boolean A0B = true;

    public static C27858DAo A00() {
        return new C27858DAo();
    }

    public static void A01(DBB dbb, C27858DAo c27858DAo) {
        dbb.A0F(c27858DAo.A05());
    }

    public static void A02(DBB dbb, C27858DAo c27858DAo, Object obj, int i) {
        c27858DAo.A06(new DRS(obj, i));
        dbb.A0F(c27858DAo.A05());
    }

    public static void A03(C27858DAo c27858DAo, C49D c49d, int i) {
        c27858DAo.A09(AbstractC480029j.A08(c49d, i));
    }

    public static void A04(C27858DAo c27858DAo, Object obj, int i) {
        c27858DAo.A06(new DRS(obj, i));
    }

    public final C27378Ctr A05() {
        CharSequence charSequence = this.A06;
        CharSequence charSequence2 = this.A05;
        CJ8 cj8 = this.A04;
        Integer num = this.A07;
        boolean z = this.A0B;
        E7D e7d = this.A00;
        InterfaceC165347no interfaceC165347no = this.A03;
        return new C27378Ctr(e7d, this.A01, this.A02, interfaceC165347no, cj8, charSequence, charSequence2, num, this.A08, null, 0L, z, this.A09, this.A0A);
    }

    public final void A06(UBW ubw) {
        C24750yX.A0G(ubw, 0);
        A07(ubw, "android.widget.Button");
    }

    public final void A07(UBW ubw, String str) {
        this.A02 = ubw;
        this.A08 = str;
    }

    public final void A08(CharSequence charSequence) {
        C24750yX.A0G(charSequence, 0);
        this.A05 = charSequence;
    }

    public final void A09(CharSequence charSequence) {
        C24750yX.A0G(charSequence, 0);
        this.A06 = charSequence;
    }
}
