package p000X;

import android.view.View;
import android.view.ViewGroup;
import com.facebook.litho.BaseMountingView;
import com.facebook.litho.LithoView;

/* renamed from: X.8pI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC186008pI {
    public static final void A00(View view) {
        C24750yX.A0G(view, 0);
        if (view instanceof LithoView) {
            ((BaseMountingView) view).Bmq();
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                C24750yX.A0F(childAt);
                A00(childAt);
            }
        }
    }
}
