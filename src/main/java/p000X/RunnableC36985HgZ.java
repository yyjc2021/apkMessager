package p000X;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Interpolator;
import android.widget.Button;
import android.widget.FrameLayout;
import com.facebook.orca.R;
import com.meta.foa.widgets.AnimatableView;

/* renamed from: X.HgZ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC36985HgZ implements Runnable {
    public static final String __redex_internal_original_name = "CdsScreenLoadingViewHandler$showLoadingView$1";
    public final /* synthetic */ FrameLayout A00;
    public final /* synthetic */ C36858HeT A01;

    public RunnableC36985HgZ(FrameLayout frameLayout, C36858HeT c36858HeT) {
        this.A01 = c36858HeT;
        this.A00 = frameLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C36858HeT c36858HeT = this.A01;
        FrameLayout frameLayout = this.A00;
        FrameLayout frameLayout2 = c36858HeT.A00;
        if (frameLayout2 != null) {
            ViewParent parent = frameLayout2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(frameLayout2);
                frameLayout2.removeAllViews();
            }
        }
        boolean zBWL = c36858HeT.A04.BWL();
        Interpolator interpolator = C36974HgO.A09;
        Context context = c36858HeT.A01;
        int iA02 = HY6.A02(S2E.A2N, zBWL);
        Integer num = C0RG.A0X;
        C36974HgO c36974HgO = new C36974HgO(context, iA02, (int) AbstractC36836He5.A00(context, AbstractC36439HSu.A0N(num).DAz(num)));
        AnimatableView animatableView = new AnimatableView(context);
        animatableView.A01(c36974HgO);
        FrameLayout frameLayoutA08 = c36858HeT.A00;
        if (frameLayoutA08 == null) {
            frameLayoutA08 = AbstractC22352AkD.A08(context);
            c36858HeT.A00 = frameLayoutA08;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        if (!c36858HeT.A05) {
            Integer num2 = C0RG.A0Y;
            C36995Hgk c36995HgkACB = AbstractC36439HSu.A0N(num2).ACB(num2);
            S2E s2e = (S2E) c36995HgkACB.A01;
            float f = c36995HgkACB.A00;
            GradientDrawable gradientDrawableA0c = AbstractC36435HSq.A0c();
            gradientDrawableA0c.setCornerRadius(AbstractC36836He5.A00(context, AbstractC36439HSu.A0N(num2).AIi(num2)));
            gradientDrawableA0c.setStroke((int) f, HY6.A02(s2e, zBWL));
            gradientDrawableA0c.setColor(HY6.A02(S2E.A2P, zBWL));
            Integer num3 = C0RG.A1O;
            C2I2 c2i2DGG = AbstractC36439HSu.A0N(num3).DGG(num3);
            Button button = new Button(context);
            button.setBackgroundDrawable(gradientDrawableA0c);
            button.setText(R.string._name_removed__res_0x7f1400e7);
            float f2 = c2i2DGG.A00;
            button.setTextSize(f2);
            button.setLineSpacing(0.0f, AbstractC36836He5.A01(context, button, c2i2DGG, S2E.A2Z, zBWL));
            HY0.A00();
            String strName = ((EnumC36999Hgo) c2i2DGG.A04).name();
            C24750yX.A0G(strName, 1);
            button.setTypeface(AbstractC41133Jci.A00(strName, 0));
            AbstractC36439HSu.A10(context, button, c2i2DGG, f2);
            K09.A01(button, c36858HeT, 7);
            frameLayoutA08.addView(AbstractC36836He5.A02(context, button));
        }
        frameLayoutA08.addView(animatableView, layoutParams);
        frameLayout.addView(frameLayoutA08);
        animatableView.A00();
    }
}
