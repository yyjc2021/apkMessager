package p000X;

/* renamed from: X.ErU, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31729ErU extends C0JW {
    public int A00;
    public long A01;
    public long A02;
    public boolean A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C31729ErU) {
                C31729ErU c31729ErU = (C31729ErU) obj;
                if (this.A00 != c31729ErU.A00 || this.A01 != c31729ErU.A01 || this.A02 != c31729ErU.A02 || this.A03 != c31729ErU.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A01(this.A02, AnonymousClass002.A01(this.A01, this.A00 * 31)) + AbstractC56782gY.A02(this.A03);
    }
}
