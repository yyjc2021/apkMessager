package p000X;

import com.google.common.collect.ImmutableList;

/* loaded from: classes8.dex */
public final class J86 {
    public ImmutableList A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof J86) {
                J86 j86 = (J86) obj;
                if (!C24750yX.areEqual(this.A00, j86.A00) || !C24750yX.areEqual(this.A01, j86.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A04(this.A00, 923521));
    }
}
