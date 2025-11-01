package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.Map;

/* loaded from: classes6.dex */
public final class DAX {
    public final C273418w A00 = AbstractC22354AkF.A0S();

    public static final C22724AqU A00(DAX dax) {
        return AbstractC22357AkI.A0S(dax.A00);
    }

    public static C22724AqU A01(DAX dax, Object obj) {
        C24750yX.A0G(obj, 0);
        return A00(dax);
    }

    public static final CommunityMessagingLoggerModel A02(ThreadSummary threadSummary) {
        return new CommunityMessagingLoggerModel(null, null, AbstractC22362AkN.A10(threadSummary), AbstractC22353AkE.A0y(threadSummary), C18O.A0g(threadSummary.A0i), null, "request_to_join_activity_banner", "thread_view", "request_to_join_banner", null, null, null);
    }

    public static final Map A03(ThreadSummary threadSummary) {
        return C18O.A0x("member_join_request_enabled", threadSummary.Aqk().A05 == C2Mz.A02 ? ConstantsKt.CAMERA_ID_BACK : ConstantsKt.CAMERA_ID_FRONT);
    }

    public final void A04(FbUserSession fbUserSession, ThreadSummary threadSummary) {
        A01(this, fbUserSession).A02(new CommunityMessagingLoggerModel(null, null, AbstractC22362AkN.A10(threadSummary), AbstractC22353AkE.A0y(threadSummary), C18O.A0g(threadSummary.A0i), null, null, "thread_member_requests_page", "member_requests_page_rendered", "thread_details", null, A03(threadSummary)));
    }

    public final void A05(FbUserSession fbUserSession, ThreadSummary threadSummary, boolean z) {
        C24750yX.A0I(fbUserSession, threadSummary);
        AbstractC22357AkI.A0S(this.A00).A03(new CommunityMessagingLoggerModel(null, null, AbstractC22362AkN.A10(threadSummary), AbstractC22353AkE.A0y(threadSummary), C18O.A0g(threadSummary.A0i), null, null, "thread_member_requests_page", z ? "members_join_request_enabled" : "members_join_request_disabled", "thread_details", null, null));
    }

    public final void A06(FbUserSession fbUserSession, ThreadSummary threadSummary, boolean z) {
        C24750yX.A0I(fbUserSession, threadSummary);
        AbstractC22357AkI.A0S(this.A00).A03(new CommunityMessagingLoggerModel(null, null, AbstractC22362AkN.A10(threadSummary), AbstractC22353AkE.A0y(threadSummary), C18O.A0g(threadSummary.A0i), null, null, "thread_member_requests_page", z ? "members_can_approve_enabled" : "members_can_approve_disabled", "thread_details", null, null));
    }

    public final void A07(FbUserSession fbUserSession, ThreadSummary threadSummary, boolean z) {
        String str;
        String str2;
        C22724AqU c22724AqUA01 = A01(this, fbUserSession);
        String strA10 = AbstractC22362AkN.A10(threadSummary);
        String strA0y = AbstractC22353AkE.A0y(threadSummary);
        String strA0g = C18O.A0g(threadSummary.A0i);
        if (z) {
            str = "accept_button";
            str2 = "approve_member_join_request";
        } else {
            str = "decline_button";
            str2 = "decline_member_join_request";
        }
        c22724AqUA01.A03(new CommunityMessagingLoggerModel(null, null, strA10, strA0y, strA0g, null, str, "thread_member_requests_page", str2, null, null, A03(threadSummary)));
    }

    public final void A08(String str, String str2) {
        AbstractC22357AkI.A0S(this.A00).A02(new CommunityMessagingLoggerModel(null, null, str, str2, null, null, null, "member_requests_community_page", "member_requests_community_page_rendered", "community_settings", null, null));
    }

    public final void A09(String str, String str2, String str3) {
        AbstractC22357AkI.A0S(this.A00).A02(new CommunityMessagingLoggerModel(null, null, str, str2, null, null, null, "member_requests_channel_list_page", "member_requests_channel_list_page_rendered", str3, null, null));
    }

    public final void A0A(String str, String str2, String str3, String str4) {
        AbstractC22357AkI.A0S(this.A00).A02(new CommunityMessagingLoggerModel(null, null, str, str2, null, null, "rtj_toggle", str4, "rtj_toggle_rendered", str3, null, null));
    }

    public final void A0B(String str, String str2, String str3, String str4, boolean z) {
        AbstractC22357AkI.A0S(this.A00).A03(new CommunityMessagingLoggerModel(null, null, str, str2, null, null, "rtj_toggle", str4, z ? "rtj_toggle_clicked_on" : "rtj_toggle_clicked_off", str3, null, null));
    }
}
