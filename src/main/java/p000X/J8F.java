package p000X;

import com.google.common.collect.ImmutableMap;

/* loaded from: classes8.dex */
public final class J8F {
    public ImmutableMap A00;
    public ImmutableMap A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof J8F) {
                J8F j8f = (J8F) obj;
                if (!C24750yX.areEqual(this.A00, j8f.A00) || !C24750yX.areEqual(this.A01, j8f.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A03(this.A00));
    }
}
