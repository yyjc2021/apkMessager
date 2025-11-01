package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.67W, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C67W implements C67T {
    public static final C67W A01 = new C67W();
    public static final C273418w A00 = C273518x.A00(65574);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C67T
    public /* bridge */ /* synthetic */ AbstractC187598s8 A4p(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC21890AcA interfaceC21890AcA, Capabilities capabilities, C6D4 c6d4, int i, int i2) {
        C24750yX.A0G(interfaceC165077nI, 1);
        int iAzB = interfaceC165077nI.AzB(i);
        Context contextA00 = FbInjector.A00();
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        if (!((MobileConfigUnsafeContext) C1CO.A08()).AcD(C1DO.A0A, 36320661523939999L) || Integer.valueOf(iAzB) == null || iAzB != 47 || c6dj == 0 || C18N.A04((ECS) c6dj) <= 0) {
            return null;
        }
        int iAZp = c6dj.AZp(0);
        if (iAZp != 1 && iAZp != 2 && iAZp != 3 && iAZp != 4 && iAZp != 5 && iAZp != 6 && iAZp != 7 && iAZp != 10 && iAZp != 11 && iAZp != 12 && iAZp != 13 && iAZp != 14 && iAZp != 15) {
            return null;
        }
        C131206Fh c131206Fh = new C131206Fh();
        c131206Fh.A00 = AbstractC93744aC.A0k(AbstractC93744aC.A06(A00), 2132021562);
        return c131206Fh;
    }
}
