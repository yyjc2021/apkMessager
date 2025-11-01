package p000X;

import android.graphics.RectF;
import android.text.Layout;
import android.text.Spannable;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.RelativeSizeSpan;
import android.util.TypedValue;

/* renamed from: X.Jae */
/* loaded from: classes8.dex */
public abstract class AbstractC41007Jae {
    public static final float A00(RectF rectF, Layout layout, Spannable spannable, TextPaint textPaint, float f, float f2, float f3, float f4, int i, int i2, int i3, boolean z, boolean z2, boolean z3) {
        float f5 = f;
        while (f <= f2) {
            float f6 = (f + f2) / 2.0f;
            Object relativeSizeSpan = z3 ? new RelativeSizeSpan(f6) : new AbsoluteSizeSpan(C09670Ly.A01(f6));
            spannable.setSpan(relativeSizeSpan, i2, i3, 0);
            Layout.Alignment alignment = layout.getAlignment();
            C24750yX.A0C(alignment);
            int i4 = i;
            StaticLayout.Builder alignment2 = StaticLayout.Builder.obtain(spannable, 0, spannable.length(), textPaint, C09670Ly.A01(rectF.right)).setAlignment(alignment);
            if (i == -1) {
                i4 = Integer.MAX_VALUE;
            }
            StaticLayout staticLayoutBuild = alignment2.setMaxLines(i4).build();
            C24750yX.A0F(staticLayoutBuild);
            int iA0B = AbstractC36438HSt.A0B(staticLayoutBuild);
            float f7 = z3 ? f3 * f6 : f6;
            boolean zA1Z = ECH.A1Z((f7 > staticLayoutBuild.getWidth() ? 1 : (f7 == staticLayoutBuild.getWidth() ? 0 : -1)));
            float f8 = iA0B;
            boolean zA1Z2 = ECH.A1Z((f7 > f8 ? 1 : (f7 == f8 ? 0 : -1)));
            boolean z4 = z || (((float) staticLayoutBuild.getWidth()) <= rectF.right && zA1Z);
            boolean z5 = z2 || (f8 <= rectF.bottom && zA1Z2);
            boolean z6 = i <= 0 || staticLayoutBuild.getLineCount() <= i;
            if (z4 && z5 && z6) {
                f = f6 + f4;
                f5 = f6;
            } else {
                f2 = f6 - f4;
            }
            spannable.removeSpan(relativeSizeSpan);
        }
        return f5;
    }

    public static final int A01(C118825ig c118825ig, String str, int i) {
        try {
            return (int) TypedValue.applyDimension(2, AbstractC22737Aql.A03(str), C18O.A08(c118825ig.A00));
        } catch (C39712Ith e) {
            AbstractC36971HgL.A00(c118825ig, "ResizeToFitSpanStyle", "Error parsing text size value", e);
            return i;
        }
    }
}
