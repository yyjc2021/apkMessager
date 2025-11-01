package p000X;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;

@Deprecated
/* renamed from: X.5EO, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5EO extends ShapeDrawable.ShaderFactory {
    public InterfaceC162917jb A00;
    public final int A01;
    public final int A02;
    public final BitmapShader A03;
    public final Matrix A04 = new Matrix();
    public final RectF A05 = new RectF();

    public C5EO(Bitmap bitmap, InterfaceC162917jb interfaceC162917jb) {
        this.A00 = interfaceC162917jb;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.A03 = new BitmapShader(bitmap, tileMode, tileMode);
        this.A02 = bitmap.getWidth();
        this.A01 = bitmap.getHeight();
    }

    @Override // android.graphics.drawable.ShapeDrawable.ShaderFactory
    public Shader resize(int i, int i2) {
        float fWidth;
        float fHeight;
        InterfaceC162917jb interfaceC162917jb = this.A00;
        if (interfaceC162917jb != null) {
            RectF rectF = this.A05;
            interfaceC162917jb.B4q(rectF);
            fWidth = rectF.width();
            fHeight = rectF.height();
        } else {
            fWidth = i;
            fHeight = i2;
        }
        int i3 = this.A02;
        float f = this.A01;
        float f2 = ((float) i3) / f >= fWidth / fHeight ? fHeight / f : fWidth / f;
        Matrix matrix = this.A04;
        matrix.reset();
        matrix.postTranslate((-i3) / 2, (-r6) / 2);
        matrix.postScale(f2, f2);
        RectF rectF2 = this.A05;
        matrix.postTranslate(rectF2.left + (fWidth / 2.0f), rectF2.top + (fHeight / 2.0f));
        BitmapShader bitmapShader = this.A03;
        bitmapShader.setLocalMatrix(matrix);
        return bitmapShader;
    }
}
