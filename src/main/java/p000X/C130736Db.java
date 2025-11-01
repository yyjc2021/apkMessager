package p000X;

/* renamed from: X.6Db, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C130736Db extends C0JW implements InterfaceC118405he {
    public final CharSequence A00;
    public final Integer A01;
    public final String A02;
    public final String A03;
    public final boolean A04;
    public final boolean A05;

    public C130736Db(CharSequence charSequence, Integer num, String str, String str2, boolean z, boolean z2) {
        C24750yX.A0G(charSequence, 4);
        this.A04 = z;
        this.A05 = z2;
        this.A01 = num;
        this.A00 = charSequence;
        this.A02 = str;
        this.A03 = str2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C130736Db) {
                C130736Db c130736Db = (C130736Db) obj;
                if (this.A04 != c130736Db.A04 || this.A05 != c130736Db.A05 || !C24750yX.areEqual(this.A01, c130736Db.A01) || !C24750yX.areEqual(this.A00, c130736Db.A00) || !C24750yX.areEqual(this.A02, c130736Db.A02) || !C24750yX.areEqual(this.A03, c130736Db.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA02 = ((AbstractC56782gY.A02(this.A04) * 31) + AbstractC56782gY.A02(this.A05)) * 31;
        Integer num = this.A01;
        return ((((((iA02 + (num == null ? 0 : num.hashCode())) * 31) + this.A00.hashCode()) * 31) + this.A02.hashCode()) * 31) + this.A03.hashCode();
    }
}
