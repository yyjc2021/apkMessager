package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.1bT */
/* loaded from: classes2.dex */
public final class C33201bT {
    public final C273418w A00;
    public final C273418w A01;
    public final FbUserSession A02;

    public C33201bT(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A02 = fbUserSession;
        this.A00 = C273318u.A00(68398);
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 68392);
    }

    public final Integer A00() {
        this.A00.A00.get();
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36314150351151227L)) {
            return C0RG.A01;
        }
        this.A01.A00.get();
        return C33221bV.A00() ? C0RG.A0C : C0RG.A00;
    }
}
