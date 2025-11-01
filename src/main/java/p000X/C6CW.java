package p000X;

/* renamed from: X.6CW */
/* loaded from: classes4.dex */
public final class C6CW extends C0JW {
    public static final C6CW A04;
    public static final C6CW A05;
    public final Integer A00;
    public final String A01;
    public final String A02;
    public final boolean A03;

    static {
        Integer num = C0RG.A00;
        A05 = new C6CW(num, null, null, false);
        A04 = new C6CW(num, null, null, true);
    }

    public C6CW(Integer num, String str, String str2, boolean z) {
        C24750yX.A0G(num, 3);
        this.A01 = str;
        this.A02 = str2;
        this.A00 = num;
        this.A03 = z;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C6CW) {
                C6CW c6cw = (C6CW) obj;
                if (!C24750yX.areEqual(this.A01, c6cw.A01) || !C24750yX.areEqual(this.A02, c6cw.A02) || this.A00 != c6cw.A00 || this.A03 != c6cw.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA05 = ((C18P.A05(this.A01) * 31) + AbstractC93734aB.A04(this.A02)) * 31;
        int iIntValue = this.A00.intValue();
        return AbstractC93734aB.A00(AbstractC93754aD.A05(1 != iIntValue ? "DEFAULT" : "TOP", iIntValue, iA05), this.A03);
    }
}
