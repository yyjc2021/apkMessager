package p000X;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.model.CommunityExtraData;
import com.facebook.messaging.communitymessaging.plugins.memberlistitem.blockedmemberslistitem.BlockedMembersListItemImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.payments.p2m.nux.P2mNuxFragment;

/* loaded from: classes6.dex */
public final class DSH implements S2B {

    /* renamed from: $t */
    public final int f1309$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;
    public final String A05;

    public DSH(Fragment fragment, C273418w c273418w, CommunityExtraData communityExtraData, BlockedMembersListItemImplementation blockedMembersListItemImplementation, String str, String str2) {
        this.f1309$t = 0;
        this.A03 = blockedMembersListItemImplementation;
        this.A01 = communityExtraData;
        this.A05 = str;
        this.A04 = str2;
        this.A02 = fragment;
        this.A00 = c273418w;
    }

    @Override // p000X.S2B
    public final void onClick(View view) throws NumberFormatException {
        if (this.f1309$t != 0) {
            AbstractC22352AkD.A1Q(this.A00);
            ((NFC) C273418w.A0D(((C180178dc) this.A03).A02)).A02((ThreadKey) this.A01, (ThreadSummary) this.A02, this.A04, this.A05, "QUICK_PROMOTION");
            return;
        }
        BlockedMembersListItemImplementation blockedMembersListItemImplementation = (BlockedMembersListItemImplementation) this.A03;
        C177708Wo c177708Wo = (C177708Wo) AbstractC165617oR.A0o(this.A00);
        CommunityExtraData communityExtraData = (CommunityExtraData) this.A01;
        String str = this.A05;
        String str2 = this.A04;
        C24750yX.A0F(str2);
        LifecycleOwner viewLifecycleOwner = ((Fragment) this.A02).getViewLifecycleOwner();
        String str3 = communityExtraData.A07;
        long j = Long.parseLong(str3);
        long j2 = Long.parseLong(str);
        long j3 = Long.parseLong(str2);
        long j4 = communityExtraData.A00;
        DGL.A00(viewLifecycleOwner, c177708Wo.A09(null, null, 1, j, j2, j3, j4, false, false), new C22481AmL(str, blockedMembersListItemImplementation, 6), 47);
        AbstractC22357AkI.A0S(blockedMembersListItemImplementation.A03).A03(new CommunityMessagingLoggerModel(null, null, String.valueOf(j4), str3, null, null, "unblock_button", "blocked_list", "community_admin_unblock_members", "community_member_list", null, null));
    }

    public DSH(ThreadKey threadKey, ThreadSummary threadSummary, C180178dc c180178dc, P2mNuxFragment p2mNuxFragment) {
        String strA00 = ECE.A00(6);
        this.f1309$t = 1;
        String strA002 = AbstractC93724aA.A00(165);
        this.A00 = p2mNuxFragment;
        this.A03 = c180178dc;
        this.A01 = threadKey;
        this.A02 = threadSummary;
        this.A04 = strA002;
        this.A05 = strA00;
    }
}
