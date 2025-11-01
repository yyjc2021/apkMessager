package p000X;

import android.app.Application;

/* renamed from: X.0t2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C22260t2 implements InterfaceC21720s7 {
    public final Application A00;
    public final InterfaceC12750aj A01;
    public final C24320xZ A02;

    @Override // p000X.InterfaceC21720s7
    public void A7l(C20970qr c20970qr, Integer num) {
        C24750yX.A0G(c20970qr, 1);
    }

    @Override // p000X.InterfaceC21720s7
    public void A7m(C0r3 c0r3, C21710s6 c21710s6) {
        C24750yX.A0G(c0r3, 1);
        c0r3.A0B = this.A02.A02.A7T ? new C17T(this, 16) : null;
    }

    public C22260t2(Application application, C24320xZ c24320xZ, InterfaceC12750aj interfaceC12750aj) {
        this.A00 = application;
        this.A02 = c24320xZ;
        this.A01 = interfaceC12750aj;
    }
}
