package p000X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import java.util.List;

/* renamed from: X.99Q, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C99Q extends Drawable {
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public int A04;
    public int A05;
    public Paint A06;
    public RectF A07;
    public List A08;

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        canvas.translate(this.A05 / 2.0f, (this.A04 / 2.0f) - 0.0f);
        canvas.scale(this.A02, this.A03);
        canvas.translate((-this.A01) / 2.0f, (-this.A00) / 2.0f);
        for (Shader shader : this.A08) {
            Paint paint = this.A06;
            paint.setShader(shader);
            canvas.drawRect(this.A07, paint);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
