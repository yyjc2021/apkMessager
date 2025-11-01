package p000X;

import android.view.ViewTreeObserver;
import android.view.inputmethod.InputMethodManager;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes5.dex */
public final class A8I implements ViewTreeObserver.OnWindowFocusChangeListener {

    /* renamed from: $t */
    public final int f743$t;
    public final Object A00;
    public final Object A01;

    @NeverInline
    public A8I(Object obj, Object obj2, int i) {
        this.f743$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
    public final void onWindowFocusChanged(boolean z) {
        if (this.f743$t != 0) {
            if (z) {
                C7yJ c7yJ = (C7yJ) this.A01;
                C7yJ.A00((InputMethodManager) this.A00, c7yJ);
                if (c7yJ.A02 != null) {
                    c7yJ.getViewTreeObserver().removeOnWindowFocusChangeListener(c7yJ.A02);
                    c7yJ.A02 = null;
                    return;
                }
                return;
            }
            return;
        }
        if (z) {
            C37291Hmd c37291Hmd = (C37291Hmd) this.A01;
            C37291Hmd.A00((InputMethodManager) this.A00, c37291Hmd);
            if (c37291Hmd.A02 != null) {
                c37291Hmd.getViewTreeObserver().removeOnWindowFocusChangeListener(c37291Hmd.A02);
                c37291Hmd.A02 = null;
            }
        }
    }
}
