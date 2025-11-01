package p000X;

import java.util.Arrays;

/* renamed from: X.9HE, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9HE extends C0JW {
    public int A00;
    public long A01;
    public float[] A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C9HE) {
                C9HE c9he = (C9HE) obj;
                if (this.A00 != c9he.A00 || !C24750yX.areEqual(this.A02, c9he.A02) || this.A01 != c9he.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((this.A00 * 31) + Arrays.hashCode(this.A02)) * 31) + C18O.A00(this.A01);
    }
}
