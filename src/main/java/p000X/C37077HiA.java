package p000X;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.NinePatch;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;

/* renamed from: X.HiA */
/* loaded from: classes8.dex */
public final class C37077HiA extends Drawable {
    public int A00;
    public LinearGradient A01;
    public NinePatch A02;
    public final int A03;
    public final Resources A04;
    public final Paint A05;

    public C37077HiA(Resources resources, int i) {
        this.A04 = resources;
        this.A03 = i;
        Paint paintA0U = AbstractC36435HSq.A0U();
        this.A05 = paintA0U;
        AbstractC36437HSs.A1E(paintA0U, PorterDuff.Mode.SRC_IN);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Bitmap bitmapDecodeResource;
        Rect bounds = getBounds();
        if (this.A01 == null) {
            float f = bounds.left;
            LinearGradient linearGradient = new LinearGradient(f, bounds.top, f, bounds.bottom, -100629249, -100631054, Shader.TileMode.CLAMP);
            this.A01 = linearGradient;
            this.A05.setShader(linearGradient);
        }
        if (this.A02 == null && (bitmapDecodeResource = BitmapFactory.decodeResource(this.A04, this.A03)) != null) {
            this.A02 = new NinePatch(bitmapDecodeResource, bitmapDecodeResource.getNinePatchChunk(), "");
        }
        NinePatch ninePatch = this.A02;
        if (ninePatch != null) {
            ninePatch.draw(canvas, bounds);
        }
        canvas.drawRect(bounds, this.A05);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        int iHeight = rect.height();
        if (iHeight != this.A00) {
            this.A00 = iHeight;
            this.A01 = null;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.A05.setColorFilter(colorFilter);
    }
}
