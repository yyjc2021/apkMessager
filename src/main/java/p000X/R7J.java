package p000X;

import com.facebook.onecamera.outputcontrollers.camera.basic.BasicCameraOutputController;
import com.facebook.onecamera.outputcontrollers.touchgesture.basic.BasicTouchGestureOutputController;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class R7J implements InterfaceC55936Rsn {

    /* renamed from: $t */
    public final int f3175$t;

    public R7J(int i) {
        this.f3175$t = i;
    }

    @Override // p000X.InterfaceC55936Rsn
    public void Bdu(InterfaceC56103Rvt interfaceC56103Rvt, QND qnd) {
        int i;
        C51775P2g c51775P2g;
        InterfaceC56160Rwz p2m;
        switch (this.f3175$t) {
            case 0:
                boolean zA0Q = C24750yX.A0Q(0, interfaceC56103Rvt, qnd);
                qnd.A00(new C51678OxX(interfaceC56103Rvt));
                qnd.A00(new C51672OxP(interfaceC56103Rvt, false));
                C51666OxJ c51666OxJ = new C51666OxJ(interfaceC56103Rvt);
                c51666OxJ.A03 = AbstractC50863Ofy.A0U();
                c51666OxJ.A04 = AnonymousClass001.A0w();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                qnd.A00(c51666OxJ);
                qnd.A00(new C51665OxI(interfaceC56103Rvt));
                qnd.A00(new C51775P2g(interfaceC56103Rvt, false, zA0Q));
                qnd.A00(new C51772P2d(interfaceC56103Rvt));
                qnd.A00(new C51769P2a(interfaceC56103Rvt));
                qnd.A00(new C51664OxH(interfaceC56103Rvt));
                qnd.A00(new P2U(interfaceC56103Rvt));
                p2m = new P2M(interfaceC56103Rvt);
                qnd.A00(p2m);
                break;
            case 1:
                i = 0;
                boolean zA0Q2 = C24750yX.A0Q(0, interfaceC56103Rvt, qnd);
                qnd.A00(new P2Y(interfaceC56103Rvt, null));
                c51775P2g = new C51775P2g(interfaceC56103Rvt, zA0Q2, false);
                qnd.A00(c51775P2g);
                qnd.A00(new C51772P2d(interfaceC56103Rvt));
                qnd.A00(new C51665OxI(interfaceC56103Rvt));
                P2Z p2z = new P2Z(interfaceC56103Rvt);
                p2z.A00 = new C51794P2z(QYK.A01);
                C$StoreFenceHelper.DUMMY_VOLATILE = i;
                p2m = p2z;
                qnd.A00(p2m);
                break;
            case 2:
                i = 0;
                boolean zA0Q3 = C24750yX.A0Q(0, interfaceC56103Rvt, qnd);
                qnd.A00(new P2Y(interfaceC56103Rvt, null));
                QSH qsh = new QSH(interfaceC56103Rvt);
                c51775P2g = new C51775P2g(interfaceC56103Rvt, zA0Q3, false);
                c51775P2g.A0C = qsh;
                qnd.A00(c51775P2g);
                qnd.A00(new C51772P2d(interfaceC56103Rvt));
                qnd.A00(new C51665OxI(interfaceC56103Rvt));
                P2Z p2z2 = new P2Z(interfaceC56103Rvt);
                p2z2.A00 = new C51794P2z(QYK.A01);
                C$StoreFenceHelper.DUMMY_VOLATILE = i;
                p2m = p2z2;
                qnd.A00(p2m);
                break;
        }
    }

    @Override // p000X.InterfaceC55936Rsn
    public /* synthetic */ void Bdv(InterfaceC56103Rvt interfaceC56103Rvt, QNE qne) {
        switch (this.f3175$t) {
            case 1:
            case 2:
                C24750yX.A0I(interfaceC56103Rvt, qne);
                qne.A00(new P2I(interfaceC56103Rvt));
                qne.A00(new P2K(interfaceC56103Rvt));
                break;
        }
    }

    @Override // p000X.InterfaceC55936Rsn
    public /* synthetic */ void Bdw(InterfaceC56103Rvt interfaceC56103Rvt, QNF qnf) {
        P3E p3d;
        switch (this.f3175$t) {
            case 1:
                C24750yX.A0I(interfaceC56103Rvt, qnf);
                qnf.A00(new P3D(interfaceC56103Rvt));
                p3d = new P3C();
                p3d.A00 = interfaceC56103Rvt;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                break;
            case 2:
                C24750yX.A0I(interfaceC56103Rvt, qnf);
                p3d = new P3D(interfaceC56103Rvt);
                break;
            default:
                return;
        }
        qnf.A00(p3d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC55936Rsn
    public /* synthetic */ void Bdx(InterfaceC56103Rvt interfaceC56103Rvt, QNG qng) {
        BasicCameraOutputController basicCameraOutputController;
        switch (this.f3175$t) {
            case 1:
                boolean zA0V = C24750yX.A0V(interfaceC56103Rvt, qng);
                qng.A00(new BasicCameraOutputController(interfaceC56103Rvt));
                BasicTouchGestureOutputController basicTouchGestureOutputController = new BasicTouchGestureOutputController(interfaceC56103Rvt);
                basicTouchGestureOutputController.A00 = zA0V;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                basicCameraOutputController = basicTouchGestureOutputController;
                break;
            case 2:
                C24750yX.A0I(interfaceC56103Rvt, qng);
                basicCameraOutputController = new BasicCameraOutputController(interfaceC56103Rvt);
                break;
            default:
                return;
        }
        qng.A00(basicCameraOutputController);
    }

    @Override // p000X.InterfaceC55936Rsn
    public /* synthetic */ void Bdy(InterfaceC56103Rvt interfaceC56103Rvt, C52870Puq c52870Puq) {
        AbstractC54465R6y c174988Ev;
        switch (this.f3175$t) {
            case 1:
                C24750yX.A0I(interfaceC56103Rvt, c52870Puq);
                c174988Ev = new P35(interfaceC56103Rvt);
                break;
            case 2:
                C24750yX.A0I(interfaceC56103Rvt, c52870Puq);
                C90R c90r = new C90R();
                c90r.A00 = interfaceC56103Rvt;
                c52870Puq.A01(c90r);
                c52870Puq.A01(new P35(interfaceC56103Rvt));
                c174988Ev = new C174988Ev();
                c174988Ev.A00 = interfaceC56103Rvt;
                break;
            default:
                return;
        }
        c52870Puq.A01(c174988Ev);
    }
}
