package p000X;

import com.facebook.messaging.communitymessaging.model.CommunityExtraData;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;

/* loaded from: classes7.dex */
public abstract class GFS {
    public static final long A00(EnumC28011By enumC28011By, ThreadSummary threadSummary, ParcelableSecondaryData parcelableSecondaryData) {
        int iOrdinal;
        CommunityExtraData communityExtraData;
        ThreadKey threadKey;
        if (enumC28011By == null) {
            iOrdinal = -1;
        } else {
            AbstractC33244FmK abstractC33244FmK = AbstractC33244FmK.$redex_init_class;
            iOrdinal = enumC28011By.ordinal();
        }
        if (iOrdinal == 16) {
            if (parcelableSecondaryData == null || (communityExtraData = (CommunityExtraData) ParcelableSecondaryData.A01(parcelableSecondaryData, CommunityExtraData.class, null)) == null) {
                return 0L;
            }
            return communityExtraData.A00;
        }
        if (iOrdinal != 17 || threadSummary == null || (threadKey = threadSummary.A0g) == null) {
            return 0L;
        }
        return threadKey.A0w();
    }

    public static final Long A01(EnumC28011By enumC28011By, ThreadSummary threadSummary, ParcelableSecondaryData parcelableSecondaryData) throws NumberFormatException {
        int iOrdinal;
        CommunityExtraData communityExtraDataA0a;
        String str;
        long j;
        if (enumC28011By == null) {
            iOrdinal = -1;
        } else {
            AbstractC33244FmK abstractC33244FmK = AbstractC33244FmK.$redex_init_class;
            iOrdinal = enumC28011By.ordinal();
        }
        if (iOrdinal != 16) {
            if (iOrdinal != 17 || threadSummary == null) {
                return null;
            }
            j = threadSummary.A06;
        } else {
            if (parcelableSecondaryData == null || (communityExtraDataA0a = AbstractC22358AkJ.A0a(parcelableSecondaryData)) == null || (str = communityExtraDataA0a.A07) == null) {
                return null;
            }
            j = Long.parseLong(str);
        }
        return Long.valueOf(j);
    }
}
