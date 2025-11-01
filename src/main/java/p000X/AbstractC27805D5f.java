package p000X;

/* renamed from: X.D5f */
/* loaded from: classes6.dex */
public abstract class AbstractC27805D5f {
    public static void A00(InterfaceC44599KzJ interfaceC44599KzJ) {
        if (interfaceC44599KzJ != null) {
            interfaceC44599KzJ.AOh(null, C0RG.A04);
        }
    }

    public static void A01(CEF cef, Object obj) {
        InterfaceC44543KyP interfaceC44543KyP = (InterfaceC44543KyP) obj;
        if (interfaceC44543KyP != null) {
            AbstractC36680HbT.A00((C36624HaZ) cef.A00, C44871L9k.A01, interfaceC44543KyP);
        }
    }

    public void A02() {
        EA2 ea2;
        if (this instanceof CEF) {
            CEF cef = (CEF) this;
            if (cef.f1134$t == 0) {
                A01(cef, cef.A01);
                return;
            }
            C25191Brw c25191Brw = (C25191Brw) cef.A04;
            c25191Brw.A03.A0d(false);
            C25191Brw.A05((InterfaceC881248q) cef.A03, (C22539AnJ) cef.A00, (C22709Aq9) cef.A01, c25191Brw);
            return;
        }
        if (this instanceof CEE) {
            CEE cee = (CEE) this;
            if (cee.f1133$t != 0) {
                ((C24416BfR) cee.A01).A01.A0d(false);
                return;
            } else {
                AbstractC22352AkD.A1T(cee.A00);
                return;
            }
        }
        if (this instanceof CED) {
            CED ced = (CED) this;
            if (ced.f1132$t != 0 || (ea2 = ((MXX) ced.A00).A01) == null) {
                return;
            }
            ea2.CMS();
            return;
        }
        if (this instanceof CEB) {
            ((CEB) this).A00.A00.invoke();
            return;
        }
        CEC cec = (CEC) this;
        C23361B5h c23361B5h = cec.A02;
        c23361B5h.A03 = AnonymousClass001.A0K();
        C23361B5h.A01(cec.A00, cec.A01, c23361B5h);
    }

    public void A03() {
        EA2 ea2;
        if (this instanceof CEF) {
            CEF cef = (CEF) this;
            if (cef.f1134$t == 0) {
                A01(cef, cef.A02);
                return;
            }
            return;
        }
        if (this instanceof CED) {
            CED ced = (CED) this;
            if (ced.f1132$t != 0 || (ea2 = ((MXX) ced.A00).A01) == null) {
                return;
            }
            ea2.C1H(ced.A01);
        }
    }

    public void A04() {
        InterfaceC44599KzJ interfaceC44599KzJ;
        if (this instanceof CEF) {
            CEF cef = (CEF) this;
            if (cef.f1134$t != 0) {
                ((C25191Brw) cef.A04).A03.A0d(true);
                return;
            } else {
                A01(cef, cef.A03);
                return;
            }
        }
        if (this instanceof CEE) {
            CEE cee = (CEE) this;
            if (cee.f1133$t != 0) {
                ((C24416BfR) cee.A01).A01.A0d(true);
                return;
            } else {
                A00(((C24787BlQ) cee.A01).A02);
                return;
            }
        }
        if (!(this instanceof CED)) {
            if (this instanceof CEC) {
                A00(((CEC) this).A02.A01);
                return;
            }
            return;
        }
        CED ced = (CED) this;
        switch (ced.f1132$t) {
            case 0:
                EA2 ea2 = ((MXX) ced.A00).A01;
                if (ea2 != null) {
                    ea2.CIb();
                    return;
                }
                return;
            case 1:
                interfaceC44599KzJ = ((C23361B5h) ced.A00).A01;
                break;
            default:
                interfaceC44599KzJ = ((C24787BlQ) ced.A00).A02;
                break;
        }
        A00(interfaceC44599KzJ);
    }

    public void A05() {
        InterfaceC44599KzJ interfaceC44599KzJ;
        if (this instanceof CEF) {
            CEF cef = (CEF) this;
            if (cef.f1134$t == 0) {
                A01(cef, cef.A04);
                return;
            } else {
                if (((C8IE) cef.A02).A0B) {
                    cef.A02();
                    return;
                }
                return;
            }
        }
        if (this instanceof CEE) {
            CEE cee = (CEE) this;
            if (cee.f1133$t == 0) {
                A00(((C24787BlQ) cee.A01).A02);
                return;
            } else {
                if (((C8IE) AbstractC22353AkE.A0u(cee.A00, 67894)).A0B) {
                    cee.A02();
                    return;
                }
                return;
            }
        }
        if (!(this instanceof CED)) {
            if (this instanceof CEC) {
                A00(((CEC) this).A02.A01);
                return;
            }
            return;
        }
        CED ced = (CED) this;
        switch (ced.f1132$t) {
            case 0:
                EA2 ea2 = ((MXX) ced.A00).A01;
                if (ea2 != null) {
                    ea2.C1H(ced.A01);
                    return;
                }
                return;
            case 1:
                if (!ced.A01) {
                    interfaceC44599KzJ = ((C23361B5h) ced.A00).A01;
                    break;
                } else {
                    return;
                }
            default:
                if (!ced.A01) {
                    interfaceC44599KzJ = ((C24787BlQ) ced.A00).A02;
                    break;
                } else {
                    return;
                }
        }
        A00(interfaceC44599KzJ);
    }

    public void A06() {
    }
}
