package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.6ep */
/* loaded from: classes4.dex */
public final class C138826ep {
    /* JADX WARN: Multi-variable type inference failed */
    public final C138816eo A00(Context context, Bundle bundle, FbUserSession fbUserSession, InterfaceC36428HSi interfaceC36428HSi) {
        C32226F6f c32226F6f;
        C24750yX.A0G(context, 1);
        C273318u.A00(98361).get();
        if (interfaceC36428HSi.BYk() && C45611zV.A08(context, interfaceC36428HSi.AwR())) {
            C32227F6g c32227F6g = new C32227F6g();
            c32227F6g.A02 = fbUserSession;
            c32227F6g.A00 = context;
            c32227F6g.A06 = interfaceC36428HSi;
            c32227F6g.A01 = bundle;
            c32227F6g.A05 = C27791Ba.A00(context, 100124);
            c32227F6g.A03 = C273318u.A00(98361);
            c32227F6g.A04 = C273318u.A00(67683);
            c32226F6f = c32227F6g;
        } else {
            C32226F6f c32226F6f2 = new C32226F6f();
            c32226F6f2.A02 = fbUserSession;
            c32226F6f2.A00 = context;
            c32226F6f2.A05 = interfaceC36428HSi;
            c32226F6f2.A01 = bundle;
            c32226F6f2.A04 = C27791Ba.A00(context, 100124);
            c32226F6f2.A03 = C273318u.A00(67683);
            c32226F6f = c32226F6f2;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C138816eo c138816eo = new C138816eo();
        c138816eo.A01 = fbUserSession;
        c138816eo.A04 = c32226F6f;
        c138816eo.A03 = interfaceC36428HSi;
        c138816eo.A00 = bundle;
        c138816eo.A02 = C273318u.A00(100123);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c138816eo;
    }

    public final boolean A01(Context context, FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(context, 1);
        if (!AbstractC138836eq.A00(context, "com.facebook.katana") && !AbstractC138836eq.A00(context, "com.facebook.lite")) {
            Context context2 = ((G1F) C273418w.A0D(C27791Ba.A00(context, 100124))).A00;
            if (GLz.A02(context2) && GLz.A01(context2)) {
                return true;
            }
            C111455Kn c111455Kn = (C111455Kn) C273418w.A0D(C273318u.A00(67683));
            if (c111455Kn.A08() && c111455Kn.A09()) {
                return true;
            }
        }
        return false;
    }
}
