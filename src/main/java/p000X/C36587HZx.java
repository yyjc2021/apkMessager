package p000X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.style.ReplacementSpan;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.HZx, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public class C36587HZx extends ReplacementSpan {
    public int A00;
    public int A01;
    public Rect A02;
    public final int A03;
    public final Paint.FontMetricsInt A04;
    public final Rect A05;
    public final Drawable A06;

    public C36587HZx(Rect rect, Drawable drawable, int i) {
        this.A04 = new Paint.FontMetricsInt();
        this.A06 = drawable;
        this.A03 = i;
        this.A05 = rect;
        A00();
    }

    private void A00() {
        Rect bounds = this.A06.getBounds();
        this.A02 = bounds;
        int iWidth = bounds.width();
        Rect rect = this.A05;
        this.A01 = iWidth + rect.left + rect.right;
        this.A00 = this.A02.height();
    }

    public static void A01(Paint.FontMetricsInt fontMetricsInt, int i, int i2) {
        if (i < fontMetricsInt.ascent) {
            fontMetricsInt.ascent = i;
        }
        if (i < fontMetricsInt.top) {
            fontMetricsInt.top = i;
        }
        if (i2 > fontMetricsInt.descent) {
            fontMetricsInt.descent = i2;
        }
        if (i2 > fontMetricsInt.bottom) {
            fontMetricsInt.bottom = i2;
        }
    }

    private int A02(int i, int i2) {
        int i3;
        int i4;
        int i5 = this.A03;
        if (i5 == 0) {
            return (i2 - this.A00) - this.A05.bottom;
        }
        if (i5 != 2) {
            i4 = -this.A00;
            i3 = this.A05.bottom;
        } else {
            Rect rect = this.A05;
            int i6 = (i2 - i) + rect.top;
            i3 = rect.bottom;
            i4 = i + (((i6 + i3) - this.A00) / 2);
        }
        return i4 - i3;
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        int iA02;
        Paint.FontMetricsInt fontMetricsInt = this.A04;
        paint.getFontMetricsInt(fontMetricsInt);
        int i6 = fontMetricsInt.ascent;
        int i7 = fontMetricsInt.descent;
        if (this instanceof C39264Ikt) {
            C39264Ikt c39264Ikt = (C39264Ikt) this;
            if (c39264Ikt.A01 != 1) {
                i6 = i3 - i4;
                i7 = i5 - i4;
            }
            iA02 = c39264Ikt.A02(i6, i7);
        } else {
            iA02 = A02(i6, i7);
        }
        float f2 = f + this.A05.left;
        canvas.translate(f2, i4 + iA02);
        this.A06.draw(canvas);
        canvas.translate(-f2, -r12);
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        int i3;
        int i4;
        A00();
        if (fontMetricsInt != null) {
            if (this instanceof C39264Ikt) {
                C39264Ikt c39264Ikt = (C39264Ikt) this;
                int i5 = c39264Ikt.A01;
                if (i5 == 1) {
                    i3 = fontMetricsInt.ascent;
                    i4 = fontMetricsInt.descent;
                } else {
                    i3 = fontMetricsInt.top;
                    i4 = fontMetricsInt.bottom;
                }
                int iA02 = c39264Ikt.A02(i3, i4);
                int i6 = ((C36587HZx) c39264Ikt).A00 + iA02;
                int i7 = c39264Ikt.A00;
                Rect rect = c39264Ikt.A05;
                int i8 = iA02 - rect.top;
                if (i7 == 2) {
                    i6 += rect.bottom;
                    if (i5 == 0) {
                        int iAbs = Math.abs(fontMetricsInt.bottom) / 2;
                        i8 -= iAbs;
                        i6 += iAbs;
                    }
                }
                A01(fontMetricsInt, i8, i6);
                return ((C36587HZx) c39264Ikt).A01;
            }
            int iA022 = A02(fontMetricsInt.ascent, fontMetricsInt.descent);
            int i9 = this.A00 + iA022;
            int i10 = this.A03;
            Rect rect2 = this.A05;
            int i11 = iA022 - rect2.top;
            if (i10 == 2) {
                i9 += rect2.bottom;
            }
            A01(fontMetricsInt, i11, i9);
        }
        return this.A01;
    }

    @NeverInline
    public C36587HZx(Drawable drawable, int i) {
        this(AbstractC36435HSq.A0Y(), drawable, i);
    }
}
