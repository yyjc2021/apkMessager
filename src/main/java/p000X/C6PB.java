package p000X;

/* renamed from: X.6PB, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6PB {
    public static final C6PB A0N = new C6PB(new C6PC());
    public int A00;
    public final int A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final String A0A;
    public final boolean A0B;
    public final boolean A0C;
    public final boolean A0D;
    public final boolean A0E;
    public final boolean A0F;
    public final boolean A0G;
    public final boolean A0H;
    public final boolean A0I;
    public final boolean A0J;
    public final boolean A0K;
    public final boolean A0L;
    public final boolean A0M;

    public C6PB(C6PC c6pc) {
        this.A07 = c6pc.A06;
        this.A0J = c6pc.A0I;
        this.A0K = c6pc.A0J;
        this.A0G = c6pc.A0F;
        this.A0F = c6pc.A0E;
        this.A0E = c6pc.A0D;
        this.A0D = c6pc.A0C;
        this.A0C = c6pc.A0B;
        this.A0B = c6pc.A0A;
        this.A0L = c6pc.A0K;
        this.A05 = c6pc.A04;
        this.A06 = c6pc.A05;
        this.A04 = c6pc.A03;
        this.A08 = c6pc.A07;
        this.A02 = c6pc.A01;
        this.A0I = c6pc.A0H;
        this.A01 = c6pc.A00;
        this.A0H = c6pc.A0G;
        this.A0M = c6pc.A0L;
        this.A03 = c6pc.A02;
        this.A0A = c6pc.A09;
        this.A09 = c6pc.A08;
    }

    public static C6PB A00(C132756Mc c132756Mc) {
        if (c132756Mc != null) {
            Object obj = c132756Mc.A0V;
            if (obj instanceof C6PB) {
                return (C6PB) obj;
            }
        }
        return A0N;
    }

    public boolean equals(Object obj) {
        int i;
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C6PB c6pb = (C6PB) obj;
                int i2 = this.A00;
                if ((i2 == 0 || (i = c6pb.A00) == 0 || i2 == i) && AbstractC57752iI.A00(this.A07, c6pb.A07) && this.A0J == c6pb.A0J && this.A0K == c6pb.A0K && this.A0G == c6pb.A0G && this.A0F == c6pb.A0F && this.A0E == c6pb.A0E && this.A0D == c6pb.A0D && this.A0C == c6pb.A0C && this.A0B == c6pb.A0B && this.A0L == c6pb.A0L && AbstractC57752iI.A00(this.A05, c6pb.A05) && AbstractC57752iI.A00(this.A06, c6pb.A06) && AbstractC57752iI.A00(this.A04, c6pb.A04) && AbstractC57752iI.A00(this.A08, c6pb.A08) && AbstractC57752iI.A00(this.A02, c6pb.A02) && this.A0I == c6pb.A0I && this.A01 == c6pb.A01 && this.A0H == c6pb.A0H && this.A0M == c6pb.A0M && AbstractC57752iI.A00(this.A03, c6pb.A03) && AbstractC57752iI.A00(this.A0A, c6pb.A0A) && AbstractC57752iI.A00(this.A09, c6pb.A09)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int i = this.A00;
        if (i != 0) {
            return i;
        }
        int iA05 = ((((((((((((((((((((((((((((((((((((((((((527 + C18P.A05(this.A07)) * 31) + (this.A0J ? 1 : 0)) * 31) + (this.A0K ? 1 : 0)) * 31) + (this.A0G ? 1 : 0)) * 31) + (this.A0F ? 1 : 0)) * 31) + (this.A0E ? 1 : 0)) * 31) + (this.A0D ? 1 : 0)) * 31) + (this.A0C ? 1 : 0)) * 31) + (this.A0B ? 1 : 0)) * 31) + (this.A0L ? 1 : 0)) * 31) + C18P.A05(this.A05)) * 31) + C18P.A05(this.A06)) * 31) + C18P.A05(this.A04)) * 31) + C18P.A05(this.A08)) * 31) + C18P.A05(this.A02)) * 31) + (this.A0I ? 1 : 0)) * 31) + this.A01) * 31) + (this.A0H ? 1 : 0)) * 31) + (this.A0M ? 1 : 0)) * 31) + C18P.A05(this.A03)) * 31) + C18P.A05(this.A0A)) * 31) + AbstractC93734aB.A04(this.A09);
        this.A00 = iA05;
        return iA05;
    }
}
