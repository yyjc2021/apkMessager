package p000X;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: X.2tq, reason: invalid class name */
/* loaded from: classes2.dex */
public class C2tq extends AbstractC879847y implements InterfaceC880948m {
    public final boolean A00;

    public C2tq(InterfaceC880948m interfaceC880948m) {
        this._state$volatile = AbstractC42461tk.A00;
        A0P(interfaceC880948m);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = AbstractC879847y.A00;
        InterfaceC76093eU interfaceC76093eU = (InterfaceC88414Aa) atomicReferenceFieldUpdater.get(this);
        C4MX c4mx = interfaceC76093eU instanceof C42491tn ? (C4MX) interfaceC76093eU : null;
        boolean z = false;
        while (true) {
            if (c4mx == null) {
                break;
            }
            AbstractC879847y abstractC879847yA05 = c4mx.A05();
            if (!abstractC879847yA05.A0Q()) {
                InterfaceC76093eU interfaceC76093eU2 = (InterfaceC88414Aa) atomicReferenceFieldUpdater.get(abstractC879847yA05);
                if (!(interfaceC76093eU2 instanceof C42491tn)) {
                    break;
                } else {
                    c4mx = (C4MX) interfaceC76093eU2;
                }
            } else {
                z = true;
                break;
            }
        }
        this.A00 = z;
    }

    @Override // p000X.AbstractC879847y
    public boolean A0Q() {
        return this.A00;
    }

    @Override // p000X.AbstractC879847y
    public boolean A0R() {
        return true;
    }
}
