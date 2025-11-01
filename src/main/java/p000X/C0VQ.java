package p000X;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.WindowInsets;
import android.view.animation.Interpolator;
import com.facebook.orca.R;
import java.util.Collections;

/* renamed from: X.0VQ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0VQ implements View.OnApplyWindowInsetsListener {
    public C0A1 A00;
    public final C0VN A01;

    /* JADX WARN: Removed duplicated region for block: B:12:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    @Override // android.view.View.OnApplyWindowInsetsListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public WindowInsets onApplyWindowInsets(final View view, WindowInsets windowInsets) {
        C08290Eo c08290Eo;
        boolean zIsLaidOut = view.isLaidOut();
        final C0A1 c0a1A01 = C0A1.A01(view, windowInsets);
        if (!zIsLaidOut) {
            this.A00 = c0a1A01;
        } else if (this.A00 == null) {
            C0A1 c0a1A00 = AbstractC09630Lu.A00(view);
            this.A00 = c0a1A00;
            if (c0a1A00 != null) {
                C0VN c0vnA01 = C0VS.A01(view);
                if (c0vnA01 == null || !C0FU.A00(c0vnA01.A00, windowInsets)) {
                    C0A1 c0a1 = this.A00;
                    final int i = 0;
                    int i2 = 1;
                    do {
                        c08290Eo = c0a1A01.A00;
                        if (!c08290Eo.A0C(i2).equals(c0a1.A00.A0C(i2))) {
                            i |= i2;
                        }
                        i2 <<= 1;
                    } while (i2 <= 256);
                    if (i != 0) {
                        final C0A1 c0a12 = this.A00;
                        final C0VV c0vv = new C0VV(i, (i & 8) != 0 ? c08290Eo.A0C(8).A00 > c0a12.A00.A0C(8).A00 ? C0VS.A02 : C0VS.A01 : C0VS.A00, 160L);
                        c0vv.A00.A09(0.0f);
                        final ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(c0vv.A00.A08());
                        final C0VM c0vmA00 = C0VS.A00(c0a1A01, c0a12, i);
                        C0VS.A02(view, windowInsets, c0vv, false);
                        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0VO
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                                AbstractC09330Kc abstractC09330Kc;
                                C0VV c0vv2 = c0vv;
                                c0vv2.A00.A09(valueAnimator.getAnimatedFraction());
                                C0A1 c0a13 = c0a1A01;
                                C0A1 c0a14 = c0a12;
                                float fA06 = c0vv2.A00.A06();
                                int i3 = i;
                                Interpolator interpolator = C0VS.A00;
                                C0A3 c0a3 = new C0A3(c0a13);
                                int i4 = 1;
                                do {
                                    int i5 = i3 & i4;
                                    C0PO c0poA0C = c0a13.A00.A0C(i4);
                                    if (i5 != 0) {
                                        C0PO c0poA0C2 = c0a14.A00.A0C(i4);
                                        float f = 1.0f - fA06;
                                        c0poA0C = C0A1.A00(c0poA0C, (int) (((c0poA0C.A01 - c0poA0C2.A01) * f) + 0.5d), (int) (((c0poA0C.A03 - c0poA0C2.A03) * f) + 0.5d), (int) (((c0poA0C.A02 - c0poA0C2.A02) * f) + 0.5d), (int) (((c0poA0C.A00 - c0poA0C2.A00) * f) + 0.5d));
                                    }
                                    abstractC09330Kc = c0a3.A00;
                                    abstractC09330Kc.A07(c0poA0C, i4);
                                    i4 <<= 1;
                                } while (i4 <= 256);
                                C0VS.A05(view, abstractC09330Kc.A00(), Collections.singletonList(c0vv2));
                            }
                        });
                        duration.addListener(new C17M(1, view, this, c0vv));
                        ViewTreeObserverOnPreDrawListenerC11420Ug.A00(view, new Runnable() { // from class: X.0VP
                            public static final String __redex_internal_original_name = "WindowInsetsAnimationCompat$Impl21$Impl21OnApplyWindowInsetsListener$3";

                            @Override // java.lang.Runnable
                            public void run() {
                                C0VS.A03(view, c0vmA00, c0vv);
                                C0ID.A00(duration);
                            }
                        });
                        this.A00 = c0a1A01;
                    }
                }
            }
        }
        Interpolator interpolator = C0VS.A00;
        return view.getTag(R.id._name_removed__res_0x7f0b1646) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
    }

    public C0VQ(View view, C0VN c0vn) {
        this.A01 = c0vn;
        C0A1 c0a1A00 = AbstractC09630Lu.A00(view);
        this.A00 = c0a1A00 != null ? new C0A3(c0a1A00).A00.A00() : null;
    }
}
