package p000X;

import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;

/* renamed from: X.Jr0 */
/* loaded from: classes8.dex */
public final class C41880Jr0 {
    public int A00;
    public AccelerateDecelerateInterpolator A01;
    public C1Ae A02;
    public C273418w A03;

    public static final void A00(View view, InterfaceC44328Kuo interfaceC44328Kuo) {
        C24750yX.A0G(view, 0);
        AbstractC36436HSr.A18(view);
        view.setAlpha(0.0f);
        view.setVisibility(0);
        AbstractC36438HSt.A0W(view).setListener(new C39075Ifm(view, interfaceC44328Kuo, 0));
    }

    public static final void A01(View view, InterfaceC44328Kuo interfaceC44328Kuo) {
        C24750yX.A0G(view, 0);
        AbstractC36436HSr.A18(view);
        AbstractC165627oS.A0I(view).setListener(new C39075Ifm(view, interfaceC44328Kuo, 1));
    }

    public static final void A02(View view, InterfaceC44328Kuo interfaceC44328Kuo) {
        AbstractC36436HSr.A18(view);
        view.animate().translationY(-AbstractC36435HSq.A05(view)).setListener(new C39075Ifm(view, interfaceC44328Kuo, 4));
    }

    public final void A03(View view, InterfaceC44328Kuo interfaceC44328Kuo, int i) {
        view.setY(-i);
        view.animate().translationY(0.0f).setInterpolator(this.A01).setListener(new C39075Ifm(view, interfaceC44328Kuo, 2));
    }
}
