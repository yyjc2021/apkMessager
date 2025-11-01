package p000X;

import com.facebook.messaging.business.inboxads.common.InboxAdsData;
import com.facebook.messaging.business.inboxads.common.InboxAdsMediaInfo;

/* renamed from: X.7ab */
/* loaded from: classes4.dex */
public final class C157777ab {
    public final C273418w A00 = C273318u.A00(101264);
    public final C273418w A01 = C273318u.A00(147704);

    public static final int A00(InboxAdsData inboxAdsData, C157777ab c157777ab) {
        InboxAdsMediaInfo inboxAdsMediaInfoA00 = AbstractC121995on.A00(inboxAdsData);
        C24750yX.A0C(inboxAdsMediaInfoA00);
        if (inboxAdsData.A07().size() != 1) {
            if (inboxAdsMediaInfoA00.A01().contains(EnumC121795oN.A03)) {
                return 3;
            }
            C273418w.A0G(c157777ab.A00);
            return C65G.A00(inboxAdsData) ? 3 : 1;
        }
        if (inboxAdsMediaInfoA00.A06 != null) {
            return 4;
        }
        if (inboxAdsMediaInfoA00.A01().contains(EnumC121795oN.A06)) {
            return 2;
        }
        C273418w.A0G(c157777ab.A00);
        return !C65G.A00(inboxAdsData) ? 0 : 2;
    }
}
