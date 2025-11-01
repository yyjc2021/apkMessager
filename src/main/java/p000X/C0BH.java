package p000X;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0BH, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0BH {
    public static final Object A00(final InterfaceC09350Kg interfaceC09350Kg, Function2 function2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = AbstractC879847y.A00;
        final InterfaceC09530Lf context = interfaceC09350Kg.getContext();
        C42841uO c42841uO = new C42841uO(interfaceC09350Kg, context) { // from class: X.0BI
            @Override // p000X.AbstractC879847y
            public boolean A0V(Throwable th) {
                if (th instanceof C0PN) {
                    return true;
                }
                return A0T(th);
            }
        };
        return AbstractC42851uP.A00(c42841uO, function2, c42841uO);
    }
}
