package p000X;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.4O8, reason: invalid class name */
/* loaded from: classes3.dex */
public class C4O8 extends C4O7 {
    public float A00;
    public PointF A03;
    public final DisplayMetrics A05;
    public final LinearInterpolator A07 = new LinearInterpolator();
    public final DecelerateInterpolator A06 = new DecelerateInterpolator();
    public boolean A04 = false;
    public int A01 = 0;
    public int A02 = 0;

    @NeverInline
    public C4O8(Context context) {
        this.A05 = context.getResources().getDisplayMetrics();
    }

    @Override // p000X.C4O7
    public void A03() {
        this.A02 = 0;
        this.A01 = 0;
        this.A03 = null;
    }

    @Override // p000X.C4O7
    public void A05(View view, AnonymousClass672 anonymousClass672) {
        int iA0B = A0B(view, A07());
        int iA0C = A0C(view, A08());
        int iCeil = (int) Math.ceil(A09((int) Math.sqrt((iA0B * iA0B) + (iA0C * iA0C))) / 0.3356d);
        if (iCeil > 0) {
            anonymousClass672.A00(this.A06, -iA0B, -iA0C, iCeil);
        }
    }

    public float A06(DisplayMetrics displayMetrics) {
        return 25.0f / displayMetrics.densityDpi;
    }

    public int A07() {
        PointF pointF = this.A03;
        if (pointF == null) {
            return 0;
        }
        float f = pointF.x;
        if (f != 0.0f) {
            return f > 0.0f ? 1 : -1;
        }
        return 0;
    }

    public int A08() {
        PointF pointF = this.A03;
        if (pointF == null) {
            return 0;
        }
        float f = pointF.y;
        if (f != 0.0f) {
            return f > 0.0f ? 1 : -1;
        }
        return 0;
    }

    public int A09(int i) {
        float fAbs = Math.abs(i);
        if (!this.A04) {
            this.A00 = A06(this.A05);
            this.A04 = true;
        }
        return (int) Math.ceil(fAbs * this.A00);
    }

    public int A0A(int i, int i2, int i3, int i4, int i5) {
        if (i5 == -1) {
            return i3 - i;
        }
        if (i5 != 0) {
            if (i5 == 1) {
                return i4 - i2;
            }
            throw AnonymousClass001.A0L("snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
        }
        int i6 = i3 - i;
        if (i6 > 0) {
            return i6;
        }
        int i7 = i4 - i2;
        if (i7 >= 0) {
            return 0;
        }
        return i7;
    }

    public int A0B(View view, int i) {
        AbstractC882949k abstractC882949k = super.A02;
        if (abstractC882949k == null || !abstractC882949k.A1n()) {
            return 0;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return A0A(abstractC882949k.A0c(view) - marginLayoutParams.leftMargin, abstractC882949k.A0d(view) + marginLayoutParams.rightMargin, abstractC882949k.A0Y(), abstractC882949k.A03 - abstractC882949k.A0Z(), i);
    }

    public int A0C(View view, int i) {
        AbstractC882949k abstractC882949k = super.A02;
        if (abstractC882949k == null || !abstractC882949k.A1o()) {
            return 0;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return A0A(abstractC882949k.A0e(view) - marginLayoutParams.topMargin, abstractC882949k.A0b(view) + marginLayoutParams.bottomMargin, abstractC882949k.A0a(), abstractC882949k.A00 - abstractC882949k.A0X(), i);
    }
}
