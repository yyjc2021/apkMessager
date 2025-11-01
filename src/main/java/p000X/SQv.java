package p000X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;

/* loaded from: classes11.dex */
public abstract class SQv extends SQw {
    public Path A00;

    /* JADX WARN: Multi-variable type inference failed */
    public void A00(Canvas canvas, InterfaceC60203UDi interfaceC60203UDi, float f, float f2) {
        Paint paint = this.A01;
        paint.setColor(((SQo) interfaceC60203UDi).A00);
        SQk sQk = (SQk) interfaceC60203UDi;
        paint.setStrokeWidth(sQk.A00);
        paint.setPathEffect(null);
        if (sQk.A02) {
            Path path = this.A00;
            path.reset();
            TH2 th2 = ((SeZ) this).A00;
            path.moveTo(f, th2.A04.top);
            path.lineTo(f, th2.A04.bottom);
            canvas.drawPath(path, paint);
        }
        if (sQk.A01) {
            Path path2 = this.A00;
            path2.reset();
            TH2 th22 = ((SeZ) this).A00;
            path2.moveTo(th22.A04.left, f2);
            path2.lineTo(th22.A04.right, f2);
            canvas.drawPath(path2, paint);
        }
    }
}
