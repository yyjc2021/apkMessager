package p000X;

import com.google.common.collect.ImmutableList;

/* loaded from: classes8.dex */
public final class J8L {
    public ImmutableList A00;
    public ImmutableList A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof J8L) {
                J8L j8l = (J8L) obj;
                if (!C24750yX.areEqual(this.A00, j8l.A00) || !C24750yX.areEqual(this.A01, j8l.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A03(this.A00) * 31);
    }
}
