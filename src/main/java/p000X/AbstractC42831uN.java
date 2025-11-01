package p000X;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function2;

/* renamed from: X.1uN */
/* loaded from: classes2.dex */
public abstract class AbstractC42831uN {
    public static final Object A00(InterfaceC09350Kg interfaceC09350Kg, Function2 function2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = AbstractC879847y.A00;
        C42841uO c42841uO = new C42841uO(interfaceC09350Kg, interfaceC09350Kg.getContext());
        return AbstractC42851uP.A00(c42841uO, function2, c42841uO);
    }

    public static final C43081up A01() {
        C42451tj c42451tj = new C42451tj(null);
        AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
        return new C43081up(c42451tj.plus(AbstractC42631u1.A00));
    }

    public static final C43081up A02(InterfaceC09530Lf interfaceC09530Lf) {
        if (interfaceC09530Lf.get(InterfaceC880948m.A00) == null) {
            interfaceC09530Lf = interfaceC09530Lf.plus(new C2tq(null));
        }
        return new C43081up(interfaceC09530Lf);
    }

    public static final C43081up A03(InterfaceC09530Lf interfaceC09530Lf, C4D0 c4d0) {
        return new C43081up(c4d0.getCoroutineContext().plus(interfaceC09530Lf));
    }

    public static final void A04(CancellationException cancellationException, C4D0 c4d0) {
        InterfaceC880948m interfaceC880948m = (InterfaceC880948m) c4d0.getCoroutineContext().get(InterfaceC880948m.A00);
        if (interfaceC880948m == null) {
            throw C18P.A0d(c4d0, "Scope cannot be cancelled because it does not have a job: ", AnonymousClass001.A0k());
        }
        interfaceC880948m.ADv(cancellationException);
    }

    public static final boolean A05(C4D0 c4d0) {
        InterfaceC880948m interfaceC880948m = (InterfaceC880948m) c4d0.getCoroutineContext().get(InterfaceC880948m.A00);
        if (interfaceC880948m != null) {
            return interfaceC880948m.BV1();
        }
        return true;
    }
}
