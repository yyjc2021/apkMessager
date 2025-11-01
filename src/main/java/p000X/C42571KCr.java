package p000X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import com.facebook.messaging.montage.model.art.CompositionInfo;
import com.google.common.base.Preconditions;

/* renamed from: X.KCr */
/* loaded from: classes8.dex */
public final class C42571KCr implements InterfaceC44524Ky6 {
    public float A00;
    public Paint A01;
    public Path A02;

    @Override // p000X.InterfaceC44524Ky6
    public void APR(Canvas canvas, C41675JlZ c41675JlZ) {
        C24750yX.A0I(canvas, c41675JlZ);
        Path path = this.A02;
        path.rewind();
        boolean z = true;
        for (PointF pointF : c41675JlZ.A02) {
            float f = pointF.x;
            float f2 = pointF.y;
            if (z) {
                path.moveTo(f, f2);
                z = false;
            } else {
                path.lineTo(f, f2);
            }
        }
        canvas.drawPath(path, this.A01);
    }

    @Override // p000X.InterfaceC44524Ky6
    public CompositionInfo AYs() {
        Integer num = C0RG.A0u;
        Integer num2 = C0RG.A0N;
        String strA00 = JEL.A00(C0RG.A01);
        int i = (int) this.A00;
        Preconditions.checkArgument(C18O.A1S(i));
        return new CompositionInfo(num, num2, strA00, "ERASER", null, null, null, null, null, null, -1, 0, 0, 0, 0, 0, -1, i, -1, 0, -1);
    }

    @Override // p000X.InterfaceC44524Ky6
    public float BEE() {
        return this.A01.getStrokeWidth();
    }
}
