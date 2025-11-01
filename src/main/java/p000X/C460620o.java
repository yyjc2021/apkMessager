package p000X;

/* renamed from: X.20o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C460620o {
    public final C45901zy A00;
    public final String A01;
    public final String A02;
    public final boolean A03;

    public C460620o(C45901zy c45901zy, String str, String str2, boolean z) {
        this.A00 = c45901zy;
        this.A01 = str;
        this.A02 = str2;
        this.A03 = z;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C460620o) {
                C460620o c460620o = (C460620o) obj;
                if (!C24750yX.areEqual(this.A00, c460620o.A00) || !C24750yX.areEqual(this.A01, c460620o.A01) || !C24750yX.areEqual(this.A02, c460620o.A02) || this.A03 != c460620o.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A02(C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00))), this.A03);
    }
}
