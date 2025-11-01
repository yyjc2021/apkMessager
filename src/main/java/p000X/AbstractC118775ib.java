package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.user.model.User;

/* renamed from: X.5ib */
/* loaded from: classes4.dex */
public abstract class AbstractC118775ib {
    /* JADX WARN: Removed duplicated region for block: B:28:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A00(FbUserSession fbUserSession, FbSharedPreferences fbSharedPreferences, User user, InterfaceC12750aj interfaceC12750aj, boolean z) {
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(fbSharedPreferences, 1);
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        if (!fbSharedPreferences.Ac7(C30721Ph.A0A, false)) {
            if (!z) {
                if (!((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(36314343624810873L)) {
                    if (user != null) {
                        boolean z2 = user.A2I ? false : true;
                        if (!((Boolean) interfaceC12750aj.get()).booleanValue() || !z2) {
                            return !r2.Ac4(36314343624745336L);
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }
}
