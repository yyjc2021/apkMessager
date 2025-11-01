package p000X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.LineBackgroundSpan;
import android.text.style.MetricAffectingSpan;
import com.facebook.user.model.User;

/* renamed from: X.Jyg, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42161Jyg implements LineBackgroundSpan {
    public int A00;
    public Rect A01;
    public TextPaint A02;
    public User A03;

    /* JADX WARN: Removed duplicated region for block: B:14:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    @Override // android.text.style.LineBackgroundSpan
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void drawBackground(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, int i8) {
        float fA00;
        float f;
        int i9 = i7;
        boolean zA0U = C24750yX.A0U(canvas, paint);
        C24750yX.A0G(charSequence, 7);
        Spanned spanned = (Spanned) charSequence;
        TextPaint textPaint = this.A02;
        textPaint.set(paint);
        C09U c09uA00 = C09T.A00(spanned.getSpans(zA0U ? 1 : 0, spanned.length(), MetricAffectingSpan.class));
        while (c09uA00.hasNext()) {
            ((MetricAffectingSpan) c09uA00.next()).updateMeasureState(textPaint);
        }
        int i10 = i7 - 1;
        if (charSequence.charAt(i10) == '\n') {
            i9 = i10;
        }
        int spanStart = spanned.getSpanStart(this);
        int iMax = Math.max(i6, spanStart);
        int iMin = Math.min(i9, spanned.getSpanEnd(this));
        float fMeasureText = textPaint.measureText(charSequence, i6, i9);
        float fMeasureText2 = textPaint.measureText(charSequence, iMax, iMin);
        float fMeasureText3 = textPaint.measureText(charSequence, i6, iMax);
        int i11 = this.A00;
        if (i11 == 3) {
            f = i;
        } else {
            if (i11 != 5) {
                fA00 = i + fMeasureText3 + AbstractC36436HSr.A00(i2 - i, fMeasureText);
                if (spanStart != iMax) {
                    String string = charSequence.toString();
                    Rect rect = this.A01;
                    textPaint.getTextBounds(string, iMax, iMin, rect);
                    rect.set(Math.round(fA00), i4 + rect.top, Math.round(fA00 + fMeasureText2), i4 + rect.bottom);
                    return;
                }
                return;
            }
            f = i2 - fMeasureText;
        }
        fA00 = f + fMeasureText3;
        if (spanStart != iMax) {
        }
    }
}
