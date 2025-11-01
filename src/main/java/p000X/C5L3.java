package p000X;

/* renamed from: X.5L3, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5L3 extends C0JW {
    public final int A00;
    public final int A01;
    public final int A02;
    public final boolean A03;

    public C5L3(int i, int i2, int i3, boolean z) {
        this.A03 = z;
        this.A00 = i;
        this.A01 = i2;
        this.A02 = i3;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5L3) {
                C5L3 c5l3 = (C5L3) obj;
                if (this.A03 != c5l3.A03 || this.A00 != c5l3.A00 || this.A01 != c5l3.A01 || this.A02 != c5l3.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((AbstractC93734aB.A06(this.A03) + this.A00) * 31) + this.A01) * 31) + this.A02;
    }

    public C5L3() {
        this(0, 0, Integer.MAX_VALUE, false);
    }
}
