package p000X;

/* renamed from: X.1vF */
/* loaded from: classes2.dex */
public abstract class AbstractC43261vF {
    public static final Object A00(InterfaceC09350Kg interfaceC09350Kg) {
        Object obj;
        Object obj2;
        C42731uC c42731uC;
        InterfaceC09530Lf context = interfaceC09350Kg.getContext();
        AbstractC42861uR.A00(context);
        InterfaceC09350Kg interfaceC09350KgA02 = C0AV.A02(interfaceC09350Kg);
        if (!(interfaceC09350KgA02 instanceof C42731uC) || (c42731uC = (C42731uC) interfaceC09350KgA02) == null) {
            obj = C0Es.A00;
            obj2 = obj;
        } else {
            AbstractC63382tr abstractC63382tr = c42731uC.A03;
            if (abstractC63382tr.isDispatchNeeded(context)) {
                obj2 = C0Es.A00;
                c42731uC.A00 = obj2;
                ((C4GW) c42731uC).A00 = 1;
                abstractC63382tr.dispatchYield(context, c42731uC);
            } else {
                C43271vG c43271vG = new C43271vG();
                InterfaceC09530Lf interfaceC09530LfPlus = context.plus(c43271vG);
                obj2 = C0Es.A00;
                c42731uC.A00 = obj2;
                ((C4GW) c42731uC).A00 = 1;
                abstractC63382tr.dispatchYield(interfaceC09530LfPlus, c42731uC);
                if (c43271vG.A00) {
                    AbstractC42781uH abstractC42781uHA00 = AbstractC42771uG.A00();
                    C06E c06e = abstractC42781uHA00.A01;
                    boolean z = false;
                    if (!(c06e != null ? c06e.isEmpty() : true)) {
                        long j = abstractC42781uHA00.A00;
                        if (j >= 4294967296L) {
                            c42731uC.A00 = obj2;
                            ((C4GW) c42731uC).A00 = 1;
                            abstractC42781uHA00.A02(c42731uC);
                            z = true;
                        } else {
                            abstractC42781uHA00.A00 = j + 4294967296L;
                            try {
                                c42731uC.run();
                                do {
                                } while (abstractC42781uHA00.A04());
                            } finally {
                                try {
                                } finally {
                                }
                            }
                        }
                    }
                    if (!z) {
                        obj = obj2;
                    }
                }
            }
            obj = C0AY.A02;
        }
        return obj == C0AY.A02 ? obj : obj2;
    }
}
