package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.5TP, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C5TP {
    /* JADX WARN: Removed duplicated region for block: B:17:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A00(FbUserSession fbUserSession, ThreadKey threadKey, Capabilities capabilities) {
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(threadKey, 1);
        if (ThreadKey.A0q(threadKey)) {
            if (capabilities.A00(256) && !capabilities.A00(21) && (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342204340773294L) || ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323766786675342L))) {
                return true;
            }
        } else if (threadKey.A1B()) {
            if (!((MobileConfigUnsafeContext) C1CO.A03()).AcD(C1DO.A0A, 72342204341756337L)) {
                if (threadKey.A1C() || threadKey.A1A()) {
                }
            }
        }
        return false;
    }

    public static final boolean A01(Capabilities capabilities) {
        C24750yX.A0G(capabilities, 1);
        return capabilities.A00(245) && C18N.A1X(C1CO.A08(), 36323766782939758L);
    }
}
