package p000X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.model.CommunityExtraData;
import com.facebook.messaging.communitymessaging.model.MemberRequestApprovalSetting;
import com.facebook.messaging.communitymessaging.plugins.memberrequest.memberrequestheader.MemberRequestHeaderImplementation;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes6.dex */
public final class DLK implements EA7 {
    public final /* synthetic */ MemberRequestHeaderImplementation A00;

    public DLK(MemberRequestHeaderImplementation memberRequestHeaderImplementation) {
        this.A00 = memberRequestHeaderImplementation;
    }

    @Override // p000X.EA7
    public void Bp0(C2JG c2jg) {
        MemberRequestHeaderImplementation memberRequestHeaderImplementation = this.A00;
        MemberRequestApprovalSetting memberRequestApprovalSetting = AbstractC165627oS.A1Y(c2jg) ? MemberRequestApprovalSetting.A04 : MemberRequestApprovalSetting.A03;
        C27639Cz9 c27639Cz9 = (C27639Cz9) C273418w.A0D(memberRequestHeaderImplementation.A04);
        FbUserSession fbUserSession = memberRequestHeaderImplementation.A03;
        CommunityExtraData communityExtraData = memberRequestHeaderImplementation.A07;
        c27639Cz9.A00(fbUserSession, new DLP(c2jg, memberRequestHeaderImplementation, 0), memberRequestApprovalSetting, Long.parseLong(communityExtraData.A07), communityExtraData.A00);
    }

    @Override // p000X.EA7
    public void CEY() {
    }

    @Override // p000X.EA7
    public void DAK() {
        AbstractC272018e.A05(83063);
        MemberRequestHeaderImplementation memberRequestHeaderImplementation = this.A00;
        Context context = memberRequestHeaderImplementation.A00;
        Fragment fragment = memberRequestHeaderImplementation.A01;
        MigColorScheme migColorScheme = memberRequestHeaderImplementation.A08;
        FbUserSession fbUserSession = memberRequestHeaderImplementation.A03;
        CommunityExtraData communityExtraData = memberRequestHeaderImplementation.A07;
        D0F.A00(context, fragment, fbUserSession, migColorScheme, communityExtraData.A07, communityExtraData.A00).A01();
    }
}
