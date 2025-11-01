package p000X;

/* renamed from: X.4Ub, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C92454Ub {
    public final int A00;
    public final JNT A01;
    public final Integer A02;
    public final Integer A03;
    public final String A04;
    public final String A05;
    public final boolean A06 = true;

    public C92454Ub(JNT jnt, Integer num, Integer num2, String str, String str2, int i) {
        this.A04 = str;
        this.A01 = jnt;
        C2N6.A07(num, AbstractC93724aA.A00(431));
        this.A02 = num;
        C2N6.A07(str2, "title");
        this.A05 = str2;
        C2N6.A07(num2, AbstractC165597oP.A00(227));
        this.A03 = num2;
        this.A00 = i;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C92454Ub) {
                C92454Ub c92454Ub = (C92454Ub) obj;
                if (!C24750yX.areEqual(this.A04, c92454Ub.A04) || !C24750yX.areEqual(this.A01, c92454Ub.A01) || this.A02 != c92454Ub.A02 || !C24750yX.areEqual(this.A05, c92454Ub.A05) || this.A00 != c92454Ub.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = (((C2N6.A04(this.A01, C2N6.A03(this.A04)) * 31 * 31) + 1237) * 31 * 31) + 1231;
        int iA042 = C2N6.A04(this.A05, ((iA04 * 31) + this.A02.intValue()) * 31);
        return (((iA042 * 31) + this.A03.intValue()) * 31) + this.A00;
    }
}
