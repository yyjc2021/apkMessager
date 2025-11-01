package p000X;

import java.util.Set;

/* loaded from: classes8.dex */
public final class JYN {
    public static volatile Integer A0D;
    public double A00;
    public double A01;
    public int A02;
    public int A03;
    public long A04;
    public Integer A05;
    public String A06;
    public String A07;
    public String A08;
    public Set A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;

    private Integer A00() {
        if (this.A09.contains("status")) {
            return this.A05;
        }
        if (A0D == null) {
            synchronized (this) {
                if (A0D == null) {
                    A0D = C0RG.A00;
                }
            }
        }
        return A0D;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof JYN) {
                JYN jyn = (JYN) obj;
                if (this.A0A != jyn.A0A || this.A04 != jyn.A04 || !C24750yX.areEqual(this.A06, jyn.A06) || this.A00 != jyn.A00 || this.A02 != jyn.A02 || this.A01 != jyn.A01 || this.A03 != jyn.A03 || this.A0B != jyn.A0B || A00() != jyn.A00() || this.A0C != jyn.A0C || !C24750yX.areEqual(this.A07, jyn.A07) || !C24750yX.areEqual(this.A08, jyn.A08)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A08, C2N6.A04(this.A07, C2N6.A02((C2N6.A02((C2N6.A00(this.A01, (C2N6.A00(this.A00, C2N6.A04(this.A06, C2N6.A01(C2N6.A05(this.A0A), this.A04))) * 31) + this.A02) * 31) + this.A03, this.A0B) * 31) + AbstractC165647oU.A09(A00()), this.A0C)));
    }
}
