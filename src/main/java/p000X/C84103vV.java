package p000X;

import com.facebook.messaging.communitymessaging.invitelink.model.CommunityMessagingInviteLinkData;
import com.facebook.quicklog.QuickPerformanceLogger;

/* renamed from: X.3vV */
/* loaded from: classes3.dex */
public final class C84103vV {
    public final C273418w A00 = C273518x.A00(16494);

    public static final QuickPerformanceLogger A00(C84103vV c84103vV) {
        return (QuickPerformanceLogger) c84103vV.A00.A00.get();
    }

    public final void A01(CommunityMessagingInviteLinkData communityMessagingInviteLinkData, String str) {
        A00(this).markerAnnotate(231285116, "end_reason", str);
        A00(this).markerAnnotate(231285116, "invite_group_id", String.valueOf(communityMessagingInviteLinkData.A0G));
        A00(this).markerAnnotate(231285116, "invite_community_id", String.valueOf(communityMessagingInviteLinkData.A0C));
        A00(this).markerEnd(231285116, (short) 4);
    }

    public final void A02(Long l, Long l2, String str) {
        A00(this).markerAnnotate(231285116, "end_reason", str);
        if (l2 != null) {
            A00(this).markerAnnotate(231285116, "invite_group_id", l2.longValue());
        }
        if (l != null) {
            A00(this).markerAnnotate(231285116, "invite_community_id", l.longValue());
        }
        A00(this).markerEnd(231285116, (short) 3);
    }

    public final void A03(String str) {
        A00(this).markerPoint(231285116, str);
    }
}
