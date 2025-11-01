package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.6Ho */
/* loaded from: classes4.dex */
public final class C131626Ho {
    public boolean A00(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        return ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340580843132475L);
    }

    public boolean A01(FbUserSession fbUserSession, ThreadKey threadKey) {
        C4A5 c4a5A03;
        long j;
        C24750yX.A0G(fbUserSession, 0);
        if (threadKey.A19()) {
            c4a5A03 = C1CO.A03();
            j = 72342019657375894L;
        } else {
            if (!threadKey.A1S()) {
                return false;
            }
            c4a5A03 = C1CO.A03();
            j = 72342019657310357L;
        }
        return C18N.A1X(c4a5A03, j);
    }

    public boolean A02(FbUserSession fbUserSession, ThreadKey threadKey) {
        C4A5 c4a5A03;
        long j;
        C24750yX.A0G(fbUserSession, 0);
        if (threadKey.A19()) {
            c4a5A03 = C1CO.A03();
            j = 72342019657244820L;
        } else {
            if (!threadKey.A1S()) {
                return false;
            }
            c4a5A03 = C1CO.A03();
            j = 72342019657506968L;
        }
        return ((MobileConfigUnsafeContext) c4a5A03).Ac4(j);
    }

    public boolean A03(ThreadKey threadKey) {
        if (threadKey.A15() && ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36321786803341477L)) {
            return true;
        }
        return threadKey.A1S() && ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340155641565514L);
    }
}
