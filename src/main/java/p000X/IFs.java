package p000X;

import android.graphics.Canvas;
import android.graphics.Paint;

/* loaded from: classes8.dex */
public final class IFs extends C0JW implements L6N {
    public final float A00;
    public final long A01;

    public IFs(long j, float f) {
        this.A01 = j;
        this.A00 = f;
    }

    @Override // p000X.L6N
    public void APQ(Canvas canvas, Paint paint) {
        long j = this.A01;
        long j2 = JJ2.A00;
        canvas.drawCircle(AbstractC36440HSv.A00(j), Float.intBitsToFloat(AbstractC36437HSs.A07(j)), this.A00, paint);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof IFs) {
                IFs iFs = (IFs) obj;
                long j = this.A01;
                long j2 = iFs.A01;
                long j3 = JJ2.A00;
                if (j != j2 || Float.compare(this.A00, iFs.A00) != 0) {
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
