package p000X;

import com.facebook.messaging.communitymessaging.invitelink.model.CommunityMessagingInviteLinkData;
import com.facebook.messaging.communitymessaging.model.CommunityMessagingJoinFlowEntrypoint;
import com.facebook.msys.mca.MailboxFutureImpl;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.DxP, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29732DxP extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f1541$t;
    public final long A00;
    public final long A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29732DxP(int i, long j, long j2, Object obj, Object obj2, Object obj3) {
        super(1);
        this.f1541$t = i;
        this.A04 = obj;
        this.A03 = obj2;
        this.A00 = j;
        this.A01 = j2;
        this.A02 = obj3;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00b2  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        String str;
        if (this.f1541$t != 0) {
            long jA07 = AnonymousClass001.A07(obj);
            CBE cbe = (CBE) C273418w.A0D(((C27359CtN) this.A04).A03);
            long j = this.A01;
            List list = (List) this.A02;
            long j2 = this.A00;
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = cbe.mMailboxApiHandleMetaProvider.ARm(0);
            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
            C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new DTG(mailboxFutureImplA04, cbe, list, 0, jA07, j, j2), false);
            AbstractC22352AkD.A1R(this.A03);
        } else {
            CCR ccr = (CCR) obj;
            C24750yX.A0G(ccr, 0);
            DAS das = (DAS) this.A04;
            CommunityMessagingInviteLinkData communityMessagingInviteLinkDataA00 = C27781D3x.A00.A00(ccr);
            D88 d88 = EBG.A01;
            C27849D9s c27849D9s = (C27849D9s) C273418w.A0D(das.A08);
            CommunityMessagingJoinFlowEntrypoint communityMessagingJoinFlowEntrypoint = das.A0H;
            c27849D9s.A04(das.A02, communityMessagingInviteLinkDataA00, communityMessagingJoinFlowEntrypoint, true);
            C52742Wq c52742Wq = (C52742Wq) AbstractC29061Hl.A04(das.A00, (AnonymousClass473) this.A03, 65699);
            Long lValueOf = Long.valueOf(this.A00);
            Long lValueOf2 = Long.valueOf(this.A01);
            Integer numValueOf = communityMessagingJoinFlowEntrypoint != null ? Integer.valueOf(communityMessagingJoinFlowEntrypoint.value) : null;
            if (communityMessagingJoinFlowEntrypoint == null) {
                str = "messenger_community_messaging:unknown";
                c52742Wq.A0I(new C22570Anp(27, this.A02, das, communityMessagingInviteLinkDataA00), AbstractC22357AkI.A0f(das.A0B).A00("681066249448173"), false, lValueOf, lValueOf2, numValueOf, str, null, null);
            } else {
                int iOrdinal = communityMessagingJoinFlowEntrypoint.ordinal();
                if (iOrdinal == 5) {
                    str = "messenger_community_messaging:activity_tab_chats_in_your_communities";
                } else if (iOrdinal == 10) {
                    str = "messenger_community_messaging:inbox_channels_folder";
                }
                c52742Wq.A0I(new C22570Anp(27, this.A02, das, communityMessagingInviteLinkDataA00), AbstractC22357AkI.A0f(das.A0B).A00("681066249448173"), false, lValueOf, lValueOf2, numValueOf, str, null, null);
            }
        }
        return C0Es.A00;
    }
}
