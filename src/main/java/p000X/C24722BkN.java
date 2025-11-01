package p000X;

import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.communitycreation.communitycreationmodel.CommunityCreationState;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BkN, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24722BkN extends C1H4 {
    public LifecycleOwner A00;
    public FbUserSession A01;
    public InterfaceC875145m A02;
    public DAT A03;
    public C4CP A04;
    public MigColorScheme A05;
    public Long A06;
    public String A07;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29286DqB.A00);
        C41681s6 c41681s6 = c479229a.A06;
        C93934aX c93934aXA05 = C93914aV.A05(c41681s6);
        AbstractC22354AkF.A1W(c93934aXA05, c479229a, 2132024966);
        CommunityCreationState communityCreationStateA00 = DAT.A00(this.A03);
        c93934aXA05.A01.A09 = communityCreationStateA00 != null ? communityCreationStateA00.A0A : null;
        c93934aXA05.A2c(false);
        c93934aXA05.A2T(this.A05);
        C28261DSh.A03(c93934aXA05, this, 69);
        c93934aXA05.A2a(false);
        AbstractC165607oQ.A1O(c41681s6);
        AbstractC165627oS.A0N().A06(new RunnableC28709DfW(c2jgA00, this));
        DBA dbaA00 = DBA.A00();
        DBA.A06(dbaA00, c479229a, 2132024978);
        dbaA00.A0B(this.A05);
        dbaA00.A05 = AbstractC165627oS.A1Y(c2jgA00);
        DBA.A05(c93934aXA05, dbaA00, this, 47);
        return c93934aXA05.A2N();
    }
}
