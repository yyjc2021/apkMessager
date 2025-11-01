package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.FgW, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32978FgW {
    public ImmutableList A00;
    public ImmutableList A01;
    public String A02;
    public String A03;
    public String A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C32978FgW) {
                C32978FgW c32978FgW = (C32978FgW) obj;
                if (!C24750yX.areEqual(this.A00, c32978FgW.A00) || !C24750yX.areEqual(this.A02, c32978FgW.A02) || !C24750yX.areEqual(this.A03, c32978FgW.A03) || !C24750yX.areEqual(this.A04, c32978FgW.A04) || !C24750yX.areEqual(this.A01, c32978FgW.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A03(this.A00)))));
    }
}
