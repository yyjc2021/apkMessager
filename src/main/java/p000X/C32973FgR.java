package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.FgR, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32973FgR {
    public ImmutableList A00;
    public String A01;
    public String A02;
    public boolean A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C32973FgR) {
                C32973FgR c32973FgR = (C32973FgR) obj;
                if (!C24750yX.areEqual(this.A00, c32973FgR.A00) || this.A03 != c32973FgR.A03 || !C24750yX.areEqual(this.A01, c32973FgR.A01) || !C24750yX.areEqual(this.A02, c32973FgR.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A02(C2N6.A03(this.A00), this.A03)));
    }
}
