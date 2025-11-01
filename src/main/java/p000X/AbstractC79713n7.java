package p000X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.google.common.base.Preconditions;

/* renamed from: X.3n7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC79713n7 {
    public static void A00(View view, View view2) {
        ViewParent parent = view.getParent();
        if (parent == null) {
            Preconditions.checkNotNull(parent);
            throw C0RU.createAndThrow();
        }
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        int iIndexOfChild = viewGroup.indexOfChild(view);
        if (view == view2 && iIndexOfChild == viewGroup.indexOfChild(view2)) {
            return;
        }
        if (view2.getParent() != null) {
            ((ViewGroup) view2.getParent()).removeView(view2);
        }
        viewGroup.addView(view2, iIndexOfChild);
        viewGroup.removeView(view);
    }
}
