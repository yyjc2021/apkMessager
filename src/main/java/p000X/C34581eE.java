package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;

/* renamed from: X.1eE */
/* loaded from: classes2.dex */
public final class C34581eE {
    public final C273418w A01 = C273518x.A00(131142);
    public final C02P A02 = (C02P) C272118f.A01(131141);
    public final C273418w A00 = C273518x.A00(67365);

    public final boolean A00() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        return !((Boolean) this.A01.A00.get()).booleanValue() && this.A02 == C02P.A0Q && ((C34331dm) this.A00.A00.get()).A03(C1BN.A06(interfaceC90234Iy), 12);
    }
}
