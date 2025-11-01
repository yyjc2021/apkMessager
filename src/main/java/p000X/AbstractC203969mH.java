package p000X;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* renamed from: X.9mH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC203969mH {
    public static final void A00(View view, FrameLayout.LayoutParams layoutParams, C209599xv c209599xv, C03R c03r, double d, int i, int i2, int i3, boolean z) {
        int i4;
        float fMin;
        float fMin2;
        int i5;
        ViewGroup.LayoutParams layoutParams2 = layoutParams;
        C02M.A05("VideoResizeUtils.updateSizeAndTranslation", 2009817304);
        if (i <= 0 || i2 <= 0 || d <= 0.0d) {
            i4 = -705049911;
        } else {
            try {
                int[] iArrA00 = AbstractC203979mI.A00(d, i, i2, i3, z);
                int i6 = iArrA00[0];
                int i7 = iArrA00[1];
                int i8 = iArrA00[2];
                int i9 = iArrA00[3];
                Context contextA0B = AbstractC93734aB.A0B(view);
                boolean z2 = false;
                if ((contextA0B.getApplicationInfo().flags & 4194304) != 0 && AbstractC165617oR.A0A(contextA0B).getLayoutDirection() == 1) {
                    z2 = true;
                }
                C02M.A05("VideoResizeUtils.deriveTranslation", -523507835);
                try {
                    switch (c209599xv.A02) {
                        case 1:
                            int i10 = (i9 - i6) / 2;
                            if (z2) {
                                i10 = -i10;
                            }
                            fMin = i10;
                            i5 = (i8 - i7) / 2;
                            fMin2 = i5;
                            break;
                        case 2:
                            fMin = (float) (((-0.0d) / 100.0d) * i7 * d);
                            fMin2 = 0.0f;
                            break;
                        case 3:
                            fMin = 0.0f;
                            fMin2 = (float) (((-0.0d) / 100.0d) * (i6 / d));
                            break;
                        case 4:
                            double d2 = c209599xv.A00;
                            if (d2 < 0.0d) {
                                d2 = 0.5d;
                            }
                            double d3 = c209599xv.A01;
                            fMin2 = Math.min(0.0f, Math.max((i8 / 2.0f) - ((float) (i7 * (d3 >= 0.0d ? d3 : 0.5d))), i8 - i7));
                            fMin = Math.min(0.0f, Math.max((i9 / 2.0f) - ((float) (i6 * d2)), i9 - i6));
                            if (z2) {
                                fMin = -fMin;
                                break;
                            }
                            break;
                        case 5:
                            int i11 = (i9 - i6) / 2;
                            if (z2) {
                                i11 = -i11;
                            }
                            fMin = i11;
                            fMin2 = i8 - i7;
                            break;
                        case 6:
                            int i12 = (i9 - i6) / 2;
                            if (z2) {
                                i12 = -i12;
                            }
                            fMin = i12;
                            i5 = ((i8 - i7) / 2) + c209599xv.A03;
                            fMin2 = i5;
                            break;
                        default:
                            fMin = 0.0f;
                            fMin2 = 0.0f;
                            break;
                    }
                    Float fValueOf = Float.valueOf(fMin);
                    Float fValueOf2 = Float.valueOf(fMin2);
                    C02M.A00(1895356450);
                    float fFloatValue = fValueOf.floatValue();
                    float fFloatValue2 = fValueOf2.floatValue();
                    if (layoutParams == null) {
                        layoutParams2 = view.getLayoutParams();
                    }
                    C24750yX.A0F(layoutParams2);
                    C24750yX.A0G(layoutParams2, 0);
                    if (Math.abs(layoutParams2.height - i7) > 5 || Math.abs(layoutParams2.width - i6) > 5) {
                        layoutParams2.width = i6;
                        layoutParams2.height = i7;
                        view.setLayoutParams(layoutParams2);
                    }
                    if (AnonymousClass001.A07(c03r.first) > 0) {
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationX", fFloatValue);
                        objectAnimatorOfFloat.setDuration(AnonymousClass001.A07(c03r.first));
                        C0ID.A00(objectAnimatorOfFloat);
                    } else {
                        view.setTranslationX(fFloatValue);
                    }
                    if (AnonymousClass001.A07(c03r.second) > 0) {
                        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "translationY", fFloatValue2);
                        objectAnimatorOfFloat2.setDuration(AnonymousClass001.A07(c03r.second));
                        C0ID.A00(objectAnimatorOfFloat2);
                    } else {
                        view.setTranslationY(fFloatValue2);
                    }
                    i4 = -1523762908;
                } catch (Throwable th) {
                    C02M.A00(1429389800);
                    throw th;
                }
            } catch (Throwable th2) {
                C02M.A00(-2009516429);
                throw th2;
            }
        }
        C02M.A00(i4);
    }
}
