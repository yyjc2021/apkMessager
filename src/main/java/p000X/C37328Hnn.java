package p000X;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.google.android.material.tabs.TabLayout;

/* renamed from: X.Hnn, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37328Hnn extends LinearLayout {
    public float A00;
    public int A01;
    public ValueAnimator A02;
    public final /* synthetic */ TabLayout A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C37328Hnn(Context context, TabLayout tabLayout) {
        super(context);
        this.A03 = tabLayout;
        this.A01 = -1;
        setWillNotDraw(false);
    }

    public static void A00(View view, View view2, C37328Hnn c37328Hnn, float f) {
        int iA0A;
        int i;
        int i2;
        int iA0A2;
        float fSin;
        double dCos;
        if (view == null || view.getWidth() <= 0) {
            Drawable drawable = c37328Hnn.A03.A0I;
            drawable.setBounds(-1, drawable.getBounds().top, -1, drawable.getBounds().bottom);
        } else {
            TabLayout tabLayout = c37328Hnn.A03;
            C41121JcW c41121JcW = tabLayout.A0K;
            Drawable drawable2 = tabLayout.A0I;
            boolean z = c41121JcW instanceof C39320Imu;
            RectF rectFA00 = C41121JcW.A00(view, tabLayout);
            RectF rectFA002 = C41121JcW.A00(view2, tabLayout);
            if (z) {
                float f2 = rectFA00.left;
                double d = (f * 3.141592653589793d) / 2.0d;
                if (f2 < rectFA002.left) {
                    fSin = (float) (1.0d - Math.cos(d));
                    dCos = Math.sin(d);
                } else {
                    fSin = (float) Math.sin(d);
                    dCos = 1.0d - Math.cos(d);
                }
                float f3 = (float) dCos;
                TimeInterpolator timeInterpolator = JK0.A00;
                iA0A = ((int) f2) + AbstractC36435HSq.A0A(fSin, ((int) r8) - r5);
                i = drawable2.getBounds().top;
                i2 = (int) rectFA00.right;
                iA0A2 = AbstractC36435HSq.A0A(f3, ((int) rectFA002.right) - i2);
            } else {
                int i3 = (int) rectFA00.left;
                int i4 = (int) rectFA002.left;
                TimeInterpolator timeInterpolator2 = JK0.A00;
                iA0A = i3 + AbstractC36435HSq.A0A(f, i4 - i3);
                i = drawable2.getBounds().top;
                i2 = (int) rectFA00.right;
                iA0A2 = AbstractC36435HSq.A0A(f, ((int) rectFA002.right) - i2);
            }
            drawable2.setBounds(iA0A, i, i2 + iA0A2, drawable2.getBounds().bottom);
        }
        c37328Hnn.postInvalidateOnAnimation();
    }

    public static void A01(C37328Hnn c37328Hnn) {
        View childAt = c37328Hnn.getChildAt(c37328Hnn.A01);
        TabLayout tabLayout = c37328Hnn.A03;
        Drawable drawable = tabLayout.A0I;
        RectF rectFA00 = C41121JcW.A00(childAt, tabLayout);
        drawable.setBounds((int) rectFA00.left, drawable.getBounds().top, (int) rectFA00.right, drawable.getBounds().bottom);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0023  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void draw(Canvas canvas) {
        int height;
        TabLayout tabLayout = this.A03;
        Drawable drawable = tabLayout.A0I;
        int iA0C = AbstractC36437HSs.A0C(drawable);
        if (iA0C < 0) {
            iA0C = drawable.getIntrinsicHeight();
        }
        int i = tabLayout.A06;
        if (i != 0) {
            if (i != 1) {
                height = 0;
                if (i != 2) {
                    if (i != 3) {
                        iA0C = 0;
                    }
                }
            } else {
                height = (getHeight() - iA0C) / 2;
                iA0C = (getHeight() + iA0C) / 2;
            }
            if (AbstractC22355AkG.A01(drawable) > 0) {
                Rect bounds = drawable.getBounds();
                drawable.setBounds(bounds.left, height, bounds.right, iA0C);
                int i2 = tabLayout.A0C;
                if (i2 != 0) {
                    drawable.setTint(i2);
                }
                drawable.draw(canvas);
            }
            super.draw(canvas);
        }
        height = getHeight() - iA0C;
        iA0C = getHeight();
        if (AbstractC22355AkG.A01(drawable) > 0) {
        }
        super.draw(canvas);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        ValueAnimator valueAnimator = this.A02;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            int i5 = this.A01;
            View childAt = getChildAt(i5);
            View childAt2 = getChildAt(i5);
            if (childAt2 != null) {
                C42067Jus c42067Jus = new C42067Jus(4, this, childAt, childAt2);
                this.A02.removeAllUpdateListeners();
                this.A02.addUpdateListener(c42067Jus);
                return;
            }
        }
        A01(this);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (View.MeasureSpec.getMode(i) == 1073741824) {
            TabLayout tabLayout = this.A03;
            if (tabLayout.A04 == 1 || tabLayout.A03 == 2) {
                int childCount = getChildCount();
                int iMax = 0;
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = getChildAt(i3);
                    if (childAt.getVisibility() == 0) {
                        iMax = Math.max(iMax, childAt.getMeasuredWidth());
                    }
                }
                if (iMax > 0) {
                    if (iMax * childCount <= getMeasuredWidth() - (((int) AbstractC41119JcU.A00(getContext(), 16)) * 2)) {
                        boolean z = false;
                        for (int i4 = 0; i4 < childCount; i4++) {
                            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) getChildAt(i4).getLayoutParams();
                            if (((ViewGroup.LayoutParams) layoutParams).width != iMax || layoutParams.weight != 0.0f) {
                                ((ViewGroup.LayoutParams) layoutParams).width = iMax;
                                layoutParams.weight = 0.0f;
                                z = true;
                            }
                        }
                        if (!z) {
                            return;
                        }
                    } else {
                        tabLayout.A04 = 0;
                        tabLayout.A08(false);
                    }
                    super.onMeasure(i, i2);
                }
            }
        }
    }
}
