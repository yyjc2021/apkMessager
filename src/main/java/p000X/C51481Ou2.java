package p000X;

import java.util.Arrays;

/* renamed from: X.Ou2, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51481Ou2 extends AbstractC51147Okx {
    public String A00;
    public String A01;
    public String A02;
    public byte[] A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C51481Ou2 c51481Ou2 = (C51481Ou2) obj;
                if (!AbstractC57752iI.A00(this.A02, c51481Ou2.A02) || !AbstractC57752iI.A00(this.A01, c51481Ou2.A01) || !AbstractC57752iI.A00(this.A00, c51481Ou2.A00) || !Arrays.equals(this.A03, c51481Ou2.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC50865Og0.A0F(this.A03, (((((527 + C18P.A06(this.A02)) * 31) + C18P.A06(this.A01)) * 31) + AbstractC50863Ofy.A0E(this.A00)) * 31);
    }

    @Override // p000X.AbstractC51147Okx
    public String toString() {
        return AbstractC10760Rg.A15(super.A00, ": mimeType=", this.A02, ", filename=", this.A01, ", description=", this.A00);
    }
}
