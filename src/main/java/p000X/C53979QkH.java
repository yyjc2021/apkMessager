package p000X;

/* renamed from: X.QkH */
/* loaded from: classes10.dex */
public final class C53979QkH {
    public int A00;
    public String A01;
    public final int A02;
    public final int A03;
    public final String A04;

    public C53979QkH(int i, int i2, int i3) {
        this.A04 = i != Integer.MIN_VALUE ? AbstractC10760Rg.A0D(i, "/") : "";
        this.A02 = i2;
        this.A03 = i3;
        this.A00 = Integer.MIN_VALUE;
        this.A01 = "";
    }

    public static InterfaceC56102Rvs A00(InterfaceC56085Rva interfaceC56085Rva, C53979QkH c53979QkH) {
        A02(c53979QkH);
        return interfaceC56085Rva.DFQ(c53979QkH.A00, 1);
    }

    public static String A01(C53979QkH c53979QkH) {
        c53979QkH.A03();
        A02(c53979QkH);
        return c53979QkH.A01;
    }

    public static void A02(C53979QkH c53979QkH) {
        if (c53979QkH.A00 == Integer.MIN_VALUE) {
            throw AnonymousClass001.A0P("generateNewId() must be called before retrieving ids.");
        }
    }

    public void A03() {
        int i = this.A00;
        int i2 = i == Integer.MIN_VALUE ? this.A02 : i + this.A03;
        this.A00 = i2;
        this.A01 = AbstractC10760Rg.A0V(this.A04, i2);
    }
}
