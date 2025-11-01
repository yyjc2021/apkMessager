package p000X;

import java.util.concurrent.Callable;

/* renamed from: X.Rzt */
/* loaded from: classes11.dex */
public final class CallableC56301Rzt extends AbstractC56291Rzj implements Callable {
    public final Callable A00;

    public CallableC56301Rzt(Callable callable) {
        this.A00 = callable;
    }

    @Override // java.util.concurrent.Callable
    public Object call() throws Exception {
        Object objCall = this.A00.call();
        if (objCall != null) {
            return objCall;
        }
        throw AnonymousClass001.A0R("The callable returned a null value");
    }
}
