package p000X;

import android.view.View;

/* loaded from: classes10.dex */
public final class RLQ implements Runnable {
    public static final String __redex_internal_original_name = "EffectLifecycleEventHandler$onEffectFetched$1";
    public final /* synthetic */ QE1 A00;

    public RLQ(QE1 qe1) {
        this.A00 = qe1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View viewB7A;
        C53457QId c53457QId = this.A00.A00;
        if (c53457QId != null) {
            R7L r7l = c53457QId.A01;
            if (r7l == null) {
                C24750yX.A0O("liteCameraController");
                throw C0RU.createAndThrow();
            }
            InterfaceC56151Rwq interfaceC56151Rwq = (InterfaceC56151Rwq) R7L.A02(r7l, InterfaceC56151Rwq.A00);
            if (interfaceC56151Rwq == null || (viewB7A = interfaceC56151Rwq.B7A()) == null) {
                return;
            }
            viewB7A.setVisibility(0);
        }
    }
}
