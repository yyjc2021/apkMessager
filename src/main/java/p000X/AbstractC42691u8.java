package p000X;

/* renamed from: X.1u8 */
/* loaded from: classes2.dex */
public abstract class AbstractC42691u8 {
    public static final InterfaceC09530Lf A00(InterfaceC09530Lf interfaceC09530Lf, InterfaceC09530Lf interfaceC09530Lf2) {
        return !((Boolean) interfaceC09530Lf2.fold(false, new C62662sa(0))).booleanValue() ? interfaceC09530Lf.plus(interfaceC09530Lf2) : A01(interfaceC09530Lf, interfaceC09530Lf2);
    }

    public static final InterfaceC09530Lf A01(InterfaceC09530Lf interfaceC09530Lf, InterfaceC09530Lf interfaceC09530Lf2) {
        boolean zBooleanValue = ((Boolean) interfaceC09530Lf.fold(false, new C62662sa(0))).booleanValue();
        boolean zBooleanValue2 = ((Boolean) interfaceC09530Lf2.fold(false, new C62662sa(0))).booleanValue();
        if (zBooleanValue || zBooleanValue2) {
            C03G c03g = new C03G();
            c03g.element = interfaceC09530Lf2;
            C0AR c0ar = C0AR.A00;
            interfaceC09530Lf = (InterfaceC09530Lf) interfaceC09530Lf.fold(c0ar, new C2ud(c03g, 1));
            if (zBooleanValue2) {
                c03g.element = ((InterfaceC09530Lf) c03g.element).fold(c0ar, new C62662sa(1));
            }
            interfaceC09530Lf2 = (InterfaceC09530Lf) c03g.element;
        }
        return interfaceC09530Lf.plus(interfaceC09530Lf2);
    }

    public static final InterfaceC09530Lf A02(InterfaceC09530Lf interfaceC09530Lf, C4D0 c4d0) {
        InterfaceC09530Lf interfaceC09530LfA01 = A01(c4d0.getCoroutineContext(), interfaceC09530Lf);
        AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
        return (interfaceC09530LfA01 == abstractC63382tr || interfaceC09530LfA01.get(C17K.A00) != null) ? interfaceC09530LfA01 : interfaceC09530LfA01.plus(abstractC63382tr);
    }

    public static final C42871uS A03(Object obj, InterfaceC09350Kg interfaceC09350Kg, InterfaceC09530Lf interfaceC09530Lf) {
        C42871uS c42871uS = null;
        if ((interfaceC09350Kg instanceof C0Mb) && interfaceC09530Lf.get(C1uT.A00) != null) {
            C0Mb callerFrame = (C0Mb) interfaceC09350Kg;
            while (true) {
                if ((callerFrame instanceof C76853hY) || (callerFrame = callerFrame.getCallerFrame()) == null) {
                    break;
                }
                if (callerFrame instanceof C42871uS) {
                    C42871uS c42871uS2 = (C42871uS) callerFrame;
                    c42871uS = c42871uS2;
                    if (c42871uS2 != null) {
                        c42871uS2.threadLocalIsSet = true;
                        c42871uS2.A00.set(C18N.A17(interfaceC09530Lf, obj));
                        return c42871uS2;
                    }
                }
            }
        }
        return c42871uS;
    }
}
