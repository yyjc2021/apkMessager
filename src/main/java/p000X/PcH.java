package p000X;

import java.util.Arrays;

/* loaded from: classes10.dex */
public final class PcH extends AbstractC54207QyL {
    public String A00;
    public byte[] A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                PcH pcH = (PcH) obj;
                if (!AbstractC57752iI.A00(this.A00, pcH.A00) || !Arrays.equals(this.A01, pcH.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC50865Og0.A0F(this.A01, (527 + C18P.A06(this.A00)) * 31);
    }

    @Override // p000X.AbstractC54207QyL
    public String toString() {
        return AbstractC10760Rg.A0k(super.A00, ": owner=", this.A00);
    }
}
