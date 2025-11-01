package p000X;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: X.6YR */
/* loaded from: classes4.dex */
public final class C6YR {
    public int A00;
    public View A01;
    public Boolean A02;

    private final void A00(View view) {
        C0A1 c0a1A00;
        if (!view.isAttachedToWindow() || (c0a1A00 = AbstractC09630Lu.A00(view)) == null) {
            view.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC36743HcX(view, this, 1));
        } else {
            A01(c0a1A00, this);
        }
    }

    public static final void A01(C0A1 c0a1, C6YR c6yr) {
        Boolean bool = c6yr.A02;
        boolean z = true;
        if (bool == null || bool.equals(true)) {
            C08290Eo c08290Eo = c0a1.A00;
            int i = c08290Eo.A01().A00 - c08290Eo.A0B().A00;
            c6yr.A00 = i;
            if (i > 0) {
                View view = c6yr.A01;
                if (view == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.height = c6yr.A00;
                View view2 = c6yr.A01;
                if (view2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                view2.setLayoutParams(layoutParams);
                View view3 = c6yr.A01;
                if (view3 == null || c6yr.A00 == 0) {
                    return;
                } else {
                    view3.setVisibility(0);
                }
            } else {
                View view4 = c6yr.A01;
                if (view4 == null) {
                    return;
                }
                view4.setVisibility(8);
                z = false;
            }
            c6yr.A02 = Boolean.valueOf(z);
        }
    }

    public final void A02(View view) {
        this.A01 = view;
        if (Build.VERSION.SDK_INT >= 29) {
            A00(view);
        }
    }
}
