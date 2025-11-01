package p000X;

/* renamed from: X.Pu9, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52830Pu9 {
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public Object A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C52830Pu9) {
                C52830Pu9 c52830Pu9 = (C52830Pu9) obj;
                if (!this.A04.equals(c52830Pu9.A04) || this.A00 != c52830Pu9.A00 || this.A01 != c52830Pu9.A01 || this.A03 != c52830Pu9.A03 || this.A02 != c52830Pu9.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((AnonymousClass002.A03(this.A04, 527) + this.A00) * 31) + this.A01) * 31) + ((int) this.A03)) * 31) + this.A02;
    }
}
