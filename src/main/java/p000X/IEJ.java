package p000X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.DisplayMetrics;

/* loaded from: classes8.dex */
public final class IEJ extends AbstractC36457HTv {
    @Override // p000X.AbstractC36457HTv, p000X.C4ZN
    public C2D2 Cix(Bitmap bitmap, C4KU c4ku) {
        boolean zA0Q = C24750yX.A0Q(0, bitmap, c4ku);
        C2D2 c2d2A06 = c4ku.A06(bitmap, zA0Q ? 1 : 0, 2, zA0Q);
        Bitmap bitmapA0C = AbstractC22357AkI.A0C(c2d2A06);
        C24750yX.A0G(bitmapA0C, 0);
        int pixel = bitmapA0C.getPixel(0, 0);
        int pixel2 = bitmapA0C.getPixel(0, bitmapA0C.getHeight() - 1);
        c2d2A06.close();
        DisplayMetrics displayMetricsA0D = AbstractC22356AkH.A0D();
        C24750yX.A0C(displayMetricsA0D);
        int i = displayMetricsA0D.heightPixels;
        int i2 = displayMetricsA0D.widthPixels;
        C2D2 c2d2A03 = c4ku.A03(i, i2);
        Canvas canvasA0S = AbstractC36435HSq.A0S(AbstractC22357AkI.A0C(c2d2A03));
        Paint paintA0U = AbstractC36435HSq.A0U();
        paintA0U.setDither(zA0Q);
        float f = i;
        paintA0U.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f, pixel | (-16777216), pixel2 | (-16777216), Shader.TileMode.CLAMP));
        canvasA0S.drawRect(0.0f, 0.0f, i2 * 2.0f, f, paintA0U);
        return c2d2A03;
    }
}
