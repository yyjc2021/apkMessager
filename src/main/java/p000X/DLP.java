package p000X;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.model.CommunityExtraData;
import com.facebook.messaging.communitymessaging.model.MemberRequestApprovalSetting;
import com.facebook.messaging.communitymessaging.plugins.memberrequest.memberrequestheader.MemberRequestHeaderImplementation;
import com.facebook.messaging.communitymessaging.plugins.memberrequest.memberrequestlistitem.MemberRequestListItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.requesttojoin.requesttojoincommunityheader.RequestToJoinCommunityHeaderImplementation;
import com.facebook.messaging.communitymessaging.plugins.requesttojoin.requesttojoinlistitem.RequestToJoinListItemImplementation;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes6.dex */
public final class DLP implements E7U {

    /* renamed from: $t */
    public final int f1240$t;
    public final Object A00;
    public final Object A01;

    public DLP(Object obj, Object obj2, int i) {
        this.f1240$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // p000X.E7U
    public void CQT(boolean z) {
        C2JG c2jg;
        DAX daxA0b;
        FbUserSession fbUserSession;
        CommunityExtraData communityExtraData;
        try {
            switch (this.f1240$t) {
                case 0:
                    c2jg = (C2JG) this.A00;
                    c2jg.A05(C29821Dz2.A00);
                    MemberRequestHeaderImplementation memberRequestHeaderImplementation = (MemberRequestHeaderImplementation) this.A01;
                    daxA0b = AbstractC22358AkJ.A0b(memberRequestHeaderImplementation.A05);
                    fbUserSession = memberRequestHeaderImplementation.A03;
                    communityExtraData = memberRequestHeaderImplementation.A07;
                    break;
                case 1:
                    if (z) {
                        MemberRequestListItemImplementation memberRequestListItemImplementation = (MemberRequestListItemImplementation) this.A01;
                        C93834aM c93834aM = (C93834aM) C273418w.A0D(memberRequestListItemImplementation.A05);
                        View viewA06 = AbstractC22361AkM.A06((Fragment) this.A00);
                        MigColorScheme migColorScheme = memberRequestListItemImplementation.A08;
                        String string = memberRequestListItemImplementation.A00.getString(2132021476, memberRequestListItemImplementation.A07.A03.A0a.firstName);
                        C24750yX.A0C(string);
                        c93834aM.A03(viewA06, migColorScheme, string);
                        return;
                    }
                    return;
                case 2:
                    if (z) {
                        MemberRequestListItemImplementation memberRequestListItemImplementation2 = (MemberRequestListItemImplementation) this.A01;
                        C93834aM c93834aM2 = (C93834aM) C273418w.A0D(memberRequestListItemImplementation2.A05);
                        View viewA062 = AbstractC22361AkM.A06((Fragment) this.A00);
                        MigColorScheme migColorScheme2 = memberRequestListItemImplementation2.A08;
                        String string2 = memberRequestListItemImplementation2.A00.getString(2132017748, memberRequestListItemImplementation2.A07.A03.A0a.firstName);
                        C24750yX.A0C(string2);
                        c93834aM2.A03(viewA062, migColorScheme2, string2);
                        return;
                    }
                    return;
                case 3:
                    c2jg = (C2JG) this.A00;
                    c2jg.A05(C29823Dz4.A00);
                    RequestToJoinCommunityHeaderImplementation requestToJoinCommunityHeaderImplementation = (RequestToJoinCommunityHeaderImplementation) this.A01;
                    daxA0b = AbstractC22358AkJ.A0b(requestToJoinCommunityHeaderImplementation.A06);
                    fbUserSession = requestToJoinCommunityHeaderImplementation.A03;
                    communityExtraData = requestToJoinCommunityHeaderImplementation.A08;
                    break;
                case 4:
                    if (z) {
                        RequestToJoinListItemImplementation requestToJoinListItemImplementation = (RequestToJoinListItemImplementation) this.A01;
                        ((C93834aM) C273418w.A0D(requestToJoinListItemImplementation.A04)).A03(AbstractC22361AkM.A06((Fragment) this.A00), requestToJoinListItemImplementation.A08, AbstractC165627oS.A14(requestToJoinListItemImplementation.A00, requestToJoinListItemImplementation.A07.A03.A0a.firstName, 2132021476));
                        return;
                    }
                    return;
                default:
                    if (z) {
                        RequestToJoinListItemImplementation requestToJoinListItemImplementation2 = (RequestToJoinListItemImplementation) this.A01;
                        ((C93834aM) C273418w.A0D(requestToJoinListItemImplementation2.A04)).A03(AbstractC22361AkM.A06((Fragment) this.A00), requestToJoinListItemImplementation2.A08, AbstractC165627oS.A14(requestToJoinListItemImplementation2.A00, requestToJoinListItemImplementation2.A07.A03.A0a.firstName, 2132017748));
                        return;
                    }
                    return;
            }
            DAX.A01(daxA0b, fbUserSession).A03(new CommunityMessagingLoggerModel(null, null, String.valueOf(communityExtraData.A00), communityExtraData.A07, null, null, "members_can_approve_toggle", "member_requests", "change_members_can_approve_toggle", "messenger", null, C18O.A0x("members_can_approve", String.valueOf((AbstractC165627oS.A1Y(c2jg) ? MemberRequestApprovalSetting.A03 : MemberRequestApprovalSetting.A04).value))));
        } catch (IllegalStateException e) {
            C18960nH.A0E("MemberRequestListItemImplementation", AbstractC10760Rg.A1C("Failed to show snackbar, probably due to Chat Heads.  Error: ", e));
        }
    }
}
