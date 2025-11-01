package p000X;

import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.9yU */
/* loaded from: classes5.dex */
public final class C209739yU {
    public static final void A00(ThreadKey threadKey, String str) {
        CommunityMessagingLoggerModel communityMessagingLoggerModel = new CommunityMessagingLoggerModel(CO8.A0R, Pj8.A0V, null, null, C18O.A0g(threadKey), null, null, "thread_view", str, null, null, null);
        if (threadKey.A1H() && ((C34781ei) C272118f.A01(67762)).A0r()) {
            AbstractC165627oS.A0a().A03(communityMessagingLoggerModel);
        }
    }
}
