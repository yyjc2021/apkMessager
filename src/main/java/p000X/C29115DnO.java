package p000X;

import com.facebook.messaging.communitymessaging.invitelink.model.CommunityMessagingInviteLinkData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.DnO */
/* loaded from: classes6.dex */
public final class C29115DnO extends C0RQ implements Function0 {
    public final /* synthetic */ long $channelId;
    public final /* synthetic */ long $communityId;
    public final /* synthetic */ Function0 $dismissBottomSheet;
    public final /* synthetic */ CommunityMessagingInviteLinkData $inviteData;
    public final /* synthetic */ C5RU $it;
    public final /* synthetic */ C26189CXi this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29115DnO(C26189CXi c26189CXi, CommunityMessagingInviteLinkData communityMessagingInviteLinkData, C5RU c5ru, Function0 function0, long j, long j2) {
        super(0);
        this.$inviteData = communityMessagingInviteLinkData;
        this.$communityId = j;
        this.$channelId = j2;
        this.this$0 = c26189CXi;
        this.$dismissBottomSheet = function0;
        this.$it = c5ru;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0069  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        String strValueOf;
        long j;
        CommunityMessagingInviteLinkData communityMessagingInviteLinkData = this.$inviteData;
        int iOrdinal = communityMessagingInviteLinkData.A03.ordinal();
        if (iOrdinal == 3 || iOrdinal == 4) {
            Long lA0t = AbstractC22358AkJ.A0t(communityMessagingInviteLinkData.A0G);
            long j2 = this.$communityId;
            if (j2 > 0 && this.$channelId > 0) {
                if (lA0t != null) {
                    if (C1289065j.A01(Long.valueOf(j2), lA0t.longValue())) {
                        if (C18N.A1X(C1CO.A0A(this.this$0.A03), 36324844819929028L)) {
                            j = this.$channelId;
                            strValueOf = String.valueOf(j);
                        }
                    }
                }
            }
            strValueOf = this.$inviteData.A0I;
            C24750yX.A0C(strValueOf);
        } else {
            strValueOf = communityMessagingInviteLinkData.A0G;
            if (strValueOf == null) {
                j = this.$communityId;
                strValueOf = String.valueOf(j);
            }
        }
        C26189CXi c26189CXi = this.this$0;
        Function1 function1 = c26189CXi.A0B;
        C29979E3u c29979E3uA00 = C29979E3u.A00(this.$dismissBottomSheet, this.$inviteData, c26189CXi, this.$it, 20);
        C24750yX.A0I(strValueOf, function1);
        ((F87) AbstractC29061Hl.A04(c26189CXi.A00, c26189CXi.A03, 82841)).A01(new C22570Anp(32, c29979E3uA00, c26189CXi, function1), strValueOf);
        return C0Es.A00;
    }
}
