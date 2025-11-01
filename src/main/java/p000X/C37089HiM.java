package p000X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.HiM, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37089HiM extends Drawable {
    public final int A00;
    public final TextPaint A01;
    public final String A02;

    @NeverInline
    public C37089HiM(String str, int i) {
        C24750yX.A0G(str, 1);
        this.A02 = str;
        this.A00 = i;
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(i);
        this.A01 = textPaint;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        float f = this.A00;
        TextPaint textPaint = this.A01;
        canvas.drawText(this.A02, 0.0f, AbstractC36436HSr.A00(f, textPaint.ascent() + textPaint.descent()), textPaint);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.A01.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.A00;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.A00;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.A01.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
