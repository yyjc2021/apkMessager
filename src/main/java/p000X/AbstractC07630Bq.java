package p000X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;

/* renamed from: X.0Bq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC07630Bq {
    public static final C07600Bn A00 = new C07600Bn();

    public static final void A00(View view, ViewGroup viewGroup, Integer num) {
        ViewGroup viewGroup2;
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            ViewParent parent = view.getParent();
            if (!(parent instanceof ViewGroup) || (viewGroup2 = (ViewGroup) parent) == null) {
                return;
            }
            viewGroup2.removeView(view);
            return;
        }
        if (iIntValue != 1) {
            view.setVisibility(iIntValue != 2 ? 4 : 8);
            return;
        }
        ViewParent parent2 = view.getParent();
        if (!(parent2 instanceof ViewGroup) || parent2 == null) {
            viewGroup.addView(view);
        }
        view.setVisibility(0);
    }
}
