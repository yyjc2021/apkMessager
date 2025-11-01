package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* loaded from: classes9.dex */
public final class NDS {
    public final FbNetworkManager A00 = (FbNetworkManager) C272118f.A01(65824);
    public final C0M4 A01 = C271818c.A00(131281);
    public final NNH A03 = (NNH) C272118f.A01(132535);
    public final C0M4 A02 = C271918d.A00(83179);

    public static boolean A00(FbUserSession fbUserSession, NDS nds, long j) {
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        long jAxI = mobileConfigUnsafeContext.AxI(36592614556369934L) * 1048576;
        if (j > jAxI) {
            C46799MQm c46799MQmA02 = nds.A03.A02(fbUserSession);
            Integer num = c46799MQmA02.A01;
            MGY mgy = c46799MQmA02.A00;
            if (num.equals(C0RG.A0C)) {
                if (!nds.A00.A0Q()) {
                    jAxI = 26214400;
                }
                int iOrdinal = mgy.ordinal();
                if ((iOrdinal == 5 || iOrdinal == 4) && j <= jAxI) {
                    return true;
                }
            }
            long jAxI2 = mobileConfigUnsafeContext.AxI(36592176475669071L) * 1048576;
            if (!nds.A00.A0P() || j > jAxI2) {
                return false;
            }
        }
        return true;
    }
}
