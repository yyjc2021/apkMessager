package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.6sN */
/* loaded from: classes4.dex */
public final class C146316sN {
    public final boolean A00(FbUserSession fbUserSession, ThreadKey threadKey) {
        C24750yX.A0G(fbUserSession, 0);
        if (threadKey == null || !threadKey.A16()) {
            return false;
        }
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        return mobileConfigUnsafeContext.Ac4(36323440365490385L) || mobileConfigUnsafeContext.Ac4(36323440365883602L);
    }
}
