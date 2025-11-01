package p000X;

/* renamed from: X.6Ck */
/* loaded from: classes4.dex */
public final class C130566Ck extends C0JW {
    public static final C130566Ck A03 = new C130566Ck(C0RG.A00, -1, false);
    public final int A00;
    public final Integer A01;
    public final boolean A02;

    public C130566Ck(Integer num, int i, boolean z) {
        C24750yX.A0G(num, 2);
        this.A00 = i;
        this.A01 = num;
        this.A02 = z;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C130566Ck) {
                C130566Ck c130566Ck = (C130566Ck) obj;
                if (this.A00 != c130566Ck.A00 || this.A01 != c130566Ck.A01 || this.A02 != c130566Ck.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int i = this.A00 * 31;
        int iIntValue = this.A01.intValue();
        return AbstractC93734aB.A00(AbstractC93754aD.A05(1 != iIntValue ? "DEFAULT" : "TOP", iIntValue, i), this.A02);
    }
}
