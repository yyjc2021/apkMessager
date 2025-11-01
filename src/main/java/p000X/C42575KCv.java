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

/* renamed from: X.KCv, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42575KCv implements InterfaceC44524Ky6 {
    public float A00;
    public Paint A01;
    public Paint A02;
    public Path A03;
    public Path A04;
    public PathMeasure A05;
    public List A06;
    public float[] A07;
    public float[] A08;

    @Override // p000X.InterfaceC44524Ky6
    public void APR(Canvas canvas, C41675JlZ c41675JlZ) {
        boolean zA0Q = C24750yX.A0Q(0, canvas, c41675JlZ);
        List list = c41675JlZ.A02;
        if (list.isEmpty()) {
            return;
        }
        int iA05 = AbstractC22353AkE.A05(list, zA0Q ? 1 : 0);
        float f = ((PointF) list.get(0)).x;
        float f2 = ((PointF) list.get(0)).y;
        float f3 = ((PointF) list.get(iA05)).x;
        float f4 = ((PointF) list.get(iA05)).y;
        Path path = this.A04;
        path.rewind();
        path.moveTo(f, f2);
        path.lineTo(f3, f4);
        PathMeasure pathMeasure = this.A05;
        pathMeasure.setPath(path, false);
        List<PointF> list2 = this.A06;
        list2.clear();
        int length = ((int) pathMeasure.getLength()) / 3;
        for (int i = 0; i < length; i++) {
            float length2 = (pathMeasure.getLength() * i) / length;
            float[] fArr = this.A07;
            pathMeasure.getPosTan(length2, fArr, null);
            list2.add(AbstractC36435HSq.A0X(fArr[0], fArr[zA0Q ? 1 : 0]));
        }
        Paint paint = this.A02;
        paint.setColor(-65536);
        int color = paint.getColor();
        float[] fArr2 = this.A08;
        Color.colorToHSV(color, fArr2);
        for (PointF pointF : list2) {
            paint.setColor(Color.HSVToColor(fArr2));
            canvas.drawPoint(pointF.x, pointF.y, paint);
            fArr2[0] = (fArr2[0] + 1.0f) % 360.0f;
        }
        this.A01.setColor(Color.HSVToColor(fArr2));
        double d = f3 - f;
        double d2 = f4 - f2;
        if (Math.hypot(d, d2) > this.A02.getStrokeWidth()) {
            Path path2 = this.A03;
            path2.rewind();
            AbstractC36441HSw.A0M(path2, f3, f4, (float) Math.atan2(d2, d), (float) Math.toRadians(60.0d));
            canvas.drawPath(path2, this.A01);
        }
    }

    @Override // p000X.InterfaceC44524Ky6
    public CompositionInfo AYs() {
        Integer num = C0RG.A0u;
        Integer num2 = C0RG.A0N;
        String strA00 = JEL.A00(C0RG.A01);
        int i = (int) this.A00;
        Preconditions.checkArgument(C18O.A1S(i));
        return new CompositionInfo(num, num2, strA00, "RAINBOW_ARROW", null, null, null, null, null, null, -1, 0, 0, 0, 0, 0, -1, i, -1, 0, -1);
    }

    @Override // p000X.InterfaceC44524Ky6
    public float BEE() {
        return this.A02.getStrokeWidth();
    }
}
