package p000X;

import android.content.Context;

/* renamed from: X.G8g */
/* loaded from: classes7.dex */
public final class C34129G8g {
    public final C0SJ A00 = new C0SJ(0);

    public final synchronized ELL A00(Context context) {
        ELL ell;
        boolean zA00 = AbstractC31971Xk.A00(context);
        C0SJ c0sj = this.A00;
        Object objValueOf = Integer.valueOf(zA00 ? 1 : 0);
        ell = (ELL) c0sj.get(objValueOf);
        if (ell == null) {
            ell = (ELL) AbstractC272018e.A05(99826);
            c0sj.put(objValueOf, ell);
        }
        return ell;
    }
}
