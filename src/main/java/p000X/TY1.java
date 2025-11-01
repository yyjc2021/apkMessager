package p000X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import com.facebook.messaging.montage.widget.reboundhorizontalscrollview.ReboundHorizontalScrollView;
import com.facebook.resources.p103ui.FbTextView;
import com.facebookpay.widget.navibar.NavigationBar;
import java.lang.ref.WeakReference;

/* loaded from: classes11.dex */
public final class TY1 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: $t */
    public final int f3343$t;
    public final Object A00;

    public TY1(Object obj, int i) {
        this.f3343$t = i;
        this.A00 = obj;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        ReboundHorizontalScrollView reboundHorizontalScrollView;
        int i;
        View viewA0h;
        String str;
        switch (this.f3343$t) {
            case 0:
                TCX tcx = (TCX) this.A00;
                WeakReference weakReference = tcx.A01;
                if (weakReference == null || (viewA0h = AbstractC36435HSq.A0h(weakReference)) == null) {
                    return;
                }
                if (viewA0h.getMeasuredHeight() != tcx.A00) {
                    viewA0h.requestLayout();
                }
                tcx.A00 = viewA0h.getMeasuredHeight();
                return;
            case 1:
                WeakReference weakReference2 = TH3.A0a;
                return;
            case 2:
                SKM skm = (SKM) this.A00;
                if (skm.A07.getHeight() < skm.A00) {
                    SKM skm2 = skm.A0G.A00.A00;
                    ViewGroup viewGroup = skm2.A05;
                    i = 8;
                    if (viewGroup != null) {
                        viewGroup.setVisibility(8);
                    }
                    FbTextView fbTextView = skm2.A0I;
                    if (fbTextView != null) {
                        fbTextView.setVisibility(8);
                    }
                    skm2.A02.removeCallbacksAndMessages(null);
                    skm.A08.animate().alpha(0.2f);
                    reboundHorizontalScrollView = skm.A0F;
                } else {
                    skm.A08.animate().alpha(1.0f);
                    reboundHorizontalScrollView = skm.A0F;
                    i = 0;
                }
                reboundHorizontalScrollView.setVisibility(i);
                skm.A04.setVisibility(i);
                return;
            case 3:
                C57336Sla c57336Sla = (C57336Sla) this.A00;
                AbstractC93744aC.A17(c57336Sla.A04.getContext());
                c57336Sla.A01();
                return;
            case 4:
                NavigationBar navigationBar = (NavigationBar) this.A00;
                navigationBar.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                LinearLayout linearLayout = navigationBar.A07;
                str = "navbarCenterContainer";
                if (linearLayout != null) {
                    if (linearLayout.getMeasuredWidth() != navigationBar.A00) {
                        NavigationBar.A01(navigationBar);
                        navigationBar.A00 = linearLayout.getMeasuredWidth();
                        return;
                    }
                    return;
                }
                break;
            case 5:
                NavigationBar navigationBar2 = (NavigationBar) this.A00;
                navigationBar2.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                LinearLayout linearLayout2 = navigationBar2.A08;
                str = "navbarLeftContainer";
                if (linearLayout2 != null) {
                    if (linearLayout2.getMeasuredWidth() != navigationBar2.A01) {
                        NavigationBar.A01(navigationBar2);
                        navigationBar2.A01 = linearLayout2.getMeasuredWidth();
                        return;
                    }
                    return;
                }
                break;
            default:
                NavigationBar navigationBar3 = (NavigationBar) this.A00;
                navigationBar3.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                LinearLayout linearLayout3 = navigationBar3.A09;
                str = "navbarRightContainer";
                if (linearLayout3 != null) {
                    if (linearLayout3.getMeasuredWidth() != navigationBar3.A02) {
                        NavigationBar.A01(navigationBar3);
                        navigationBar3.A02 = linearLayout3.getMeasuredWidth();
                        return;
                    }
                    return;
                }
                break;
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
