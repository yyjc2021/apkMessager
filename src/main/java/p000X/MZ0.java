package p000X;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.orca.R$dimen.C01882;

/* loaded from: classes9.dex */
public final class MZ0 {
    public C41953JsN A00;
    public OZQ A01;
    public InterfaceC50550OYb A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;

    public void A00(ViewOnTouchListenerC45174LUs viewOnTouchListenerC45174LUs) {
        int dimensionPixelSize = viewOnTouchListenerC45174LUs.A03 ? viewOnTouchListenerC45174LUs.A00.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19006f) : 0;
        LVK lvkBKL = this.A02.BKL();
        if (lvkBKL != null) {
            ViewGroup.MarginLayoutParams marginLayoutParamsA0i = AbstractC36435HSq.A0i(lvkBKL.A05());
            marginLayoutParamsA0i.bottomMargin = dimensionPixelSize;
            lvkBKL.A05().setLayoutParams(marginLayoutParamsA0i);
        }
        viewOnTouchListenerC45174LUs.A01.setVisibility(0);
    }

    public void A01(ViewOnTouchListenerC45174LUs viewOnTouchListenerC45174LUs, Integer num) throws Resources.NotFoundException {
        Animator.AnimatorListener c42045JuW;
        LVK lvkBKL = this.A02.BKL();
        if (lvkBKL != null) {
            int dimensionPixelSize = viewOnTouchListenerC45174LUs.A00.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19006f);
            boolean zA1W = C18O.A1W(num, C0RG.A00);
            if (viewOnTouchListenerC45174LUs.A01.getVisibility() == 0) {
                C41953JsN c41953JsN = this.A00;
                View view = viewOnTouchListenerC45174LUs.A01;
                C24750yX.A0G(view, 2);
                M1G m1gA05 = lvkBKL.A05();
                ViewGroup.LayoutParams layoutParams = m1gA05.getLayoutParams();
                C24750yX.A0K(layoutParams, AbstractC93724aA.A00(0));
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                int i = zA1W ? dimensionPixelSize : 0;
                if (view.getHeight() != i) {
                    ValueAnimator valueAnimatorA00 = C41953JsN.A00(view, c41953JsN, i);
                    if (zA1W) {
                        if (valueAnimatorA00 != null) {
                            c42045JuW = new C42048JuZ(view, m1gA05, marginLayoutParams, c41953JsN, i);
                            valueAnimatorA00.addListener(c42045JuW);
                            C0ID.A00(valueAnimatorA00);
                        }
                    } else if (valueAnimatorA00 != null) {
                        c42045JuW = new C42045JuW(m1gA05, marginLayoutParams, c41953JsN, i);
                        valueAnimatorA00.addListener(c42045JuW);
                        C0ID.A00(valueAnimatorA00);
                    }
                }
            }
            viewOnTouchListenerC45174LUs.A03 = zA1W;
        }
    }
}
