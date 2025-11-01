package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.MXa */
/* loaded from: classes9.dex */
public final class C46936MXa {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public InterfaceC50570OZf A03;

    public InterfaceC50570OZf A00() {
        InterfaceC50570OZf interfaceC50570OZf = this.A03;
        if (interfaceC50570OZf != null) {
            return interfaceC50570OZf;
        }
        InterfaceC12540aG interfaceC12540aGA0K = AbstractC93754aD.A0K();
        C46916MWe c46916MWe = new C46916MWe();
        c46916MWe.A00 = interfaceC12540aGA0K;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        O1M o1m = new O1M();
        o1m.A00 = c46916MWe;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = o1m;
        return o1m;
    }
}
