package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.location.platform.api.Location;

/* renamed from: X.BZw, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24075BZw extends C1H4 {
    public C46118Lqn A00;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(c41681s6.A0C);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C46118Lqn c46118Lqn = this.A00;
        String str = c46118Lqn.A02;
        C29753Dxm c29753Dxm = C29753Dxm.A00;
        c2h4A0V.A00(new C24904BnJ("action reason", str, c29753Dxm));
        c2h4A0V.A00(new C24904BnJ("time stamp", c46118Lqn.A04, c29753Dxm));
        Object obj = c46118Lqn.A03;
        if (obj == null) {
            obj = c46118Lqn.A00;
        }
        return new C24980BoX(fbUserSessionA0G, AbstractC165617oR.A0H(new C24904BnJ(Location.EXTRAS, String.valueOf(obj), c29753Dxm), c41681s6, c2h4A0V), "action", c46118Lqn.A01, E4O.A00);
    }
}
