package p000X;

import android.content.Context;

/* renamed from: X.1YW, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1YW {
    public static C32101Ya A00;
    public static C0NX A01;
    public static final C1YW A02 = new C1YW();

    public static final C32101Ya A00(Context context, InterfaceC12540aG interfaceC12540aG, C4JT c4jt, C4DV c4dv, C0NX c0nx, InterfaceC12750aj interfaceC12750aj) {
        C24750yX.A0G(context, 0);
        C24750yX.A0G(c0nx, 3);
        C1YW c1yw = A02;
        A01 = c0nx;
        if (A00 == null) {
            synchronized (c1yw) {
                if (A00 == null) {
                    C61642qt c61642qt = interfaceC12540aG != null ? new C61642qt(context, interfaceC12540aG, c4jt, c4dv) : new C61642qt(context);
                    if (interfaceC12750aj == null) {
                        interfaceC12750aj = new InterfaceC12750aj() { // from class: X.3am
                            @Override // p000X.InterfaceC12750aj
                            public /* bridge */ /* synthetic */ Object get() {
                                return new InterfaceC162717jF() { // from class: X.7d6
                                    @Override // p000X.InterfaceC162717jF
                                    public void CNU(C186398pv c186398pv, C5J5 c5j5) {
                                    }
                                };
                            }
                        };
                    }
                    C24750yX.A0G(interfaceC12750aj, 0);
                    c61642qt.A02 = interfaceC12750aj;
                    c61642qt.A05 = new C62302s0(context, 35);
                    C1YZ c1yz = C1YZ.A00;
                    C24750yX.A0G(c1yz, 0);
                    c61642qt.A07 = c1yz;
                    A00 = new C32101Ya(c61642qt);
                }
            }
        }
        return A00;
    }
}
