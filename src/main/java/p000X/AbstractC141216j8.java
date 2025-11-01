package p000X;

import android.R;
import android.app.Activity;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;

/* renamed from: X.6j8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC141216j8 {
    public static final void A00(Activity activity, boolean z, boolean z2) {
        Window window;
        View viewFindViewById;
        ViewGroup.LayoutParams layoutParams;
        if (activity == null || (window = activity.getWindow()) == null || (viewFindViewById = activity.findViewById(R.id.content)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 30 || !z2 || AbstractC41561rs.A01(activity)) {
            C0Kh.A00(window, true);
            layoutParams = viewFindViewById.getLayoutParams();
            if (layoutParams == null) {
                throw AnonymousClass001.A0R("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
        } else if (!z) {
            C0Kh.A00(window, false);
            C0B9.A00(viewFindViewById, new InterfaceC11400Ue() { // from class: X.7bV
                @Override // p000X.InterfaceC11400Ue
                public final C0A1 BpV(View view, C0A1 c0a1) {
                    C24750yX.A0I(view, c0a1);
                    C0PO c0poA0C = c0a1.A00.A0C(7);
                    C24750yX.A0C(c0poA0C);
                    ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                    if (layoutParams2 == null) {
                        throw AnonymousClass001.A0R("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    }
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
                    marginLayoutParams.topMargin = c0poA0C.A03;
                    marginLayoutParams.bottomMargin = c0poA0C.A00;
                    view.setLayoutParams(marginLayoutParams);
                    return c0a1;
                }
            });
            return;
        } else {
            C0Kh.A00(window, true);
            C0B9.A00(viewFindViewById, null);
            layoutParams = viewFindViewById.getLayoutParams();
            if (layoutParams == null) {
                throw AnonymousClass001.A0R("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.topMargin = 0;
        marginLayoutParams.bottomMargin = 0;
        viewFindViewById.setLayoutParams(marginLayoutParams);
    }
}
