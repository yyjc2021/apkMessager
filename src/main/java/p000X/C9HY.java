package p000X;

/* renamed from: X.9HY */
/* loaded from: classes5.dex */
public final class C9HY extends C0JW {
    public final float A00;
    public final long A01;
    public final IFJ A02;
    public final EnumC139366fm A03;
    public final EnumC189288vt A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final boolean A08;
    public final boolean A09;
    public final boolean A0A;
    public final boolean A0B;
    public final boolean A0C;
    public final boolean A0D;
    public final float A0E;
    public final long A0F;
    public final long A0G;
    public final long A0H;

    public C9HY(IFJ ifj, EnumC139366fm enumC139366fm, EnumC189288vt enumC189288vt, String str, String str2, String str3, float f, float f2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        C24750yX.A0G(enumC189288vt, 2);
        this.A07 = str;
        this.A04 = enumC189288vt;
        this.A01 = -1L;
        this.A0F = -1L;
        this.A0G = -1L;
        this.A0C = z;
        this.A0H = -1L;
        this.A08 = z2;
        this.A09 = z3;
        this.A0D = z4;
        this.A02 = ifj;
        this.A0B = z5;
        this.A03 = enumC139366fm;
        this.A0A = z6;
        this.A0E = f;
        this.A00 = f2;
        this.A05 = str2;
        this.A06 = str3;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C9HY) {
                C9HY c9hy = (C9HY) obj;
                if (!C24750yX.areEqual(this.A07, c9hy.A07) || this.A04 != c9hy.A04 || this.A01 != c9hy.A01 || this.A0F != c9hy.A0F || this.A0G != c9hy.A0G || this.A0C != c9hy.A0C || this.A0H != c9hy.A0H || this.A08 != c9hy.A08 || this.A09 != c9hy.A09 || this.A0D != c9hy.A0D || !C24750yX.areEqual(this.A02, c9hy.A02) || this.A0B != c9hy.A0B || this.A03 != c9hy.A03 || this.A0A != c9hy.A0A || Float.compare(this.A0E, c9hy.A0E) != 0 || Float.compare(this.A00, c9hy.A00) != 0 || !C24750yX.areEqual(this.A05, c9hy.A05) || !C24750yX.areEqual(this.A06, c9hy.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA01 = AnonymousClass002.A01(this.A0G, AnonymousClass002.A01(this.A0F, AnonymousClass002.A01(this.A01, AnonymousClass002.A03(this.A04, AbstractC93734aB.A03(this.A07)))));
        int iA00 = AbstractC56782gY.A00();
        return ((C18N.A01(C18N.A01(AbstractC56782gY.A01(AnonymousClass002.A03(this.A03, AbstractC56782gY.A01(AnonymousClass002.A03(this.A02, AbstractC56782gY.A01(AbstractC56782gY.A01((AbstractC56782gY.A01(AnonymousClass002.A01(this.A0H, AbstractC56782gY.A01((iA01 + iA00) * 31, this.A0C)), this.A08) + iA00) * 31, this.A09), this.A0D) * 31), this.A0B)), this.A0A), this.A0E), this.A00) + C18P.A05(this.A05)) * 31) + AbstractC93734aB.A04(this.A06);
    }
}
