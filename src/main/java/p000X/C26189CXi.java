package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.invitelink.model.CommunityMessagingInviteLinkData;
import com.facebook.messaging.communitymessaging.model.CommunityMessagingJoinFlowEntrypoint;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.CXi */
/* loaded from: classes6.dex */
public final class C26189CXi {
    public Context A00;
    public C0X0 A01;
    public Pj8 A02;
    public FbUserSession A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public D4Z A08;
    public CommunityMessagingJoinFlowEntrypoint A09;
    public String A0A;
    public Function1 A0B;

    /* JADX WARN: Removed duplicated region for block: B:91:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A00(CommunityMessagingInviteLinkData communityMessagingInviteLinkData, Function0 function0) {
        boolean z;
        Pj8 pj8;
        if (!communityMessagingInviteLinkData.A0L) {
            String str = communityMessagingInviteLinkData.A0G;
            if (str != null) {
                C27800D4x c27800D4x = (C27800D4x) C273418w.A0D(this.A05);
                FbUserSession fbUserSession = this.A03;
                Long l = communityMessagingInviteLinkData.A0C;
                c27800D4x.A02(this.A00, fbUserSession, str, l != null ? l.toString() : null);
                return;
            }
            return;
        }
        Long l2 = communityMessagingInviteLinkData.A0C;
        if (l2 != null) {
            long jLongValue = l2.longValue();
            long jA0A = AbstractC93754aD.A0A(communityMessagingInviteLinkData.A0A);
            C27849D9s c27849D9s = (C27849D9s) C273418w.A0D(this.A04);
            c27849D9s.A01 = C273418w.A01(c27849D9s.A03);
            C52742Wq c52742Wq = (C52742Wq) AbstractC29061Hl.A04(this.A00, this.A03, 65699);
            Long lValueOf = Long.valueOf(jA0A);
            CommunityMessagingJoinFlowEntrypoint communityMessagingJoinFlowEntrypoint = this.A09;
            Integer numValueOf = communityMessagingJoinFlowEntrypoint != null ? Integer.valueOf(communityMessagingJoinFlowEntrypoint.value) : null;
            FLX flx = communityMessagingInviteLinkData.A03;
            C24750yX.A0C(flx);
            String str2 = this.A0A;
            if (str2 == null || AbstractC18130li.A0Q(str2)) {
                str2 = "messenger_community_messaging:unknown";
                if ((flx == FLX.A02 || flx == FLX.A04) && communityMessagingJoinFlowEntrypoint != null) {
                    int iOrdinal = communityMessagingJoinFlowEntrypoint.ordinal();
                    if (iOrdinal == 0) {
                        str2 = "messenger_community_messaging:link_share";
                    } else if (iOrdinal == 3) {
                        str2 = "messenger_community_messaging:ia_inbox_community_and_chat_invite";
                    } else if (iOrdinal == 2) {
                        str2 = "messenger_community_messaging:direct_invite_notification";
                    } else if (iOrdinal == 17) {
                        str2 = "messenger_community_messaging:group_join_chaining";
                    }
                }
            }
            if (communityMessagingInviteLinkData.A0O) {
                z = flx == FLX.A02;
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            Pj8 pj82 = this.A02;
            String str3 = pj82 != null ? pj82.mValue : null;
            if (communityMessagingJoinFlowEntrypoint != null) {
                switch (communityMessagingJoinFlowEntrypoint.ordinal()) {
                    case 13:
                        pj8 = Pj8.A0H;
                        break;
                    case 14:
                        pj8 = Pj8.A0G;
                        break;
                    case 15:
                        pj8 = Pj8.A07;
                        break;
                    case 16:
                        pj8 = Pj8.A06;
                        break;
                    case 17:
                    case 18:
                    case 19:
                    case 20:
                    default:
                        pj8 = Pj8.A0u;
                        break;
                    case 21:
                        pj8 = Pj8.A0Q;
                        break;
                    case 22:
                        pj8 = Pj8.A0D;
                        break;
                }
            }
            c52742Wq.A0I(new DTF(1, jA0A, jLongValue, function0, communityMessagingInviteLinkData, this), AbstractC22357AkI.A0f(this.A07).A00("681066249448173"), boolValueOf, l2, lValueOf, numValueOf, str2, str3, pj8.mValue);
        }
    }
}
