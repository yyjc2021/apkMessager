package p000X;

import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes8.dex */
public abstract class HWZ {
    /* JADX WARN: Removed duplicated region for block: B:9:0x001b A[PHI: r3
      0x001b: PHI (r3v1 int) = (r3v0 int), (r3v10 int) binds: [B:3:0x0010, B:8:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(View view, View view2, double d, double d2, boolean z, boolean z2) {
        int iA07;
        int iA072;
        int iA073;
        float f;
        int i;
        C24750yX.A0G(view2, 1);
        int width = view.getWidth();
        int height = view.getHeight();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            iA07 = height;
        } else {
            int i2 = layoutParams.width;
            if (i2 > 0) {
                width = i2;
            }
            iA07 = layoutParams.height;
            if (iA07 <= 0) {
            }
        }
        if (width <= 0 || iA07 <= 0 || d <= 0.0d) {
            return;
        }
        double d3 = width;
        double d4 = iA07;
        double d5 = (d3 * 1.0d) / d4;
        if (d2 > 0.0d) {
            if (d2 > d5) {
                iA07 = AbstractC36435HSq.A07(d3 / d2);
            } else {
                width = AbstractC36435HSq.A07(d4 * d2);
            }
            d5 = (width * 1.0d) / iA07;
        }
        if ((d >= d5 || z) && (d <= d5 || !z)) {
            iA072 = AbstractC36435HSq.A07(width / d);
            iA073 = width;
        } else {
            iA073 = AbstractC36435HSq.A07(iA07 * d);
            iA072 = iA07;
        }
        ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
        if (layoutParams2 == null) {
            C24750yX.A0F(layoutParams2);
        }
        C24750yX.A0G(layoutParams2, 0);
        int i3 = layoutParams2.height;
        if (i3 < iA072 - 5 || i3 > iA072 + 5 || (i = layoutParams2.width) < iA073 - 5 || i > iA073 + 5) {
            layoutParams2.height = iA072;
            layoutParams2.width = iA073;
            view2.setLayoutParams(layoutParams2);
        }
        if (!z) {
            f = 0.0f;
            view2.setTranslationX(0.0f);
        } else {
            if (!z2) {
                return;
            }
            int i4 = (width - iA073) / 2;
            if (AbstractC49292Ff.A00(AbstractC93734aB.A0B(view2))) {
                i4 = -i4;
            }
            view2.setTranslationX(i4);
            f = (iA07 - iA072) / 2;
        }
        view2.setTranslationY(f);
    }
}
