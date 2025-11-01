package p000X;

/* loaded from: classes10.dex */
public class P2I extends P37 implements InterfaceC56126RwR {
    public static final void A00(Class cls) {
        C18960nH.A0E("BasicInputCoordinator", AnonymousClass001.A0e(" is not available!  There may be a misconfiguration in the OneCamera camera factory.", AbstractC44811L6q.A0o(cls)));
    }

    @Override // p000X.AbstractC54466R6z
    public void A0C() {
        Class cls;
        P3F p3f = InterfaceC56133RwY.A00;
        InterfaceC56103Rvt interfaceC56103Rvt = ((P37) this).A00;
        if (interfaceC56103Rvt.BVx(p3f)) {
            P3F p3f2 = InterfaceC56152Rwr.A00;
            if (interfaceC56103Rvt.BVx(p3f2)) {
                InterfaceC56160Rwz interfaceC56160RwzAfJ = interfaceC56103Rvt.AfJ(p3f);
                C24750yX.A0C(interfaceC56160RwzAfJ);
                InterfaceC56152Rwr interfaceC56152Rwr = (InterfaceC56152Rwr) InterfaceC56103Rvt.A01(interfaceC56103Rvt, p3f2);
                C54043Qmt c54043Qmt = ((P2Y) ((InterfaceC56133RwY) interfaceC56160RwzAfJ)).A02;
                C24750yX.A0C(c54043Qmt);
                InterfaceC56020RuQ interfaceC56020RuQBHK = interfaceC56152Rwr.BHK();
                C24750yX.A0C(interfaceC56020RuQBHK);
                QWR qwr = c54043Qmt.A0S;
                boolean z = c54043Qmt.A0T;
                R8J r8j = new R8J(interfaceC56020RuQBHK, qwr);
                if (z) {
                    qwr.A00 = r8j;
                    return;
                } else {
                    qwr.A01 = r8j;
                    return;
                }
            }
            cls = InterfaceC56152Rwr.class;
        } else {
            cls = InterfaceC56133RwY.class;
        }
        A00(cls);
    }

    @Override // p000X.InterfaceC56159Rwy
    public P39 Auq() {
        return InterfaceC56126RwR.A04;
    }
}
