package p000X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.MetricAffectingSpan;

/* renamed from: X.Osa, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51403Osa extends AbstractC51369Orp {
    public TextPaint A00;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0029  */
    @Override // android.text.style.ReplacementSpan
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        TextPaint textPaint;
        CharacterStyle[] characterStyleArr;
        int length;
        Paint paint2 = paint;
        if ((charSequence instanceof Spanned) && (length = (characterStyleArr = (CharacterStyle[]) ((Spanned) charSequence).getSpans(i, i2, CharacterStyle.class)).length) != 0) {
            int i6 = 0;
            if (length != 1 || characterStyleArr[0] != this) {
                textPaint = this.A00;
                if (textPaint == null) {
                    textPaint = new TextPaint();
                    this.A00 = textPaint;
                }
                textPaint.set(paint2);
                do {
                    CharacterStyle characterStyle = characterStyleArr[i6];
                    if (!(characterStyle instanceof MetricAffectingSpan)) {
                        characterStyle.updateDrawState(textPaint);
                    }
                    i6++;
                } while (i6 < length);
            }
            if (textPaint != null) {
                int color = textPaint.getColor();
                Paint.Style style = textPaint.getStyle();
                textPaint.setColor(textPaint.bgColor);
                textPaint.setStyle(Paint.Style.FILL);
                canvas.drawRect(f, i3, f + this.A03, i5, textPaint);
                textPaint.setStyle(style);
                textPaint.setColor(color);
            }
        } else if (paint2 instanceof TextPaint) {
            textPaint = (TextPaint) paint2;
            if (textPaint != null && textPaint.bgColor != 0) {
                int color2 = textPaint.getColor();
                Paint.Style style2 = textPaint.getStyle();
                textPaint.setColor(textPaint.bgColor);
                textPaint.setStyle(Paint.Style.FILL);
                canvas.drawRect(f, i3, f + this.A03, i5, textPaint);
                textPaint.setStyle(style2);
                textPaint.setColor(color2);
            }
        } else {
            textPaint = null;
        }
        C53770Qaj.A00();
        C53700QYb c53700QYb = this.A02;
        float f2 = i4;
        if (textPaint != null) {
            paint2 = textPaint;
        }
        C52573Ppg c52573Ppg = c53700QYb.A01;
        Typeface typeface = c52573Ppg.A00;
        Typeface typeface2 = paint2.getTypeface();
        paint2.setTypeface(typeface);
        canvas.drawText(c52573Ppg.A03, c53700QYb.A00 * 2, 2, f, f2, paint2);
        paint2.setTypeface(typeface2);
    }
}
