package p000X;

/* renamed from: X.5R0 */
/* loaded from: classes4.dex */
public final class C5R0 {
    public final C0M4 A00 = AbstractC93744aC.A0F();
    public final C5R1 A02 = (C5R1) C272118f.A01(66644);
    public final C0M4 A01 = C271818c.A00(100326);

    public static void A00(C2d6 c2d6, C5R0 c5r0, C2L6 c2l6) {
        Integer num = c2d6.persistentIndex;
        c2l6.A0r(num.toString(), AbstractC10760Rg.A0A('x', c5r0.A02(num.intValue()), c5r0.A01(num.intValue())));
    }

    public int A01(int i) {
        return C18N.A0Q(this.A00).Atr(GPS.A00(Integer.valueOf(i)), -1);
    }

    public int A02(int i) {
        return C18N.A0Q(this.A00).Atr(GPS.A01(Integer.valueOf(i)), -1);
    }

    public C2L6 A03() {
        C2L6 c2l6A0v = AbstractC93734aB.A0v();
        Integer num = C2d6.A02.persistentIndex;
        c2l6A0v.A0r(num.toString(), AbstractC10760Rg.A0A('x', A02(num.intValue()), A01(num.intValue())));
        A00(C2d6.A01, this, c2l6A0v);
        A00(C2d6.A03, this, c2l6A0v);
        A00(C2d6.A04, this, c2l6A0v);
        A00(C2d6.A05, this, c2l6A0v);
        return c2l6A0v;
    }
}
