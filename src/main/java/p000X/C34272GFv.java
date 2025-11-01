package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;

/* renamed from: X.GFv */
/* loaded from: classes7.dex */
public final class C34272GFv {
    public static final String A00(FbUserSession fbUserSession, ThreadSummary threadSummary) {
        C51b c51bA0t;
        C24750yX.A0G(fbUserSession, 1);
        ThreadKey threadKey = threadSummary.A0i;
        if (threadKey.A1C()) {
            c51bA0t = C1070551c.A01(threadSummary);
        } else if (threadKey.A12()) {
            c51bA0t = C51b.A07;
        } else if (ThreadKey.A0a(threadKey)) {
            c51bA0t = C51b.A05;
        } else {
            User userA02 = ((C1072752b) C1C7.A05(fbUserSession, 49244)).A02(threadKey);
            if (userA02 == null) {
                return XplatRemoteAsset.UNKNOWN;
            }
            c51bA0t = ECF.A0t(userA02);
        }
        return c51bA0t.loggingName;
    }
}
