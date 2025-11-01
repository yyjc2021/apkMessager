package p000X;

import java.util.Arrays;

/* renamed from: X.Ou1 */
/* loaded from: classes10.dex */
public final class C51480Ou1 extends AbstractC51147Okx {
    public int A00;
    public String A01;
    public String A02;
    public byte[] A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C51480Ou1 c51480Ou1 = (C51480Ou1) obj;
                if (this.A00 != c51480Ou1.A00 || !AbstractC57752iI.A00(this.A02, c51480Ou1.A02) || !AbstractC57752iI.A00(this.A01, c51480Ou1.A01) || !Arrays.equals(this.A03, c51480Ou1.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC50865Og0.A0F(this.A03, (((((527 + this.A00) * 31) + C18P.A06(this.A02)) * 31) + AbstractC50863Ofy.A0E(this.A01)) * 31);
    }

    @Override // p000X.AbstractC51147Okx
    public String toString() {
        return AbstractC10760Rg.A12(super.A00, ": mimeType=", this.A02, ", description=", this.A01);
    }
}
