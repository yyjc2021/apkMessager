package p000X;

import android.view.MenuItem;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.invitelink.CommunityMessagingInviteLinkJoinBottomSheetFragment;
import com.facebook.messaging.communitymessaging.invitelink.model.CommunityMessagingInviteLinkData;
import com.facebook.messaging.communitymessaging.plugins.adminonboarding.adminsuggestedactions.AdminSuggestedActionsViewBinderImplementation;
import com.facebook.messaging.wellbeing.unknowncontact.messagerequests.threadlist.MessageRequestsHomeFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.user.model.UserKey;
import kotlin.jvm.functions.Function0;

/* loaded from: classes6.dex */
public final class DEf implements MenuItem.OnMenuItemClickListener {

    /* renamed from: $t */
    public final int f1173$t;
    public final Object A00;

    public DEf(Object obj, int i) {
        this.f1173$t = i;
        this.A00 = obj;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) {
        Function0 function0;
        String str;
        switch (this.f1173$t) {
            case 0:
                function0 = ((C24803Blg) this.A00).A06;
                break;
            case 1:
                C27347Ct7 c27347Ct7 = ((C25181Brm) this.A00).A03;
                CommunityMessagingInviteLinkJoinBottomSheetFragment communityMessagingInviteLinkJoinBottomSheetFragment = c27347Ct7.A01;
                CHG chg = MigBottomSheetDialogFragment.A00;
                CommunityMessagingInviteLinkData communityMessagingInviteLinkData = communityMessagingInviteLinkJoinBottomSheetFragment.A03;
                str = "inviteLinkData";
                if (communityMessagingInviteLinkData != null) {
                    Long l = communityMessagingInviteLinkData.A0C;
                    if (l == null) {
                        return true;
                    }
                    C41681s6 c41681s6 = c27347Ct7.A00;
                    long jLongValue = l.longValue();
                    HRJ hrj = (HRJ) AbstractC165607oQ.A13(c41681s6.A0C, 65696);
                    C0X0 parentFragmentManager = communityMessagingInviteLinkJoinBottomSheetFragment.getParentFragmentManager();
                    CommunityMessagingInviteLinkData communityMessagingInviteLinkData2 = communityMessagingInviteLinkJoinBottomSheetFragment.A03;
                    if (communityMessagingInviteLinkData2 != null) {
                        String strValueOf = String.valueOf(communityMessagingInviteLinkData2.A0C);
                        hrj.D9r(parentFragmentManager, EnumC113335Tj.A07, AbstractC22364AkP.A0S(jLongValue), UserKey.A00(C18O.A0c(((FbUserSessionImpl) communityMessagingInviteLinkJoinBottomSheetFragment.fbUserSession).A02)), EnumC113315Th.A0M, strValueOf);
                        return true;
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 2:
                C27346Ct6 c27346Ct6 = ((C25173Bre) this.A00).A01;
                CommunityMessagingInviteLinkJoinBottomSheetFragment communityMessagingInviteLinkJoinBottomSheetFragment2 = c27346Ct6.A01;
                CHG chg2 = MigBottomSheetDialogFragment.A00;
                CommunityMessagingInviteLinkData communityMessagingInviteLinkData3 = communityMessagingInviteLinkJoinBottomSheetFragment2.A03;
                str = "inviteLinkData";
                if (communityMessagingInviteLinkData3 != null) {
                    Long l2 = communityMessagingInviteLinkData3.A0C;
                    if (l2 == null) {
                        return true;
                    }
                    C41681s6 c41681s62 = c27346Ct6.A00;
                    long jLongValue2 = l2.longValue();
                    HRJ hrj2 = (HRJ) AbstractC165607oQ.A13(c41681s62.A0C, 65696);
                    C0X0 parentFragmentManager2 = communityMessagingInviteLinkJoinBottomSheetFragment2.getParentFragmentManager();
                    CommunityMessagingInviteLinkData communityMessagingInviteLinkData4 = communityMessagingInviteLinkJoinBottomSheetFragment2.A03;
                    if (communityMessagingInviteLinkData4 != null) {
                        String strValueOf2 = String.valueOf(communityMessagingInviteLinkData4.A0C);
                        hrj2.D9r(parentFragmentManager2, EnumC113335Tj.A07, AbstractC22364AkP.A0S(jLongValue2), UserKey.A00(C18O.A0c(((FbUserSessionImpl) communityMessagingInviteLinkJoinBottomSheetFragment2.fbUserSession).A02)), EnumC113315Th.A0M, strValueOf2);
                        return true;
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 3:
                C27303CsI c27303CsI = ((C24669BjW) this.A00).A03;
                AdminSuggestedActionsViewBinderImplementation adminSuggestedActionsViewBinderImplementation = c27303CsI.A02;
                FbUserSession fbUserSession = adminSuggestedActionsViewBinderImplementation.A01;
                InterfaceC875145m interfaceC875145m = adminSuggestedActionsViewBinderImplementation.A02;
                long j = c27303CsI.A00;
                String str2 = c27303CsI.A03;
                C22724AqU c22724AqUA0S = AbstractC22357AkI.A0S(c27303CsI.A01);
                C24750yX.A0I(fbUserSession, interfaceC875145m);
                C24750yX.A0G(c22724AqUA0S, 4);
                c22724AqUA0S.A03(new CommunityMessagingLoggerModel(null, null, String.valueOf(j), null, null, null, null, "channel_list", "community_intro_card_edit_tap", null, null, null));
                AbstractC26332Cbj.A00(interfaceC875145m, str2, j);
                return true;
            case 4:
                function0 = ((CTY) this.A00).A01;
                break;
            default:
                MessageRequestsHomeFragment messageRequestsHomeFragment = (MessageRequestsHomeFragment) this.A00;
                if (messageRequestsHomeFragment.A01 == null) {
                    str = "fbUserSession";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                EnumC28011By enumC28011ByA01 = MessageRequestsHomeFragment.A01(messageRequestsHomeFragment);
                B0O b0o = new B0O();
                AbstractC22352AkD.A1A(EnumC81693qi.A1e, b0o);
                C30440ENe.A02(b0o, enumC28011ByA01);
                MessageRequestsHomeFragment.A04(messageRequestsHomeFragment);
                return true;
        }
        function0.invoke();
        return true;
    }
}
