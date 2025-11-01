package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.http.interfaces.RequestPriority;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.8jp */
/* loaded from: classes5.dex */
public final class C183268jp {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final Map A03;

    public C183268jp(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 67559);
        this.A02 = C273518x.A00(67028);
        Map mapSynchronizedMap = Collections.synchronizedMap(new HashMap());
        C24750yX.A0C(mapSynchronizedMap);
        this.A03 = mapSynchronizedMap;
    }

    public static final C2AH A00(C183268jp c183268jp, String str) {
        if (FbInjector.A02 == null) {
            FbInjector.A00();
        }
        C1OB c1obA02 = C1O9.A02(c183268jp.A00);
        C24750yX.A0C(c1obA02);
        if (str.length() == 0) {
            throw C18N.A0k();
        }
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A06("page_id", str);
        C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C9GR.class, null, "FetchPageResponsivenessQuery", null, "fbandroid", null, 2070946108, 0, 3383700713L, 3383700713L, false, true));
        c84793wtA0F.A03.A01 = RequestPriority.INTERACTIVE;
        c84793wtA0F.A0B(180L);
        c84793wtA0F.A0C(180L);
        AbstractC93734aB.A1N(c84793wtA0F, 280599736436178L);
        C2AH c2ahA00 = AbstractC119455kA.A00(c1obA02.A06(c84793wtA0F));
        C35913H7d c35913H7d = C35913H7d.A00;
        C1E5 c1e5 = C1E5.A01;
        C2AH c2ahA02 = C2AA.A02(c35913H7d, c2ahA00, c1e5);
        A01(c183268jp, c2ahA02, str);
        C1E6.A0E(new AOH(str, c183268jp, 5), c2ahA02, c1e5);
        return c2ahA02;
    }

    public static final void A01(C183268jp c183268jp, ListenableFuture listenableFuture, String str) {
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342165281348078365L)) {
            c183268jp.A03.put(str, listenableFuture);
        } else {
            synchronized (c183268jp) {
                c183268jp.A03.put(str, listenableFuture);
            }
        }
    }

    public static final void A02(C183268jp c183268jp, String str) {
        if (C18N.A1X(C1CO.A08(), 2342165281348078365L)) {
            c183268jp.A03.remove(str);
        } else {
            synchronized (c183268jp) {
                c183268jp.A03.remove(str);
            }
        }
    }

    public final C96I A03(String str) {
        C96I c96iA00;
        C24750yX.A0G(str, 0);
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342165281348078365L)) {
            return ((C183278jq) this.A01.A00.get()).A00(str);
        }
        synchronized (this) {
            c96iA00 = ((C183278jq) C273418w.A0D(this.A01)).A00(str);
        }
        return c96iA00;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0010 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A04(C183288jr c183288jr, String str) {
        C183298js c183298js;
        C183278jq c183278jq = (C183278jq) C273418w.A0D(this.A01);
        synchronized (c183278jq) {
            if (c183288jr == null) {
                c183288jr = c183278jq.A02;
                c183298js = c183278jq.A01;
                synchronized (c183298js) {
                    C183298js.A00(c183298js, str, c183288jr, c183298js.A01.now());
                }
            } else {
                c183298js = c183278jq.A01;
                synchronized (c183298js) {
                }
            }
        }
    }
}
