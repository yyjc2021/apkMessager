package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.http.interfaces.RequestPriority;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;

/* renamed from: X.8VC */
/* loaded from: classes5.dex */
public final class C8VC {
    public final C273418w A00;
    public final C273418w A01;
    public final ConcurrentHashMap A02;
    public final Context A03;

    public C8VC() {
        this.A03 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A02 = new ConcurrentHashMap();
        this.A01 = C273318u.A00(99583);
        this.A00 = C273518x.A00(67028);
    }

    public static final C2AH A00(FbUserSession fbUserSession, String str) {
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        C24750yX.A0C(c1obA02);
        GraphQlQueryParamSet graphQlQueryParamSet = new GraphQlQueryParamSet();
        graphQlQueryParamSet.A06("page_id", str);
        C84783ws c84783ws = new C84783ws(C194089Ea.class, null, "ThreadSettingsCommerceExperimentSettingsQuery", null, "fbandroid", null, -1859461001, 0, 246334390L, 246334390L, false, true);
        c84783ws.A00 = graphQlQueryParamSet;
        C84793wt c84793wtA00 = C84793wt.A00(c84783ws);
        c84793wtA00.A03.A01 = RequestPriority.INTERACTIVE;
        ((AbstractC91064Mx) c84793wtA00).A03 = 180000L;
        c84793wtA00.A04 = 180000L;
        c84793wtA00.A07 = new C53582a8(780822506170060L);
        return AbstractC119455kA.A00(c1obA02.A06(c84793wtA00));
    }

    public static final void A01(FbUserSession fbUserSession, C183368jz c183368jz, String str) {
        C183348jx c183348jx = (C183348jx) C1C7.A05(fbUserSession, 99584);
        synchronized (c183348jx) {
            C183298js c183298js = c183348jx.A03;
            if (c183368jz == null) {
                c183368jz = c183348jx.A02;
            }
            synchronized (c183298js) {
                C183298js.A00(c183298js, str, c183368jz, c183298js.A01.now());
            }
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r1v0 X.8VC) */
    public static final synchronized void A02(C8VC c8vc, String str) {
        synchronized (c8vc) {
            c8vc.A02.remove(str);
        }
    }

    public final ListenableFuture A03(FbUserSession fbUserSession, String str) {
        boolean z;
        C183368jz c183368jz = null;
        C24750yX.A0G(fbUserSession, 0);
        synchronized (this) {
            C183348jx c183348jx = (C183348jx) C1C7.A02(null, fbUserSession, 99584);
            synchronized (c183348jx) {
                C183368jz c183368jz2 = (C183368jz) c183348jx.A03.A01(str, ((InterfaceC17960lN) c183348jx.A00.A00.get()).now() - 180000);
                if (c183368jz2 == null) {
                    z = false;
                } else {
                    if (c183368jz2.equals(c183348jx.A02)) {
                        c183368jz2 = null;
                    }
                    c183368jz = c183368jz2;
                    z = true;
                }
            }
        }
        if (z) {
            ListenableFuture listenableFutureA09 = C1E6.A09(c183368jz);
            C24750yX.A0C(listenableFutureA09);
            return listenableFutureA09;
        }
        boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342165281348274976L);
        ConcurrentHashMap concurrentHashMap = this.A02;
        ListenableFuture listenableFuture = (ListenableFuture) concurrentHashMap.get(str);
        if (!zAc4) {
            if (listenableFuture != null) {
                return listenableFuture;
            }
            C2AH c2ahA02 = C2AA.A02(new C187318rZ((Function1) new C186608qJ(this, 33), 5), A00(fbUserSession, str), C1E5.A01);
            synchronized (this) {
                concurrentHashMap.put(str, c2ahA02);
            }
            C1E6.A0D(new AOM(fbUserSession, this, str, str, 0), c2ahA02);
            return c2ahA02;
        }
        if (listenableFuture != null) {
            return listenableFuture;
        }
        synchronized (this) {
            ListenableFuture listenableFuture2 = (ListenableFuture) concurrentHashMap.get(str);
            if (listenableFuture2 != null) {
                return listenableFuture2;
            }
            SettableFuture settableFuture = new SettableFuture();
            concurrentHashMap.put(str, settableFuture);
            if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342165281348274976L)) {
                settableFuture.setFuture(C2AA.A02(new C187318rZ((Function1) new C186608qJ(this, 33), 5), A00(fbUserSession, str), C1E5.A01));
                return settableFuture;
            }
            C1I7 c1i7 = (C1I7) AbstractC272018e.A05(67032);
            C1IT c1it = (C1IT) this.A00.A00.get();
            c1i7.A03("PageThreadSettingsCommerceExperimentSettingsQuery");
            c1i7.A04 = str;
            c1i7.A02("Background");
            c1i7.A03 = "GraphQL";
            c1i7.A01 = new Runnable() { // from class: X.8k0
                public static final String __redex_internal_original_name = "ThreadSettingsExperimentSettingsHandler$updateFutureForExperimentSettingsFetch$1";
                public final /* synthetic */ FbUserSession A00;
                public final /* synthetic */ C8VC A01;
                public final /* synthetic */ SettableFuture A02;
                public final /* synthetic */ String A03;

                public C8k0(FbUserSession fbUserSession2, C8VC this, SettableFuture settableFuture2, String str2) {
                    settableFuture = settableFuture2;
                    c8vc = this;
                    fbUserSession = fbUserSession2;
                    str = str2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    SettableFuture settableFuture2 = settableFuture;
                    C8VC c8vc = c8vc;
                    settableFuture2.setFuture(C2AA.A02(new C187318rZ((Function1) new C186608qJ(c8vc, 33), 5), C8VC.A00(fbUserSession, str), C1E5.A01));
                }
            };
            c1it.A03(c1i7.A01(), "None");
            return settableFuture2;
        }
    }
}
