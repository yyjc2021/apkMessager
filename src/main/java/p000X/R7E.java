package p000X;

/* loaded from: classes10.dex */
public final class R7E implements InterfaceC55952Rt8 {

    /* renamed from: $t */
    public final int f3174$t;
    public final Object A00;

    public R7E(Object obj, int i) {
        this.f3174$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC55952Rt8
    public void Bx9(C53689QWx c53689QWx) {
        if (this.f3174$t == 0) {
            C24750yX.A0G(c53689QWx, 0);
            C52836PuF c52836PuF = (C52836PuF) this.A00;
            c52836PuF.A0A = c53689QWx;
            QQJ qqj = c52836PuF.A06;
            if (qqj != null) {
                qqj.A04(c53689QWx);
                c52836PuF.A06 = null;
            }
        }
    }

    @Override // p000X.InterfaceC55952Rt8
    public void BxQ(C53689QWx c53689QWx) {
        if (this.f3174$t != 0) {
            throw AnonymousClass001.A0R("handleUiAction");
        }
        C24750yX.A0G(c53689QWx, 0);
        C52836PuF c52836PuF = (C52836PuF) this.A00;
        c52836PuF.A0A = c53689QWx;
        QQJ qqj = c52836PuF.A06;
        if (qqj != null) {
            qqj.A04(c53689QWx);
            c52836PuF.A06 = null;
        }
        C54138Qq1.A08(c52836PuF.A07.A00);
    }

    @Override // p000X.InterfaceC55952Rt8
    public void BxY(Exception exc) {
        if (this.f3174$t != 0) {
            throw AnonymousClass001.A0R("handleUiAction");
        }
        C24750yX.A0G(exc, 0);
        C18960nH.A0Q("OneCameraController", exc, "ConnectionListener.onConnectionException");
        C52836PuF c52836PuF = (C52836PuF) this.A00;
        QQJ qqj = c52836PuF.A06;
        if (qqj != null) {
            qqj.A03(exc);
            c52836PuF.A06 = null;
        }
        C54138Qq1.A07(exc, c52836PuF.A07.A00);
    }

    @Override // p000X.InterfaceC55952Rt8
    public void Bxb(String str, String str2) {
        if (this.f3174$t == 0) {
            C24750yX.A0I(str, str2);
            C54138Qq1.A06(null, str, str2, ((C52836PuF) this.A00).A07.A00);
        }
    }

    @Override // p000X.InterfaceC55952Rt8
    public void C0q() {
    }

    @Override // p000X.InterfaceC55952Rt8
    public void C0t(Exception exc) {
        if (this.f3174$t == 0) {
            C24750yX.A0G(exc, 0);
            C18960nH.A0Q("OneCameraController", exc, "ConnectionListener.onDisconnectionException");
            C54138Qq1.A07(exc, ((C52836PuF) this.A00).A07.A00);
        }
    }
}
