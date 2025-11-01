package p000X;

import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QO5 {
    public C54197QyB A00;
    public Qy8 A01;
    public C54202QyG A02;
    public Set A03;

    public QO5() {
        Qy8 qy8 = new Qy8();
        qy8.A00 = 0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = qy8;
        this.A03 = AnonymousClass001.A0x();
        long jA07 = AbstractC93734aB.A07(System.currentTimeMillis()) + 2082844800;
        C54202QyG c54202QyG = new C54202QyG();
        c54202QyG.A00 = jA07;
        c54202QyG.A01 = jA07;
        c54202QyG.A02 = -1L;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = c54202QyG;
    }

    public void A00(InterfaceC164057lV interfaceC164057lV) {
        if (interfaceC164057lV instanceof Qy8) {
            this.A01 = (Qy8) interfaceC164057lV;
            return;
        }
        if (interfaceC164057lV instanceof C54197QyB) {
            this.A00 = (C54197QyB) interfaceC164057lV;
        } else if (interfaceC164057lV instanceof C54202QyG) {
            this.A02 = (C54202QyG) interfaceC164057lV;
        } else {
            if (!(interfaceC164057lV instanceof C54208QyM)) {
                throw AnonymousClass001.A0L("Unsupported metadata");
            }
            this.A03.add(interfaceC164057lV);
        }
    }
}
