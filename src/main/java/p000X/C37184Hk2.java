package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.style.ImageSpan;

/* renamed from: X.Hk2, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37184Hk2 extends ImageSpan {
    public Paint A00;
    public final Bitmap A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C37184Hk2(Context context, Bitmap bitmap, Integer num) {
        Paint paintA0U;
        super(context, bitmap);
        C18P.A1I(context, bitmap);
        this.A01 = bitmap;
        if (num != null) {
            int iIntValue = num.intValue();
            paintA0U = AbstractC36435HSq.A0U();
            AbstractC36437HSs.A1F(paintA0U, PorterDuff.Mode.SRC_IN, iIntValue);
        } else {
            paintA0U = null;
        }
        this.A00 = paintA0U;
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        AbstractC165617oR.A1U(canvas, 0, paint);
        Drawable drawable = getDrawable();
        if (drawable != null) {
            int i6 = i4 + paint.getFontMetricsInt().ascent;
            canvas.save();
            canvas.translate(f, i6);
            canvas.drawBitmap(this.A01, (Rect) null, new Rect(0, 0, AbstractC22355AkG.A01(drawable), AbstractC36437HSs.A0C(drawable)), this.A00);
            canvas.restore();
        }
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        C24750yX.A0G(paint, 0);
        Paint.FontMetricsInt fontMetricsInt2 = paint.getFontMetricsInt();
        int iA01 = C09670Ly.A01((fontMetricsInt2.bottom - fontMetricsInt2.ascent) * (getDrawable().getIntrinsicWidth() / getDrawable().getIntrinsicHeight()));
        getDrawable().setBounds(0, fontMetricsInt2.ascent, iA01, fontMetricsInt2.bottom);
        return iA01;
    }
}
