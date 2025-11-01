package p000X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.model.CommunityExtraData;
import com.facebook.messaging.communitymessaging.model.MemberRequestApprovalSetting;
import com.facebook.messaging.communitymessaging.plugins.requesttojoin.requesttojoincommunityheader.RequestToJoinCommunityHeaderImplementation;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes6.dex */
public final class DLM implements EBw {
    public final /* synthetic */ RequestToJoinCommunityHeaderImplementation A00;

    public DLM(RequestToJoinCommunityHeaderImplementation requestToJoinCommunityHeaderImplementation) {
        this.A00 = requestToJoinCommunityHeaderImplementation;
    }

    @Override // p000X.EBw
    public void BoQ(View view) {
    }

    @Override // p000X.EA7
    public void Bp0(C2JG c2jg) {
        RequestToJoinCommunityHeaderImplementation requestToJoinCommunityHeaderImplementation = this.A00;
        MemberRequestApprovalSetting memberRequestApprovalSetting = AbstractC165627oS.A1Y(c2jg) ? MemberRequestApprovalSetting.A04 : MemberRequestApprovalSetting.A03;
        C27639Cz9 c27639Cz9 = (C27639Cz9) C273418w.A0D(requestToJoinCommunityHeaderImplementation.A05);
        FbUserSession fbUserSession = requestToJoinCommunityHeaderImplementation.A03;
        CommunityExtraData communityExtraData = requestToJoinCommunityHeaderImplementation.A08;
        c27639Cz9.A00(fbUserSession, new DLP(c2jg, requestToJoinCommunityHeaderImplementation, 3), memberRequestApprovalSetting, Long.parseLong(communityExtraData.A07), communityExtraData.A00);
    }

    @Override // p000X.EBw
    public void C8J() {
    }

    @Override // p000X.EA7
    public void CEY() {
    }

    @Override // p000X.EBw
    public void CGu() {
    }

    @Override // p000X.EBw
    public void CPu(C2JG c2jg) {
        C24750yX.A0G(c2jg, 0);
        if (AbstractC165627oS.A1Y(c2jg)) {
            RequestToJoinCommunityHeaderImplementation requestToJoinCommunityHeaderImplementation = this.A00;
            if (!requestToJoinCommunityHeaderImplementation.A0B.isEmpty()) {
                C273418w.A0G(requestToJoinCommunityHeaderImplementation.A04);
                Context context = requestToJoinCommunityHeaderImplementation.A00;
                MigColorScheme migColorScheme = requestToJoinCommunityHeaderImplementation.A09;
                C24750yX.A0I(context, migColorScheme);
                C23061AwO c23061AwO = new C23061AwO(context, migColorScheme);
                c23061AwO.A0M(2132031674);
                c23061AwO.A05(2132031673);
                c23061AwO.A0A(new DDE(c2jg, requestToJoinCommunityHeaderImplementation, 10));
                c23061AwO.A07(DCZ.A00);
                AbstractC22355AkG.A17(c23061AwO);
                return;
            }
        }
        RequestToJoinCommunityHeaderImplementation.A00(c2jg, this.A00);
    }

    @Override // p000X.EA7
    public void DAK() {
        AbstractC272018e.A05(83063);
        RequestToJoinCommunityHeaderImplementation requestToJoinCommunityHeaderImplementation = this.A00;
        Context context = requestToJoinCommunityHeaderImplementation.A00;
        Fragment fragment = requestToJoinCommunityHeaderImplementation.A01;
        MigColorScheme migColorScheme = requestToJoinCommunityHeaderImplementation.A09;
        FbUserSession fbUserSession = requestToJoinCommunityHeaderImplementation.A03;
        CommunityExtraData communityExtraData = requestToJoinCommunityHeaderImplementation.A08;
        D0F.A00(context, fragment, fbUserSession, migColorScheme, communityExtraData.A07, communityExtraData.A00).A01();
    }
}
