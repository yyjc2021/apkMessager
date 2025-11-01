package p000X;

import android.os.Handler;
import java.util.concurrent.Executor;

/* renamed from: X.Diq */
/* loaded from: classes6.dex */
public final class ExecutorC28915Diq implements Executor {

    /* renamed from: $t */
    public final int f1399$t;
    public final Object A00;

    public ExecutorC28915Diq(Object obj, int i) {
        this.f1399$t = i;
        this.A00 = obj;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        Object objA0o;
        switch (this.f1399$t) {
            case 0:
                ((Handler) this.A00).post(runnable);
                return;
            case 1:
                objA0o = this.A00;
                break;
            default:
                objA0o = AbstractC165617oR.A0o(this.A00);
                break;
        }
        ((C1CI) objA0o).A06(runnable);
    }
}
