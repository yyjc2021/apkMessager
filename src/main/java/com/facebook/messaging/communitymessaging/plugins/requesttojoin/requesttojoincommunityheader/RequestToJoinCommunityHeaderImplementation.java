package com.facebook.messaging.communitymessaging.plugins.requesttojoin.requesttojoincommunityheader;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.model.CommunityExtraData;
import com.facebook.messaging.data.communitymessaging.memberlist.model.CommunityMemberListSource;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import java.util.List;
import p000X.AbstractC165627oS;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC62092re;
import p000X.C0X0;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C27639Cz9;
import p000X.C2JG;
import p000X.DT1;
import p000X.EBw;
import p000X.InterfaceExecutorC879147r;

/* loaded from: classes6.dex */
public final class RequestToJoinCommunityHeaderImplementation {
    public Context A00;
    public Fragment A01;
    public C0X0 A02;
    public FbUserSession A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public EBw A07;
    public CommunityExtraData A08;
    public MigColorScheme A09;
    public ParcelableSecondaryData A0A;
    public List A0B;

    public static final void A00(C2JG c2jg, RequestToJoinCommunityHeaderImplementation requestToJoinCommunityHeaderImplementation) {
        boolean zA1Y = AbstractC165627oS.A1Y(c2jg);
        boolean z = !zA1Y;
        C273418w.A0G(requestToJoinCommunityHeaderImplementation.A05);
        FbUserSession fbUserSession = requestToJoinCommunityHeaderImplementation.A03;
        CommunityExtraData communityExtraData = requestToJoinCommunityHeaderImplementation.A08;
        String str = communityExtraData.A07;
        long j = Long.parseLong(str);
        long j2 = communityExtraData.A00;
        C24750yX.A0G(fbUserSession, 0);
        int i = z ? 2 : 1;
        MailboxFeature mailboxFeatureA0Z = AbstractC22355AkG.A0Z(fbUserSession, 65699);
        long jA05 = AbstractC22355AkG.A05(j2, j);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeatureA0Z, 0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new DT1(i, 0, jA05, mailboxFeatureA0Z, mailboxFutureImplA04), false);
        if (zA1Y) {
            ((C27639Cz9) C273418w.A0D(requestToJoinCommunityHeaderImplementation.A05)).A03(fbUserSession, CommunityMemberListSource.A0K, Long.parseLong(str), j2);
        }
        AbstractC22355AkG.A1P(c2jg, z);
        AbstractC22357AkI.A0S(AbstractC22358AkJ.A0b(requestToJoinCommunityHeaderImplementation.A06).A00).A03(new CommunityMessagingLoggerModel(null, null, String.valueOf(j2), str, null, null, null, "member_requests", z ? "enable_require_approval_to_join" : "disable_require_approval_to_join", "community_settings", null, null));
    }
}
