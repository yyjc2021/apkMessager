package p000X;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;

/* renamed from: X.HZu, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36584HZu extends C36585HZv {
    public C36669HbI A00;

    @Override // p000X.C36585HZv, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        C36669HbI c36669HbI = this.A00;
        if (c36669HbI.A04) {
            Path path = c36669HbI.A08;
            if (path.isEmpty()) {
                RectF rectF = c36669HbI.A09;
                float f = c36669HbI.A00;
                RectF rectF2 = c36669HbI.A0A;
                rectF.set(f, f, rectF2.right - f, rectF2.bottom - f);
                Path.Direction direction = Path.Direction.CW;
                path.addRect(rectF2, direction);
                int i = c36669HbI.A03;
                boolean zA02 = AbstractC36583HZt.A02(i);
                float f2 = c36669HbI.A02;
                if (zA02) {
                    path.addRoundRect(rectF2, f2, f2, Path.Direction.CCW);
                } else {
                    float[] fArr = c36669HbI.A0C;
                    AbstractC36583HZt.A01(fArr, f2, i);
                    path.addRoundRect(rectF2, fArr, direction);
                    Path path2 = c36669HbI.A07;
                    path2.reset();
                    AbstractC36583HZt.A01(fArr, c36669HbI.A01, c36669HbI.A03);
                    path2.addRoundRect(rectF, fArr, direction);
                }
            }
            canvas.drawPath(path, c36669HbI.A06);
            if (!AbstractC36583HZt.A02(c36669HbI.A03)) {
                canvas.drawPath(c36669HbI.A07, c36669HbI.A05);
                return;
            }
            RectF rectF3 = c36669HbI.A09;
            float f3 = c36669HbI.A01;
            canvas.drawRoundRect(rectF3, f3, f3, c36669HbI.A05);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        C36669HbI c36669HbI = this.A00;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        RectF rectF = c36669HbI.A0A;
        float f = measuredWidth;
        if (rectF.right == f && rectF.bottom == measuredHeight) {
            return;
        }
        rectF.set(0.0f, 0.0f, f, measuredHeight);
        c36669HbI.A08.reset();
    }
}
