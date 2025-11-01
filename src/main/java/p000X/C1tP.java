package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.1tP */
/* loaded from: classes2.dex */
public final class C1tP {
    public final boolean A00(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        return ((Boolean) AbstractC272018e.A05(98344)).booleanValue() && C18N.A1X(C1CO.A08(), 36320055932239823L);
    }

    public final boolean A01(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        return A02(fbUserSession, false) && ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36320055931846601L);
    }

    public final boolean A02(FbUserSession fbUserSession, boolean z) {
        C24750yX.A0G(fbUserSession, 0);
        return A03(fbUserSession, z) || ((C1tQ) AbstractC272018e.A05(67912)).A01(fbUserSession, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A03(FbUserSession fbUserSession, boolean z) {
        boolean zAcD;
        C24750yX.A0G(fbUserSession, 0);
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        if (!((Boolean) AbstractC272018e.A05(98344)).booleanValue()) {
            return false;
        }
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
        if (!mobileConfigUnsafeContext.Ac4(36320055931256772L)) {
            return false;
        }
        if (!z) {
            C1DO c1do = C1DO.A0A;
            if (!mobileConfigUnsafeContext.AcD(c1do, 36320055931977675L) && !mobileConfigUnsafeContext.AcD(c1do, 36320055932043212L) && !mobileConfigUnsafeContext.AcD(c1do, 36320055932108749L)) {
                zAcD = mobileConfigUnsafeContext.AcD(c1do, 36320055932174286L);
                if (zAcD) {
                }
            }
        } else if (!mobileConfigUnsafeContext.Ac4(36320055931977675L) && !mobileConfigUnsafeContext.Ac4(36320055932043212L) && !mobileConfigUnsafeContext.Ac4(36320055932108749L)) {
            zAcD = mobileConfigUnsafeContext.Ac4(36320055932174286L);
            if (zAcD) {
                return false;
            }
        }
        return true;
    }
}
