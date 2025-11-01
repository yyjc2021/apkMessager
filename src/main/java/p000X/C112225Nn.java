package p000X;

/* renamed from: X.5Nn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C112225Nn {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final long A04;
    public final Integer A05;
    public final Long A06;
    public final String A07;
    public final boolean A08;
    public final boolean A0B;
    public final boolean A0C;
    public final boolean A0D;
    public final boolean A0E;
    public final boolean A0F;
    public final boolean A0G;
    public final boolean A0H;
    public final boolean A0J;
    public final boolean A0L;
    public final long A0M;
    public final long A0N;
    public final boolean A09 = true;
    public final boolean A0A = true;
    public final boolean A0I = true;
    public final boolean A0K = true;

    public C112225Nn(Integer num, Long l, String str, int i, int i2, int i3, int i4, long j, long j2, long j3, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10) {
        this.A08 = z;
        this.A04 = j;
        this.A00 = i;
        this.A01 = i2;
        this.A0B = z2;
        this.A0C = z3;
        this.A0D = z4;
        this.A0E = z5;
        this.A02 = i3;
        this.A0F = z6;
        this.A07 = str;
        this.A03 = i4;
        this.A0M = j2;
        this.A05 = num;
        this.A0G = z7;
        this.A0H = z8;
        this.A0J = z9;
        this.A0L = z10;
        this.A06 = l;
        this.A0N = j3;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C112225Nn) {
                C112225Nn c112225Nn = (C112225Nn) obj;
                if (this.A08 == c112225Nn.A08 && this.A04 == c112225Nn.A04 && this.A00 == c112225Nn.A00 && this.A01 == c112225Nn.A01 && this.A0B == c112225Nn.A0B && this.A0C == c112225Nn.A0C && this.A0D == c112225Nn.A0D && this.A0E == c112225Nn.A0E && this.A02 == c112225Nn.A02 && this.A0F == c112225Nn.A0F && C24750yX.areEqual(this.A07, c112225Nn.A07)) {
                    "".equals("");
                    if (this.A03 != c112225Nn.A03 || this.A0M != c112225Nn.A0M || !C24750yX.areEqual(this.A05, c112225Nn.A05) || this.A0G != c112225Nn.A0G || this.A0H != c112225Nn.A0H || this.A0I != c112225Nn.A0I || this.A0J != c112225Nn.A0J || this.A0K != c112225Nn.A0K || this.A0L != c112225Nn.A0L || !C24750yX.areEqual(this.A06, c112225Nn.A06) || this.A0N != c112225Nn.A0N) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A01(C2N6.A04(this.A06, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A05, C2N6.A01((C18N.A07("", C2N6.A04(this.A07, C2N6.A02((((C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02((((((((((C2N6.A01((C2N6.A05(this.A08) * 31) + 1237, this.A04) * 31) + this.A00) * 31) + this.A01) * 31) + 1231) * 31) + 1237) * 31) + 1231, this.A0B), this.A0C), this.A0D), this.A0E) * 31) + 1237) * 31) + this.A02, this.A0F) * 31) * 31) * 31) + this.A03, this.A0M)), this.A0G), this.A0H), this.A0I), this.A0J), this.A0K), this.A0L)), this.A0N);
    }
}
