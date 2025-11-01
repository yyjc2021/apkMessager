package p000X;

/* renamed from: X.Pu7, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52828Pu7 {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public String A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C52828Pu7) {
                C52828Pu7 c52828Pu7 = (C52828Pu7) obj;
                if (this.A02 != c52828Pu7.A02 || this.A01 != c52828Pu7.A01 || this.A03 != c52828Pu7.A03 || this.A00 != c52828Pu7.A00 || !C24750yX.areEqual(this.A04, c52828Pu7.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int i = ((this.A02 * 31) + this.A01) * 31;
        String str = this.A04;
        if (str != null) {
            return ((AnonymousClass001.A04(str, i) + this.A03) * 31) + this.A00;
        }
        throw AnonymousClass001.A0O();
    }
}
