package p000X;

import com.facebook.messaging.groups.invitelink.join.GroupInviteLinkJoinFragment;

/* renamed from: X.GjO */
/* loaded from: classes7.dex */
public final class C35031GjO implements InterfaceC36278HMe {

    /* renamed from: $t */
    public final int f1841$t;
    public final Object A00;

    public C35031GjO(Object obj, int i) {
        this.f1841$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC36278HMe
    public final void Buc() {
        GroupInviteLinkJoinFragment groupInviteLinkJoinFragment;
        InterfaceC36278HMe interfaceC36278HMe;
        switch (this.f1841$t) {
            case 0:
                groupInviteLinkJoinFragment = (GroupInviteLinkJoinFragment) this.A00;
                GroupInviteLinkJoinFragment.A0B(groupInviteLinkJoinFragment);
                C34386GLc.A00(groupInviteLinkJoinFragment.fbUserSession);
                break;
            case 1:
                groupInviteLinkJoinFragment = (GroupInviteLinkJoinFragment) this.A00;
                GroupInviteLinkJoinFragment.A0B(groupInviteLinkJoinFragment);
                C34386GLc.A00(groupInviteLinkJoinFragment.fbUserSession);
                C273418w.A0G(groupInviteLinkJoinFragment.A01);
                C30185ECc.A0D(groupInviteLinkJoinFragment);
                break;
            case 2:
                ((C31903EvU) this.A00).A02.Bvr();
                return;
            case 3:
                interfaceC36278HMe = ((C31920Evm) this.A00).A01;
                interfaceC36278HMe.Buc();
                return;
            case 4:
                ((C31921Evn) this.A00).A03.Bvr();
                return;
            default:
                interfaceC36278HMe = ((C31922Evo) this.A00).A01;
                interfaceC36278HMe.Buc();
                return;
        }
        groupInviteLinkJoinFragment.A10();
    }
}
