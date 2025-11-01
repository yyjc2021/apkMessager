package p000X;

/* renamed from: X.1uO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public class C42841uO extends AbstractC63412tu implements C0Mb {
    public final InterfaceC09350Kg A00;

    public C42841uO(InterfaceC09350Kg interfaceC09350Kg, InterfaceC09530Lf interfaceC09530Lf) {
        super(interfaceC09530Lf, true);
        this.A00 = interfaceC09350Kg;
    }

    @Override // p000X.AbstractC879847y
    public void A0L(Object obj) {
        InterfaceC09350Kg interfaceC09350KgA02 = C0AV.A02(this.A00);
        if (obj instanceof C42821uL) {
            obj = C0AX.A00(((C42821uL) obj).A00);
        }
        AbstractC42741uD.A00(obj, interfaceC09350KgA02);
    }

    @Override // p000X.AbstractC879847y
    public final boolean A0S() {
        return true;
    }

    @Override // p000X.AbstractC63412tu
    public void A0Y(Object obj) {
        if (!(this instanceof C42871uS)) {
            InterfaceC09350Kg interfaceC09350Kg = this.A00;
            if (obj instanceof C42821uL) {
                obj = C0AX.A00(((C42821uL) obj).A00);
            }
            interfaceC09350Kg.resumeWith(obj);
            return;
        }
        C42871uS c42871uS = (C42871uS) this;
        if (c42871uS.threadLocalIsSet) {
            ThreadLocal threadLocal = c42871uS.A00;
            C03R c03r = (C03R) threadLocal.get();
            if (c03r != null) {
                AbstractC42751uE.A02(c03r.second, (InterfaceC09530Lf) c03r.first);
            }
            threadLocal.remove();
        }
        InterfaceC09350Kg interfaceC09350Kg2 = ((C42841uO) c42871uS).A00;
        if (obj instanceof C42821uL) {
            obj = C0AX.A00(((C42821uL) obj).A00);
        }
        InterfaceC09530Lf context = interfaceC09350Kg2.getContext();
        Object objA00 = AbstractC42751uE.A00(null, context);
        C0AO c0ao = AbstractC42751uE.A00;
        C42871uS c42871uSA03 = objA00 != c0ao ? AbstractC42691u8.A03(objA00, interfaceC09350Kg2, context) : null;
        try {
            interfaceC09350Kg2.resumeWith(obj);
            if ((c42871uSA03 == null || c42871uSA03.A0b()) && objA00 != c0ao) {
                AbstractC42751uE.A02(objA00, context);
            }
        } catch (Throwable th) {
            if (c42871uSA03 == null || c42871uSA03.A0b()) {
                AbstractC42751uE.A02(objA00, context);
            }
            throw th;
        }
    }

    @Override // p000X.C0Mb
    public final C0Mb getCallerFrame() {
        InterfaceC09350Kg interfaceC09350Kg = this.A00;
        if (interfaceC09350Kg instanceof C0Mb) {
            return (C0Mb) interfaceC09350Kg;
        }
        return null;
    }
}
