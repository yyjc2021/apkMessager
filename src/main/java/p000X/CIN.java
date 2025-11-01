package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.inject.FbInjector;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public final class CIN extends JBC {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public Map A05;
    public Map A06;
    public C4D0 A07;

    @Override // p000X.JBC
    public /* bridge */ /* synthetic */ C56322fN A00() {
        return (C56322fN) C273418w.A0D(this.A03);
    }

    @Override // p000X.JBC
    public String A01() {
        return ((FbUserSessionImpl) this.A00).A00;
    }

    @Override // p000X.JBC
    public Map A04() {
        return this.A06;
    }

    @Override // p000X.JBC
    public C4D0 A05() {
        return this.A07;
    }

    @Override // p000X.JBC
    public void A06(CallerContext callerContext, OXM oxm, String str, List list, Map map) {
        C18P.A1I(callerContext, list);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = map.keySet().iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            C58472je c58472jeA0H = AbstractC22352AkD.A0H(121);
            c58472jeA0H.A0A("key", strA0h);
            c58472jeA0H.A0A("value", AnonymousClass001.A0c(strA0h, map));
            arrayListA0t.add(c58472jeA0H);
        }
        ((AbstractC90454Kb) C273418w.A0D(this.A03)).A07(str, callerContext.A0G(), list);
        C27764D2z c27764D2z = (C27764D2z) C273418w.A0D(this.A02);
        FbUserSession fbUserSession = this.A00;
        C24750yX.A0C(FbInjector.A00());
        C45192LWm c45192LWm = new C45192LWm(list, this, oxm, callerContext, str, 1);
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA0t);
        ArrayList arrayListA0v = AbstractC22355AkG.A0v(fbUserSession, 0);
        for (Object obj : list) {
            if (C27764D2z.A02.contains(obj)) {
                arrayListA0v.add(obj);
            }
        }
        ImmutableList immutableListCopyOf2 = ImmutableList.copyOf((Collection) arrayListA0v);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        C24750yX.A0F(immutableListCopyOf2);
        C24750yX.A0G(immutableListCopyOf2, 0);
        graphQlQueryParamSetA0U.A07("service_names", immutableListCopyOf2);
        graphQlQueryParamSetA0U.A06(AbstractC93724aA.A00(12), "fx_product_foundation_client_FXOnline_client_cache");
        graphQlQueryParamSetA0U.A06("client_caller_name", str);
        graphQlQueryParamSetA0U.A07("custom_partner_params", immutableListCopyOf);
        C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(BO6.class, null, "FxFbConnectedServicesInfoQuery", null, "fbandroid", null, 1565830687, 0, 299011336L, 299011336L, false, true));
        c84793wtA0F.A04 = 0L;
        AbstractC93734aB.A1N(c84793wtA0F, 767563024557117L);
        SettableFuture settableFutureA0T = AbstractC93744aC.A0T(fbUserSession, c84793wtA0F);
        C28510Dc0 c28510Dc0 = new C28510Dc0((Function1) E3Z.A00(c27764D2z, 41), 7);
        C0M4 c0m4 = c27764D2z.A00.A00;
        ((C5LB) C273418w.A0D(c27764D2z.A01)).A05(c45192LWm, C2AA.A02(c28510Dc0, settableFutureA0T, (Executor) c0m4.get()), c27764D2z.getClass().toString(), (Executor) c0m4.get());
    }

    @Override // p000X.JBC
    public void A08(NGR ngr, String str) {
        String strA01 = AbstractC48470N6k.A01(ngr);
        C48c c48cA0A = C273418w.A0A(this.A01);
        C27447CvG c27447CvG = (C27447CvG) C273418w.A0D(this.A04);
        C24750yX.A0G(str, 0);
        c48cA0A.CkF(C18O.A0K(c27447CvG.A00(), str), strA01);
        c48cA0A.commit();
    }

    @Override // p000X.JBC
    public void A09(String str) {
        C48c c48cA0A = C273418w.A0A(this.A01);
        C27447CvG c27447CvG = (C27447CvG) C273418w.A0D(this.A04);
        C24750yX.A0G(str, 0);
        c48cA0A.Co4(C18O.A0K(c27447CvG.A00(), str));
        c48cA0A.commit();
    }
}
