package p000X;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import java.util.Iterator;

/* renamed from: X.5wI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC125925wI {
    public static final Matrix A00 = new Matrix();

    public void A00(Canvas canvas, Matrix matrix, C125935wJ c125935wJ, int i) {
        int[] iArr;
        int i2;
        if (this instanceof C126045wU) {
            C126045wU c126045wU = (C126045wU) this;
            C126035wT c126035wT = c126045wU.A02;
            float f = c126035wT.A01;
            float f2 = c126045wU.A01;
            float f3 = c126035wT.A00;
            float f4 = c126045wU.A00;
            RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(f - f2, f3 - f4), 0.0f);
            Matrix matrix2 = new Matrix(matrix);
            matrix2.preTranslate(f4, f2);
            matrix2.preRotate((float) Math.toDegrees(Math.atan((c126035wT.A01 - f2) / (c126035wT.A00 - f4))));
            rectF.bottom += i;
            rectF.offset(0.0f, -i);
            int[] iArr2 = C125935wJ.A0B;
            iArr2[0] = c125935wJ.A00;
            iArr2[1] = c125935wJ.A01;
            iArr2[2] = c125935wJ.A02;
            Paint paint = c125935wJ.A05;
            float f5 = rectF.left;
            paint.setShader(new LinearGradient(f5, rectF.top, f5, rectF.bottom, iArr2, C125935wJ.A09, Shader.TileMode.CLAMP));
            canvas.save();
            canvas.concat(matrix2);
            canvas.drawRect(rectF, paint);
        } else {
            if (!(this instanceof C126025wS)) {
                C126055wV c126055wV = (C126055wV) this;
                Iterator it = c126055wV.A02.iterator();
                while (it.hasNext()) {
                    ((AbstractC125925wI) it.next()).A00(canvas, c126055wV.A00, c125935wJ, i);
                }
                return;
            }
            C126015wR c126015wR = ((C126025wS) this).A00;
            RectF rectF2 = C126015wR.A06;
            float f6 = c126015wR.A03;
            float f7 = c126015wR.A04;
            RectF rectF3 = new RectF(c126015wR.A01, c126015wR.A05, c126015wR.A02, c126015wR.A00);
            boolean z = f7 < 0.0f;
            Path path = c125935wJ.A07;
            if (z) {
                iArr = C125935wJ.A0A;
                iArr[0] = 0;
                iArr[1] = c125935wJ.A00;
                iArr[2] = c125935wJ.A01;
                i2 = c125935wJ.A02;
            } else {
                path.rewind();
                path.moveTo(rectF3.centerX(), rectF3.centerY());
                path.arcTo(rectF3, f6, f7);
                path.close();
                float f8 = -i;
                rectF3.inset(f8, f8);
                iArr = C125935wJ.A0A;
                iArr[0] = 0;
                iArr[1] = c125935wJ.A02;
                iArr[2] = c125935wJ.A01;
                i2 = c125935wJ.A00;
            }
            iArr[3] = i2;
            float fWidth = rectF3.width() / 2.0f;
            if (fWidth <= 0.0f) {
                return;
            }
            float f9 = 1.0f - (i / fWidth);
            float[] fArr = C125935wJ.A08;
            fArr[1] = f9;
            fArr[2] = ((1.0f - f9) / 2.0f) + f9;
            RadialGradient radialGradient = new RadialGradient(rectF3.centerX(), rectF3.centerY(), fWidth, iArr, fArr, Shader.TileMode.CLAMP);
            Paint paint2 = c125935wJ.A04;
            paint2.setShader(radialGradient);
            canvas.save();
            canvas.concat(matrix);
            canvas.scale(1.0f, rectF3.height() / rectF3.width());
            if (!z) {
                canvas.clipPath(path, Region.Op.DIFFERENCE);
                canvas.drawPath(path, c125935wJ.A03);
            }
            canvas.drawArc(rectF3, f6, f7, true, paint2);
        }
        canvas.restore();
    }
}
