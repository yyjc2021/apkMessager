package p000X;

import android.content.res.Resources;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.drawingview.DrawingView;
import com.facebook.payments.transactionhub.views.HubIntroBrandingView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.HcY */
/* loaded from: classes8.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC36744HcY implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: $t */
    public final int f2171$t;
    public final Object A00;

    public ViewTreeObserverOnGlobalLayoutListenerC36744HcY(Object obj, int i) {
        this.f2171$t = i;
        this.A00 = obj;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        ViewTreeObserver viewTreeObserver;
        int iMin;
        View view;
        ViewGroup.LayoutParams layoutParams;
        switch (this.f2171$t) {
            case 0:
                ViewOnKeyListenerC37369Hos viewOnKeyListenerC37369Hos = (ViewOnKeyListenerC37369Hos) this.A00;
                if (viewOnKeyListenerC37369Hos.BbF()) {
                    List list = viewOnKeyListenerC37369Hos.A0I;
                    if (list.size() <= 0 || ((C40183J3x) C18N.A0p(list)).A02.A0D) {
                        return;
                    }
                    View view2 = viewOnKeyListenerC37369Hos.A0C;
                    if (view2 == null || !view2.isShown()) {
                        viewOnKeyListenerC37369Hos.dismiss();
                        return;
                    }
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((C40183J3x) it.next()).A02.D9M();
                    }
                    return;
                }
                return;
            case 1:
                ViewOnKeyListenerC37370Hot viewOnKeyListenerC37370Hot = (ViewOnKeyListenerC37370Hot) this.A00;
                if (viewOnKeyListenerC37370Hot.BbF()) {
                    C37390HpS c37390HpS = viewOnKeyListenerC37370Hot.A0E;
                    if (c37390HpS.A0D) {
                        return;
                    }
                    View view3 = viewOnKeyListenerC37370Hot.A08;
                    if (view3 == null || !view3.isShown()) {
                        viewOnKeyListenerC37370Hot.dismiss();
                        return;
                    } else {
                        c37390HpS.D9M();
                        return;
                    }
                }
                return;
            case 2:
                C37347HoQ c37347HoQ = (C37347HoQ) this.A00;
                L01.A00(c37347HoQ.A05, c37347HoQ);
                viewTreeObserver = c37347HoQ.getViewTreeObserver();
                if (viewTreeObserver == null) {
                    return;
                }
                break;
            case 3:
                C37389HpR c37389HpR = (C37389HpR) this.A00;
                C37347HoQ c37347HoQ2 = c37389HpR.A04;
                if (!c37347HoQ2.isAttachedToWindow() || !c37347HoQ2.getGlobalVisibleRect(c37389HpR.A03)) {
                    c37389HpR.dismiss();
                    return;
                } else {
                    c37389HpR.A02();
                    super/*X.K24*/.D9M();
                    return;
                }
            case 4:
                DrawingView drawingView = (DrawingView) this.A00;
                DrawingView.A03(drawingView);
                viewTreeObserver = drawingView.getViewTreeObserver();
                break;
            case 5:
                FJ0 fj0 = (FJ0) this.A00;
                View view4 = fj0.mView;
                if (view4 != null) {
                    ViewGroup.LayoutParams layoutParams2 = AbstractC36438HSt.A0S(view4).getLayoutParams();
                    C24750yX.A0K(layoutParams2, C18M.A00(1919));
                    CoordinatorLayout.Behavior behavior = ((C43461va) layoutParams2).A0A;
                    if (behavior == null || !(behavior instanceof BottomSheetBehavior)) {
                        return;
                    }
                    BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) behavior;
                    View rootView = view4.getRootView();
                    C24750yX.A0F(rootView);
                    Resources resources = rootView.getResources();
                    int i = resources.getDisplayMetrics().heightPixels;
                    int iA07 = fj0.A02 == null ? 0 : AbstractC36435HSq.A07(AbstractC165617oR.A00(resources, (r6.A01 * 56) + (r6.A00 * 16) + 12 + 56));
                    int iA072 = AbstractC36435HSq.A07(AbstractC165617oR.A00(resources, 12.0f));
                    if (AbstractC36435HSq.A0I(resources) != 2) {
                        C34009Fzz c34009Fzz = fj0.A03;
                        if (c34009Fzz != null) {
                            FbUserSession fbUserSession = fj0.A00;
                            if (fbUserSession != null) {
                                iMin = (int) (i * (((C469524r) C273418w.A0D(c34009Fzz.A01)).A03(fbUserSession) ? 0.75d : 0.5d));
                            }
                            C24750yX.A0O("fbUserSession");
                            throw C0RU.createAndThrow();
                        }
                        C24750yX.A0O("profileSwitcherUtils");
                        throw C0RU.createAndThrow();
                    }
                    iMin = i - AbstractC36435HSq.A07(AbstractC165617oR.A00(resources, 30.0f));
                    if (iA07 <= 0 || iA07 > iMin) {
                        C34009Fzz c34009Fzz2 = fj0.A03;
                        if (c34009Fzz2 != null) {
                            FbUserSession fbUserSession2 = fj0.A00;
                            if (fbUserSession2 != null) {
                                if (((C469524r) C273418w.A0D(c34009Fzz2.A01)).A03(fbUserSession2)) {
                                    iMin = Math.min(iA07, iMin);
                                }
                                bottomSheetBehavior.A0D(iMin, false);
                            }
                            C24750yX.A0O("fbUserSession");
                            throw C0RU.createAndThrow();
                        }
                        C24750yX.A0O("profileSwitcherUtils");
                        throw C0RU.createAndThrow();
                    }
                    bottomSheetBehavior.A0D(iA07, false);
                    F4O f4o = fj0.A02;
                    if (f4o == null || (view = f4o.mView) == null || (layoutParams = view.getLayoutParams()) == null) {
                        return;
                    }
                    layoutParams.height = (bottomSheetBehavior.A0V ? -1 : bottomSheetBehavior.A0E) - iA072;
                    view.setLayoutParams(layoutParams);
                    return;
                }
                return;
            case 6:
                HubIntroBrandingView hubIntroBrandingView = (HubIntroBrandingView) this.A00;
                hubIntroBrandingView.A01.setVisibility(hubIntroBrandingView.A00.getMeasuredHeight() - hubIntroBrandingView.A00.getChildAt(0).getHeight() >= 0 ? 8 : 0);
                return;
            default:
                Handler handler = AbstractC41920Jrl.A0H;
                return;
        }
        viewTreeObserver.removeOnGlobalLayoutListener(this);
    }
}
