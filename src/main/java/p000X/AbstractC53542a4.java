package p000X;

import android.graphics.Path;
import android.graphics.RectF;

/* renamed from: X.2a4 */
/* loaded from: classes2.dex */
public abstract class AbstractC53542a4 {
    public static final Path A00(float f, float f2, float f3, int i) {
        float f4 = i;
        RectF rectF = new RectF(0.0f, 0.0f, f4, f4);
        Path path = new Path();
        float fHeight = rectF.height() / 2.0f;
        float f5 = 2.0f * f2 * fHeight;
        float f6 = 2.0f * f * fHeight;
        path.reset();
        double d = fHeight + f5;
        double d2 = fHeight;
        double dAbs = Math.abs(f6);
        float fA00 = AbstractC53552a5.A00(d, d2, dAbs);
        float f7 = f < 0.0f ? 180 : 0;
        path.addArc(rectF, f7 + fA00 + f3, 360.0f - (2.0f * fA00));
        double radians = Math.toRadians(f3);
        rectF.offset(((float) Math.cos(radians)) * f6, ((float) Math.sin(radians)) * f6);
        float f8 = -f5;
        rectF.inset(f8, f8);
        float fA002 = AbstractC53552a5.A00(d2, d, dAbs);
        path.arcTo(rectF, 180.0f + fA002 + f7 + f3, (-2.0f) * fA002);
        path.close();
        return path;
    }

    public static /* synthetic */ Path A01(float f, float f2, float f3, int i, int i2) {
        float f4 = i;
        RectF rectF = new RectF(0.0f, 0.0f, f4, f4);
        float fHeight = rectF.height() / 2.0f;
        float f5 = f2 * 2.0f * fHeight;
        float f6 = f * 2.0f * fHeight;
        Path path = new Path();
        RectF rectF2 = new RectF(0.0f, 0.0f, f4, f4);
        float f7 = i2;
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF2, f7, f7, direction);
        path.close();
        path.op(path, C18Q.A08(direction, rectF, f3, f6, f5), Path.Op.DIFFERENCE);
        path.close();
        return path;
    }
}
