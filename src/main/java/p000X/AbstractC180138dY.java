package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.8dY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC180138dY {
    public static final boolean A00(FbUserSession fbUserSession, EnumC179928d3 enumC179928d3, Capabilities capabilities) {
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(capabilities, 1);
        C24750yX.A0G(enumC179928d3, 2);
        if (capabilities.A00(1)) {
            C1C7.A02(null, fbUserSession, 68022);
            boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326163375086552L);
            int iOrdinal = enumC179928d3.ordinal();
            if (iOrdinal == 1) {
                return zAc4;
            }
            if (iOrdinal == 0 && !zAc4) {
                return true;
            }
        }
        return false;
    }
}
