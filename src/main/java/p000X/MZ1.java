package p000X;

import com.google.common.collect.ImmutableMap;

/* loaded from: classes9.dex */
public final class MZ1 {
    public ImmutableMap A00;
    public ImmutableMap A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MZ1) {
                MZ1 mz1 = (MZ1) obj;
                if (!C24750yX.areEqual(this.A00, mz1.A00) || !C24750yX.areEqual(this.A02, mz1.A02) || !C24750yX.areEqual(this.A03, mz1.A03) || !C24750yX.areEqual(this.A04, mz1.A04) || !C24750yX.areEqual(this.A05, mz1.A05) || !C24750yX.areEqual(this.A06, mz1.A06) || !C24750yX.areEqual(this.A01, mz1.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A03(this.A00)))))));
    }
}
