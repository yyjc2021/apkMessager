package p000X;

import android.content.Context;
import com.facebook.messaging.groups.invitelink.join.GroupInviteLinkJoinFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;

/* renamed from: X.Goo */
/* loaded from: classes7.dex */
public final class C35255Goo implements HQ9 {
    public final /* synthetic */ GroupInviteLinkJoinFragment A00;

    public C35255Goo(GroupInviteLinkJoinFragment groupInviteLinkJoinFragment) {
        this.A00 = groupInviteLinkJoinFragment;
    }

    @Override // p000X.HQ9
    public void Bvr() {
        GroupInviteLinkJoinFragment groupInviteLinkJoinFragment = this.A00;
        GroupInviteLinkJoinFragment.A0B(groupInviteLinkJoinFragment);
        C34386GLc.A00(groupInviteLinkJoinFragment.fbUserSession);
        groupInviteLinkJoinFragment.A10();
    }

    @Override // p000X.HQ9
    public void CAj(String str) {
        GroupInviteLinkJoinFragment groupInviteLinkJoinFragment = this.A00;
        CHG chg = MigBottomSheetDialogFragment.A00;
        ((C118315hS) C273418w.A0D(groupInviteLinkJoinFragment.A00)).A0C(CO7.A08, groupInviteLinkJoinFragment.fbUserSession, ECI.A0t(groupInviteLinkJoinFragment.A1e().A05), groupInviteLinkJoinFragment.A04, null);
        GroupInviteLinkJoinFragment.A0B(groupInviteLinkJoinFragment);
        C34386GLc.A01(groupInviteLinkJoinFragment.fbUserSession);
        ECJ.A17(groupInviteLinkJoinFragment.A02, groupInviteLinkJoinFragment);
        GroupInviteLinkJoinFragment.A0C(groupInviteLinkJoinFragment, str);
    }

    @Override // p000X.HQ9
    public void CPR(Context context) {
        GroupInviteLinkJoinFragment.A06(context, this.A00);
    }
}
