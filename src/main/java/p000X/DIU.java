package p000X;

/* loaded from: classes6.dex */
public final class DIU implements InterfaceC55930Rsg {

    /* renamed from: $t */
    public final int f1227$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public DIU(InterfaceC55860RrE interfaceC55860RrE, C03G c03g, InterfaceC89104Dm interfaceC89104Dm, int i) {
        this.f1227$t = i;
        if (1 - i != 0) {
            this.A01 = interfaceC89104Dm;
            this.A00 = interfaceC55860RrE;
            this.A02 = c03g;
        } else {
            this.A00 = interfaceC89104Dm;
            this.A02 = interfaceC55860RrE;
            this.A01 = c03g;
        }
    }

    @Override // p000X.InterfaceC55930Rsg
    public void BtI() {
        Object objA0u;
        Object obj;
        Object objA0u2;
        Object obj2;
        switch (this.f1227$t) {
            case 0:
                ((D3J) this.A02).A00 = null;
                AbstractC22352AkD.A1R(this.A01);
                return;
            case 1:
                InterfaceC09350Kg interfaceC09350Kg = (InterfaceC09350Kg) this.A00;
                InterfaceC55860RrE interfaceC55860RrE = (InterfaceC55860RrE) this.A02;
                try {
                    obj2 = ((C03G) this.A01).element;
                } catch (Throwable th) {
                    objA0u2 = AbstractC22352AkD.A0u(th);
                }
                if (obj2 == null) {
                    throw AnonymousClass001.A0O();
                }
                objA0u2 = interfaceC55860RrE.DLF((InterfaceC50405ORe) obj2);
                interfaceC09350Kg.resumeWith(objA0u2);
                return;
            case 2:
                InterfaceC09350Kg interfaceC09350Kg2 = (InterfaceC09350Kg) this.A01;
                InterfaceC55860RrE interfaceC55860RrE2 = (InterfaceC55860RrE) this.A00;
                try {
                    obj = ((C03G) this.A02).element;
                } catch (Throwable th2) {
                    objA0u = AbstractC22352AkD.A0u(th2);
                }
                if (obj == null) {
                    throw AnonymousClass001.A0O();
                }
                objA0u = interfaceC55860RrE2.DLF((InterfaceC50405ORe) obj);
                interfaceC09350Kg2.resumeWith(objA0u);
                return;
            default:
                MVV mvv = (MVV) this.A02;
                AbstractC42681u7.A02(null, null, new C43336Kdd(this.A00, mvv, this.A01, (InterfaceC09350Kg) null, 45), mvv.A06, 3);
                return;
        }
    }

    @Override // p000X.InterfaceC55930Rsg
    public void Bwf(C53928Qj7 c53928Qj7) {
        Object obj;
        switch (this.f1227$t) {
            case 0:
                C24750yX.A0G(c53928Qj7, 0);
                ((AbstractC62992t9) this.A00).set(c53928Qj7);
                ((D3J) this.A02).A00 = null;
                AbstractC22352AkD.A1R(this.A01);
                return;
            case 1:
                C24750yX.A0G(c53928Qj7, 0);
                obj = this.A00;
                break;
            case 2:
                C24750yX.A0G(c53928Qj7, 0);
                obj = this.A01;
                break;
            default:
                C24750yX.A0G(c53928Qj7, 0);
                MVV mvv = (MVV) this.A02;
                AbstractC42681u7.A02(null, null, new C43324KdR(mvv, c53928Qj7, this.A00, this.A01, null, 2), mvv.A06, 3);
                return;
        }
        ((InterfaceC09350Kg) obj).resumeWith(c53928Qj7);
    }

    @Override // p000X.InterfaceC55930Rsg
    public void C4V(C52312PkR c52312PkR) {
        Object obj;
        switch (this.f1227$t) {
            case 0:
                C24750yX.A0G(c52312PkR, 0);
                ((AbstractC62992t9) this.A00).setException(c52312PkR);
                ((D3J) this.A02).A00 = null;
                AbstractC22352AkD.A1R(this.A01);
                return;
            case 1:
                C24750yX.A0G(c52312PkR, 0);
                obj = this.A00;
                break;
            case 2:
                C24750yX.A0G(c52312PkR, 0);
                obj = this.A01;
                break;
            default:
                C24750yX.A0G(c52312PkR, 0);
                MVV mvv = (MVV) this.A02;
                AbstractC42681u7.A02(null, null, new C43324KdR(mvv, c52312PkR, this.A00, this.A01, null, 3), mvv.A06, 3);
                return;
        }
        ((InterfaceC09350Kg) obj).resumeWith(AbstractC22352AkD.A0u(c52312PkR));
    }

    @Override // p000X.InterfaceC55930Rsg
    public void CMr(float f) {
        if (3 - this.f1227$t == 0) {
            MVV mvv = (MVV) this.A02;
            AbstractC42681u7.A02(null, null, new C50310OLh(mvv, this.A00, null, f, 1), mvv.A06, 3);
        }
    }

    @Override // p000X.InterfaceC55930Rsg
    public void onStart() {
    }

    public DIU(int i, Object obj, Object obj2, Object obj3) {
        this.f1227$t = i;
        this.A02 = obj;
        this.A01 = obj3;
        this.A00 = obj2;
    }
}
