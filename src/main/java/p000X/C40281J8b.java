package p000X;

/* renamed from: X.J8b, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40281J8b {
    public int A00;
    public JWP A01;
    public EnumC40079Izt A02;
    public EnumC40081Izv A03;
    public EnumC39823IvU A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(obj, this)) {
                C40281J8b c40281J8b = (C40281J8b) obj;
                if (this.A04 != c40281J8b.A04 || this.A00 != c40281J8b.A00 || !this.A01.equals(c40281J8b.A01) || this.A03 != c40281J8b.A03 || this.A02 != c40281J8b.A02) {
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
