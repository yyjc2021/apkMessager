package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public abstract class BPK extends AbstractC878046y {
    public static final C26154CUj A00(C45U c45u) {
        C1Ae c1AeA0D = AbstractC93764aE.A0D(c45u);
        C26154CUj c26154CUj = new C26154CUj();
        c26154CUj.A02 = c1AeA0D;
        c26154CUj.A01 = FbInjector.A00;
        InterfaceC76673fl interfaceC76673fl = c1AeA0D.A00.A00;
        c26154CUj.A03 = C273318u.A03(interfaceC76673fl, 67056);
        C273318u.A03(interfaceC76673fl, 67054);
        C273318u.A03(interfaceC76673fl, 83083);
        C273318u.A03(interfaceC76673fl, 82985);
        C273318u.A03(interfaceC76673fl, 81962);
        C271918d c271918d = new C271918d(interfaceC76673fl, 65552);
        FbUserSession fbUserSession = C19p.A07;
        c26154CUj.A00 = C1BN.A06((InterfaceC90234Iy) c271918d.get());
        C22387Akn c22387Akn = new C22387Akn(c26154CUj, 37);
        HLW hlw = HLW.A00;
        C24750yX.A0G(hlw, 2);
        C26111CSe c26111CSe = new C26111CSe();
        c26111CSe.A00 = c22387Akn;
        c26111CSe.A01 = hlw;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c26154CUj.A04 = c26111CSe;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c26154CUj;
    }
}
