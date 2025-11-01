package p000X;

import com.google.common.collect.ImmutableList;
import java.util.Set;

/* loaded from: classes9.dex */
public final class N2X {
    public static volatile C2TI A0C;
    public int A00;
    public C2TI A01;
    public C46975MYu A02;
    public N36 A03;
    public ImmutableList A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public Set A0B;

    private C2TI A00() {
        if (this.A0B.contains("threadType")) {
            return this.A01;
        }
        if (A0C == null) {
            synchronized (this) {
                if (A0C == null) {
                    A0C = C2TI.A0W;
                }
            }
        }
        return A0C;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof N2X) {
                N2X n2x = (N2X) obj;
                if (!C24750yX.areEqual(this.A05, n2x.A05) || !C24750yX.areEqual(this.A06, n2x.A06) || this.A00 != n2x.A00 || !C24750yX.areEqual(this.A07, n2x.A07) || !C24750yX.areEqual(this.A08, n2x.A08) || !C24750yX.areEqual(this.A09, n2x.A09) || !C24750yX.areEqual(this.A02, n2x.A02) || !C24750yX.areEqual(this.A04, n2x.A04) || !C24750yX.areEqual(this.A03, n2x.A03) || !C24750yX.areEqual(this.A0A, n2x.A0A) || A00() != n2x.A00()) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = C2N6.A04(this.A0A, (C2N6.A04(this.A03, C2N6.A04(this.A04, C2N6.A04(this.A02, C2N6.A04(this.A09, C2N6.A04(this.A08, C2N6.A04(this.A07, (C2N6.A04(this.A06, C2N6.A03(this.A05)) * 31) + this.A00)))))) * 31) + 1237);
        return (iA04 * 31) + AbstractC165647oU.A08(A00());
    }
}
