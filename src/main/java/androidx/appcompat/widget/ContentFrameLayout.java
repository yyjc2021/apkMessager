package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import com.facebook.media.attachment.Kaleidoscope;
import p000X.AbstractC22357AkI;
import p000X.AbstractC36435HSq;
import p000X.C0DX;
import p000X.C0VG;
import p000X.C18O;
import p000X.C36572HZe;
import p000X.HZ0;
import p000X.InterfaceC44072Kqd;
import p000X.InterfaceC44409KwD;
import p000X.K2O;

/* loaded from: classes8.dex */
public class ContentFrameLayout extends FrameLayout {
    public TypedValue A00;
    public TypedValue A01;
    public TypedValue A02;
    public TypedValue A03;
    public TypedValue A04;
    public TypedValue A05;
    public InterfaceC44072Kqd A06;
    public final Rect A07;

    public ContentFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A07 = AbstractC36435HSq.A0Y();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(212873832);
        super.onAttachedToWindow();
        C0DX.A0C(-1668530698, iA06);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-227356373);
        super.onDetachedFromWindow();
        InterfaceC44072Kqd interfaceC44072Kqd = this.A06;
        if (interfaceC44072Kqd != null) {
            HZ0 hz0 = ((C36572HZe) interfaceC44072Kqd).A00;
            InterfaceC44409KwD interfaceC44409KwD = hz0.A0N;
            if (interfaceC44409KwD != null) {
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) interfaceC44409KwD;
                ActionBarOverlayLayout.A01(actionBarOverlayLayout);
                actionBarOverlayLayout.A06.AOo();
            }
            if (hz0.A0B != null) {
                hz0.A0A.getDecorView().removeCallbacks(hz0.A0Q);
                if (hz0.A0B.isShowing()) {
                    try {
                        hz0.A0B.dismiss();
                    } catch (IllegalArgumentException unused) {
                    }
                }
                hz0.A0B = null;
            }
            C0VG c0vg = hz0.A0O;
            if (c0vg != null) {
                c0vg.A01();
            }
            K2O k2o = hz0.A0T(0).A0A;
            if (k2o != null) {
                k2o.close();
            }
        }
        C0DX.A0C(1192132330, iA06);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i, int i2) {
        boolean z;
        int i3;
        int i4;
        float fraction;
        int i5;
        float fraction2;
        int i6;
        float fraction3;
        DisplayMetrics displayMetricsA08 = C18O.A08(getContext());
        boolean zA1W = AbstractC22357AkI.A1W(displayMetricsA08.widthPixels, displayMetricsA08.heightPixels);
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        if (mode != Integer.MIN_VALUE) {
            z = false;
        } else {
            TypedValue typedValue = zA1W ? this.A03 : this.A02;
            if (typedValue != null && (i6 = typedValue.type) != 0) {
                if (i6 == 5) {
                    fraction3 = typedValue.getDimension(displayMetricsA08);
                } else {
                    if (i6 == 6) {
                        float f = displayMetricsA08.widthPixels;
                        fraction3 = typedValue.getFraction(f, f);
                    }
                    z = false;
                }
                int i7 = (int) fraction3;
                if (i7 > 0) {
                    Rect rect = this.A07;
                    i = View.MeasureSpec.makeMeasureSpec(Math.min(i7 - (rect.left + rect.right), View.MeasureSpec.getSize(i)), Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
                    z = true;
                }
            }
        }
        if (mode2 == Integer.MIN_VALUE) {
            TypedValue typedValue2 = zA1W ? this.A00 : this.A01;
            if (typedValue2 != null && (i5 = typedValue2.type) != 0) {
                if (i5 == 5) {
                    fraction2 = typedValue2.getDimension(displayMetricsA08);
                } else if (i5 == 6) {
                    float f2 = displayMetricsA08.heightPixels;
                    fraction2 = typedValue2.getFraction(f2, f2);
                }
                int i8 = (int) fraction2;
                if (i8 > 0) {
                    Rect rect2 = this.A07;
                    i2 = View.MeasureSpec.makeMeasureSpec(Math.min(i8 - (rect2.top + rect2.bottom), View.MeasureSpec.getSize(i2)), Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
                }
            }
        }
        super.onMeasure(i, i2);
        int measuredWidth = getMeasuredWidth();
        View.MeasureSpec.makeMeasureSpec(measuredWidth, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
        if (z || mode != Integer.MIN_VALUE) {
            return;
        }
        TypedValue typedValue3 = zA1W ? this.A05 : this.A04;
        if (typedValue3 == null || (i3 = typedValue3.type) == 0) {
            return;
        }
        if (i3 == 5) {
            fraction = typedValue3.getDimension(displayMetricsA08);
        } else {
            if (i3 != 6) {
                i4 = 0;
                if (measuredWidth >= i4) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(i4, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING), i2);
                    return;
                }
                return;
            }
            float f3 = displayMetricsA08.widthPixels;
            fraction = typedValue3.getFraction(f3, f3);
        }
        i4 = (int) fraction;
        if (i4 > 0) {
            Rect rect3 = this.A07;
            i4 -= rect3.left + rect3.right;
        }
        if (measuredWidth >= i4) {
        }
    }

    public ContentFrameLayout(Context context) {
        this(context, null);
    }

    public ContentFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
