package p000X;

/* renamed from: X.2qA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C61262qA extends C0JW {
    public final byte A00;
    public final boolean A01;

    public C61262qA(byte b, boolean z) {
        this.A00 = b;
        this.A01 = z;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C61262qA) {
                C61262qA c61262qA = (C61262qA) obj;
                if (this.A00 != c61262qA.A00 || this.A01 != c61262qA.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (this.A00 * 31) + AbstractC56782gY.A02(this.A01);
    }

    public C61262qA() {
        this((byte) 3, true);
    }
}
