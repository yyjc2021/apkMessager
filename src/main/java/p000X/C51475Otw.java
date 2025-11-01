package p000X;

import java.util.Arrays;

/* renamed from: X.Otw, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51475Otw extends AbstractC51147Okx {
    public int A00;
    public int A01;
    public int A02;
    public int[] A03;
    public int[] A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C51475Otw c51475Otw = (C51475Otw) obj;
                if (this.A02 != c51475Otw.A02 || this.A00 != c51475Otw.A00 || this.A01 != c51475Otw.A01 || !Arrays.equals(this.A03, c51475Otw.A03) || !Arrays.equals(this.A04, c51475Otw.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((527 + this.A02) * 31) + this.A00) * 31) + this.A01) * 31) + Arrays.hashCode(this.A03)) * 31) + Arrays.hashCode(this.A04);
    }
}
