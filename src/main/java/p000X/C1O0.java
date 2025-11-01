package p000X;

/* renamed from: X.1O0, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1O0 {
    public final int A00;
    public final C1O2 A01;
    public final C1O3 A02;
    public final C1O1 A03;
    public final C1O1 A04;
    public final String A05;
    public final boolean A06;
    public final boolean A07;
    public final boolean A08;

    public C1O0(C1O2 c1o2, C1O3 c1o3, C1O1 c1o1, C1O1 c1o12, String str, int i, boolean z, boolean z2, boolean z3) {
        this.A03 = c1o1;
        this.A04 = c1o12;
        this.A07 = z;
        this.A06 = z2;
        this.A01 = c1o2;
        this.A05 = str;
        this.A02 = c1o3;
        this.A00 = i;
        this.A08 = z3;
    }

    public String A00(C1O2 c1o2) {
        return AbstractC10760Rg.A0k(c1o2.toString(), "_", this.A05);
    }

    public C1O0() {
        this.A03 = new C1O1();
        this.A04 = new C1O1();
        this.A07 = false;
        this.A06 = false;
        this.A01 = C1O2.NORMAL;
        this.A02 = new C1O3();
        this.A05 = "";
        this.A00 = 3;
        this.A08 = true;
    }
}
