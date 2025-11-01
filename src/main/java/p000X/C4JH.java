package p000X;

import java.util.concurrent.Callable;

/* renamed from: X.4JH, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C4JH implements Callable, C0M5 {
    public final Runnable A00;
    public final Callable A01;

    public C4JH(Runnable runnable, Callable callable) {
        this.A00 = runnable;
        this.A01 = callable;
    }

    public Object A00(Integer num, String str, String str2) {
        Object objCall;
        C02M.A04(Integer.valueOf(num.intValue()), str2, str, 1695618842);
        try {
            Callable callable = this.A01;
            if (callable != null) {
                objCall = callable.call();
            } else {
                Runnable runnable = this.A00;
                objCall = null;
                if (runnable != null) {
                    runnable.run();
                }
            }
            C02M.A00(-860759042);
            return objCall;
        } catch (Throwable th) {
            C02M.A00(-1310918057);
            throw th;
        }
    }

    @Override // p000X.C0M5
    public Object getInnerRunnable() {
        Object obj = this.A01;
        return (obj == null && (obj = this.A00) == null) ? this : obj;
    }
}
