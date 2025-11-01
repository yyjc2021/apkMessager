package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.adminactions.logging.AdminActionsLoggingExtras;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.model.CommunityExtraData;
import com.facebook.messaging.communitymessaging.model.MemberInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import com.facebook.xapp.messaging.profile.logging.ContextualProfileLoggingData;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import java.util.HashMap;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.D4p */
/* loaded from: classes6.dex */
public final class C27795D4p {
    public static final C27795D4p A00 = new C27795D4p();

    public final void A00(Context context, View view, C0X0 c0x0, FbUserSession fbUserSession, EnumC28011By enumC28011By, ThreadKey threadKey, C2MG c2mg, User user, ParcelableSecondaryData parcelableSecondaryData, String str) throws NumberFormatException {
        Long lValueOf;
        String str2;
        C24750yX.A0G(c2mg, 8);
        C8VI c8vi = (C8VI) AbstractC272018e.A07(context, 65790);
        InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view);
        boolean zA0b = ThreadKey.A0b(threadKey);
        Map mapA0x = C18O.A0x("entrypoint", "messenger:channel_member_list");
        C27797D4s c27797D4sA02 = parcelableSecondaryData != null ? ParcelableSecondaryData.A02(parcelableSecondaryData) : new C27797D4s();
        int iOrdinal = c2mg.ordinal();
        MemberInfo memberInfo = new MemberInfo();
        memberInfo.A00 = iOrdinal;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c27797D4sA02.A02(memberInfo);
        ParcelableSecondaryData parcelableSecondaryDataA00 = C27797D4s.A00(new AdminActionsLoggingExtras("member_list_community", "channel_member_list", null, mapA0x), c27797D4sA02);
        C24750yX.A0F(parcelableSecondaryDataA00);
        ImmutableMap immutableMap = RegularImmutableMap.A03;
        String str3 = "community_member_list";
        C2N6.A07(immutableMap, "metadata");
        if (zA0b) {
            c8vi.A02(context, c0x0, fbUserSession, enumC28011By, threadKey, user, parcelableSecondaryData, new ContextualProfileLoggingData(threadKey, immutableMap, "community_member_list", "user_list_item", false));
        } else {
            C8VI.A00(context, c0x0, fbUserSession, interfaceC875145mA00, enumC28011By, threadKey, c8vi, user, parcelableSecondaryDataA00, new ContextualProfileLoggingData(threadKey, immutableMap, "community_member_list", "user_list_item", false), false);
        }
        CommunityExtraData communityExtraDataA0a = parcelableSecondaryData != null ? AbstractC22358AkJ.A0a(parcelableSecondaryData) : null;
        C22724AqU c22724AqUA0a = AbstractC165627oS.A0a();
        Cxj cxj = (Cxj) AbstractC272018e.A05(83049);
        String str4 = null;
        if (communityExtraDataA0a != null) {
            lValueOf = Long.valueOf(communityExtraDataA0a.A00);
            str4 = communityExtraDataA0a.A07;
        } else {
            lValueOf = null;
        }
        String strValueOf = String.valueOf(lValueOf);
        String strValueOf2 = String.valueOf(str4);
        String strA0g = C18O.A0g(threadKey);
        String str5 = user.A17;
        if (enumC28011By == EnumC28011By.A0F) {
            str2 = "community_member_profile";
        } else {
            str2 = "channel_member_profile";
            str3 = "channel_member_list";
        }
        c22724AqUA0a.A03(new CommunityMessagingLoggerModel(null, null, strValueOf, strValueOf2, strA0g, str5, str2, str3, "render_profile_menu", "messenger", null, C18O.A0x("search_session_id", str)));
        if (str5 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        cxj.A01(str5);
    }

    public final void A01(Context context, View view, C0X0 c0x0, FbUserSession fbUserSession, ThreadSummary threadSummary, User user) throws NumberFormatException {
        C24750yX.A0G(user, 0);
        C271918d c271918dA00 = C271918d.A00(82505);
        C8VI c8vi = (C8VI) AbstractC272018e.A07(context, 65790);
        ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary);
        ImmutableMap immutableMapM424of = ImmutableMap.m424of((Object) "group_member_tab_type", (Object) (threadKeyA0b.A15() ? "ADMIN" : "MEMBERS"));
        C24750yX.A0C(immutableMapM424of);
        ContextualProfileLoggingData contextualProfileLoggingData = new ContextualProfileLoggingData(threadKeyA0b, immutableMapM424of, "thread_setting_member_list", "user_list_item", false);
        C1CQ c1cq = user.A0e;
        if (c1cq != C1CQ.CANNOT_REQUEST) {
            if (!AbstractC93754aD.A1Y(((C27746D2h) C272118f.A01(66944)).A00) && C18N.A1X(C1CO.A08(), 36324011596076135L)) {
                boolean zEquals = c1cq.equals(C1CQ.ARE_FRIENDS);
                C2KO c2ko = C2KO.A1L;
                if (zEquals) {
                    c2ko = C2KO.A0A;
                }
                C22583Ao2 c22583Ao2 = (C22583Ao2) c271918dA00.get();
                C2KL c2kl = C2KL.SINGLE_CLICK;
                C2KN c2kn = C2KN.A09;
                C2KS c2ks = C2KS.A12;
                String str = user.A17;
                c22583Ao2.A03(null, c2kn, c2ko, c2ks, c2kl, AbstractC93734aB.A09(str), false);
                if (c1cq.equals(C1CQ.INCOMING_REQUEST)) {
                    C22583Ao2 c22583Ao22 = (C22583Ao2) c271918dA00.get();
                    long j = Long.parseLong(str);
                    Pj5 pj5 = Pj5.A05;
                    C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c22583Ao22.A00), "friend_request_navigate_to_profile");
                    if (c62112rgA0A.isSampled()) {
                        AbstractC22363AkO.A16(pj5, c62112rgA0A, j);
                    }
                }
            }
        }
        C27797D4s c27797D4s = new C27797D4s();
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("entrypoint", "messenger:channel_member_list");
        C8VI.A00(view.getContext(), c0x0, fbUserSession, null, threadSummary.A0c, threadKeyA0b, c8vi, user, C27797D4s.A00(new AdminActionsLoggingExtras("member_list_channel", null, null, mapA0w), c27797D4s), contextualProfileLoggingData, true);
        if (ThreadKey.A0a(threadKeyA0b)) {
            AbstractC165627oS.A0a().A03(new CommunityMessagingLoggerModel(null, null, AbstractC22362AkN.A10(threadSummary), null, AbstractC22353AkE.A0x(threadKeyA0b), user.A17, "channel_member_profile", "channel_member_list", "render_profile_menu", "messenger", null, null));
        }
        if (C2TH.A08(threadSummary)) {
            C272118f.A01(100340);
            C30185ECc.A08(fbUserSession, AbstractC165617oR.A0j(threadKeyA0b), 9, AbstractC22358AkJ.A0B(user), ((C113355Tl) AbstractC272018e.A05(100163)).A09(threadSummary));
        }
    }
}
