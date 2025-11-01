package p000X;

import android.view.View;
import android.view.ViewGroup;
import com.facebook.litho.BaseMountingView;
import com.facebook.litho.LithoView;

/* renamed from: X.1vo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C43571vo {
    public static final void A00(ViewGroup viewGroup, C43571vo c43571vo) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof LithoView) {
                ((BaseMountingView) childAt).Bmq();
            } else if (childAt instanceof ViewGroup) {
                A00((ViewGroup) childAt, c43571vo);
            }
        }
    }
}
