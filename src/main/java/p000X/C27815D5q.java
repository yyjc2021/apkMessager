package p000X;

import com.facebook.messaging.communitymessaging.model.CommunityExtraData;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;

/* renamed from: X.D5q */
/* loaded from: classes6.dex */
public final class C27815D5q {
    public static final long A00(C26140CTq c26140CTq) {
        int iOrdinal;
        CommunityExtraData communityExtraData;
        ThreadSummary threadSummary;
        ThreadKey threadKey;
        C24750yX.A0G(c26140CTq, 0);
        EnumC28011By enumC28011By = c26140CTq.A01;
        if (enumC28011By == null) {
            iOrdinal = -1;
        } else {
            AbstractC33024Fic abstractC33024Fic = AbstractC33024Fic.$redex_init_class;
            iOrdinal = enumC28011By.ordinal();
            if (iOrdinal == 16) {
                ParcelableSecondaryData parcelableSecondaryData = c26140CTq.A03;
                if (parcelableSecondaryData != null && (communityExtraData = (CommunityExtraData) ParcelableSecondaryData.A01(parcelableSecondaryData, CommunityExtraData.class, null)) != null) {
                    long j = communityExtraData.A00;
                    if (Long.valueOf(j) != null) {
                        return j;
                    }
                }
                throw AnonymousClass001.A0O();
            }
        }
        if (iOrdinal != 17 || (threadSummary = c26140CTq.A02) == null || (threadKey = threadSummary.A0g) == null) {
            return 0L;
        }
        return threadKey.A0w();
    }

    public static final long A01(C26140CTq c26140CTq) {
        int iOrdinal;
        CommunityExtraData communityExtraData;
        String str;
        Long lA0c;
        C24750yX.A0G(c26140CTq, 0);
        EnumC28011By enumC28011By = c26140CTq.A01;
        if (enumC28011By == null) {
            iOrdinal = -1;
        } else {
            AbstractC33024Fic abstractC33024Fic = AbstractC33024Fic.$redex_init_class;
            iOrdinal = enumC28011By.ordinal();
        }
        if (iOrdinal == 16) {
            ParcelableSecondaryData parcelableSecondaryData = c26140CTq.A03;
            if (parcelableSecondaryData == null || (communityExtraData = (CommunityExtraData) ParcelableSecondaryData.A01(parcelableSecondaryData, CommunityExtraData.class, null)) == null || (str = communityExtraData.A07) == null || (lA0c = C18O.A0c(str)) == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
        } else {
            if (iOrdinal != 17) {
                return 0L;
            }
            ThreadSummary threadSummary = c26140CTq.A02;
            if (threadSummary == null || (lA0c = Long.valueOf(threadSummary.A06)) == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
        }
        return lA0c.longValue();
    }
}
