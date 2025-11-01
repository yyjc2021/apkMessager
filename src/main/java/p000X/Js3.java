package p000X;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.facebook.orca.R;

/* loaded from: classes8.dex */
public abstract class Js3 {
    public static final int A00(Context context, int i) {
        TypedValue typedValueA0g = AbstractC36435HSq.A0g();
        if (context.getTheme().resolveAttribute(R.attr._name_removed__res_0x7f040ba2, typedValueA0g, true)) {
            int i2 = typedValueA0g.type;
            if (i2 >= 28 && i2 <= 31) {
                return typedValueA0g.data;
            }
            i = typedValueA0g.resourceId;
        }
        return context.getColor(i);
    }

    public static final void A01(Activity activity, int i, int i2) {
        ViewGroup viewGroup;
        if (!A03(activity) || (viewGroup = (ViewGroup) ECF.A0B(activity)) == null) {
            return;
        }
        viewGroup.setClipToPadding(false);
        C03G c03gA0x = AbstractC22352AkD.A0x();
        View view = new View(activity);
        c03gA0x.element = view;
        AbstractC36436HSr.A17(view);
        AbstractC165617oR.A11((View) c03gA0x.element, i);
        A02((View) c03gA0x.element, 0, false);
        ((View) c03gA0x.element).bringToFront();
        viewGroup.addView((View) c03gA0x.element);
        C03G c03gA0x2 = AbstractC22352AkD.A0x();
        View view2 = new View(activity);
        c03gA0x2.element = view2;
        AbstractC36436HSr.A17(view2);
        AbstractC165617oR.A11((View) c03gA0x2.element, i2);
        A02((View) c03gA0x2.element, 0, true);
        ((View) c03gA0x2.element).bringToFront();
        viewGroup.addView((View) c03gA0x2.element);
        viewGroup.setOnApplyWindowInsetsListener(new ViewOnApplyWindowInsetsListenerC42187Jz6(viewGroup, new JS0(viewGroup, c03gA0x, c03gA0x2)));
        viewGroup.requestApplyInsets();
    }

    public static final void A02(View view, int i, boolean z) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, i);
        if (z) {
            layoutParams.gravity = 80;
            layoutParams.setMargins(0, 0, 0, -i);
        } else {
            layoutParams.setMargins(0, -i, 0, 0);
        }
        view.setLayoutParams(layoutParams);
    }

    public static final boolean A03(Context context) {
        return Build.VERSION.SDK_INT >= 35 && context.getApplicationInfo().targetSdkVersion >= 35;
    }
}
