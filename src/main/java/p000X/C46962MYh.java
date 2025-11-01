package p000X;

/* renamed from: X.MYh, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46962MYh {
    public String A00;
    public boolean A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C46962MYh) {
                C46962MYh c46962MYh = (C46962MYh) obj;
                if (!C24750yX.areEqual(this.A00, c46962MYh.A00) || this.A01 != c46962MYh.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A02(C2N6.A03(this.A00), this.A01);
    }
}
