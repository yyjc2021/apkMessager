package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.reactions.M4MessageReactionsReactorsFragment;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.Tg3, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58976Tg3 implements InterfaceC36378HQd {
    public final /* synthetic */ M4MessageReactionsReactorsFragment A00;
    public final /* synthetic */ Capabilities A01;

    public C58976Tg3(M4MessageReactionsReactorsFragment m4MessageReactionsReactorsFragment, Capabilities capabilities) {
        this.A00 = m4MessageReactionsReactorsFragment;
        this.A01 = capabilities;
    }

    @Override // p000X.InterfaceC36378HQd
    public void Bvq() {
        M4MessageReactionsReactorsFragment m4MessageReactionsReactorsFragment = this.A00;
        M4MessageReactionsReactorsFragment.A0A(m4MessageReactionsReactorsFragment);
        m4MessageReactionsReactorsFragment.A0z();
    }

    @Override // p000X.InterfaceC36378HQd
    public void CO6(EnumC28011By enumC28011By, ThreadKey threadKey, C57335SlZ c57335SlZ) {
        User user = c57335SlZ.A00;
        if (user == null) {
            C1CP c1cp = new C1CP();
            c1cp.A04(c57335SlZ.A00().f3830id);
            user = new User(c1cp);
        }
        M4MessageReactionsReactorsFragment.A08(enumC28011By, threadKey, this.A00, user);
    }

    @Override // p000X.InterfaceC36378HQd
    public void CP8(String str) {
        C57335SlZ c57335SlZ;
        M4MessageReactionsReactorsFragment m4MessageReactionsReactorsFragment = this.A00;
        Integer num = M4MessageReactionsReactorsFragment.A0E(m4MessageReactionsReactorsFragment) ? C0RG.A0C : null;
        C0M4 c0m4 = m4MessageReactionsReactorsFragment.A06;
        AnonymousClass066.A00(c0m4);
        c0m4.get();
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac5(36313063724554798L, false)) {
            M4MessageReactionsReactorsFragment.A0C(m4MessageReactionsReactorsFragment, this.A01, num, str);
            return;
        }
        C57331SlV c57331SlV = m4MessageReactionsReactorsFragment.A0F;
        if (c57331SlV != null && (c57335SlZ = m4MessageReactionsReactorsFragment.A0G) != null) {
            c57331SlV.A03(c57335SlZ, str);
        }
        M4MessageReactionsReactorsFragment.A0D(m4MessageReactionsReactorsFragment, this.A01, num, str);
    }

    @Override // p000X.InterfaceC36378HQd
    public void CZ9(int i) {
        this.A00.A01 = i;
    }
}
