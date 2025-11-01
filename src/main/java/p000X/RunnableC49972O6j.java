package p000X;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.O6j, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final /* synthetic */ class RunnableC49972O6j implements Runnable {
    public static final String __redex_internal_original_name = "zzn";
    public /* synthetic */ C47867Mpc A00;
    public /* synthetic */ AnonymousClass415 A01;
    public /* synthetic */ NCV A02;
    public /* synthetic */ MXT A03;
    public /* synthetic */ Callable A04;

    @Override // java.lang.Runnable
    public final void run() throws Exception {
        MXT mxt = this.A03;
        NCV ncv = this.A02;
        C47867Mpc c47867Mpc = this.A00;
        Callable callable = this.A04;
        AnonymousClass415 anonymousClass415 = this.A01;
        try {
            if (!ncv.A00.A0E()) {
                try {
                    AtomicBoolean atomicBoolean = mxt.A01;
                    if (!atomicBoolean.get()) {
                        SST sst = (SST) mxt;
                        synchronized (sst) {
                            sst.A02.DNk();
                        }
                        atomicBoolean.set(true);
                    }
                    AnonymousClass416 anonymousClass416 = ncv.A00;
                    if (anonymousClass416.A0E()) {
                        c47867Mpc.A00.A00.A0G(null);
                        return;
                    }
                    Object objCall = callable.call();
                    if (anonymousClass416.A0E()) {
                        c47867Mpc.A00.A00.A0G(null);
                        return;
                    } else {
                        anonymousClass415.A02(objCall);
                        return;
                    }
                } catch (RuntimeException e) {
                    throw new MMJ("Internal error has occurred when executing ML Kit tasks", e);
                }
            }
        } catch (Exception e2) {
            if (!ncv.A00.A0E()) {
                anonymousClass415.A01(e2);
                return;
            }
        }
        c47867Mpc.A00.A00.A0G(null);
    }
}
