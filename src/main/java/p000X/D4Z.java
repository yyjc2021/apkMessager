package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.invitelink.model.CommunityMessagingInviteLinkData;
import com.facebook.messaging.communitymessaging.model.CommunityMessagingFbGroupType;
import kotlin.jvm.functions.Function0;

/* loaded from: classes6.dex */
public final class D4Z {
    public final Context A00;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A02 = C273518x.A00(16422);
    public final C273418w A03 = C273518x.A00(82851);
    public final FbUserSession A01 = ((C19p) C271818c.A00(66011).get()).A02();

    public D4Z(Context context) {
        this.A00 = context;
        this.A05 = C273318u.A01(context, 83051);
        this.A04 = C273318u.A01(context, 100503);
    }

    public static final boolean A00(CommunityMessagingInviteLinkData communityMessagingInviteLinkData) {
        Integer num;
        FLX flx = communityMessagingInviteLinkData.A03;
        C24750yX.A0C(flx);
        CommunityMessagingFbGroupType communityMessagingFbGroupType = communityMessagingInviteLinkData.A05;
        C24750yX.A0C(communityMessagingFbGroupType);
        if (flx == FLX.A04) {
            return false;
        }
        CommunityMessagingFbGroupType communityMessagingFbGroupType2 = CommunityMessagingFbGroupType.A03;
        boolean z = communityMessagingInviteLinkData.A0M;
        if (communityMessagingFbGroupType == communityMessagingFbGroupType2) {
            if (!z) {
                return false;
            }
            num = communityMessagingInviteLinkData.A08;
        } else {
            if (!z) {
                return false;
            }
            num = communityMessagingInviteLinkData.A07;
        }
        return num != C0RG.A01;
    }

    public final void A01(CommunityMessagingInviteLinkData communityMessagingInviteLinkData, Function0 function0) {
        if (A00(communityMessagingInviteLinkData)) {
            function0.invoke();
            return;
        }
        String str = communityMessagingInviteLinkData.A0G;
        if (str != null) {
            ((C27800D4x) C273418w.A0D(this.A05)).A02(this.A00, this.A01, str, AbstractC93754aD.A0s(communityMessagingInviteLinkData.A0C));
        }
    }
}
