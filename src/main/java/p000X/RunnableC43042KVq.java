package p000X;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.meta.foa.widgets.AnimatableView;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.KVq */
/* loaded from: classes8.dex */
public final class RunnableC43042KVq implements Runnable {
    public static final String __redex_internal_original_name = "CdsScreenNativeLoadingViewHandler$showLoadingView$1";
    public final /* synthetic */ FrameLayout A00;
    public final /* synthetic */ JSS A01;
    public final /* synthetic */ boolean A02;

    @NeverInline
    public RunnableC43042KVq(FrameLayout frameLayout, JSS jss, boolean z) {
        this.A01 = jss;
        this.A00 = frameLayout;
        this.A02 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        JSS jss = this.A01;
        FrameLayout frameLayout = this.A00;
        boolean z = this.A02;
        Context context = jss.A00;
        boolean zA00 = JGK.A00(context);
        Interpolator interpolator = C36974HgO.A09;
        int iA02 = HY6.A02(S2E.A2N, zA00);
        Integer num = C0RG.A0X;
        C36974HgO c36974HgO = new C36974HgO(context, iA02, (int) AbstractC36836He5.A00(context, AbstractC36439HSu.A0N(num).DAz(num)));
        AnimatableView animatableView = new AnimatableView(context);
        animatableView.A01(c36974HgO);
        FrameLayout frameLayoutA08 = jss.A02;
        if (frameLayoutA08 == null) {
            frameLayoutA08 = AbstractC22352AkD.A08(context);
            jss.A02 = frameLayoutA08;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        Integer num2 = C0RG.A0Y;
        C36995Hgk c36995HgkACB = AbstractC36439HSu.A0N(num2).ACB(num2);
        GradientDrawable gradientDrawableA0c = AbstractC36435HSq.A0c();
        Context context2 = jss.A00;
        gradientDrawableA0c.setCornerRadius(AbstractC36836He5.A00(context2, AbstractC36439HSu.A0N(num2).AIi(num2)));
        gradientDrawableA0c.setStroke((int) c36995HgkACB.A00, HY6.A02((S2E) c36995HgkACB.A01, zA00));
        gradientDrawableA0c.setColor(HY6.A02(S2E.A2P, zA00));
        Integer num3 = C0RG.A1O;
        C2I2 c2i2DGG = AbstractC36439HSu.A0N(num3).DGG(num3);
        Button button = new Button(context2);
        button.setBackgroundDrawable(gradientDrawableA0c);
        button.setText(2132021593);
        float f = c2i2DGG.A00;
        button.setTextSize(f);
        button.setLineSpacing(0.0f, AbstractC36836He5.A01(context2, button, c2i2DGG, S2E.A2Z, zA00));
        AbstractC36439HSu.A10(context2, button, c2i2DGG, f);
        button.setOnClickListener(new A7n(0, jss, z));
        LinearLayout linearLayoutA02 = AbstractC36836He5.A02(context, button);
        frameLayoutA08.addView(animatableView, layoutParams);
        frameLayoutA08.addView(linearLayoutA02);
        ViewGroup viewGroupA0j = AbstractC36435HSq.A0j(frameLayoutA08);
        if (viewGroupA0j != null) {
            viewGroupA0j.removeView(frameLayoutA08);
        }
        frameLayout.addView(frameLayoutA08);
        animatableView.A00();
    }
}
