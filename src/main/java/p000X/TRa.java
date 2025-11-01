package p000X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes11.dex */
public abstract class TRa {
    public static final Path A00 = AbstractC36435HSq.A0W();
    public static final Matrix A01 = AbstractC36435HSq.A0T();

    /* JADX WARN: Removed duplicated region for block: B:13:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Bitmap A00(MigColorScheme migColorScheme, TF8 tf8, int i, int i2) {
        C24750yX.A0G(migColorScheme, 0);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        C24750yX.A0C(bitmapCreateBitmap);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paintA0V = AbstractC36435HSq.A0V(3);
        paintA0V.setStyle(Paint.Style.FILL);
        paintA0V.setColor(migColorScheme.AWt());
        C57257Sjp c57257Sjp = tf8.A03;
        C24750yX.A0C(c57257Sjp);
        float f = c57257Sjp.A01;
        float f2 = c57257Sjp.A00;
        float fMax = Math.max(i, f);
        float fMax2 = Math.max(i2, f2);
        float fMin = Math.min(fMax / f, fMax2 / f2);
        float f3 = (fMax - (f * fMin)) / 2.0f;
        float f4 = (fMax2 - (f2 * fMin)) / 2.0f;
        float f5 = 0.8f * fMin;
        int i3 = (int) f2;
        int i4 = 0;
        while (i4 < i3) {
            float f6 = (i4 * fMin) + f4;
            int i5 = (int) f;
            for (int i6 = 0; i6 < i5; i6++) {
                float f7 = (i6 * fMin) + f3;
                if (c57257Sjp.A02[i4][i6] > 0) {
                    if (i6 <= 7) {
                        boolean z = i4 <= 7;
                        float f8 = i6;
                        if (f8 >= f - 7.0f) {
                            boolean z2 = i4 <= 7;
                            if (i6 <= 7) {
                                boolean z3 = ((float) i4) >= f2 - 7.0f;
                                if (((f - 10.0f) - 0.0f) / 2.0f < f8) {
                                    boolean z4 = f8 < (10.0f + f) / 2.0f;
                                    float f9 = i4;
                                    if (((f2 - 10.0f) - 0.0f) / 2.0f < f9) {
                                        boolean z5 = f9 < (10.0f + f2) / 2.0f;
                                        if (!z && !z2 && !z3 && (!z4 || !z5)) {
                                            float f10 = f5 / 2.0f;
                                            canvas.drawCircle(f7 + f10, f6 + f10, f10, paintA0V);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            i4++;
        }
        float f11 = 7.0f * fMin;
        RectF rectF = new RectF();
        float f12 = f3 + f11;
        float f13 = f4 + f11;
        rectF.set(f3, f4, f12, f13);
        canvas.save();
        Path path = A00;
        path.reset();
        path.moveTo(20.49f, 10.0f);
        path.lineTo(14.49f, 10.0f);
        path.cubicTo(12.28f, 10.0f, 10.49f, 11.79f, 10.49f, 14.0f);
        path.lineTo(10.49f, 20.0f);
        path.cubicTo(10.49f, 22.21f, 12.28f, 24.0f, 14.49f, 24.0f);
        path.lineTo(20.49f, 24.0f);
        path.cubicTo(22.7f, 24.0f, 24.49f, 22.21f, 24.49f, 20.0f);
        path.lineTo(24.49f, 14.0f);
        path.cubicTo(24.49f, 11.79f, 22.7f, 10.0f, 20.49f, 10.0f);
        path.close();
        path.moveTo(24.49f, 0.0f);
        path.lineTo(10.49f, 0.0f);
        path.cubicTo(4.96f, 0.0f, 0.49f, 4.48f, 0.49f, 10.0f);
        path.lineTo(0.49f, 24.0f);
        path.cubicTo(0.49f, 29.52f, 4.97f, 34.0f, 10.49f, 34.0f);
        path.lineTo(32.49f, 34.0f);
        path.cubicTo(33.59f, 34.0f, 34.49f, 33.1f, 34.49f, 32.0f);
        path.lineTo(34.49f, 10.0f);
        path.cubicTo(34.49f, 4.48f, 30.01f, 0.0f, 24.49f, 0.0f);
        path.close();
        path.moveTo(29.49f, 29.0f);
        path.lineTo(10.49f, 29.0f);
        path.cubicTo(7.73f, 29.0f, 5.49f, 26.76f, 5.49f, 24.0f);
        path.lineTo(5.49f, 10.0f);
        path.cubicTo(5.49f, 7.24f, 7.73f, 5.0f, 10.49f, 5.0f);
        path.lineTo(24.49f, 5.0f);
        path.cubicTo(27.25f, 5.0f, 29.49f, 7.24f, 29.49f, 10.0f);
        path.lineTo(29.49f, 29.0f);
        path.close();
        A01(canvas, paintA0V, rectF, 36.0f);
        canvas.restore();
        float f14 = ((f - 7.0f) * fMin) + f3;
        rectF.set(f14, f4, f14 + f11, f13);
        canvas.save();
        path.reset();
        path.moveTo(34.0f, 10.0f);
        path.cubicTo(34.0f, 4.48f, 29.52f, 0.0f, 24.0f, 0.0f);
        path.lineTo(10.0f, 0.0f);
        path.cubicTo(4.48f, 0.0f, 0.0f, 4.48f, 0.0f, 10.0f);
        path.lineTo(0.0f, 32.0f);
        path.cubicTo(0.0f, 33.1f, 0.9f, 34.0f, 2.0f, 34.0f);
        path.lineTo(24.0f, 34.0f);
        path.cubicTo(29.52f, 34.0f, 34.0f, 29.52f, 34.0f, 24.0f);
        path.lineTo(34.0f, 10.0f);
        path.close();
        path.moveTo(29.0f, 24.0f);
        path.cubicTo(29.0f, 26.76f, 26.76f, 29.0f, 24.0f, 29.0f);
        path.lineTo(5.0f, 29.0f);
        path.lineTo(5.0f, 10.0f);
        path.cubicTo(5.0f, 7.24f, 7.24f, 5.0f, 10.0f, 5.0f);
        path.lineTo(24.0f, 5.0f);
        path.cubicTo(26.76f, 5.0f, 29.0f, 7.24f, 29.0f, 10.0f);
        path.lineTo(29.0f, 24.0f);
        path.close();
        path.moveTo(20.0f, 10.0f);
        path.lineTo(14.0f, 10.0f);
        path.cubicTo(11.79f, 10.0f, 10.0f, 11.79f, 10.0f, 14.0f);
        path.lineTo(10.0f, 20.0f);
        path.cubicTo(10.0f, 22.21f, 11.79f, 24.0f, 14.0f, 24.0f);
        path.lineTo(20.0f, 24.0f);
        path.cubicTo(22.21f, 24.0f, 24.0f, 22.21f, 24.0f, 20.0f);
        path.lineTo(24.0f, 14.0f);
        path.cubicTo(24.0f, 11.79f, 22.21f, 10.0f, 20.0f, 10.0f);
        path.close();
        A01(canvas, paintA0V, rectF, 36.0f);
        canvas.restore();
        float f15 = ((f2 - 7.0f) * fMin) + f4;
        rectF.set(f3, f15, f12, f11 + f15);
        canvas.save();
        path.reset();
        path.moveTo(32.49f, 0.0f);
        path.lineTo(10.49f, 0.0f);
        path.cubicTo(4.97f, 0.0f, 0.49f, 4.48f, 0.49f, 10.0f);
        path.lineTo(0.49f, 24.0f);
        path.cubicTo(0.49f, 29.52f, 4.97f, 34.0f, 10.49f, 34.0f);
        path.lineTo(24.49f, 34.0f);
        path.cubicTo(30.01f, 34.0f, 34.49f, 29.52f, 34.49f, 24.0f);
        path.lineTo(34.49f, 2.0f);
        path.cubicTo(34.49f, 0.9f, 33.59f, 0.0f, 32.49f, 0.0f);
        path.close();
        path.moveTo(29.49f, 24.0f);
        path.cubicTo(29.49f, 26.76f, 27.25f, 29.0f, 24.49f, 29.0f);
        path.lineTo(10.49f, 29.0f);
        path.cubicTo(7.73f, 29.0f, 5.49f, 26.76f, 5.49f, 24.0f);
        path.lineTo(5.49f, 10.0f);
        path.cubicTo(5.49f, 7.24f, 7.73f, 5.0f, 10.49f, 5.0f);
        path.lineTo(29.49f, 5.0f);
        path.lineTo(29.49f, 24.0f);
        path.close();
        path.moveTo(10.49f, 20.0f);
        path.cubicTo(10.49f, 22.21f, 12.28f, 24.0f, 14.49f, 24.0f);
        path.lineTo(20.49f, 24.0f);
        path.cubicTo(22.7f, 24.0f, 24.49f, 22.21f, 24.49f, 20.0f);
        path.lineTo(24.49f, 14.0f);
        path.cubicTo(24.49f, 11.79f, 22.7f, 10.0f, 20.49f, 10.0f);
        path.lineTo(14.49f, 10.0f);
        path.cubicTo(12.28f, 10.0f, 10.49f, 11.79f, 10.49f, 14.0f);
        path.lineTo(10.49f, 20.0f);
        path.close();
        A01(canvas, paintA0V, rectF, 36.0f);
        canvas.restore();
        float f16 = f5 / 2.0f;
        float f17 = f3 + ((((f - 10.0f) + 2.0f) * fMin) / 2.0f) + f16;
        float f18 = f4 + ((((f2 - 10.0f) + 2.0f) * fMin) / 2.0f) + f16;
        float f19 = fMin * 10.0f;
        rectF.set(f17, f18, f17 + f19, f19 + f18);
        canvas.save();
        path.reset();
        path.moveTo(41.76f, 81.49f);
        path.cubicTo(65.28f, 81.49f, 83.51f, 64.27f, 83.51f, 40.99f);
        path.cubicTo(83.51f, 17.72f, 65.28f, 0.49f, 41.76f, 0.49f);
        path.cubicTo(18.23f, 0.49f, 0.0f, 17.72f, 0.0f, 40.99f);
        path.cubicTo(0.0f, 53.17f, 4.99f, 63.68f, 13.11f, 70.95f);
        path.cubicTo(13.8f, 71.56f, 14.21f, 72.42f, 14.23f, 73.33f);
        path.lineTo(14.46f, 80.76f);
        path.cubicTo(14.54f, 83.13f, 16.98f, 84.67f, 19.15f, 83.71f);
        path.lineTo(27.44f, 80.05f);
        path.cubicTo(28.14f, 79.74f, 28.93f, 79.69f, 29.67f, 79.89f);
        path.cubicTo(33.48f, 80.94f, 37.53f, 81.49f, 41.76f, 81.49f);
        path.close();
        path.moveTo(67.63f, 30.18f);
        path.lineTo(53.09f, 52.65f);
        path.lineTo(53.09f, 52.65f);
        path.cubicTo(52.36f, 53.79f, 50.83f, 54.12f, 49.69f, 53.38f);
        path.lineTo(36.23f, 44.67f);
        path.cubicTo(35.71f, 44.33f, 35.03f, 44.34f, 34.52f, 44.69f);
        path.lineTo(19.34f, 55.16f);
        path.cubicTo(17.13f, 56.69f, 14.42f, 54.06f, 15.88f, 51.8f);
        path.lineTo(30.42f, 29.33f);
        path.cubicTo(31.16f, 28.19f, 32.68f, 27.87f, 33.82f, 28.6f);
        path.lineTo(47.29f, 37.32f);
        path.cubicTo(47.81f, 37.66f, 48.48f, 37.65f, 49.0f, 37.29f);
        path.lineTo(64.17f, 26.83f);
        path.cubicTo(66.38f, 25.3f, 69.09f, 27.93f, 67.63f, 30.18f);
        path.close();
        A01(canvas, paintA0V, rectF, 112.0f);
        canvas.restore();
        return bitmapCreateBitmap;
    }

    public static final void A01(Canvas canvas, Paint paint, RectF rectF, float f) {
        Matrix matrix = A01;
        matrix.reset();
        matrix.postTranslate(rectF.left, rectF.top);
        matrix.postScale(rectF.width() / f, rectF.height() / f, rectF.left, rectF.top);
        Path path = A00;
        path.transform(matrix);
        canvas.drawPath(path, paint);
    }
}
