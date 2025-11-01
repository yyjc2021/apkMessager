package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.9iW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC202179iW {
    /* JADX WARN: Removed duplicated region for block: B:21:0x0054 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A00(Context context, FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary) {
        Capabilities capabilities;
        boolean zA15;
        MobileConfigUnsafeContext mobileConfigUnsafeContext;
        long j;
        boolean z;
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0H(threadKey, 1, context);
        C4A5 c4a5A03 = C1CO.A03();
        C271818c c271818cA00 = C271818c.A00(67766);
        if (threadSummary != null && (capabilities = threadSummary.A13) != null && ((zA15 = threadKey.A15()) || ((C78O) c271818cA00.get()).A01(fbUserSession, threadKey, capabilities))) {
            if (threadKey.A1R() || threadKey.A1P()) {
                mobileConfigUnsafeContext = (MobileConfigUnsafeContext) c4a5A03;
                if (mobileConfigUnsafeContext.Ac4(72341736189337170L)) {
                    j = 72341736189730390L;
                    if (!mobileConfigUnsafeContext.Ac4(j)) {
                        return true;
                    }
                }
            } else {
                if (!zA15) {
                    c271818cA00.get();
                    if (!AbstractC31971Xk.A00(context)) {
                        z = AbstractC40721qH.A00(context);
                    }
                    return C78O.A00(fbUserSession, threadKey, true, z, true, false);
                }
                mobileConfigUnsafeContext = (MobileConfigUnsafeContext) c4a5A03;
                if (mobileConfigUnsafeContext.Ac4(72341736189337170L)) {
                    j = 72341736189795927L;
                    if (!mobileConfigUnsafeContext.Ac4(j)) {
                    }
                }
            }
        }
        return false;
    }
}
