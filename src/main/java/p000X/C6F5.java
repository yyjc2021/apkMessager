package p000X;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: X.6F5, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6F5 implements InterfaceC873444p {
    public boolean A00 = true;
    public final ThreadPoolExecutor A01;

    public C6F5(final C1723683d c1723683d) {
        this.A01 = new ThreadPoolExecutor(c1723683d) { // from class: X.83e
            /* JADX WARN: Illegal instructions before constructor call */
            {
                int i = c1723683d.A00;
                super(i, i, c1723683d.A02, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC1723883f(c1723683d.A01));
                allowCoreThreadTimeOut(c1723683d.A03);
            }
        };
    }

    @Override // p000X.InterfaceC873444p
    public boolean Bc3() {
        return false;
    }

    @Override // p000X.InterfaceC873444p
    public void Chm(Runnable runnable, String str) {
        C24750yX.A0G(runnable, 0);
        try {
            this.A01.execute(runnable);
        } catch (RejectedExecutionException e) {
            throw AnonymousClass001.A0T(AnonymousClass001.A0Z(e, "Cannot execute layout calculation task; ", AnonymousClass001.A0k()));
        }
    }

    @Override // p000X.InterfaceC873444p
    public void Chq(Runnable runnable, String str) {
        C24750yX.A0I(runnable, str);
        Chm(runnable, str);
    }

    @Override // p000X.InterfaceC873444p
    public void Co1(Runnable runnable) {
        C24750yX.A0G(runnable, 0);
        this.A01.remove(runnable);
    }
}
