package p000X;

import android.app.Dialog;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import com.facebook.fbui.widget.glyph.GlyphButton;
import com.facebook.orca.R;

/* renamed from: X.HhI, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class DialogC37023HhI extends Dialog {
    public View A00;

    private final void A00() {
        Handler handlerA09 = AnonymousClass001.A09();
        RunnableC42900KQe runnableC42900KQe = new RunnableC42900KQe(this);
        int iA00 = JCN.A00(C0RG.A0u);
        handlerA09.postDelayed(runnableC42900KQe, iA00 + 50);
        View view = this.A00;
        if (view != null) {
            ViewPropertyAnimator interpolator = view.animate().setInterpolator(EnumC39907Iwq.A03.value);
            View view2 = this.A00;
            C24750yX.A0F(view2);
            interpolator.translationY(AbstractC36435HSq.A05(view2)).setDuration(iA00);
        }
    }

    public final void A02(Context context, View view, String str, boolean z, boolean z2) {
        C24750yX.A0G(str, 0);
        if (this.A00 != null) {
            AbstractC93754aD.A13(context);
            View view2 = this.A00;
            if (view2 != null) {
                View viewA0M = AbstractC36436HSr.A0M(view2, R.id._name_removed__res_0x7f0b006f);
                viewA0M.setImportantForAccessibility(2);
                AbstractC165607oQ.A1E(getContext(), viewA0M, R.string._name_removed__res_0x7f140000);
                viewA0M.setVisibility(AbstractC36437HSs.A04(z ? 1 : 0));
                View view3 = this.A00;
                C24750yX.A0F(view3);
                TextView textViewA0C = ECI.A0C(view3, R.id._name_removed__res_0x7f0b0071);
                new Bundle();
                new C47661Mm7();
                textViewA0C.setFocusable(true);
                textViewA0C.setAccessibilityHeading(true);
                if (z2) {
                    View view4 = this.A00;
                    C24750yX.A0F(view4);
                    AbstractC36436HSr.A0M(view4, R.id._name_removed__res_0x7f0b006d).setVisibility(8);
                    textViewA0C.setVisibility(8);
                } else {
                    textViewA0C.setText(str);
                    View view5 = this.A00;
                    C24750yX.A0F(view5);
                    View viewA0M2 = AbstractC36436HSr.A0M(view5, R.id._name_removed__res_0x7f0b0070);
                    viewA0M2.setFocusable(true);
                    viewA0M2.setContentDescription(textViewA0C.getText());
                }
            }
            View view6 = this.A00;
            if (view6 != null) {
                view6.setBackgroundTintList(ColorStateList.valueOf(AbstractC22353AkE.A03(context, EnumC41571rt.A0G)));
                View view7 = this.A00;
                C24750yX.A0F(view7);
                ((GlyphButton) AbstractC165617oR.A0B(view7, R.id._name_removed__res_0x7f0b006f)).A02(new C41601rw(context, null).A00(EnumC41571rt.A01));
                View view8 = this.A00;
                C24750yX.A0F(view8);
                AbstractC165617oR.A11(AbstractC36436HSr.A0M(view8, R.id._name_removed__res_0x7f0b006e), new C41601rw(context, null).A00(z2 ? EnumC41571rt.A0H : EnumC41571rt.A1m));
                if (!z2) {
                    View view9 = this.A00;
                    C24750yX.A0F(view9);
                    ECI.A0C(view9, R.id._name_removed__res_0x7f0b0071).setTextColor(new C41601rw(context, null).A00(EnumC41571rt.A1X));
                    View view10 = this.A00;
                    C24750yX.A0F(view10);
                    AbstractC165617oR.A11(AbstractC36436HSr.A0M(view10, R.id._name_removed__res_0x7f0b006d), new C41601rw(context, null).A00(EnumC41571rt.A0f));
                }
            }
            View view11 = this.A00;
            C24750yX.A0F(view11);
            ((ViewGroup) AbstractC165617oR.A0B(view11, R.id._name_removed__res_0x7f0b0072)).addView(view);
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        A00();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (isShowing()) {
            super.dismiss();
        }
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        A00();
    }

    @Override // android.app.Dialog
    public void setContentView(int i) {
        super.setContentView(i);
        this.A00 = findViewById(R.id._name_removed__res_0x7f0b0072);
    }

    @Override // android.app.Dialog
    public void show() throws Resources.NotFoundException {
        super.show();
        Context context = getContext();
        C24750yX.A0C(context);
        if (this.A00 != null) {
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, R.anim._name_removed__res_0x7f010093);
            animationLoadAnimation.setInterpolator(EnumC39907Iwq.A02.value);
            animationLoadAnimation.setDuration(JCN.A00(C0RG.A0j));
            View view = this.A00;
            C24750yX.A0F(view);
            view.startAnimation(animationLoadAnimation);
        }
    }
}
