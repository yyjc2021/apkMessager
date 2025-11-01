package p000X;

import android.graphics.Matrix;

/* loaded from: classes8.dex */
public final class IFu extends C0JW implements InterfaceC44326Kul {
    public float A00;
    public long A01;

    @Override // p000X.InterfaceC44326Kul
    public void A9G(Matrix matrix) {
        float f = this.A00;
        long j = this.A01;
        long j2 = JJ2.A00;
        matrix.postRotate(f, AbstractC36440HSv.A00(j), Float.intBitsToFloat(AbstractC36437HSs.A07(j)));
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof IFu) {
                IFu iFu = (IFu) obj;
                if (Float.compare(this.A00, iFu.A00) == 0) {
                    long j = this.A01;
                    long j2 = iFu.A01;
                    long j3 = JJ2.A00;
                    if (j == j2) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA09 = AbstractC36435HSq.A09(this.A00);
        long j = this.A01;
        long j2 = JJ2.A00;
        return iA09 + C18O.A00(j);
    }
}
