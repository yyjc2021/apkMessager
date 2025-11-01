package p000X;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebookpay.widget.navibar.NavigationBar;

/* loaded from: classes11.dex */
public final class U5A extends AbstractC23450v7 {

    /* renamed from: $t */
    public final int f3485$t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U5A(Context context, NavigationBar navigationBar, int i) {
        super(null);
        this.f3485$t = i;
        this.A01 = navigationBar;
        this.A00 = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ce  */
    @Override // p000X.AbstractC23450v7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A01(Object obj, Object obj2) {
        boolean zA1U;
        TextView textView;
        String str;
        SXA sxa;
        NavigationBar navigationBar;
        ImageView imageView;
        Context context;
        switch (this.f3485$t) {
            case 0:
                zA1U = AnonymousClass001.A1U(obj2);
                NavigationBar navigationBar2 = (NavigationBar) this.A01;
                NavigationBar.A02(navigationBar2);
                NavigationBar.A03(navigationBar2);
                textView = navigationBar2.A0B;
                str = "leftTextButton";
                if (textView != null) {
                    textView.setEnabled(zA1U);
                    textView.setTextColor(C95914eP.A04().A01(zA1U ? 5 : 17));
                    return;
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 1:
                zA1U = AnonymousClass001.A1U(obj2);
                NavigationBar navigationBar3 = (NavigationBar) this.A01;
                NavigationBar.A02(navigationBar3);
                NavigationBar.A04(navigationBar3);
                textView = navigationBar3.A0C;
                str = "rightTextButton";
                if (textView != null) {
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 2:
                SXA sxa2 = (SXA) obj2;
                NavigationBar navigationBar4 = (NavigationBar) this.A01;
                NavigationBar.A02(navigationBar4);
                LinearLayout linearLayout = navigationBar4.A07;
                if (linearLayout == null) {
                    str = "navbarCenterContainer";
                } else {
                    linearLayout.getViewTreeObserver().addOnGlobalLayoutListener(navigationBar4.A0G);
                    ImageView imageView2 = navigationBar4.A06;
                    str = "titleIconView";
                    if (imageView2 != null) {
                        Context context2 = navigationBar4.A0E;
                        if (context2 == null) {
                            context2 = (Context) this.A00;
                        }
                        AbstractC57708Sti.A00(context2, imageView2, sxa2);
                        if (navigationBar4.A0c.BMe(NavigationBar.A0g[0]) == null || sxa2 == null) {
                            return;
                        }
                        ViewGroup.LayoutParams layoutParams = imageView2.getLayoutParams();
                        C24750yX.A0K(layoutParams, AbstractC165597oP.A00(9));
                        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                        ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin = ((Context) this.A00).getResources().getDimensionPixelSize(2132344832);
                        layoutParams2.gravity = 16;
                        return;
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 3:
                sxa = (SXA) obj2;
                navigationBar = (NavigationBar) this.A01;
                NavigationBar.A02(navigationBar);
                NavigationBar.A03(navigationBar);
                imageView = navigationBar.A04;
                if (imageView == null) {
                    str = "leftIconButton";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                context = navigationBar.A0E;
                if (context == null) {
                    context = (Context) this.A00;
                }
                AbstractC57708Sti.A00(context, imageView, sxa);
                return;
            default:
                sxa = (SXA) obj2;
                navigationBar = (NavigationBar) this.A01;
                NavigationBar.A02(navigationBar);
                NavigationBar.A04(navigationBar);
                imageView = navigationBar.A05;
                if (imageView == null) {
                    str = "rightIconButton";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                context = navigationBar.A0E;
                if (context == null) {
                }
                AbstractC57708Sti.A00(context, imageView, sxa);
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U5A(Context context, NavigationBar navigationBar, Object obj, int i) {
        super(obj);
        this.f3485$t = i;
        this.A01 = navigationBar;
        this.A00 = context;
    }
}
