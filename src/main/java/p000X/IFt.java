package p000X;

import android.graphics.Canvas;
import android.graphics.Paint;

/* loaded from: classes8.dex */
public final class IFt extends C0JW implements L6N, InterfaceC44123KrT {

    /* renamed from: $t */
    public final int f2252$t;
    public final long A00;
    public final long A01;

    public IFt(long j, long j2, int i) {
        this.f2252$t = i;
        this.A01 = j;
        this.A00 = j2;
    }

    @Override // p000X.L6N
    public void APQ(Canvas canvas, Paint paint) {
        int i = this.f2252$t;
        long j = this.A01;
        long j2 = JJ2.A00;
        int i2 = (int) (j >> 32);
        if (i == 0) {
            canvas.drawOval(C41735Jmg.A01(Float.intBitsToFloat(i2), Float.intBitsToFloat(AbstractC36437HSs.A07(j)), this.A00), paint);
            return;
        }
        float fIntBitsToFloat = Float.intBitsToFloat(i2);
        float fIntBitsToFloat2 = Float.intBitsToFloat(AbstractC36437HSs.A07(j));
        long j3 = this.A00;
        canvas.drawLine(fIntBitsToFloat, fIntBitsToFloat2, AbstractC36439HSu.A01(j3), Float.intBitsToFloat(AbstractC36437HSs.A07(j3)), paint);
    }

    public boolean equals(Object obj) {
        int i;
        if (this.f2252$t != 0) {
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
        if (!(obj instanceof IFt)) {
            return false;
        }
        IFt iFt = (IFt) obj;
        if (iFt.f2252$t != i) {
            return false;
        }
        long j = this.A01;
        long j2 = iFt.A01;
        long j3 = JJ2.A00;
        return j == j2 && this.A00 == iFt.A00;
    }

    public int hashCode() {
        long j = this.A01;
        long j2 = JJ2.A00;
        int iA00 = AnonymousClass002.A00(j);
        long j3 = this.A00;
        return iA00 + ((int) (j3 ^ (j3 >>> 32)));
    }
}
