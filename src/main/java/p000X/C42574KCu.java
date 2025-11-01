package p000X;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import com.facebook.messaging.montage.model.art.CompositionInfo;
import com.google.common.base.Preconditions;
import java.util.List;

/* renamed from: X.KCu, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42574KCu implements InterfaceC44524Ky6 {
    public float A00;
    public Paint A01;
    public Path A02;
    public PathMeasure A03;
    public List A04;
    public float[] A05;
    public float[] A06;

    @Override // p000X.InterfaceC44524Ky6
    public void APR(Canvas canvas, C41675JlZ c41675JlZ) {
        float f;
        boolean zA0Q = C24750yX.A0Q(0, canvas, c41675JlZ);
        List<PointF> list = this.A04;
        list.clear();
        List list2 = c41675JlZ.A02;
        int size = list2.size();
        for (int i = 1; i < size; i++) {
            Path path = this.A02;
            path.rewind();
            PointF pointF = (PointF) list2.get(i - 1);
            PointF pointF2 = (PointF) list2.get(i);
            list.add(pointF);
            path.moveTo(pointF.x, pointF.y);
            path.lineTo(pointF2.x, pointF2.y);
            PathMeasure pathMeasure = this.A03;
            pathMeasure.setPath(path, false);
            int length = ((int) pathMeasure.getLength()) / 3;
            for (int i2 = 0; i2 < length; i2++) {
                float length2 = (pathMeasure.getLength() * i2) / length;
                float[] fArr = this.A05;
                pathMeasure.getPosTan(length2, fArr, null);
                list.add(AbstractC36435HSq.A0X(fArr[0], fArr[zA0Q ? 1 : 0]));
            }
        }
        Paint paint = this.A01;
        paint.setColor(-65536);
        int color = paint.getColor();
        float[] fArr2 = this.A06;
        Color.colorToHSV(color, fArr2);
        for (PointF pointF3 : list) {
            paint.setColor(Color.HSVToColor(fArr2));
            float f2 = 0.0f;
            if (pointF3 != null) {
                f = pointF3.x;
                f2 = pointF3.y;
            } else {
                f = 0.0f;
            }
            canvas.drawPoint(f, f2, paint);
            fArr2[0] = (fArr2[0] + 1.0f) % 360.0f;
        }
    }

    @Override // p000X.InterfaceC44524Ky6
    public CompositionInfo AYs() {
        Integer num = C0RG.A0u;
        Integer num2 = C0RG.A0N;
        String strA00 = JEL.A00(C0RG.A01);
        int i = (int) this.A00;
        Preconditions.checkArgument(C18O.A1S(i));
        return new CompositionInfo(num, num2, strA00, "RAINBOW", null, null, null, null, null, null, -1, 0, 0, 0, 0, 0, -1, i, -1, 0, -1);
    }

    @Override // p000X.InterfaceC44524Ky6
    public float BEE() {
        return this.A01.getStrokeWidth();
    }
}
