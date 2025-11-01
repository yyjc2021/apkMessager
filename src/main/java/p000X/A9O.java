package p000X;

import java.util.concurrent.ExecutorService;

/* loaded from: classes5.dex */
public final class A9O implements InterfaceC22158Agm {
    public final /* synthetic */ InterfaceC22158Agm A00;
    public final /* synthetic */ C8D2 A01;
    public final /* synthetic */ boolean A02;

    public A9O(InterfaceC22158Agm interfaceC22158Agm, C8D2 c8d2, boolean z) {
        this.A01 = c8d2;
        this.A00 = interfaceC22158Agm;
        this.A02 = z;
    }

    @Override // p000X.InterfaceC22158Agm
    public void C9y() {
        this.A00.C9y();
    }

    @Override // p000X.InterfaceC22158Agm
    public void onError(Throwable th) {
        boolean zA1W;
        C8D2 c8d2 = this.A01;
        Integer num = C0RG.A00;
        synchronized (c8d2.A0i) {
            zA1W = C18O.A1W(c8d2.A0H, num);
        }
        if (zA1W) {
            this.A00.onError(th);
        } else {
            C9y();
        }
    }

    @Override // p000X.InterfaceC22158Agm
    public void onSuccess() {
        boolean zA1W;
        ExecutorService executorService;
        C8D2 c8d2 = this.A01;
        Integer num = C0RG.A00;
        synchronized (c8d2.A0i) {
            zA1W = C18O.A1W(c8d2.A0H, num);
        }
        if (!zA1W) {
            C9y();
            return;
        }
        this.A00.onSuccess();
        if (!this.A02 || (executorService = c8d2.A0l) == null) {
            return;
        }
        executorService.execute(new AP6(c8d2));
    }
}
