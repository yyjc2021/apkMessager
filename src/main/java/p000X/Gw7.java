package p000X;

import android.view.View;
import com.facebook.messaging.groups.invitelink.join.GroupInviteLinkJoinFragment;

/* loaded from: classes7.dex */
public final class Gw7 implements S2B {

    /* renamed from: $t */
    public final int f1940$t;
    public final Object A00;
    public final Object A01;
    public final String A02;

    public Gw7(Object obj, Object obj2, String str, int i) {
        this.f1940$t = i;
        this.A00 = obj;
        this.A01 = obj2;
        this.A02 = str;
    }

    @Override // p000X.S2B
    public final void onClick(View view) {
        int i = this.f1940$t;
        C2JG c2jg = (C2JG) this.A00;
        boolean zA1Y = AbstractC165627oS.A1Y(c2jg);
        switch (i) {
            case 0:
                if (!zA1Y) {
                    c2jg.A01();
                    C33768FvP c33768FvP = (C33768FvP) this.A01;
                    String str = this.A02;
                    GroupInviteLinkJoinFragment groupInviteLinkJoinFragment = c33768FvP.A00;
                    GroupInviteLinkJoinFragment.A0B(groupInviteLinkJoinFragment);
                    C34386GLc.A01(groupInviteLinkJoinFragment.fbUserSession);
                    ECJ.A17(groupInviteLinkJoinFragment.A02, groupInviteLinkJoinFragment);
                    GroupInviteLinkJoinFragment.A0C(groupInviteLinkJoinFragment, str);
                    break;
                }
                break;
            case 1:
                if (!zA1Y) {
                    c2jg.A01();
                    ((HQ9) this.A01).CAj(this.A02);
                    break;
                }
                break;
            default:
                if (!zA1Y) {
                    c2jg.A01();
                    ((HQA) this.A01).CAj(this.A02);
                    break;
                }
                break;
        }
    }
}
