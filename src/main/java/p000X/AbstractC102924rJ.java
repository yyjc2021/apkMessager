package p000X;

import java.util.concurrent.locks.LockSupport;
import kotlin.jvm.functions.Function2;

/* renamed from: X.4rJ */
/* loaded from: classes4.dex */
public abstract /* synthetic */ class AbstractC102924rJ {
    public static final Object A00(InterfaceC09530Lf interfaceC09530Lf, Function2 function2) {
        AbstractC42781uH abstractC42781uHA00;
        C102934rL c102934rL;
        Thread threadCurrentThread = Thread.currentThread();
        if (interfaceC09530Lf.get(C17K.A00) == null) {
            abstractC42781uHA00 = AbstractC42771uG.A00();
            c102934rL = C102934rL.A00;
            interfaceC09530Lf = interfaceC09530Lf.plus(abstractC42781uHA00);
        } else {
            abstractC42781uHA00 = (AbstractC42781uH) AbstractC42771uG.A00.get();
            c102934rL = C102934rL.A00;
        }
        C102944rM c102944rM = new C102944rM(threadCurrentThread, AbstractC42691u8.A02(interfaceC09530Lf, c102934rL), abstractC42781uHA00);
        c102944rM.A0X(C0RG.A00, c102944rM, function2);
        AbstractC42781uH abstractC42781uH = c102944rM.A00;
        if (abstractC42781uH != null) {
            abstractC42781uH.A00++;
            abstractC42781uH.A02 = true;
        }
        while (!Thread.interrupted()) {
            try {
                long jA05 = abstractC42781uH != null ? abstractC42781uH.A05() : Long.MAX_VALUE;
                if (c102944rM.BVw()) {
                    Object objA00 = AbstractC42461tk.A00(AbstractC879847y.A01.get(c102944rM));
                    C42821uL c42821uL = objA00 instanceof C42821uL ? (C42821uL) objA00 : null;
                    if (c42821uL == null) {
                        return objA00;
                    }
                    throw c42821uL.A00;
                }
                LockSupport.parkNanos(c102944rM, jA05);
            } finally {
                if (abstractC42781uH != null) {
                    abstractC42781uH.A03(false);
                }
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        c102944rM.A0T(interruptedException);
        throw interruptedException;
    }
}
