package p000X;

import android.graphics.Matrix;

/* loaded from: classes8.dex */
public final class IFw extends C0JW implements InterfaceC44326Kul {

    /* renamed from: $t */
    public final int f2253$t;
    public final float A00;
    public final float A01;
    public final long A02;

    public IFw(float f, float f2, int i, long j) {
        this.f2253$t = i;
        this.A00 = f;
        this.A01 = f2;
        this.A02 = j;
    }

    @Override // p000X.InterfaceC44326Kul
    public void A9G(Matrix matrix) {
        if (this.f2253$t != 0) {
            float f = this.A00;
            float f2 = this.A01;
            long j = this.A02;
            long j2 = JJ2.A00;
            matrix.postSkew(f, f2, AbstractC36440HSv.A00(j), Float.intBitsToFloat(AbstractC36437HSs.A07(j)));
            return;
        }
        float f3 = this.A00;
        float f4 = this.A01;
        long j3 = this.A02;
        long j4 = JJ2.A00;
        matrix.postScale(f3, f4, AbstractC36440HSv.A00(j3), Float.intBitsToFloat(AbstractC36437HSs.A07(j3)));
    }

    public boolean equals(Object obj) {
        int i;
        if (this.f2253$t != 0) {
            if (this == obj) {
                return true;
            }
            i = 1;
        } else {
            if (this == obj) {
                return true;
            }
            i = 0;
        }
        if (!(obj instanceof IFw)) {
            return false;
        }
        IFw iFw = (IFw) obj;
        if (iFw.f2253$t != i || Float.compare(this.A00, iFw.A00) != 0 || Float.compare(this.A01, iFw.A01) != 0) {
            return false;
        }
        long j = this.A02;
        long j2 = iFw.A02;
        long j3 = JJ2.A00;
        return j == j2;
    }

    public int hashCode() {
        int iA01 = C18N.A01(AbstractC36435HSq.A09(this.A00), this.A01);
        long j = this.A02;
        long j2 = JJ2.A00;
        return iA01 + C18O.A00(j);
    }
}
