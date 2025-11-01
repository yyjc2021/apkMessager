package p000X;

import android.content.Context;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.AqC */
/* loaded from: classes6.dex */
public final class C22711AqC {
    public final C0SJ A00 = new C0SJ(0);

    @NeverInline
    public final synchronized C22710AqA A00(Context context) {
        C22710AqA c22710AqA;
        boolean zA00 = AbstractC31971Xk.A00(context);
        C0SJ c0sj = this.A00;
        Object objValueOf = Integer.valueOf(zA00 ? 1 : 0);
        c22710AqA = (C22710AqA) c0sj.get(objValueOf);
        if (c22710AqA == null) {
            c22710AqA = (C22710AqA) AbstractC272018e.A05(83095);
            c0sj.put(objValueOf, c22710AqA);
        }
        return c22710AqA;
    }
}
