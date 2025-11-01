package p000X;

import java.util.Arrays;

/* loaded from: classes10.dex */
public final class PcK extends AbstractC54207QyL {
    public int A00;
    public String A01;
    public String A02;
    public byte[] A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                PcK pcK = (PcK) obj;
                if (this.A00 != pcK.A00 || !AbstractC57752iI.A00(this.A02, pcK.A02) || !AbstractC57752iI.A00(this.A01, pcK.A01) || !Arrays.equals(this.A03, pcK.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC50865Og0.A0F(this.A03, (((((527 + this.A00) * 31) + C18P.A06(this.A02)) * 31) + AbstractC50863Ofy.A0E(this.A01)) * 31);
    }

    @Override // p000X.AbstractC54207QyL
    public String toString() {
        return AbstractC10760Rg.A12(super.A00, ": mimeType=", this.A02, ", description=", this.A01);
    }
}
