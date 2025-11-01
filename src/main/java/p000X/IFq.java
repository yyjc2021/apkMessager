package p000X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

/* loaded from: classes8.dex */
public final class IFq extends C0JW implements L6N {
    public float A00;
    public long A01;
    public long A02;

    @Override // p000X.L6N
    public void APQ(Canvas canvas, Paint paint) {
        long j = this.A02;
        long j2 = JJ2.A00;
        RectF rectFA01 = C41735Jmg.A01(AbstractC36439HSu.A01(j), Float.intBitsToFloat(AbstractC36437HSs.A07(j)), this.A01);
        float f = this.A00;
        canvas.drawRoundRect(rectFA01, f, f, paint);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof IFq) {
                IFq iFq = (IFq) obj;
                long j = this.A02;
                long j2 = iFq.A02;
                long j3 = JJ2.A00;
                if (j != j2 || this.A01 != iFq.A01 || Float.compare(this.A00, iFq.A00) != 0) {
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
