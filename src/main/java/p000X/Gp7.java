package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.push.constants.PushProperty;

/* loaded from: classes7.dex */
public final class Gp7 implements InterfaceC162447ik {
    public final C273418w A00 = C273518x.A00(82986);
    public final C273418w A01 = C273318u.A00(100469);

    @Override // p000X.InterfaceC162447ik
    public void CjK(FbUserSession fbUserSession, PushProperty pushProperty, AbstractC38141kx abstractC38141kx) {
        C24750yX.A0G(pushProperty, 1);
        C126345wz c126345wzA02 = ((C126335wy) C273418w.A0D(this.A01)).A02(pushProperty);
        C2L6 c2l6A0v = AbstractC93734aB.A0v();
        Integer num = pushProperty.A06;
        if (num != null) {
            c2l6A0v.A0n(AbstractC76793hO.A00(41), num.intValue());
        }
        C82823sl.A07(AbstractC93744aC.A0K(this.A00), pushProperty, "d1_silent_badge_push", c2l6A0v.toString());
        c126345wzA02.A02("d1_silent_badge_push", null);
    }
}
