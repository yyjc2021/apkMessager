package p000X;

import java.util.concurrent.CountDownLatch;

/* renamed from: X.RAa, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54539RAa implements InterfaceC55873RrS {
    public CountDownLatch A00;
    public ECD A01;
    public volatile InterfaceC55874RrT A02;

    @Override // p000X.InterfaceC55873RrS
    public void ADu(String str) {
        InterfaceC55874RrT interfaceC55874RrT = this.A02;
        if (interfaceC55874RrT != null) {
            interfaceC55874RrT.ADu(str);
            this.A02 = null;
        }
    }

    @Override // p000X.InterfaceC55873RrS
    public void DLM() throws InterruptedException {
        this.A00.await();
    }

    @Override // p000X.InterfaceC55873RrS
    public void cancel() {
        ADu(null);
    }
}
