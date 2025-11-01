package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.memberlist.extradata.RequestToJoinChatInfo;
import com.facebook.messaging.communitymessaging.memberlist.extradata.RequestToJoinVersion;
import com.facebook.messaging.communitymessaging.model.CommunityExtraData;
import com.facebook.messaging.communitymessaging.model.MessengerJoinRequestApprovalSetting;
import com.facebook.messaging.communitymessaging.plugins.requesttojoin.requesttojoinchatheader.RequestToJoinChatHeaderImplementation;
import com.facebook.messaging.data.communitymessaging.memberlist.model.CommunityMemberListSource;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;

/* loaded from: classes6.dex */
public final class DLL implements EBw {
    public final /* synthetic */ RequestToJoinChatHeaderImplementation A00;

    public DLL(RequestToJoinChatHeaderImplementation requestToJoinChatHeaderImplementation) {
        this.A00 = requestToJoinChatHeaderImplementation;
    }

    @Override // p000X.EBw
    public void BoQ(View view) {
        ThreadKey threadKey;
        ThreadSummary threadSummary = this.A00.A05;
        if (threadSummary == null || (threadKey = threadSummary.A0g) == null) {
            return;
        }
        C27797D4s c27797D4s = new C27797D4s();
        c27797D4s.A02(new CommunityExtraData(null, null, false, null, null, null, AbstractC22353AkE.A0y(threadSummary), null, threadKey.A0w()));
        c27797D4s.A02(new RequestToJoinChatInfo(RequestToJoinVersion.A02));
        C23338B4i.A0d.A01(AbstractC44921yC.A00(view), EnumC28011By.A0F, threadKey, C27797D4s.A00(CommunityMemberListSource.A0K, c27797D4s));
    }

    @Override // p000X.EA7
    public void Bp0(C2JG c2jg) {
        AbstractC272018e.A05(83078);
        RequestToJoinChatHeaderImplementation requestToJoinChatHeaderImplementation = this.A00;
        FbUserSession fbUserSession = requestToJoinChatHeaderImplementation.A01;
        ThreadSummary threadSummary = requestToJoinChatHeaderImplementation.A05;
        if (threadSummary == null) {
            throw AnonymousClass001.A0O();
        }
        ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary);
        int i = (!AbstractC165627oS.A1Y(c2jg) ? MessengerJoinRequestApprovalSetting.A03 : MessengerJoinRequestApprovalSetting.A02).value;
        C24750yX.A0G(fbUserSession, 0);
        ((C52742Wq) C1C7.A05(fbUserSession, 65699)).A0M(Integer.valueOf(i), threadKeyA0b.A04);
        AbstractC22358AkJ.A0b(requestToJoinChatHeaderImplementation.A03).A06(fbUserSession, threadSummary, !AbstractC165627oS.A1Y(c2jg));
        c2jg.A05(C29822Dz3.A00);
    }

    @Override // p000X.EBw
    public void C8J() {
        RequestToJoinChatHeaderImplementation requestToJoinChatHeaderImplementation = this.A00;
        ThreadSummary threadSummary = requestToJoinChatHeaderImplementation.A05;
        if (threadSummary != null) {
            AbstractC22358AkJ.A0b(requestToJoinChatHeaderImplementation.A03).A04(requestToJoinChatHeaderImplementation.A01, threadSummary);
        }
    }

    @Override // p000X.EA7
    public void CEY() {
        RequestToJoinChatHeaderImplementation requestToJoinChatHeaderImplementation = this.A00;
        ThreadSummary threadSummary = requestToJoinChatHeaderImplementation.A05;
        if (threadSummary != null) {
            DAX.A01(AbstractC22358AkJ.A0b(requestToJoinChatHeaderImplementation.A03), requestToJoinChatHeaderImplementation.A01).A02(new CommunityMessagingLoggerModel(null, null, AbstractC22362AkN.A10(threadSummary), AbstractC22353AkE.A0y(threadSummary), C18O.A0g(threadSummary.A0i), null, null, "thread_member_requests_page", "members_can_approve_toggle_rendered", "thread_details", null, C18O.A0x("members_can_approve_toggle", threadSummary.Aqk().A03 == MessengerJoinRequestApprovalSetting.A03 ? ConstantsKt.CAMERA_ID_BACK : ConstantsKt.CAMERA_ID_FRONT)));
        }
    }

    @Override // p000X.EBw
    public void CGu() {
        RequestToJoinChatHeaderImplementation requestToJoinChatHeaderImplementation = this.A00;
        ThreadSummary threadSummary = requestToJoinChatHeaderImplementation.A05;
        if (threadSummary != null) {
            DAX.A01(AbstractC22358AkJ.A0b(requestToJoinChatHeaderImplementation.A03), requestToJoinChatHeaderImplementation.A01).A02(new CommunityMessagingLoggerModel(null, null, AbstractC22362AkN.A10(threadSummary), AbstractC22353AkE.A0y(threadSummary), C18O.A0g(threadSummary.A0i), null, null, "thread_member_requests_page", "members_join_request_toggle_rendered", "thread_details", null, DAX.A03(threadSummary)));
        }
    }

    @Override // p000X.EBw
    public void CPu(C2JG c2jg) {
        C24750yX.A0G(c2jg, 0);
        boolean zA1Y = AbstractC165627oS.A1Y(c2jg);
        RequestToJoinChatHeaderImplementation requestToJoinChatHeaderImplementation = this.A00;
        if (!zA1Y) {
            RequestToJoinChatHeaderImplementation.A00(c2jg, requestToJoinChatHeaderImplementation, !AbstractC165627oS.A1Y(c2jg));
            return;
        }
        C273418w.A0G(requestToJoinChatHeaderImplementation.A02);
        Context context = requestToJoinChatHeaderImplementation.A00;
        MigColorScheme migColorScheme = requestToJoinChatHeaderImplementation.A06;
        C24750yX.A0I(context, migColorScheme);
        C23061AwO c23061AwO = new C23061AwO(context, migColorScheme);
        c23061AwO.A0M(2132031683);
        c23061AwO.A05(2132031682);
        c23061AwO.A0A(new DDE(c2jg, requestToJoinChatHeaderImplementation, 9));
        c23061AwO.A07(DCY.A00);
        AbstractC22355AkG.A17(c23061AwO);
    }

    @Override // p000X.EA7
    public void DAK() {
    }
}
