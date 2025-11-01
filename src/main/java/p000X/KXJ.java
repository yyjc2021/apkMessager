package p000X;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$drawable.C01903;

/* loaded from: classes8.dex */
public final class KXJ implements Runnable {
    public static final String __redex_internal_original_name = "CdsScreenErrorViewHandler$showErrorView$1";
    public final /* synthetic */ FrameLayout A00;
    public final /* synthetic */ C36859HeU A01;
    public final /* synthetic */ boolean A02;
    public final /* synthetic */ boolean A03;

    public KXJ(FrameLayout frameLayout, C36859HeU c36859HeU, boolean z, boolean z2) {
        this.A01 = c36859HeU;
        this.A00 = frameLayout;
        this.A02 = z;
        this.A03 = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FrameLayout frameLayout;
        ViewParent parent;
        FrameLayout frameLayout2;
        FrameLayout frameLayout3;
        C36859HeU c36859HeU = this.A01;
        FrameLayout frameLayout4 = this.A00;
        boolean z = this.A02;
        boolean z2 = this.A03;
        FrameLayout frameLayout5 = c36859HeU.A00;
        if (frameLayout5 == null) {
            c36859HeU.A00 = AbstractC22352AkD.A08(c36859HeU.A01);
        } else if (frameLayout5.getParent() != null && (frameLayout = c36859HeU.A00) != null) {
            AbstractC36439HSu.A1B(frameLayout);
            frameLayout.removeAllViews();
        }
        boolean zBWL = c36859HeU.A05.BWL();
        Integer num = C0RG.A0P;
        float fDBZ = AbstractC36439HSu.A0N(num).DBZ(num);
        Context context = c36859HeU.A01;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        Context contextA0B = AbstractC93734aB.A0B(linearLayout);
        linearLayout.setPadding((int) AbstractC36836He5.A00(contextA0B, fDBZ), 0, (int) AbstractC36836He5.A00(contextA0B, fDBZ), 0);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -2, 17));
        ImageView imageView = new ImageView(context);
        Context context2 = imageView.getContext();
        imageView.setImageDrawable(AbstractC37094HiR.A05(null, context2.getResources(), C01903.xmds_icon_plus__vector_exclamation_circle_blue));
        Integer num2 = C0RG.A0t;
        imageView.setPadding(0, 0, 0, (int) AbstractC36836He5.A00(context2, AbstractC36439HSu.A0N(num2).DBZ(num2)));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 1;
        imageView.setLayoutParams(layoutParams);
        linearLayout.addView(imageView);
        Integer num3 = C0RG.A0N;
        C2I2 c2i2DGG = AbstractC36439HSu.A0N(num3).DGG(num3);
        TextView textView = new TextView(context);
        textView.setText(R.string._name_removed__res_0x7f1400ae);
        textView.setGravity(17);
        textView.setMaxLines(3);
        S2E s2e = S2E.A2G;
        textView.setTextColor(HY6.A02(s2e, zBWL));
        float f = c2i2DGG.A00;
        textView.setTextSize(f);
        textView.setLineSpacing(0.0f, HY6.A00(c2i2DGG.A02));
        Context contextA0B2 = AbstractC93734aB.A0B(textView);
        AbstractC36439HSu.A10(contextA0B2, textView, c2i2DGG, f);
        HY0.A00();
        String str = ((EnumC36999Hgo) c2i2DGG.A04).value;
        C24750yX.A0G(str, 1);
        textView.setTypeface(AbstractC41133Jci.A00(str, 1));
        Integer num4 = C0RG.A0p;
        textView.setPadding(0, 0, 0, (int) AbstractC36836He5.A00(contextA0B2, AbstractC36439HSu.A0N(num4).DBZ(num4)));
        AbstractC36437HSs.A1J(textView, -1, -2);
        linearLayout.addView(textView);
        Integer num5 = C0RG.A00;
        C2I2 c2i2DGG2 = AbstractC36439HSu.A0N(num5).DGG(num5);
        TextView textView2 = new TextView(context);
        textView2.setText(R.string._name_removed__res_0x7f1400ac);
        textView2.setGravity(17);
        textView2.setMaxLines(7);
        textView2.setTextColor(HY6.A02(s2e, zBWL));
        float f2 = c2i2DGG2.A00;
        textView2.setTextSize(f2);
        textView2.setLineSpacing(0.0f, HY6.A00(c2i2DGG2.A02));
        AbstractC36439HSu.A10(AbstractC93734aB.A0B(textView2), textView2, c2i2DGG2, f2);
        HY0.A00();
        String str2 = ((EnumC36999Hgo) c2i2DGG2.A04).value;
        C24750yX.A0G(str2, 1);
        textView2.setTypeface(AbstractC41133Jci.A00(str2, 0));
        AbstractC36437HSs.A1J(textView2, -1, -2);
        linearLayout.addView(textView2);
        if (z && (frameLayout3 = c36859HeU.A00) != null) {
            ImageView imageView2 = new ImageView(context);
            imageView2.setImageResource(C01892.company_layer_icons_close_outline_24);
            imageView2.setColorFilter(HY6.A02(S2E.A2C, zBWL));
            K09.A01(imageView2, c36859HeU, 5);
            AbstractC165607oQ.A1E(context, imageView2, android.R.string.cancel);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) AbstractC36836He5.A00(context, 24.0f), (int) AbstractC36836He5.A00(context, 24.0f));
            layoutParams2.setMargins((int) AbstractC36836He5.A00(context, 20.0f), (int) AbstractC36836He5.A00(context, 30.0f), 0, 0);
            layoutParams2.gravity = 51;
            frameLayout3.addView(imageView2, layoutParams2);
        }
        FrameLayout frameLayout6 = c36859HeU.A00;
        if (frameLayout6 != null) {
            frameLayout6.addView(linearLayout);
        }
        if (z2 && (frameLayout2 = c36859HeU.A00) != null) {
            C36995Hgk c36995HgkACB = AbstractC36439HSu.A0N(num5).ACB(num5);
            GradientDrawable gradientDrawableA0c = AbstractC36435HSq.A0c();
            Integer num6 = C0RG.A0Y;
            gradientDrawableA0c.setCornerRadius(AbstractC36836He5.A00(context, AbstractC36439HSu.A0N(num6).AIi(num6)));
            gradientDrawableA0c.setColor(HY6.A02(S2E.A1u, zBWL));
            gradientDrawableA0c.setStroke((int) c36995HgkACB.A00, HY6.A02((S2E) c36995HgkACB.A01, zBWL));
            Integer num7 = C0RG.A1O;
            C2I2 c2i2DGG3 = AbstractC36439HSu.A0N(num7).DGG(num7);
            Button button = new Button(context);
            button.setBackground(gradientDrawableA0c);
            button.setText(R.string._name_removed__res_0x7f1400ad);
            float f3 = c2i2DGG3.A00;
            button.setTextSize(f3);
            button.setLineSpacing(0.0f, AbstractC36836He5.A01(context, button, c2i2DGG3, S2E.A21, zBWL));
            HY0.A00();
            String strName = ((EnumC36999Hgo) c2i2DGG3.A04).name();
            C24750yX.A0G(strName, 1);
            button.setTypeface(AbstractC41133Jci.A00(strName, 0));
            AbstractC36439HSu.A10(context, button, c2i2DGG3, f3);
            Integer num8 = C0RG.A05;
            int iDBZ = (int) AbstractC36439HSu.A0N(num8).DBZ(num8);
            button.setPadding(iDBZ, 0, iDBZ, 0);
            K09.A01(button, c36859HeU, 6);
            LinearLayout linearLayout2 = new LinearLayout(context);
            linearLayout2.setGravity(80);
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams3.setMargins((int) AbstractC36836He5.A00(context, 20.0f), 0, (int) AbstractC36836He5.A00(context, 20.0f), (int) AbstractC36836He5.A00(context, 20.0f));
            layoutParams3.weight = 1.0f;
            linearLayout2.addView(button, layoutParams3);
            frameLayout2.addView(linearLayout2);
        }
        FrameLayout frameLayout7 = c36859HeU.A00;
        if (frameLayout7 != null && (parent = frameLayout7.getParent()) != null) {
            ((ViewGroup) parent).removeView(c36859HeU.A00);
        }
        frameLayout4.addView(c36859HeU.A00);
    }
}
