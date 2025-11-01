package p000X;

import java.util.Arrays;

/* renamed from: X.6P0 */
/* loaded from: classes4.dex */
public final class C6P0 {
    public final int A00;
    public final C6M3 A01;
    public final boolean[] A02;
    public final boolean A03;
    public final int[] A04;

    public C6P0(C6M3 c6m3, int[] iArr, boolean[] zArr, boolean z) {
        int i = c6m3.A01;
        this.A00 = i;
        boolean z2 = false;
        if (i != iArr.length || i != zArr.length) {
            AbstractC116205dI.A05(false);
            throw C0RU.createAndThrow();
        }
        this.A01 = c6m3;
        if (z && i > 1) {
            z2 = true;
        }
        this.A03 = z2;
        this.A04 = (int[]) iArr.clone();
        this.A02 = (boolean[]) zArr.clone();
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C6P0 c6p0 = (C6P0) obj;
                if (this.A03 != c6p0.A03 || !this.A01.equals(c6p0.A01) || !Arrays.equals(this.A04, c6p0.A04) || !Arrays.equals(this.A02, c6p0.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((C18N.A06(this.A01) + (this.A03 ? 1 : 0)) * 31) + Arrays.hashCode(this.A04)) * 31) + Arrays.hashCode(this.A02);
    }
}
