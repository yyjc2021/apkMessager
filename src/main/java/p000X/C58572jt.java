package p000X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.style.DynamicDrawableSpan;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.2jt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C58572jt extends DynamicDrawableSpan {
    public final int A00;
    public final int A01;
    public final Drawable A02;

    @NeverInline
    public C58572jt(Drawable drawable, int i, int i2, int i3) {
        super(i3);
        this.A02 = drawable;
        this.A00 = i;
        this.A01 = i2;
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        C24750yX.A0G(canvas, 0);
        C24750yX.A0G(charSequence, 1);
        C24750yX.A0G(paint, 8);
        super.draw(canvas, charSequence, i, i2, f + this.A00, i3, i4, i5, paint);
    }

    @Override // android.text.style.DynamicDrawableSpan
    public Drawable getDrawable() {
        return this.A02;
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        C24750yX.A0G(paint, 0);
        C24750yX.A0G(charSequence, 1);
        return super.getSize(paint, charSequence, i, i2, fontMetricsInt) + this.A00 + this.A01;
    }
}
