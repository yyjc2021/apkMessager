package p000X;

/* renamed from: X.Tje */
/* loaded from: classes11.dex */
public final class C59176Tje implements InterfaceC163837l8 {
    public final /* synthetic */ SLj A00;

    public C59176Tje(SLj sLj) {
        this.A00 = sLj;
    }

    private void A00(Object obj) {
        C02M.A05("DelegateData.DataObserver.receive", 1491226571);
        try {
            SLj sLj = this.A00;
            synchronized (sLj) {
                sLj.A00 = obj;
            }
            C4CM c4cm = sLj.A03;
            if (c4cm.BZf()) {
                Runnable runnable = sLj.A04;
                c4cm.Co1(runnable);
                runnable.run();
            } else if (!sLj.A05.getAndSet(true)) {
                c4cm.Chr(sLj.A04, "DelegateData_emitResult");
            }
            C02M.A00(-233293312);
        } catch (Throwable th) {
            C02M.A00(-674529800);
            throw th;
        }
    }

    @Override // p000X.InterfaceC163837l8
    public void ClC(Object obj) {
        A00(obj);
    }

    @Override // p000X.InterfaceC163837l8
    public void ClG(Object obj) {
        A00(obj);
    }
}
