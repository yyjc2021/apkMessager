package p000X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.widget.FrameLayout;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

/* loaded from: classes6.dex */
public final class CHa extends AbstractC22836AsU {
    public CHa(C118825ig c118825ig, HTZ htz) {
        super(c118825ig, htz);
    }

    public static final void A05(Context context, SwipeRefreshLayout swipeRefreshLayout) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(AbstractC26671Chf.A00);
        C24750yX.A0C(typedArrayObtainStyledAttributes);
        ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(1);
        if (colorStateList != null) {
            swipeRefreshLayout.A09(colorStateList.getDefaultColor());
        }
        ColorStateList colorStateList2 = typedArrayObtainStyledAttributes.getColorStateList(0);
        if (colorStateList2 != null) {
            swipeRefreshLayout.A0A.setBackgroundColor(colorStateList2.getDefaultColor());
        }
    }

    @Override // p000X.C4E5
    public /* bridge */ /* synthetic */ Object AJp(Context context) {
        C24750yX.A0G(context, 0);
        C23218AzC c23218AzC = new C23218AzC(context, null);
        c23218AzC.addView(new C36590Ha1(context), new FrameLayout.LayoutParams(-1, -1));
        A05(context, c23218AzC);
        return c23218AzC;
    }
}
