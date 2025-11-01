package p000X;

import java.util.concurrent.ExecutorService;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QNK {
    public final InterfaceC55723RnO A00;
    public final ExecutorService A01;

    public QNK(InterfaceC55723RnO interfaceC55723RnO, ExecutorService executorService) {
        C24750yX.A0G(executorService, 1);
        this.A01 = executorService;
        this.A00 = interfaceC55723RnO;
    }

    public final C54539RAa A00(InterfaceC55874RrT interfaceC55874RrT) {
        C24750yX.A0G(interfaceC55874RrT, 0);
        C54539RAa c54539RAa = new C54539RAa();
        c54539RAa.A02 = interfaceC55874RrT;
        c54539RAa.A00 = AbstractC50863Ofy.A17();
        c54539RAa.A01 = new C2C4();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01.execute(new RU2(interfaceC55874RrT, c54539RAa, this));
        return c54539RAa;
    }
}
