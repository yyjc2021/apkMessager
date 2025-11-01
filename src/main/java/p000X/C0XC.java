package p000X;

import android.view.View;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0XC, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0XC {
    public static final C0XI A00 = new C0XJ();
    public static final C0XI A01;

    public static final void A00(List list, int i) {
        C24750yX.A0G(list, 0);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((View) it.next()).setVisibility(i);
        }
    }

    static {
        C0XI c0xi = null;
        try {
            Class<?> cls = Class.forName("androidx.transition.FragmentTransitionSupport");
            C24750yX.A0K(cls, "null cannot be cast to non-null type java.lang.Class<androidx.fragment.app.FragmentTransitionImpl>");
            c0xi = (C0XI) cls.getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        A01 = c0xi;
    }
}
