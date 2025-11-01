package p000X;

import java.util.Collections;
import java.util.Set;

/* loaded from: classes9.dex */
public final class N36 {
    public static volatile MJ1 A03;
    public final String A00;
    public final MJ1 A01;
    public final Set A02;

    public N36(N00 n00) {
        this.A00 = n00.A01;
        this.A01 = n00.A00;
        this.A02 = Collections.unmodifiableSet(n00.A02);
    }

    public MJ1 A00() {
        if (this.A02.contains("contextType")) {
            return this.A01;
        }
        if (A03 == null) {
            synchronized (this) {
                if (A03 == null) {
                    A03 = MJ1.SOLO;
                }
            }
        }
        return A03;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof N36) {
                N36 n36 = (N36) obj;
                if (!C24750yX.areEqual(this.A00, n36.A00) || A00() != n36.A00()) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = C2N6.A03(this.A00);
        return (iA03 * 31) + AbstractC165647oU.A08(A00());
    }
}
