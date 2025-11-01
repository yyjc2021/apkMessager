package p000X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.Spanned;
import android.util.DisplayMetrics;
import android.util.TypedValue;

/* renamed from: X.Iow, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC39432Iow extends AbstractC42158Jyd {
    public AbstractC39432Iow(DisplayMetrics displayMetrics, int i) {
        this.A01 = -16777216;
        this.A00 = TypedValue.applyDimension(2, 20.0f, displayMetrics);
        this.A00 = i == 0 ? 0.0f : TypedValue.applyDimension(2, 22.0f, displayMetrics) + (i * TypedValue.applyDimension(2, 19.0f, displayMetrics));
    }

    @Override // android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
        Spanned spanned;
        Paint paint2;
        Paint paint3;
        float f;
        float f2;
        float f3;
        float f4;
        Spanned spanned2;
        Paint.Style style;
        Paint paint4;
        String strA0N;
        float f5;
        float f6;
        float f7;
        float f8;
        if (this instanceof AbstractC39426Ioq) {
            AbstractC39426Ioq abstractC39426Ioq = (AbstractC39426Ioq) this;
            if (abstractC39426Ioq instanceof C39428Ios) {
                C39428Ios c39428Ios = (C39428Ios) abstractC39426Ioq;
                C24750yX.A0I(canvas, paint);
                C24750yX.A0G(charSequence, 7);
                if (((Spanned) charSequence).getSpanStart(c39428Ios) != i6) {
                    return;
                }
                c39428Ios.A01(paint);
                paint4 = ((AbstractC42158Jyd) c39428Ios).A02;
                if (paint4 == null) {
                    return;
                }
                strA0N = c39428Ios.A01;
                f5 = i;
                f6 = i2;
                f7 = ((AbstractC42158Jyd) c39428Ios).A00;
                f8 = c39428Ios.A00;
            } else {
                C24750yX.A0I(canvas, paint);
                C24750yX.A0G(charSequence, 7);
                if (((Spanned) charSequence).getSpanStart(abstractC39426Ioq) != i6) {
                    return;
                }
                abstractC39426Ioq.A01(paint);
                paint4 = ((AbstractC42158Jyd) abstractC39426Ioq).A02;
                if (paint4 == null) {
                    return;
                }
                strA0N = abstractC39426Ioq.A01 < 10 ? AbstractC10760Rg.A0N(AbstractC39426Ioq.A00(abstractC39426Ioq), ' ') : AbstractC39426Ioq.A00(abstractC39426Ioq);
                f5 = i;
                f6 = i2;
                f7 = ((AbstractC42158Jyd) abstractC39426Ioq).A00;
                f8 = abstractC39426Ioq.A00;
            }
            canvas.drawText(strA0N, f5 + (f6 * (f7 - f8)), i4, paint4);
            return;
        }
        C39430Iou c39430Iou = (C39430Iou) this;
        C24750yX.A0I(canvas, paint);
        C24750yX.A0G(charSequence, 7);
        JX6 jx6 = c39430Iou.A04;
        boolean z2 = charSequence instanceof Spanned;
        if (jx6 != null) {
            if (z2 && (spanned2 = (Spanned) charSequence) != null && spanned2.getSpanStart(c39430Iou) == i6) {
                int i8 = c39430Iou.A03;
                if (i8 == 0) {
                    style = paint.getStyle();
                    AbstractC36435HSq.A1R(paint);
                    canvas.drawCircle(i + (i2 * r2) + jx6.A02, AbstractC36435HSq.A01(i3 + i4) + 6.0f, jx6.A03, paint);
                } else {
                    if (i8 == 1) {
                        Paint.Style style2 = paint.getStyle();
                        float strokeWidth = paint.getStrokeWidth();
                        AbstractC36435HSq.A1Q(paint);
                        paint.setStrokeWidth(jx6.A05);
                        canvas.drawCircle(i + (i2 * r2) + jx6.A00(i8), AbstractC36435HSq.A01(i3 + i4) + 6.0f, jx6.A04, paint);
                        paint.setStyle(style2);
                        paint.setStrokeWidth(strokeWidth);
                        return;
                    }
                    if (i8 != 2) {
                        return;
                    }
                    int i9 = jx6.A06 / 2;
                    style = paint.getStyle();
                    AbstractC36435HSq.A1R(paint);
                    float fA01 = AbstractC36435HSq.A01(i3 + i4) + 6.0f;
                    float fA00 = i + (i2 * i9) + jx6.A00(i8);
                    float f9 = i9;
                    canvas.drawRect(fA00 - f9, fA01 - f9, fA00 + f9, fA01 + f9, paint);
                }
                paint.setStyle(style);
                return;
            }
            return;
        }
        if (z2 && (spanned = (Spanned) charSequence) != null && spanned.getSpanStart(c39430Iou) == i6) {
            c39430Iou.A01(paint);
            if (c39430Iou.A00 == null) {
                Paint paint5 = new Paint(paint);
                c39430Iou.A00 = paint5;
                paint5.setColor(((AbstractC42158Jyd) c39430Iou).A01);
                Paint paint6 = c39430Iou.A00;
                if (paint6 != null) {
                    AbstractC36435HSq.A1Q(paint6);
                }
            }
            float f10 = c39430Iou.A01;
            float f11 = i + (i2 * (((AbstractC42158Jyd) c39430Iou).A00 - c39430Iou.A02));
            float f12 = f10;
            if (f10 < f11) {
                f12 = f11;
            }
            Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
            float f13 = (((fontMetricsInt.top + i4) + (fontMetricsInt.bottom + i4)) + f10) / 2.0f;
            int iIntValue = c39430Iou.A05.intValue();
            if (iIntValue != 0) {
                if (iIntValue == 1) {
                    paint3 = ((AbstractC42158Jyd) c39430Iou).A02;
                    if (paint3 == null) {
                        return;
                    }
                    f = f12 - f10;
                    float f14 = f10 / 3.0f;
                    f2 = f13 - f14;
                    f3 = f12 + f10;
                    f4 = f13 + f14;
                } else if (iIntValue == 2) {
                    paint2 = c39430Iou.A00;
                } else {
                    if (iIntValue != 3) {
                        throw C18N.A16();
                    }
                    paint3 = ((AbstractC42158Jyd) c39430Iou).A02;
                    if (paint3 == null) {
                        return;
                    }
                    f = f12 - f10;
                    f2 = f13 - f10;
                    f3 = f12 + f10;
                    f4 = f13 + f10;
                }
                canvas.drawRect(f, f2, f3, f4, paint3);
                return;
            }
            paint2 = ((AbstractC42158Jyd) c39430Iou).A02;
            if (paint2 != null) {
                canvas.drawCircle(f12, f13, f10, paint2);
            }
        }
    }
}
