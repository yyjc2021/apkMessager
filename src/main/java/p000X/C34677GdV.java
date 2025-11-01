package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Future;
import redex.C$StoreFenceHelper;

/* renamed from: X.GdV */
/* loaded from: classes7.dex */
public final class C34677GdV implements CallerContextable {
    public static final String __redex_internal_original_name = "MontageAudienceHelper";
    public C1CI A00;
    public AnonymousClass469 A01;
    public C133746Pz A02;
    public final Context A03 = C18N.A0D();
    public final C34640Gcq A04 = (C34640Gcq) AbstractC93754aD.A0l(100180);
    public final Map A05 = AnonymousClass001.A0w();
    public final Set A08 = new C0SN(0);
    public final Set A09 = new C0SN(0);
    public final Set A06 = new C0SN(0);
    public final Set A07 = new C0SN(0);

    public C34677GdV() {
        C1CI c1ciA0N = AbstractC165627oS.A0N();
        AnonymousClass469 anonymousClass469 = (AnonymousClass469) C272118f.A01(16434);
        C133746Pz c133746Pz = (C133746Pz) C28231Dh.A01(C18N.A0D(), 49494);
        this.A00 = c1ciA0N;
        this.A01 = anonymousClass469;
        this.A02 = c133746Pz;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void A00(FbUserSession fbUserSession, HPA hpa, EnumC32449FKr enumC32449FKr, C34677GdV c34677GdV, Set set) {
        EZI ezi;
        GraphQlQueryParamSet graphQlQueryParamSet;
        C34881Ggw c34881Ggw;
        C1CI c1ci = c34677GdV.A00;
        c1ci.A01();
        Map map = c34677GdV.A05;
        FUw fUw = (FUw) map.get(set);
        if (fUw != null) {
            if (fUw.A01 == enumC32449FKr && !fUw.A00.A01.isDone()) {
                return;
            }
            map.remove(set);
            fUw.A00.A00(true);
        }
        c1ci.A01();
        if (!C0DB.A00(set)) {
            throw AnonymousClass001.A0P("Check failed.");
        }
        if (map.containsKey(set)) {
            throw AnonymousClass001.A0P("Check failed.");
        }
        ImmutableList immutableListA0d = C18N.A0d(new C36721iF(new C187488rs(9), set));
        int iOrdinal = enumC32449FKr.ordinal();
        if (iOrdinal == 0) {
            ezi = new EZI(62);
            ezi.A0B("participants", immutableListA0d);
            C34881Ggw c34881Ggw2 = new C34881Ggw();
            graphQlQueryParamSet = c34881Ggw2.A01;
            c34881Ggw = c34881Ggw2;
        } else if (iOrdinal == 1) {
            ezi = new EZI(63);
            ezi.A0B("participants", immutableListA0d);
            C34882Ggx c34882Ggx = new C34882Ggx();
            graphQlQueryParamSet = c34882Ggx.A01;
            c34881Ggw = c34882Ggx;
        } else if (iOrdinal != 2) {
            ezi = new EZI(65);
            ezi.A0B("participants", immutableListA0d);
            C34884Ggz c34884Ggz = new C34884Ggz();
            graphQlQueryParamSet = c34884Ggz.A01;
            c34881Ggw = c34884Ggz;
        } else {
            ezi = new EZI(64);
            ezi.A0B("participants", immutableListA0d);
            C34883Ggy c34883Ggy = new C34883Ggy();
            graphQlQueryParamSet = c34883Ggy.A01;
            c34881Ggw = c34883Ggy;
        }
        graphQlQueryParamSet.A01(ezi, "input");
        InterfaceC76663fk interfaceC76663fkACR = c34881Ggw.ACR();
        C24750yX.A0C(interfaceC76663fkACR);
        ListenableFuture listenableFutureA0p = ECI.A0p(C1O9.A02(fbUserSession), (C99824lL) interfaceC76663fkACR, 1567251216773138L);
        C24750yX.A0K(listenableFutureA0p, "null cannot be cast to non-null type com.google.common.util.concurrent.ListenableFuture<kotlin.Any>");
        EWo eWo = new EWo(1, AbstractC93734aB.A1C(hpa), c34677GdV, set, listenableFutureA0p);
        C1E6.A0E(eWo, listenableFutureA0p, c34677GdV.A01);
        C475727j c475727j = new C475727j(eWo, listenableFutureA0p);
        FUw fUw2 = new FUw();
        fUw2.A01 = enumC32449FKr;
        fUw2.A00 = c475727j;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        map.put(set, fUw2);
    }

    public final void A01(Set set, Future future) {
        C24750yX.A0G(future, 1);
        this.A00.A01();
        Map map = this.A05;
        FUw fUw = (FUw) map.get(set);
        if (fUw == null || fUw.A00.A01 != future) {
            return;
        }
        map.remove(set);
    }

    public final boolean A02() {
        return (this.A08.isEmpty() && this.A09.isEmpty()) ? false : true;
    }
}
