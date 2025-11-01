package p000X;

import android.graphics.Path;

/* loaded from: classes8.dex */
public final class IFi extends C0JW implements InterfaceC44325Kuk {
    public long A00;
    public long A01;
    public long A02;

    @Override // p000X.InterfaceC44325Kuk
    public void A9H(Path path, C41722JmS c41722JmS) {
        C24750yX.A0G(path, 0);
        long j = this.A00;
        long j2 = JJ2.A00;
        float fA01 = AbstractC36439HSu.A01(j);
        float fIntBitsToFloat = Float.intBitsToFloat(AbstractC36437HSs.A07(j));
        long j3 = this.A01;
        float fA012 = AbstractC36439HSu.A01(j3);
        float fIntBitsToFloat2 = Float.intBitsToFloat(AbstractC36437HSs.A07(j3));
        long j4 = this.A02;
        path.cubicTo(fA01, fIntBitsToFloat, fA012, fIntBitsToFloat2, AbstractC36439HSu.A01(j4), Float.intBitsToFloat(AbstractC36437HSs.A07(j4)));
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof IFi) {
                IFi iFi = (IFi) obj;
                long j = this.A00;
                long j2 = iFi.A00;
                long j3 = JJ2.A00;
                if (j != j2 || this.A01 != iFi.A01 || this.A02 != iFi.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        long j = this.A00;
        long j2 = JJ2.A00;
        int iA01 = AnonymousClass002.A01(this.A01, AnonymousClass002.A00(j));
        long j3 = this.A02;
        return iA01 + ((int) (j3 ^ (j3 >>> 32)));
    }
}
