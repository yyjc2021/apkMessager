package p000X;

/* renamed from: X.89c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1736889c extends C0JW {
    public final EnumC35341fo A00;
    public final EnumC28021Bz A01;
    public final Integer A02;
    public final Long A03;
    public final String A04;

    public C1736889c(EnumC35341fo enumC35341fo, EnumC28021Bz enumC28021Bz, Integer num, Long l, String str) {
        this.A00 = enumC35341fo;
        this.A03 = l;
        this.A02 = num;
        this.A04 = str;
        this.A01 = enumC28021Bz;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C1736889c) {
                C1736889c c1736889c = (C1736889c) obj;
                if (this.A00 != c1736889c.A00 || !C24750yX.areEqual(this.A03, c1736889c.A03) || !C24750yX.areEqual(this.A02, c1736889c.A02) || !C24750yX.areEqual(this.A04, c1736889c.A04) || this.A01 != c1736889c.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((((AnonymousClass001.A00(this.A00) * 31) + AnonymousClass001.A00(this.A03)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + C18P.A05(this.A04)) * 31) + AbstractC93734aB.A02(this.A01);
    }
}
