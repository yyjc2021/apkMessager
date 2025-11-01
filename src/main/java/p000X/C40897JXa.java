package p000X;

import android.content.Context;
import android.graphics.drawable.Animatable;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import com.facebook.orca.R$color.C01872;
import com.meta.foa.widgets.AnimatableView;

/* renamed from: X.JXa, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40897JXa {
    public View A00;

    public final void A00(Context context, Window window, boolean z) {
        if (window.getDecorView() == null || this.A00 != null) {
            return;
        }
        View decorView = window.getDecorView();
        C24750yX.A0K(decorView, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) decorView;
        boolean zA03 = AbstractC41929Jru.A03(context);
        if (z) {
            C24750yX.A0G(viewGroup, 0);
            AbstractC36436HSr.A0L(0, viewGroup).setAlpha(zA03 ? 0.4f : 0.3f);
        }
        window.addFlags(16);
        this.A00 = new AnimatableView(context);
        int i = C01872._name_removed__res_0x7f1800a2;
        if (zA03) {
            i = C01872._name_removed__res_0x7f180003;
        }
        int color = context.getColor(i);
        Interpolator interpolator = C36974HgO.A09;
        C36974HgO c36974HgO = new C36974HgO(context, color, (int) AbstractC36836He5.A00(context, 38.0f));
        View view = this.A00;
        C24750yX.A0K(view, "null cannot be cast to non-null type com.meta.foa.widgets.AnimatableView");
        ((AnimatableView) view).A01(c36974HgO);
        View view2 = this.A00;
        C24750yX.A0K(view2, "null cannot be cast to non-null type com.meta.foa.widgets.AnimatableView");
        ((AnimatableView) view2).A00();
        FrameLayout.LayoutParams layoutParamsA0a = AbstractC36437HSs.A0a();
        layoutParamsA0a.gravity = 17;
        viewGroup.addView(this.A00, layoutParamsA0a);
    }

    public final void A01(Window window) {
        window.clearFlags(16);
        View decorView = window.getDecorView();
        C24750yX.A0K(decorView, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) decorView;
        View view = this.A00;
        if (view != null) {
            AnimatableView animatableView = (AnimatableView) view;
            Animatable animatable = animatableView.A00;
            if (animatable != null) {
                animatable.stop();
            }
            animatableView.A01 = false;
            viewGroup.removeView(this.A00);
            AbstractC36436HSr.A0L(0, viewGroup).setAlpha(1.0f);
        }
        this.A00 = null;
    }
}
