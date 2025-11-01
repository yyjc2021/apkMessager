package p000X;

/* renamed from: X.Es3, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31756Es3 extends C0JW {
    public final int A00;
    public final long A01;
    public final long A02;
    public final long A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final String A0A;
    public final String A0B;
    public final String A0C;
    public final boolean A0D;
    public final boolean A0E;
    public final boolean A0F;
    public final boolean A0G;

    public C31756Es3(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i, long j, long j2, long j3, boolean z, boolean z2, boolean z3, boolean z4) {
        AbstractC22363AkO.A1V(str, str2, str3, str4, str5);
        AbstractC22362AkN.A1U(str6, str7, str8);
        this.A03 = j;
        this.A05 = str;
        this.A06 = str2;
        this.A04 = str3;
        this.A0B = str4;
        this.A0C = str5;
        this.A0A = str6;
        this.A08 = str7;
        this.A07 = str8;
        this.A01 = j2;
        this.A09 = str9;
        this.A00 = i;
        this.A0D = z;
        this.A0E = z2;
        this.A0F = z3;
        this.A0G = z4;
        this.A02 = j3;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C31756Es3) {
                C31756Es3 c31756Es3 = (C31756Es3) obj;
                if (this.A03 != c31756Es3.A03 || !C24750yX.areEqual(this.A05, c31756Es3.A05) || !C24750yX.areEqual(this.A06, c31756Es3.A06) || !C24750yX.areEqual(this.A04, c31756Es3.A04) || !C24750yX.areEqual(this.A0B, c31756Es3.A0B) || !C24750yX.areEqual(this.A0C, c31756Es3.A0C) || !C24750yX.areEqual(this.A0A, c31756Es3.A0A) || !C24750yX.areEqual(this.A08, c31756Es3.A08) || !C24750yX.areEqual(this.A07, c31756Es3.A07) || this.A01 != c31756Es3.A01 || !C24750yX.areEqual(this.A09, c31756Es3.A09) || this.A00 != c31756Es3.A00 || this.A0D != c31756Es3.A0D || this.A0E != c31756Es3.A0E || this.A0F != c31756Es3.A0F || this.A0G != c31756Es3.A0G || this.A02 != c31756Es3.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        long j = this.A03;
        int iA01 = AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01((((AnonymousClass002.A01(this.A01, AnonymousClass001.A04(this.A07, AnonymousClass001.A04(this.A08, AnonymousClass001.A04(this.A0A, AnonymousClass001.A04(this.A0C, AnonymousClass001.A04(this.A0B, AnonymousClass001.A04(this.A04, AnonymousClass001.A04(this.A06, AnonymousClass001.A04(this.A05, ((int) (j ^ (j >>> 32))) * 31))))))))) + C18P.A05(this.A09)) * 31) + this.A00) * 31, this.A0D), this.A0E), this.A0F), this.A0G);
        long j2 = this.A02;
        return iA01 + ((int) (j2 ^ (j2 >>> 32)));
    }
}
