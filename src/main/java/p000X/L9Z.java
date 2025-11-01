package p000X;

import java.util.concurrent.Callable;

/* loaded from: classes9.dex */
public final class L9Z implements Runnable {
    public static final String __redex_internal_original_name = "KeyedExecutor$Task";
    public final C1E4 A00;
    public final Object A01;
    public final Object A02;

    public L9Z(C0Js c0Js, Object obj, Object obj2, String str, Callable callable) {
        L9Y l9y = new L9Y(c0Js, callable);
        StringBuilder sbA0o = AbstractC44811L6q.A0o(obj);
        sbA0o.append(" (");
        l9y.A00 = AbstractC22360AkL.A0t(str, sbA0o);
        this.A00 = new C1E4(l9y);
        this.A02 = obj;
        this.A01 = obj2;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A00.run();
    }
}
