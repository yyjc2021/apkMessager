package p000X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* renamed from: X.P0r, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC51759P0r extends AbstractC37058Hhr implements InterfaceC55717RnI {
    public static Bitmap A07(Rect rect) {
        return Bitmap.createBitmap(rect.right, rect.bottom, Bitmap.Config.ARGB_8888);
    }

    public static Path A08(RectF rectF) {
        Path path = new Path();
        path.moveTo(rectF.left, rectF.top);
        path.lineTo(rectF.right, rectF.top);
        path.lineTo(rectF.right, rectF.bottom);
        path.lineTo(rectF.left, rectF.bottom);
        path.close();
        return path;
    }

    public static void A09(Canvas canvas, Paint paint, Path path, RectF rectF, float f) {
        path.lineTo(rectF.right - f, rectF.top);
        path.lineTo(rectF.right, rectF.top + f);
        float f2 = rectF.right;
        float f3 = rectF.top;
        path.cubicTo(f2, f3 + f, f2, f3, f2 + f, f3);
        canvas.drawPath(path, paint);
        path.reset();
        path.moveTo(rectF.left - f, rectF.top);
    }

    public static void A0A(Canvas canvas, Drawable drawable) {
        C24750yX.A0G(canvas, 0);
        canvas.save();
        canvas.translate(drawable.getBounds().left, drawable.getBounds().top);
    }
}
