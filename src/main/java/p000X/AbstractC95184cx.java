package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphservice.interfaces.GraphQLConsistency;
import com.facebook.inject.FbInjector;

/* renamed from: X.4cx */
/* loaded from: classes4.dex */
public abstract class AbstractC95184cx {
    public static C95214d3 A00(Integer num) {
        C95194cy c95194cy = (C95194cy) AbstractC272018e.A09(null, 49156);
        C48G c48g = (C48G) AbstractC272018e.A09(null, 66228);
        InterfaceC17960lN interfaceC17960lN = (InterfaceC17960lN) C272118f.A01(131160);
        C30601Or c30601Or = (C30601Or) AbstractC272018e.A09(null, 16589);
        C30621Ot c30621Ot = (C30621Ot) AbstractC272018e.A09(null, 66227);
        C0NH c0nh = (C0NH) C272118f.A01(65727);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A09(null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        return new C95214d3(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, c0nh, interfaceC17960lN, c30621Ot, c30601Or, c95194cy, (GraphQLConsistency) C1C7.A03(null, fbUserSessionA06, 132588), c48g, num, new C187298rX(fbUserSessionA06, 9), new C187298rX(fbUserSessionA06, 8), new C187298rX(fbUserSessionA06, 10));
    }
}
