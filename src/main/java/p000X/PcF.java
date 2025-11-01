package p000X;

import java.util.Arrays;

/* loaded from: classes10.dex */
public final class PcF extends AbstractC54207QyL {
    public int A00;
    public int A01;
    public int A02;
    public int[] A03;
    public int[] A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                PcF pcF = (PcF) obj;
                if (this.A02 != pcF.A02 || this.A00 != pcF.A00 || this.A01 != pcF.A01 || !Arrays.equals(this.A03, pcF.A03) || !Arrays.equals(this.A04, pcF.A04)) {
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
