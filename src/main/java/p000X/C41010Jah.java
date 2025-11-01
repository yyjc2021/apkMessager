package p000X;

import android.view.View;
import android.view.ViewGroup;
import com.facebook.litho.LithoView;

/* renamed from: X.Jah, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41010Jah {
    public static final void A00(View view, C41010Jah c41010Jah) {
        if (view instanceof LithoView) {
            LithoView lithoView = (LithoView) view;
            lithoView.A0m();
            lithoView.A12(null);
        } else if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                A00(viewGroup.getChildAt(i), c41010Jah);
            }
        }
    }
}
