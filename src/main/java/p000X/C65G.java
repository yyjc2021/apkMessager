package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.inboxads.common.InboxAdsData;
import com.facebook.messaging.business.inboxads.common.InboxAdsMediaInfo;

/* renamed from: X.65G */
/* loaded from: classes4.dex */
public final class C65G {
    public static final boolean A00(InboxAdsData inboxAdsData) {
        InboxAdsMediaInfo inboxAdsMediaInfoA00 = AbstractC121995on.A00(inboxAdsData);
        C24750yX.A0C(inboxAdsMediaInfoA00);
        return C65H.A00(inboxAdsMediaInfoA00) && inboxAdsData.A0C.booleanValue();
    }

    public final boolean A01(FbUserSession fbUserSession, InboxAdsData inboxAdsData) {
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, inboxAdsData);
        if (A00(inboxAdsData) && C18N.A1X(C1CO.A08(), 36310731570545946L)) {
            return zA0Q;
        }
        return false;
    }
}
