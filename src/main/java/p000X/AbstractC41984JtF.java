package p000X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.StateSet;
import android.util.TypedValue;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ProgressBar;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.JtF */
/* loaded from: classes8.dex */
public abstract class AbstractC41984JtF {
    public static final float A00(Context context, int i) {
        TypedValue typedValueA0g = AbstractC36435HSq.A0g();
        context.getTheme().resolveAttribute(i, typedValueA0g, true);
        return typedValueA0g.resourceId == 0 ? TypedValue.complexToDimension(typedValueA0g.data, C18O.A08(context)) : context.getResources().getDimensionPixelSize(typedValueA0g.resourceId);
    }

    public static final int A01(Context context, int i) {
        C24750yX.A0G(context, 0);
        TypedValue typedValueA0g = AbstractC36435HSq.A0g();
        context.getTheme().resolveAttribute(i, typedValueA0g, true);
        int i2 = typedValueA0g.resourceId;
        return i2 == 0 ? typedValueA0g.data : context.getColor(i2);
    }

    public static final int A02(Context context, int i, int i2) {
        TypedValue typedValueA0g = AbstractC36435HSq.A0g();
        if (!context.getTheme().resolveAttribute(i, typedValueA0g, true)) {
            return context.getColor(i2);
        }
        int i3 = typedValueA0g.resourceId;
        return i3 == 0 ? typedValueA0g.data : context.getColor(i3);
    }

    public static final void A03(Context context, ProgressBar progressBar, int i) {
        C24750yX.A0G(progressBar, 1);
        progressBar.getIndeterminateDrawable().setColorFilter(A01(context, i), PorterDuff.Mode.SRC_IN);
    }

    public static final void A04(Button button) {
        C24750yX.A0G(button, 0);
        button.setElevation(0.0f);
        button.setStateListAnimator(null);
        Context context = button.getContext();
        int iA0J = AbstractC36435HSq.A0J(context.getResources(), C01882._name_removed__res_0x7f19001b);
        button.setPadding(iA0J, 0, iA0J, 0);
        button.setAllCaps(false);
        button.setTextSize(17.0f);
        button.setTextColor(A02(context, R.attr._name_removed__res_0x7f040b73, C01872._name_removed__res_0x7f180003));
        int iA02 = A02(context, R.attr._name_removed__res_0x7f040b91, C01872._name_removed__res_0x7f180385);
        TypedValue typedValueA0g = AbstractC36435HSq.A0g();
        float fComplexToDimensionPixelSize = context.getTheme().resolveAttribute(R.attr._name_removed__res_0x7f040b93, typedValueA0g, true) ? typedValueA0g.resourceId == 0 ? TypedValue.complexToDimensionPixelSize(typedValueA0g.data, C18O.A08(context)) : context.getResources().getDimensionPixelSize(typedValueA0g.resourceId) : AbstractC36437HSs.A09(context, C01882._name_removed__res_0x7f190004);
        int iA022 = A02(context, R.attr._name_removed__res_0x7f040b75, C01872._name_removed__res_0x7f180386);
        Drawable drawableA00 = JFH.A00(fComplexToDimensionPixelSize, fComplexToDimensionPixelSize, fComplexToDimensionPixelSize, fComplexToDimensionPixelSize, iA02);
        if (iA02 != iA022) {
            drawableA00 = new RippleDrawable(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{iA022}), drawableA00, JFH.A00(fComplexToDimensionPixelSize, fComplexToDimensionPixelSize, fComplexToDimensionPixelSize, fComplexToDimensionPixelSize, context.getColor(C01872._name_removed__res_0x7f180025)));
        }
        button.setBackground(drawableA00);
        ViewGroup.LayoutParams layoutParams = button.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = AbstractC36435HSq.A0J(context.getResources(), C01882._name_removed__res_0x7f19001a);
            button.requestLayout();
        }
    }
}
