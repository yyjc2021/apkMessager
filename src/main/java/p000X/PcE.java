package p000X;

import java.util.Arrays;

/* loaded from: classes10.dex */
public final class PcE extends AbstractC54207QyL {
    public String A00;
    public boolean A01;
    public boolean A02;
    public AbstractC54207QyL[] A03;
    public String[] A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                PcE pcE = (PcE) obj;
                if (this.A02 != pcE.A02 || this.A01 != pcE.A01 || !AbstractC57752iI.A00(this.A00, pcE.A00) || !Arrays.equals(this.A04, pcE.A04) || !Arrays.equals(this.A03, pcE.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((527 + (this.A02 ? 1 : 0)) * 31) + (this.A01 ? 1 : 0)) * 31) + C18P.A06(this.A00);
    }
}
