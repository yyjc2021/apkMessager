package p000X;

import android.content.Context;
import com.facebook.messaging.groups.invitelink.join.GroupInviteLinkJoinFragment;

/* renamed from: X.Goq */
/* loaded from: classes7.dex */
public final class C35257Goq implements HQA {
    public final /* synthetic */ GroupInviteLinkJoinFragment A00;

    public C35257Goq(GroupInviteLinkJoinFragment groupInviteLinkJoinFragment) {
        this.A00 = groupInviteLinkJoinFragment;
    }

    @Override // p000X.HQA
    public void Bvr() {
        GroupInviteLinkJoinFragment groupInviteLinkJoinFragment = this.A00;
        GroupInviteLinkJoinFragment.A0B(groupInviteLinkJoinFragment);
        C34386GLc.A00(groupInviteLinkJoinFragment.fbUserSession);
        C273418w.A0G(groupInviteLinkJoinFragment.A01);
        C30185ECc.A0D(groupInviteLinkJoinFragment);
        groupInviteLinkJoinFragment.A10();
    }

    @Override // p000X.HQA
    public void CAj(String str) {
        GroupInviteLinkJoinFragment groupInviteLinkJoinFragment = this.A00;
        GroupInviteLinkJoinFragment.A0B(groupInviteLinkJoinFragment);
        C34386GLc.A01(groupInviteLinkJoinFragment.fbUserSession);
        ECJ.A17(groupInviteLinkJoinFragment.A02, groupInviteLinkJoinFragment);
        GroupInviteLinkJoinFragment.A0C(groupInviteLinkJoinFragment, str);
    }

    @Override // p000X.HQA
    public void CPR(Context context) {
        GroupInviteLinkJoinFragment.A06(context, this.A00);
    }
}
