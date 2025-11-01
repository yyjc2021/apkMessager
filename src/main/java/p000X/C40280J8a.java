package p000X;

/* renamed from: X.J8a, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40280J8a {
    public int A00;
    public JWP A01;
    public EnumC40079Izt A02;
    public EnumC40081Izv A03;
    public EnumC39822IvT A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(obj, this)) {
                C40280J8a c40280J8a = (C40280J8a) obj;
                if (this.A04 != c40280J8a.A04 || this.A00 != c40280J8a.A00 || !this.A01.equals(c40280J8a.A01) || this.A03 != c40280J8a.A03 || this.A02 != c40280J8a.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        SY2 sy2 = this.A01.A00;
        int iOrdinal = (this.A04.ordinal() * 31) + this.A00;
        if (sy2 != null) {
            iOrdinal = (iOrdinal * 31) + sy2.ordinal();
        }
        return (((iOrdinal * 31) + this.A03.ordinal()) * 31) + this.A02.ordinal();
    }
}
