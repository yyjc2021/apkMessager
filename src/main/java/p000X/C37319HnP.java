package p000X;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* renamed from: X.HnP, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37319HnP extends ImageView {
    public static final float A01 = JD1.A00(2);
    public float A00;

    @Override // android.view.View
    public void draw(Canvas canvas) {
        Bitmap bitmapCreateBitmap;
        if (isInEditMode()) {
            super.draw(canvas);
            return;
        }
        Drawable drawable = getDrawable();
        if (drawable != null) {
            if (drawable instanceof BitmapDrawable) {
                bitmapCreateBitmap = ((BitmapDrawable) drawable).getBitmap();
            } else {
                try {
                    bitmapCreateBitmap = Bitmap.createBitmap(Math.max(drawable.getIntrinsicWidth(), 2), Math.max(drawable.getIntrinsicHeight(), 2), Bitmap.Config.ARGB_8888);
                    Canvas canvasA0S = AbstractC36435HSq.A0S(bitmapCreateBitmap);
                    drawable.setBounds(0, 0, canvasA0S.getWidth(), canvasA0S.getHeight());
                    drawable.draw(canvasA0S);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            if (bitmapCreateBitmap != null && bitmapCreateBitmap.getWidth() > 0 && bitmapCreateBitmap.getHeight() > 0) {
                int width = bitmapCreateBitmap.getWidth();
                int height = bitmapCreateBitmap.getHeight();
                if (width != height) {
                    int iMin = Math.min(width, height);
                    int i = 0;
                    if (width > height) {
                        i = (width - height) / 2;
                    } else {
                        int i2 = width < height ? (height - width) / 2 : 0;
                        AbstractC11090Sv.A00(bitmapCreateBitmap);
                        bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap, i, i2, iMin, iMin);
                    }
                    AbstractC11090Sv.A00(bitmapCreateBitmap);
                    bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap, i, i2, iMin, iMin);
                }
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmapCreateBitmap, tileMode, tileMode);
                float f = this.A00;
                float fMax = Math.max(f / width, f / height);
                Matrix matrixA0T = AbstractC36435HSq.A0T();
                matrixA0T.setScale(fMax, fMax);
                bitmapShader.setLocalMatrix(matrixA0T);
                Paint paintA0U = AbstractC36435HSq.A0U();
                Paint paintA0U2 = AbstractC36435HSq.A0U();
                paintA0U2.setAntiAlias(true);
                paintA0U2.setFilterBitmap(true);
                paintA0U2.setDither(true);
                AbstractC36437HSs.A17(-1, paintA0U2);
                paintA0U2.setStrokeWidth(A01);
                paintA0U.setAntiAlias(true);
                paintA0U.setFilterBitmap(true);
                paintA0U.setDither(true);
                paintA0U.setShader(bitmapShader);
                float measuredWidth = getMeasuredWidth() / 2.0f;
                float measuredHeight = getMeasuredHeight() / 2.0f;
                float f2 = f / 2.0f;
                canvas.drawCircle(measuredWidth, measuredHeight, f2, paintA0U);
                canvas.drawCircle(measuredWidth, measuredHeight, f2, paintA0U2);
                return;
            }
        }
        super.draw(canvas);
    }
}
