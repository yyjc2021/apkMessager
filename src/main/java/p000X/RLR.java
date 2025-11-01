package p000X;

import java.util.Queue;

/* loaded from: classes10.dex */
public final class RLR implements Runnable {
    public static final String __redex_internal_original_name = "GnvNavChecker$scheduleNavCheck$1";
    public final /* synthetic */ C52697Prp A00;

    public RLR(C52697Prp c52697Prp) {
        this.A00 = c52697Prp;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C52697Prp c52697Prp = this.A00;
        C54649RGs c54649RGs = c52697Prp.A03;
        if (c54649RGs != null) {
            QIX qixA00 = c54649RGs.A00.A00();
            if (qixA00 == null || !c54649RGs.A00(qixA00)) {
                long jNow = c52697Prp.A05.now() - c52697Prp.A02.A02;
                while (true) {
                    Queue queue = c52697Prp.A08;
                    if (queue.isEmpty() || ((C54647RGq) ((InterfaceC56195Rxv) queue.element())).A02 >= jNow) {
                        break;
                    } else {
                        queue.remove();
                    }
                }
                if (c52697Prp.A08.isEmpty()) {
                    return;
                }
                c52697Prp.A00.postDelayed(new RLR(c52697Prp), c52697Prp.A02.A00);
                return;
            }
            for (InterfaceC56195Rxv interfaceC56195Rxv : c52697Prp.A08) {
                C56182f6 c56182f6 = c52697Prp.A04;
                C24750yX.A0F(interfaceC56195Rxv);
                c56182f6.A00(interfaceC56195Rxv, c54649RGs, c52697Prp.A07, (c52697Prp.A05.now() - ((C54647RGq) interfaceC56195Rxv).A02) / 1000.0d, c52697Prp.A02.A04);
            }
            c52697Prp.A07.clear();
            c52697Prp.A08.clear();
            c52697Prp.A00.removeCallbacksAndMessages(null);
        }
    }
}
