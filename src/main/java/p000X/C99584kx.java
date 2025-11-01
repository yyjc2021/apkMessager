package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.graphservice.p016fb.GraphQLConsistencyJNI;
import com.facebook.graphservice.p016fb.GraphQLServiceJNI;

/* renamed from: X.4kx */
/* loaded from: classes4.dex */
public final class C99584kx {
    public final C1P8 A00;
    public final C1Ae A01;

    public C99584kx(C1Ae c1Ae) {
        this.A01 = c1Ae;
        this.A00 = (C1P8) AbstractC272018e.A09(c1Ae.A00.A00, 67036);
    }

    public final GraphQLConsistencyJNI A00(C4FP c4fp, String str) {
        C4Hc c4HcA00 = this.A00.A00(c4fp);
        try {
            InterfaceC76673fl interfaceC76673fl = this.A01.A00.A00;
            GraphQLConsistencyJNI graphQLConsistencyJNIA01 = ((C1PV) AbstractC29061Hl.A05(interfaceC76673fl, C1BN.A08(AbstractC272018e.A09(interfaceC76673fl, 65552)), 131223)).A01(str);
            C24750yX.A0F(graphQLConsistencyJNIA01);
            return graphQLConsistencyJNIA01;
        } finally {
            c4HcA00.AFD();
        }
    }

    public final GraphQLServiceJNI A01(C4FP c4fp, String str) {
        C24750yX.A0G(str, 1);
        C4Hc c4HcA00 = this.A00.A00(c4fp);
        try {
            InterfaceC76673fl interfaceC76673fl = this.A01.A00.A00;
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A09(interfaceC76673fl, 65552);
            ThreadLocal threadLocal = ViewerContext.A02;
            Boolean bool = (Boolean) threadLocal.get();
            threadLocal.set(false);
            FbUserSession fbUserSession = C19p.A07;
            FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
            threadLocal.set(bool);
            GraphQLServiceJNI graphQLServiceJNIA03 = ((C1PV) AbstractC29061Hl.A05(interfaceC76673fl, fbUserSessionA06, 131223)).A03(str);
            if (graphQLServiceJNIA03 == null) {
                C24750yX.A0F(graphQLServiceJNIA03);
            }
            return graphQLServiceJNIA03;
        } finally {
            c4HcA00.AFD();
        }
    }
}
