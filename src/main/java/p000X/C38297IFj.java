package p000X;

import android.graphics.Path;
import android.graphics.RectF;

/* renamed from: X.IFj, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38297IFj extends C0JW implements InterfaceC44325Kuk {
    public float A00;
    public long A01;
    public long A02;

    @Override // p000X.InterfaceC44325Kuk
    public void A9H(Path path, C41722JmS c41722JmS) {
        C24750yX.A0G(path, 0);
        long j = this.A02;
        long j2 = JJ2.A00;
        RectF rectFA01 = C41735Jmg.A01(AbstractC36439HSu.A01(j), Float.intBitsToFloat(AbstractC36437HSs.A07(j)), this.A01);
        float f = this.A00;
        path.addRoundRect(rectFA01, f, f, Path.Direction.CW);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C38297IFj) {
                C38297IFj c38297IFj = (C38297IFj) obj;
                long j = this.A02;
                long j2 = c38297IFj.A02;
                long j3 = JJ2.A00;
                if (j != j2 || this.A01 != c38297IFj.A01 || Float.compare(this.A00, c38297IFj.A00) != 0) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        long j = this.A02;
        long j2 = JJ2.A00;
        return AbstractC36435HSq.A0B(AnonymousClass002.A01(this.A01, AnonymousClass002.A00(j)), this.A00);
    }
}
