package p000X;

/* renamed from: X.Fgb, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32980Fgb {
    public int A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C32980Fgb) {
                C32980Fgb c32980Fgb = (C32980Fgb) obj;
                if (this.A00 != c32980Fgb.A00 || !C24750yX.areEqual(this.A01, c32980Fgb.A01) || !C24750yX.areEqual(this.A02, c32980Fgb.A02) || !C24750yX.areEqual(this.A03, c32980Fgb.A03) || !C24750yX.areEqual(this.A04, c32980Fgb.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A01, this.A00 + 31))));
    }
}
