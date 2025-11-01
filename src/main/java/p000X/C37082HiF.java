package p000X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;

/* renamed from: X.HiF, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37082HiF extends Drawable {
    public final int A00;
    public final TextPaint A01;
    public final String A02;

    public C37082HiF(String str, int i) {
        this.A02 = str;
        this.A00 = i;
        TextPaint textPaint = new TextPaint();
        this.A01 = textPaint;
        textPaint.setTextSize(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        float f = this.A00;
        TextPaint textPaint = this.A01;
        canvas.drawText(this.A02, 0.0f, AbstractC36436HSr.A00(f, textPaint.ascent() + textPaint.descent()), textPaint);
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
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
