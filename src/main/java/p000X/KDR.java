package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public final class KDR implements InterfaceC44300KuL {
    public float A00;
    public int A01;
    public Context A02;
    public Matrix A03;
    public Paint A04;
    public Paint A05;

    private final void A00(Bitmap bitmap, Canvas canvas, float f, float f2, float f3) {
        float f4;
        float f5;
        int iA0A = AbstractC36435HSq.A0A(2.0f, f3);
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Matrix matrix = this.A03;
        if (width <= 0 || height <= 0 || (width == iA0A && height == iA0A)) {
            matrix.reset();
        } else {
            float f6 = 0.0f;
            int i = width * iA0A;
            int i2 = iA0A * height;
            float f7 = iA0A;
            if (i > i2) {
                f4 = f7 / height;
                f6 = (f7 - (width * f4)) * 0.5f;
                f5 = 0.0f;
            } else {
                f4 = f7 / width;
                f5 = (f7 - (height * f4)) * 0.5f;
            }
            matrix.setScale(f4, f4);
            matrix.postTranslate((int) (f6 + 0.5f), (int) (f5 + 0.5f));
        }
        matrix.postTranslate(f - f3, f2 - f3);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        bitmapShader.setLocalMatrix(matrix);
        Paint paint = this.A05;
        paint.setShader(bitmapShader);
        canvas.drawCircle(f, f2, f3, paint);
    }

    @Override // p000X.InterfaceC44300KuL
    public C2D2 AM2(C4KU c4ku, List list, int i) {
        C24750yX.A0G(c4ku, 0);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC36439HSu.A1X(arrayListA0t, it);
        }
        if (arrayListA0t.size() <= 1 || arrayListA0t.size() >= 4) {
            C18960nH.A0F("StackGroupTilesCreator", "to construct group chat images need at least 2 images.");
            return null;
        }
        Bitmap bitmap = (Bitmap) arrayListA0t.get(0);
        Bitmap bitmap2 = (Bitmap) arrayListA0t.get(1);
        C2D2 c2d2A03 = c4ku.A03(i, i);
        Canvas canvasA0D = AbstractC22360AkL.A0D(c2d2A03);
        Rect clipBounds = canvasA0D.getClipBounds();
        Paint paint = this.A04;
        canvasA0D.drawRect(clipBounds, paint);
        float f = i;
        float f2 = f / this.A00;
        float f3 = f2 / 2.0f;
        float f4 = f / 2.0f;
        float f5 = f4 + f3;
        float f6 = f4 - f3;
        A00(bitmap2, canvasA0D, f5, f6, f2);
        canvasA0D.drawCircle(f6, f5, this.A01 + f2, paint);
        A00(bitmap, canvasA0D, f6, f5, f2);
        return C2D2.A03(AbstractC54852cS.A01(c2d2A03, C54572by.A03, 0, 0));
    }
}
