package p000X;

import android.graphics.Path;

/* loaded from: classes8.dex */
public final class IFk extends C0JW implements InterfaceC44325Kuk {
    public float A00;
    public float A01;
    public float A02;
    public long A03;
    public boolean A04;

    @Override // p000X.InterfaceC44325Kuk
    public void A9H(Path path, C41722JmS c41722JmS) {
        C24750yX.A0G(path, 0);
        long j = this.A03;
        float f = this.A01;
        C03R c03rA00 = JF0.A00(this.A02, this.A00, this.A04);
        float fA00 = C18N.A00(c03rA00.first);
        float fA002 = C18N.A00(c03rA00.second);
        long j2 = JJ2.A00;
        float fA003 = AbstractC36440HSv.A00(j);
        float fIntBitsToFloat = Float.intBitsToFloat(AbstractC36437HSs.A07(j));
        path.arcTo(AbstractC36435HSq.A0b(fA003 - f, fIntBitsToFloat - f, fA003 + f, fIntBitsToFloat + f), fA00, fA002);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof IFk) {
                IFk iFk = (IFk) obj;
                long j = this.A03;
                long j2 = iFk.A03;
                long j3 = JJ2.A00;
                if (j != j2 || Float.compare(this.A01, iFk.A01) != 0 || Float.compare(this.A02, iFk.A02) != 0 || Float.compare(this.A00, iFk.A00) != 0 || this.A04 != iFk.A04) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        long j = this.A03;
        long j2 = JJ2.A00;
        return AbstractC93734aB.A00(C18N.A01(C18N.A01(C18N.A01(AbstractC22358AkJ.A03(j), this.A01), this.A02), this.A00), this.A04);
    }
}
