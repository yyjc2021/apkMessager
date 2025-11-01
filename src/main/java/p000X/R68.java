package p000X;

import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes10.dex */
public final class R68 implements InterfaceC55910RsC {
    public InterfaceC55992Rtt A00;
    public QjH A01;
    public final HashMap A02 = AnonymousClass001.A0w();

    @Override // p000X.InterfaceC55910RsC
    public void AAP(InterfaceC55992Rtt interfaceC55992Rtt) {
        this.A00 = interfaceC55992Rtt;
        Iterator itA11 = AnonymousClass001.A11(this.A02);
        while (itA11.hasNext()) {
            ((InterfaceC55910RsC) itA11.next()).AAP(interfaceC55992Rtt);
        }
    }

    @Override // p000X.InterfaceC55910RsC
    public void AO1() {
        Iterator itA11 = AnonymousClass001.A11(this.A02);
        while (itA11.hasNext()) {
            ((InterfaceC55910RsC) itA11.next()).AO1();
        }
        this.A00 = null;
    }

    @Override // p000X.InterfaceC55910RsC
    public void BTP(QjH qjH) {
        this.A01 = qjH;
        Iterator itA11 = AnonymousClass001.A11(this.A02);
        while (itA11.hasNext()) {
            ((InterfaceC55910RsC) itA11.next()).BTP(qjH);
        }
    }

    @Override // p000X.InterfaceC55910RsC
    public void release() {
        Iterator itA11 = AnonymousClass001.A11(this.A02);
        while (itA11.hasNext()) {
            ((InterfaceC55910RsC) itA11.next()).release();
        }
        this.A01 = null;
    }
}
