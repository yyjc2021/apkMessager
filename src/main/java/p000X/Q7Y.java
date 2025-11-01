package p000X;

import android.view.View;
import java.lang.ref.WeakReference;

/* loaded from: classes10.dex */
public abstract class Q7Y {
    public static final void A00(Runnable runnable, String str, WeakReference weakReference) {
        View view = (View) weakReference.get();
        if (view != null) {
            C53032Yd c53032YdA03 = C53032Yd.A03(new CallableC55028RXq(view.getMeasuredWidth(), view.getMeasuredHeight(), str), C53032Yd.A0C);
            C3NR c3nr = new C3NR(weakReference, runnable, 1);
            C53032Yd.A00(null, new C3NR(c3nr, c53032YdA03, 0), c53032YdA03, C53032Yd.A0B);
        }
    }
}
