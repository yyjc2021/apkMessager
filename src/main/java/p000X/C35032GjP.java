package p000X;

import com.facebook.messaging.groups.invitelink.join.GroupInviteLinkJoinFragment;
import com.facebook.messaging.publicchats.join.ChannelNotificationGroupInviteFragment;

/* renamed from: X.GjP */
/* loaded from: classes7.dex */
public final class C35032GjP implements InterfaceC36279HMf {

    /* renamed from: $t */
    public final int f1842$t;
    public final Object A00;

    public C35032GjP(Object obj, int i) {
        this.f1842$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC36279HMf
    public final void Buc() {
        InterfaceC36279HMf interfaceC36279HMf;
        switch (this.f1842$t) {
            case 0:
            case 1:
                GroupInviteLinkJoinFragment groupInviteLinkJoinFragment = (GroupInviteLinkJoinFragment) this.A00;
                GroupInviteLinkJoinFragment.A06(groupInviteLinkJoinFragment.requireContext(), groupInviteLinkJoinFragment);
                return;
            case 2:
                interfaceC36279HMf = ((C31920Evm) this.A00).A02;
                break;
            case 3:
            case 4:
            default:
                ChannelNotificationGroupInviteFragment channelNotificationGroupInviteFragment = (ChannelNotificationGroupInviteFragment) this.A00;
                ChannelNotificationGroupInviteFragment.A0C(channelNotificationGroupInviteFragment.requireContext(), channelNotificationGroupInviteFragment);
                return;
            case 5:
                interfaceC36279HMf = ((C31922Evo) this.A00).A02;
                break;
        }
        interfaceC36279HMf.Buc();
    }
}
