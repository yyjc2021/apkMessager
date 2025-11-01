package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.67Z, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C67Z implements C67T {
    public static final C67Z A00 = new C67Z();

    /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
    @Override // p000X.C67T
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ AbstractC187598s8 A4p(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC21890AcA interfaceC21890AcA, Capabilities capabilities, C6D4 c6d4, int i, int i2) {
        boolean z;
        Integer numAzt;
        C24750yX.A0G(interfaceC165077nI, 1);
        if (!C6DK.A02(interfaceC165077nI, i)) {
            return null;
        }
        if ((interfaceC165077nI.Azt(i) == null || ((numAzt = interfaceC165077nI.Azt(i)) != null && numAzt.intValue() == 0)) && interfaceC165077nI.AzH(i) <= 0) {
            int iAzI = interfaceC165077nI.AzI(i);
            z = (iAzI & 1) == 1 && (iAzI & 3) != 3;
        }
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return C6DO.A00.A01(c6dj, new C6DP(), Boolean.valueOf(((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36321803982882984L)), interfaceC165077nI.Aqj(i), interfaceC165077nI.Aqg(i), z);
    }
}
