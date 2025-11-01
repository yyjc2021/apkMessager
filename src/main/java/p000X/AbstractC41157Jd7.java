package p000X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;

/* renamed from: X.Jd7, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41157Jd7 {
    public static final float A00 = AbstractC41948JsI.A00;

    public static Bitmap A00(String str, int i) {
        Paint paintA0V = AbstractC36435HSq.A0V(1);
        float f = A00;
        int iA0A = AbstractC36435HSq.A0A(30.0f, f);
        int iA0A2 = AbstractC36435HSq.A0A(35.0f, f);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iA0A, iA0A2, Bitmap.Config.ARGB_4444);
        Canvas canvasA0S = AbstractC36435HSq.A0S(bitmapCreateBitmap);
        float[] fArrA1a = AbstractC36436HSr.A1a(240.0f, 3);
        fArrA1a[1] = 1.0f;
        fArrA1a[2] = 1.0f;
        paintA0V.setColor(Color.HSVToColor(fArrA1a));
        Path pathA0W = AbstractC36435HSq.A0W();
        pathA0W.moveTo(30.0f, 15.325f);
        pathA0W.cubicTo(30.0f, 21.1392f, 27.0013f, 26.1272f, 16.7374f, 33.7364f);
        pathA0W.cubicTo(15.7077f, 34.4998f, 14.2924f, 34.4995f, 13.2616f, 33.7376f);
        pathA0W.cubicTo(2.99854f, 26.1519f, 0.0f, 21.3812f, 0.0f, 15.325f);
        pathA0W.cubicTo(0.0f, 6.86123f, 6.71573f, 0.0f, 15.0f, 0.0f);
        pathA0W.cubicTo(23.2843f, 0.0f, 30.0f, 6.86123f, 30.0f, 15.325f);
        pathA0W.close();
        Matrix matrixA0T = AbstractC36435HSq.A0T();
        matrixA0T.setScale(f, f);
        pathA0W.transform(matrixA0T);
        RectF rectFA0a = AbstractC36435HSq.A0a();
        pathA0W.computeBounds(rectFA0a, true);
        pathA0W.offset(((iA0A - rectFA0a.width()) / 2.0f) - rectFA0a.left, ((iA0A2 - rectFA0a.height()) / 2.0f) - rectFA0a.top);
        canvasA0S.drawPath(pathA0W, paintA0V);
        if (str != null) {
            paintA0V.setTextAlign(Paint.Align.CENTER);
            AbstractC36435HSq.A1R(paintA0V);
            paintA0V.setColor(i);
            paintA0V.setTextSize(38.0f);
            paintA0V.setTypeface(Typeface.DEFAULT_BOLD);
            canvasA0S.drawText(str, canvasA0S.getWidth() / 2, (int) ((canvasA0S.getHeight() / 2) - ((paintA0V.descent() + paintA0V.ascent()) / 5.0f)), paintA0V);
        }
        return bitmapCreateBitmap;
    }
}
