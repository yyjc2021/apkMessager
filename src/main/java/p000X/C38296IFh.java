package p000X;

import android.graphics.Path;

/* renamed from: X.IFh */
/* loaded from: classes8.dex */
public final class C38296IFh extends C0JW implements InterfaceC44325Kuk {
    public float A00;
    public long A01;

    @Override // p000X.InterfaceC44325Kuk
    public void A9H(Path path, C41722JmS c41722JmS) {
        C24750yX.A0G(path, 0);
        long j = this.A01;
        long j2 = JJ2.A00;
        path.addCircle(AbstractC36440HSv.A00(j), Float.intBitsToFloat(AbstractC36437HSs.A07(j)), this.A00, Path.Direction.CW);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C38296IFh) {
                C38296IFh c38296IFh = (C38296IFh) obj;
                long j = this.A01;
                long j2 = c38296IFh.A01;
                long j3 = JJ2.A00;
                if (j != j2 || Float.compare(this.A00, c38296IFh.A00) != 0) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        long j = this.A01;
        long j2 = JJ2.A00;
        return AbstractC36435HSq.A0B(AbstractC22358AkJ.A03(j), this.A00);
    }
}
