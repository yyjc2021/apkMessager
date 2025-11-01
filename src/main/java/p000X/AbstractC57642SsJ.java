package p000X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;

/* renamed from: X.SsJ, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57642SsJ {
    public static final void A00(View view, ViewGroup viewGroup) {
        C24750yX.A0G(viewGroup, 1);
        if (view.getParent() != null) {
            ViewParent parent = view.getParent();
            C24750yX.A0K(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) parent).removeView(view);
        }
        viewGroup.addView(view);
    }
}
