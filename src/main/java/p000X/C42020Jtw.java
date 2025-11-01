package p000X;

import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import android.view.Gravity;
import android.view.View;

/* renamed from: X.Jtw */
/* loaded from: classes8.dex */
public final class C42020Jtw {
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public float A04;
    public float A05;
    public float A06;
    public float A07;
    public float A08;
    public float A09;
    public float A0A;
    public float A0B;
    public float A0C;
    public float A0D;
    public float A0E;
    public float A0F;
    public int A0G;
    public int A0H;
    public TimeInterpolator A0I;
    public TimeInterpolator A0J;
    public ColorStateList A0K;
    public ColorStateList A0L;
    public ColorStateList A0M;
    public Rect A0N;
    public Rect A0O;
    public RectF A0P;
    public Typeface A0Q;
    public Typeface A0R;
    public StaticLayout A0S;
    public TextPaint A0T;
    public TextPaint A0U;
    public View A0V;
    public C39316Imp A0W;
    public CharSequence A0X;
    public CharSequence A0Y;
    public CharSequence A0Z;
    public boolean A0a;
    public boolean A0b;
    public boolean A0c;
    public boolean A0d;
    public int[] A0e;
    public Typeface A0f;

    public static float A00(C42020Jtw c42020Jtw) {
        if (c42020Jtw.A0X == null) {
            return 0.0f;
        }
        TextPaint textPaint = c42020Jtw.A0U;
        A04(textPaint, c42020Jtw);
        CharSequence charSequence = c42020Jtw.A0X;
        return textPaint.measureText(charSequence, 0, charSequence.length());
    }

    public static int A01(float f, int i, int i2) {
        float f2 = 1.0f - f;
        return Color.argb((int) ((Color.alpha(i) * f2) + (Color.alpha(i2) * f)), (int) ((Color.red(i) * f2) + (Color.red(i2) * f)), (int) ((Color.green(i) * f2) + (Color.green(i2) * f)), (int) ((Color.blue(i) * f2) + (Color.blue(i2) * f)));
    }

    private int A02(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.A0e;
        return iArr != null ? colorStateList.getColorForState(iArr, 0) : colorStateList.getDefaultColor();
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A03(float f) {
        boolean z;
        StaticLayout staticLayoutBuild;
        if (this.A0X != null) {
            float fA03 = AbstractC36435HSq.A03(this.A0N);
            float fA032 = AbstractC36435HSq.A03(this.A0O);
            float f2 = this.A06;
            float f3 = f2;
            if (AbstractC93754aD.A1S((AbstractC165607oQ.A01(f, f2) > 0.001f ? 1 : (AbstractC165607oQ.A01(f, f2) == 0.001f ? 0 : -1)))) {
                this.A0F = 1.0f;
                Typeface typeface = this.A0f;
                Typeface typeface2 = this.A0Q;
                if (typeface != typeface2) {
                    this.A0f = typeface2;
                    z = true;
                } else {
                    z = false;
                }
            } else {
                f3 = this.A0D;
                Typeface typeface3 = this.A0f;
                Typeface typeface4 = this.A0R;
                if (typeface3 != typeface4) {
                    this.A0f = typeface4;
                    z = true;
                } else {
                    z = false;
                }
                if (AbstractC165607oQ.A01(f, f3) < 0.001f) {
                    this.A0F = 1.0f;
                } else {
                    this.A0F = f / f3;
                }
                float f4 = f2 / f3;
                fA03 = fA032 * f4 > fA03 ? Math.min(fA03 / f4, fA032) : fA032;
            }
            if (fA03 > 0.0f) {
                if (this.A09 != f3 || this.A0a) {
                    z = true;
                    this.A09 = f3;
                    this.A0a = false;
                } else {
                    boolean z2 = z;
                    z = false;
                    if (z2) {
                    }
                    this.A09 = f3;
                    this.A0a = false;
                }
            }
            if (this.A0Y == null || z) {
                TextPaint textPaint = this.A0T;
                textPaint.setTextSize(this.A09);
                textPaint.setTypeface(this.A0f);
                textPaint.setLinearText(this.A0F != 1.0f);
                CharSequence charSequence = this.A0X;
                boolean zA1T = AbstractC93754aD.A1T(this.A0V.getLayoutDirection(), 1);
                if (this.A0d) {
                    zA1T = (zA1T ? AbstractC43861wL.A02 : AbstractC43861wL.A01).Bae(charSequence, charSequence.length());
                }
                this.A0c = zA1T;
                try {
                    CharSequence charSequence2 = this.A0X;
                    TextPaint textPaint2 = this.A0T;
                    int length = charSequence2.length();
                    Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    float f5 = this.A0E;
                    int iMax = Math.max(0, (int) fA03);
                    CharSequence charSequenceEllipsize = TextUtils.ellipsize(charSequence2, textPaint2, iMax, truncateAt);
                    int iMin = Math.min(charSequenceEllipsize.length(), length);
                    if (zA1T) {
                        alignment = Layout.Alignment.ALIGN_OPPOSITE;
                    }
                    StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequenceEllipsize, 0, iMin, textPaint2, iMax);
                    builderObtain.setAlignment(alignment);
                    builderObtain.setIncludePad(false);
                    builderObtain.setTextDirection(zA1T ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
                    builderObtain.setEllipsize(truncateAt);
                    builderObtain.setMaxLines(1);
                    if (f5 != 1.0f) {
                        builderObtain.setLineSpacing(0.0f, f5);
                    }
                    staticLayoutBuild = builderObtain.build();
                } catch (J07 e) {
                    Log.e("CollapsingTextHelper", e.getCause().getMessage(), e);
                    staticLayoutBuild = null;
                }
                C06D.A02(staticLayoutBuild);
                this.A0S = staticLayoutBuild;
                this.A0Y = staticLayoutBuild.getText();
            }
        }
    }

    public static void A04(Paint paint, C42020Jtw c42020Jtw) {
        paint.setTextSize(c42020Jtw.A06);
        paint.setTypeface(c42020Jtw.A0Q);
        paint.setLetterSpacing(c42020Jtw.A02);
    }

    public static void A05(C42020Jtw c42020Jtw) {
        float f = c42020Jtw.A0C;
        RectF rectF = c42020Jtw.A0P;
        Rect rect = c42020Jtw.A0O;
        float f2 = rect.left;
        Rect rect2 = c42020Jtw.A0N;
        float f3 = rect2.left;
        TimeInterpolator timeInterpolator = c42020Jtw.A0I;
        float interpolation = f;
        if (timeInterpolator != null) {
            interpolation = timeInterpolator.getInterpolation(f);
        }
        TimeInterpolator timeInterpolator2 = JK0.A00;
        rectF.left = f2 + (interpolation * (f3 - f2));
        float f4 = c42020Jtw.A0B;
        float f5 = c42020Jtw.A01;
        TimeInterpolator timeInterpolator3 = c42020Jtw.A0I;
        float interpolation2 = f;
        if (timeInterpolator3 != null) {
            interpolation2 = timeInterpolator3.getInterpolation(f);
        }
        rectF.top = f4 + (interpolation2 * (f5 - f4));
        float f6 = rect.right;
        float f7 = rect2.right;
        TimeInterpolator timeInterpolator4 = c42020Jtw.A0I;
        float interpolation3 = f;
        if (timeInterpolator4 != null) {
            interpolation3 = timeInterpolator4.getInterpolation(f);
        }
        rectF.right = f6 + (interpolation3 * (f7 - f6));
        float f8 = rect.bottom;
        float f9 = rect2.bottom;
        TimeInterpolator timeInterpolator5 = c42020Jtw.A0I;
        float interpolation4 = f;
        if (timeInterpolator5 != null) {
            interpolation4 = timeInterpolator5.getInterpolation(f);
        }
        rectF.bottom = f8 + (interpolation4 * (f9 - f8));
        float f10 = c42020Jtw.A0A;
        float f11 = c42020Jtw.A00;
        TimeInterpolator timeInterpolator6 = c42020Jtw.A0I;
        float interpolation5 = f;
        if (timeInterpolator6 != null) {
            interpolation5 = timeInterpolator6.getInterpolation(f);
        }
        c42020Jtw.A07 = f10 + (interpolation5 * (f11 - f10));
        float f12 = c42020Jtw.A0B;
        float f13 = c42020Jtw.A01;
        TimeInterpolator timeInterpolator7 = c42020Jtw.A0I;
        float interpolation6 = f;
        if (timeInterpolator7 != null) {
            interpolation6 = timeInterpolator7.getInterpolation(f);
        }
        c42020Jtw.A08 = f12 + (interpolation6 * (f13 - f12));
        float f14 = c42020Jtw.A0D;
        float f15 = c42020Jtw.A06;
        TimeInterpolator timeInterpolator8 = c42020Jtw.A0J;
        float interpolation7 = f;
        if (timeInterpolator8 != null) {
            interpolation7 = timeInterpolator8.getInterpolation(f);
        }
        c42020Jtw.A03(f14 + (interpolation7 * (f15 - f14)));
        c42020Jtw.A0V.postInvalidateOnAnimation();
        TimeInterpolator timeInterpolator9 = JK0.A02;
        timeInterpolator9.getInterpolation(1.0f - f);
        c42020Jtw.A0V.postInvalidateOnAnimation();
        timeInterpolator9.getInterpolation(f);
        c42020Jtw.A0V.postInvalidateOnAnimation();
        ColorStateList colorStateList = c42020Jtw.A0L;
        ColorStateList colorStateList2 = c42020Jtw.A0M;
        TextPaint textPaint = c42020Jtw.A0T;
        textPaint.setColor(colorStateList != colorStateList2 ? A01(f, c42020Jtw.A02(colorStateList2), c42020Jtw.A02(c42020Jtw.A0L)) : c42020Jtw.A02(colorStateList));
        float interpolation8 = c42020Jtw.A02;
        if (interpolation8 != 0.0f) {
            interpolation8 = 0.0f + (timeInterpolator9.getInterpolation(f) * (interpolation8 - 0.0f));
        }
        textPaint.setLetterSpacing(interpolation8);
        textPaint.setShadowLayer(0.0f + ((c42020Jtw.A05 - 0.0f) * f), 0.0f + ((c42020Jtw.A03 - 0.0f) * f), 0.0f + ((c42020Jtw.A04 - 0.0f) * f), A01(f, 0, c42020Jtw.A02(c42020Jtw.A0K)));
        c42020Jtw.A0V.postInvalidateOnAnimation();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A06(C42020Jtw c42020Jtw) {
        boolean z;
        Rect rect = c42020Jtw.A0N;
        if (rect.width() <= 0 || rect.height() <= 0) {
            z = false;
        } else {
            Rect rect2 = c42020Jtw.A0O;
            if (rect2.width() > 0) {
                z = true;
                if (rect2.height() <= 0) {
                }
            }
        }
        c42020Jtw.A0b = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A07(C42020Jtw c42020Jtw) {
        Rect rect;
        float fAscent;
        float fCenterX;
        float f;
        StaticLayout staticLayout;
        int i;
        Rect rect2;
        float fDescent;
        int i2;
        float fCenterX2;
        float f2;
        StaticLayout staticLayout2;
        View view = c42020Jtw.A0V;
        if (view.getHeight() <= 0 || view.getWidth() <= 0) {
            return;
        }
        float f3 = c42020Jtw.A09;
        c42020Jtw.A03(c42020Jtw.A06);
        CharSequence charSequence = c42020Jtw.A0Y;
        if (charSequence != null && (staticLayout2 = c42020Jtw.A0S) != null) {
            c42020Jtw.A0Z = TextUtils.ellipsize(charSequence, c42020Jtw.A0T, staticLayout2.getWidth(), TextUtils.TruncateAt.END);
        }
        CharSequence charSequence2 = c42020Jtw.A0Z;
        float fMeasureText = charSequence2 != null ? c42020Jtw.A0T.measureText(charSequence2, 0, charSequence2.length()) : 0.0f;
        int absoluteGravity = Gravity.getAbsoluteGravity(c42020Jtw.A0G, c42020Jtw.A0c ? 1 : 0);
        int i3 = absoluteGravity & 112;
        if (i3 == 48) {
            rect = c42020Jtw.A0N;
            fAscent = rect.top;
        } else if (i3 != 80) {
            TextPaint textPaint = c42020Jtw.A0T;
            float fDescent2 = (textPaint.descent() - textPaint.ascent()) / 2.0f;
            rect = c42020Jtw.A0N;
            fAscent = rect.centerY() - fDescent2;
        } else {
            rect = c42020Jtw.A0N;
            fAscent = rect.bottom + c42020Jtw.A0T.ascent();
        }
        c42020Jtw.A01 = fAscent;
        int i4 = absoluteGravity & 8388615;
        if (i4 == 1) {
            fCenterX = rect.centerX();
            fMeasureText /= 2.0f;
        } else {
            if (i4 != 5) {
                f = rect.left;
                c42020Jtw.A00 = f;
                c42020Jtw.A03(c42020Jtw.A0D);
                float height = c42020Jtw.A0S == null ? r0.getHeight() : 0.0f;
                CharSequence charSequence3 = c42020Jtw.A0Y;
                float fMeasureText2 = charSequence3 == null ? c42020Jtw.A0T.measureText(charSequence3, 0, charSequence3.length()) : 0.0f;
                staticLayout = c42020Jtw.A0S;
                if (staticLayout != null) {
                    staticLayout.getLineLeft(0);
                }
                int absoluteGravity2 = Gravity.getAbsoluteGravity(c42020Jtw.A0H, c42020Jtw.A0c ? 1 : 0);
                i = absoluteGravity2 & 112;
                if (i != 48) {
                    rect2 = c42020Jtw.A0O;
                    fDescent = rect2.top;
                } else if (i != 80) {
                    rect2 = c42020Jtw.A0O;
                    fDescent = rect2.centerY() - (height / 2.0f);
                } else {
                    rect2 = c42020Jtw.A0O;
                    fDescent = (rect2.bottom - height) + c42020Jtw.A0T.descent();
                }
                c42020Jtw.A0B = fDescent;
                i2 = absoluteGravity2 & 8388615;
                if (i2 != 1) {
                    fCenterX2 = rect2.centerX();
                    fMeasureText2 /= 2.0f;
                } else {
                    if (i2 != 5) {
                        f2 = rect2.left;
                        c42020Jtw.A0A = f2;
                        c42020Jtw.A03(f3);
                        c42020Jtw.A0V.postInvalidateOnAnimation();
                        A05(c42020Jtw);
                    }
                    fCenterX2 = rect2.right;
                }
                f2 = fCenterX2 - fMeasureText2;
                c42020Jtw.A0A = f2;
                c42020Jtw.A03(f3);
                c42020Jtw.A0V.postInvalidateOnAnimation();
                A05(c42020Jtw);
            }
            fCenterX = rect.right;
        }
        f = fCenterX - fMeasureText;
        c42020Jtw.A00 = f;
        c42020Jtw.A03(c42020Jtw.A0D);
        if (c42020Jtw.A0S == null) {
        }
        CharSequence charSequence32 = c42020Jtw.A0Y;
        if (charSequence32 == null) {
        }
        staticLayout = c42020Jtw.A0S;
        if (staticLayout != null) {
        }
        int absoluteGravity22 = Gravity.getAbsoluteGravity(c42020Jtw.A0H, c42020Jtw.A0c ? 1 : 0);
        i = absoluteGravity22 & 112;
        if (i != 48) {
        }
        c42020Jtw.A0B = fDescent;
        i2 = absoluteGravity22 & 8388615;
        if (i2 != 1) {
        }
        f2 = fCenterX2 - fMeasureText2;
        c42020Jtw.A0A = f2;
        c42020Jtw.A03(f3);
        c42020Jtw.A0V.postInvalidateOnAnimation();
        A05(c42020Jtw);
    }
}
