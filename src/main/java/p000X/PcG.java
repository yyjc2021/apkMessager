package p000X;

import java.util.Arrays;

/* loaded from: classes10.dex */
public final class PcG extends AbstractC54207QyL {
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public String A04;
    public AbstractC54207QyL[] A05;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                PcG pcG = (PcG) obj;
                if (this.A01 != pcG.A01 || this.A00 != pcG.A00 || this.A03 != pcG.A03 || this.A02 != pcG.A02 || !AbstractC57752iI.A00(this.A04, pcG.A04) || !Arrays.equals(this.A05, pcG.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((527 + this.A01) * 31) + this.A00) * 31) + ((int) this.A03)) * 31) + ((int) this.A02)) * 31) + C18P.A06(this.A04);
    }
}
