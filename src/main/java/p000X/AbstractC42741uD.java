package p000X;

import java.util.concurrent.CancellationException;

/* renamed from: X.1uD */
/* loaded from: classes2.dex */
public abstract class AbstractC42741uD {
    public static final C0AO A01 = new C0AO("UNDEFINED");
    public static final C0AO A00 = new C0AO("REUSABLE_CLAIMED");

    /* JADX WARN: Finally extract failed */
    public static final void A00(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        if (!(interfaceC09350Kg instanceof C42731uC)) {
            interfaceC09350Kg.resumeWith(obj);
            return;
        }
        C42731uC c42731uC = (C42731uC) interfaceC09350Kg;
        Object c42821uL = obj;
        Throwable thA00 = C0AW.A00(obj);
        if (thA00 != null) {
            c42821uL = new C42821uL(thA00, false);
        }
        AbstractC63382tr abstractC63382tr = c42731uC.A03;
        InterfaceC09350Kg interfaceC09350Kg2 = c42731uC.A02;
        if (abstractC63382tr.isDispatchNeeded(interfaceC09350Kg2.getContext())) {
            c42731uC.A00 = c42821uL;
            ((C4GW) c42731uC).A00 = 1;
            abstractC63382tr.dispatch(interfaceC09350Kg2.getContext(), c42731uC);
            return;
        }
        AbstractC42781uH abstractC42781uHA00 = AbstractC42771uG.A00();
        long j = abstractC42781uHA00.A00;
        if (j >= 4294967296L) {
            c42731uC.A00 = c42821uL;
            ((C4GW) c42731uC).A00 = 1;
            abstractC42781uHA00.A02(c42731uC);
            return;
        }
        abstractC42781uHA00.A00 = j + 4294967296L;
        try {
            InterfaceC880948m interfaceC880948m = (InterfaceC880948m) interfaceC09350Kg2.getContext().get(InterfaceC880948m.A00);
            if (interfaceC880948m == null || interfaceC880948m.BV1()) {
                Object obj2 = c42731uC.A01;
                InterfaceC09530Lf context = interfaceC09350Kg2.getContext();
                Object objA00 = AbstractC42751uE.A00(obj2, context);
                C42871uS c42871uSA03 = objA00 != AbstractC42751uE.A00 ? AbstractC42691u8.A03(objA00, interfaceC09350Kg2, context) : null;
                try {
                    interfaceC09350Kg2.resumeWith(obj);
                    if (c42871uSA03 == null || c42871uSA03.A0b()) {
                        AbstractC42751uE.A02(objA00, context);
                    }
                } catch (Throwable th) {
                    if (c42871uSA03 == null || c42871uSA03.A0b()) {
                        AbstractC42751uE.A02(objA00, context);
                    }
                    throw th;
                }
            } else {
                CancellationException cancellationExceptionAdu = interfaceC880948m.Adu();
                c42731uC.A0E(cancellationExceptionAdu);
                c42731uC.resumeWith(C0AX.A00(cancellationExceptionAdu));
            }
            while (abstractC42781uHA00.A04()) {
            }
        } finally {
            try {
            } finally {
            }
        }
    }
}
