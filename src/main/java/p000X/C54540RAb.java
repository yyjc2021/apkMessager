package p000X;

import java.util.concurrent.ExecutorService;

/* renamed from: X.RAb */
/* loaded from: classes10.dex */
public final class C54540RAb implements InterfaceC55873RrS {
    public Object A00;
    public ECD A01;
    public boolean A02;
    public volatile RC7 A03;

    @Override // p000X.InterfaceC55873RrS
    public void ADu(String str) {
        RC7 rc7 = this.A03;
        if (rc7 != null) {
            synchronized (rc7) {
                QJ2 qj2 = rc7.A05;
                if (qj2 != null) {
                    QJ2.A00(qj2, null, C18M.A00(1549));
                }
            }
            ExecutorService executorService = rc7.A0V;
            if (executorService != null) {
                executorService.execute(new ROO(rc7));
            }
            this.A03 = null;
        }
    }

    @Override // p000X.InterfaceC55873RrS
    public void DLM() {
        Object obj = this.A00;
        synchronized (obj) {
            if (!this.A02) {
                obj.wait();
            }
        }
    }

    @Override // p000X.InterfaceC55873RrS
    public void cancel() {
        ADu(null);
    }
}
