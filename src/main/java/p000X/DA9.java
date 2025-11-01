package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.communitymessaging.model.CommunityExtraData;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;

/* loaded from: classes6.dex */
public final class DA9 {
    public static final boolean A00(long j, int i) {
        return Capabilities.A01.A03(new long[]{j}).A00(i);
    }

    public static boolean A01(FbUserSession fbUserSession, C26140CTq c26140CTq) {
        AbstractC272018e.A05(83069);
        return A02(fbUserSession, c26140CTq, 9);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A02(FbUserSession fbUserSession, C26140CTq c26140CTq, int i) {
        int iOrdinal;
        CommunityExtraData communityExtraData;
        long jA0w;
        ThreadSummary threadSummary;
        ThreadKey threadKey;
        EnumC28011By enumC28011By = c26140CTq.A01;
        if (enumC28011By == null) {
            iOrdinal = -1;
        } else {
            AbstractC33023Fib abstractC33023Fib = AbstractC33023Fib.$redex_init_class;
            iOrdinal = enumC28011By.ordinal();
        }
        if (iOrdinal == 16) {
            ParcelableSecondaryData parcelableSecondaryData = c26140CTq.A03;
            if (parcelableSecondaryData != null && (communityExtraData = (CommunityExtraData) ParcelableSecondaryData.A01(parcelableSecondaryData, CommunityExtraData.class, null)) != null) {
                jA0w = communityExtraData.A00;
                if (jA0w != 0) {
                }
            }
        } else if (iOrdinal == 17 && (threadSummary = c26140CTq.A02) != null && (threadKey = threadSummary.A0g) != null) {
            jA0w = threadKey.A0w();
            if (jA0w != 0) {
                return ((C52712Wn) C1C7.A05(fbUserSession, 67855)).A00(i, jA0w);
            }
        }
        return false;
    }

    public static final boolean A03(FbUserSession fbUserSession, User user) {
        return C24750yX.areEqual(((FbUserSessionImpl) fbUserSession).A00, user.A17);
    }
}
