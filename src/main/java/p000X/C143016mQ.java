package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.6mQ */
/* loaded from: classes4.dex */
public final class C143016mQ {
    public static final boolean A00(FbUserSession fbUserSession, ThreadKey threadKey) {
        long j;
        C24750yX.A0G(fbUserSession, 0);
        C4A5 c4a5A03 = C1CO.A03();
        if (threadKey != null) {
            if (threadKey.A15()) {
                j = 72340851426138120L;
            } else if (threadKey.A1R()) {
                j = 72340851426465805L;
            } else if (threadKey.A1H() || threadKey.A18()) {
                j = 72340851426924560L;
            }
            return ((MobileConfigUnsafeContext) c4a5A03).Ac4(j);
        }
        return false;
    }
}
