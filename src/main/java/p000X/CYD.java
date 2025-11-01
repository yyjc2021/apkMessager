package p000X;

import com.google.common.collect.ImmutableList;

/* loaded from: classes6.dex */
public final class CYD {
    public CYW A00;
    public ImmutableList A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CYD) {
                CYD cyd = (CYD) obj;
                if (!C24750yX.areEqual(this.A01, cyd.A01) || !C24750yX.areEqual(this.A00, cyd.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A00, C2N6.A03(this.A01));
    }
}
