package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.78M, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C78M {
    /* JADX WARN: Removed duplicated region for block: B:14:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(C140626hx c140626hx) {
        boolean zA1V;
        boolean z;
        C34781ei c34781ei = (C34781ei) C272118f.A01(67762);
        C272118f.A01(67766);
        InterfaceC22349AkA interfaceC22349AkA = c140626hx.A00;
        ThreadKey threadKeyBIw = interfaceC22349AkA.BIw();
        if (c34781ei.A1T(String.valueOf(threadKeyBIw.A0w()))) {
            C0M4 c0m4 = c140626hx.A05.A00;
            C4A5 c4a5 = (C4A5) c0m4.get();
            C1DO c1do = C1DO.A0A;
            boolean zA1V2 = C18N.A1V(c1do, c4a5, 72341358232607582L);
            C4A5 c4a52 = (C4A5) c0m4.get();
            zA1V = zA1V2 ? C18N.A1V(c1do, c4a52, 72341358232279899L) : C18N.A1X(c4a52, 72341358232279899L);
        } else {
            zA1V = false;
        }
        C149536xs c149536xs = zA1V ? new C149536xs(new C187248rS(c140626hx, 43)) : null;
        InterfaceC22349AkA interfaceC22349AkA2 = ((C149256xQ) c140626hx.A07).A0W;
        FbUserSession fbUserSessionAo4 = interfaceC22349AkA2.Ao4();
        Context contextAZ5 = interfaceC22349AkA2.AZ5();
        if (!AbstractC31971Xk.A00(contextAZ5)) {
            z = AbstractC40721qH.A00(contextAZ5);
        }
        C149536xs c149536xs2 = C78O.A00(fbUserSessionAo4, threadKeyBIw, true, z, false, false) ? new C149536xs(new C186628qL(c140626hx, 46)) : null;
        if (!((C113205Sr) AbstractC29061Hl.A06(fbUserSessionAo4, 82407)).A01() && c149536xs == null && c149536xs2 == null) {
            return;
        }
        C187308rY c187308rY = new C187308rY(c140626hx, 8);
        C187308rY c187308rY2 = new C187308rY(c140626hx, 9);
        C78P c78p = new C78P(fbUserSessionAo4, interfaceC22349AkA.BIw(), interfaceC22349AkA.B96(), interfaceC22349AkA.Ar1());
        Object objA01 = C272118f.A01(67919);
        FbUserSession fbUserSessionAo42 = interfaceC22349AkA2.Ao4();
        C24750yX.A0G(objA01, 1);
        C24750yX.A0G(fbUserSessionAo42, 2);
        BTI bti = new BTI(2, c78p, new C22660ApM(26, fbUserSessionAo42, objA01));
        C24750yX.A0G(fbUserSessionAo4, 0);
        c140626hx.A09.add(new C1517278c(bti, threadKeyBIw, c140626hx, c149536xs, c149536xs2, c187308rY, c187308rY2, ((MobileConfigUnsafeContext) C1CO.A03()).AcD(C1DO.A0A, 72341736189468243L)));
    }
}
