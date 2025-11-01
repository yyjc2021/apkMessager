package p000X;

import java.util.Queue;

/* loaded from: classes10.dex */
public final class RPj implements Runnable {
    public static final String __redex_internal_original_name = "GnvNavChecker$addGesture$1";
    public final /* synthetic */ C52697Prp A00;
    public final /* synthetic */ InterfaceC56195Rxv A01;

    public RPj(C52697Prp c52697Prp, InterfaceC56195Rxv interfaceC56195Rxv) {
        this.A00 = c52697Prp;
        this.A01 = interfaceC56195Rxv;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C52697Prp c52697Prp = this.A00;
        Queue queue = c52697Prp.A08;
        boolean zIsEmpty = queue.isEmpty();
        InterfaceC56195Rxv interfaceC56195Rxv = this.A01;
        queue.add(interfaceC56195Rxv);
        c52697Prp.A06 = interfaceC56195Rxv;
        if (zIsEmpty) {
            c52697Prp.A07.clear();
            C54649RGs c54649RGs = new C54649RGs(c52697Prp.A01);
            QIX qixA00 = c54649RGs.A00.A00();
            if (qixA00 != null) {
                c54649RGs.A00(qixA00);
            }
            c52697Prp.A03 = c54649RGs;
            c52697Prp.A00.postDelayed(new RLR(c52697Prp), c52697Prp.A02.A00);
        }
    }
}
