package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.contactstab.FriendsTabFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharing.contentdiscovery.model.LifeEvent;
import com.facebook.user.model.User;

/* loaded from: classes7.dex */
public final class EJJ implements InterfaceC22004Ae1 {

    /* renamed from: $t */
    public final int f1667$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public EJJ(int i, Object obj, Object obj2, Object obj3) {
        this.f1667$t = i;
        this.A01 = obj;
        this.A02 = obj3;
        this.A00 = obj2;
    }

    @Override // p000X.InterfaceC22004Ae1
    public void CDU(View view) {
        if (this.f1667$t != 0) {
            ((InterfaceC36406HRg) this.A01).CAX((ThreadKey) this.A02, (LifeEvent) this.A00);
            return;
        }
        C24750yX.A0G(view, 0);
        EDp eDp = (EDp) this.A01;
        User user = (User) this.A02;
        EJ2 ej2 = (EJ2) this.A00;
        FriendsTabFragment friendsTabFragment = eDp.A00;
        if (friendsTabFragment.A0Y != null) {
            C32691FWw c32691FWw = (C32691FWw) friendsTabFragment.A0k.get();
            C0X0 c0x0 = friendsTabFragment.mFragmentManager;
            Context context = friendsTabFragment.getContext();
            Integer num = friendsTabFragment.A0Y;
            FbUserSession fbUserSession = friendsTabFragment.A03;
            AbstractC22363AkO.A0u(0, c0x0, num, ej2, fbUserSession);
            if (context != null) {
                String str = num == C0RG.A0Y ? "see_all_active" : "people_an_tray_long_click";
                C2w4 c2w4 = C2w4.ACTIVE_NOW;
                if (ej2.A00 != null) {
                    c2w4 = C2w4.RECENTLY_ACTIVE;
                }
                G7Y g7y = (G7Y) C28231Dh.A01(context, 99564);
                String strA1H = ECF.A1H(user);
                int i = ej2.A02;
                g7y.A01(c2w4, Integer.valueOf(i), strA1H, str);
                C273418w.A0G(c32691FWw.A02);
                C34662GdG.A00(view, c2w4, fbUserSession, C34244GEn.A00(context, c0x0, null), null, null, null, null, AbstractC165627oS.A0o(c32691FWw.A01), null, user, str, null, i);
            }
        }
    }
}
