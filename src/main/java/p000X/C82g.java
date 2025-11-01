package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fury.context.ReqContext;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.http.interfaces.RequestPriority;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* renamed from: X.82g */
/* loaded from: classes5.dex */
public final class C82g {
    public FbUserSession A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C141526ji A0B;
    public C141496jf A0C;
    public HashMap A0D;

    public static final void A00(C82g c82g, int i, boolean z) {
        C141496jf c141496jf = c82g.A0C;
        if (c141496jf != null) {
            c141496jf.A02((EnumC1721782i) C05A.A02(Integer.valueOf(i), EnumC1721782i.A00), z);
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r2v0 X.82g) */
    public static final synchronized void A01(C82g c82g, C82h c82h) {
        synchronized (c82g) {
            c82g.A0D.remove(new AnonymousClass952(c82h));
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r25v0 X.82g) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0037 A[Catch: all -> 0x010c, TryCatch #0 {, blocks: (B:25:0x0005, B:27:0x0009, B:28:0x000e, B:30:0x0037, B:31:0x0063, B:32:0x00dc), top: B:38:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00dc A[Catch: all -> 0x010c, TRY_LEAVE, TryCatch #0 {, blocks: (B:25:0x0005, B:27:0x0009, B:28:0x000e, B:30:0x0037, B:31:0x0063, B:32:0x00dc), top: B:38:0x0005 }] */
    /* JADX WARN: Type inference failed for: r15v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r17v0, types: [kotlin.jvm.functions.Function1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final synchronized void A02(C82g c82g, C82h c82h, AnonymousClass952 anonymousClass952, boolean z) {
        boolean zA1V;
        Class cls;
        GraphQlQueryParamSet graphQlQueryParamSetA0U;
        Class cls2;
        int i;
        long j;
        String str;
        synchronized (c82g) {
            if (z) {
                C141496jf c141496jf = c82g.A0C;
                if (c141496jf != null) {
                    c141496jf.A04(C0RG.A00);
                }
                C201199ge c201199ge = (C201199ge) C273418w.A0D(c82g.A09);
                FbUserSession fbUserSession = c82g.A00;
                C24750yX.A0G(fbUserSession, 0);
                InterfaceC90164Io interfaceC90164IoA09 = C273418w.A09(c201199ge.A06);
                C1DO c1do = C1DO.A0A;
                zA1V = C18N.A1V(c1do, interfaceC90164IoA09, 36315060884678055L);
                ThreadKey threadKey = c82h.A01.A0i;
                if (zA1V) {
                    String strA0g = C18O.A0g(threadKey);
                    String str2 = c82h.A00.serverLocation;
                    String str3 = c82h.A02.serverEntryPoint;
                    cls = null;
                    graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                    graphQlQueryParamSetA0U.A06("thread_id", strA0g);
                    graphQlQueryParamSetA0U.A06("story_location", str2);
                    graphQlQueryParamSetA0U.A06("entry_point", str3);
                    cls2 = C194379Fd.class;
                    i = -1874306868;
                    j = 2910782243L;
                    str = "ProactiveWarningQuery";
                } else {
                    String strA15 = AbstractC93734aB.A15(threadKey);
                    String str4 = c82h.A00.serverLocation;
                    String str5 = c82h.A02.serverEntryPoint;
                    cls = null;
                    graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                    graphQlQueryParamSetA0U.A06("suspect_id", strA15);
                    graphQlQueryParamSetA0U.A06("story_location", str4);
                    graphQlQueryParamSetA0U.A06("entry_point", str5);
                    cls2 = C9FW.class;
                    i = 17896409;
                    j = 3367345953L;
                    str = "ProactiveWarningEPDCompliantQuery";
                }
                C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(cls2, cls, str, cls, "fbandroid", cls, i, 0, j, j, false, true));
                TimeUnit timeUnit = TimeUnit.MINUTES;
                c84793wtA0F.A0C(timeUnit.toSeconds(C18N.A0A(c1do, C273418w.A09(c201199ge.A04), 36594070550546400L)));
                c84793wtA0F.A0B(timeUnit.toSeconds(C18N.A0A(c1do, C273418w.A09(c201199ge.A04), 36594070550546400L)));
                c84793wtA0F.A03.A01 = RequestPriority.CAN_WAIT;
                AbstractC93734aB.A1N(c84793wtA0F, 711925119663867L);
                C2AH c2ahA02 = C2AA.A02(new AOA(0, c201199ge, c82h, c82g), AbstractC93744aC.A0T(fbUserSession, c84793wtA0F), (AnonymousClass469) C273418w.A0D(c201199ge.A02));
                C1E6.A0E(new C9CO(c82h, c82g, 0), c2ahA02, (AnonymousClass469) C273418w.A0D(c201199ge.A03));
                C24750yX.A0F(c2ahA02);
                c82g.A04(anonymousClass952);
            } else {
                C201199ge c201199ge2 = (C201199ge) C273418w.A0D(c82g.A09);
                FbUserSession fbUserSession2 = c82g.A00;
                C24750yX.A0G(fbUserSession2, 0);
                InterfaceC90164Io interfaceC90164IoA092 = C273418w.A09(c201199ge2.A06);
                C1DO c1do2 = C1DO.A0A;
                zA1V = C18N.A1V(c1do2, interfaceC90164IoA092, 36315060884678055L);
                ThreadKey threadKey2 = c82h.A01.A0i;
                if (zA1V) {
                }
                C84793wt c84793wtA0F2 = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(cls2, cls, str, cls, "fbandroid", cls, i, 0, j, j, false, true));
                TimeUnit timeUnit2 = TimeUnit.MINUTES;
                c84793wtA0F2.A0C(timeUnit2.toSeconds(C18N.A0A(c1do2, C273418w.A09(c201199ge2.A04), 36594070550546400L)));
                c84793wtA0F2.A0B(timeUnit2.toSeconds(C18N.A0A(c1do2, C273418w.A09(c201199ge2.A04), 36594070550546400L)));
                c84793wtA0F2.A03.A01 = RequestPriority.CAN_WAIT;
                AbstractC93734aB.A1N(c84793wtA0F2, 711925119663867L);
                C2AH c2ahA022 = C2AA.A02(new AOA(0, c201199ge2, c82h, c82g), AbstractC93744aC.A0T(fbUserSession2, c84793wtA0F2), (AnonymousClass469) C273418w.A0D(c201199ge2.A02));
                C1E6.A0E(new C9CO(c82h, c82g, 0), c2ahA022, (AnonymousClass469) C273418w.A0D(c201199ge2.A03));
                C24750yX.A0F(c2ahA022);
                c82g.A04(anonymousClass952);
            }
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r8v0 X.82g) */
    public static final synchronized void A03(final C82g c82g, final C82h c82h, final boolean z) {
        C141526ji c141526ji;
        synchronized (c82g) {
            ReqContext reqContextA04 = C03H.A04("ProactiveWarningDataLoader", 0);
            try {
                final AnonymousClass952 anonymousClass952 = new AnonymousClass952(c82h);
                AnonymousClass954 anonymousClass954 = (AnonymousClass954) c82g.A0D.get(anonymousClass952);
                if (anonymousClass954 == null || anonymousClass954.A00 < C273418w.A00(c82g.A02)) {
                    C141486je c141486je = (C141486je) c82g.A0A.A00.get();
                    long j = c82h.A01.A0i.A04;
                    c82g.A0C = c141486je.A01(c82g.A01, j);
                    Map map = ((C141506jg) c82g.A08.A00.get()).A00;
                    synchronized (map) {
                        WeakReference weakReference = (WeakReference) map.get(Long.valueOf(j));
                        c141526ji = weakReference != null ? (C141526ji) weakReference.get() : null;
                    }
                    c82g.A0B = c141526ji;
                    if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342165281348471587L)) {
                        c82g.A04(anonymousClass952);
                        C1I7 c1i7 = (C1I7) AbstractC272018e.A05(67032);
                        C1IT c1it = (C1IT) c82g.A03.A00.get();
                        c1i7.A03("ProactiveWarningQuery");
                        c1i7.A03 = "GraphQL";
                        StringBuilder sb = new StringBuilder();
                        C82h c82h2 = anonymousClass952.A00;
                        sb.append(c82h2.A01.A0i);
                        sb.append('_');
                        sb.append(c82h2.A00);
                        sb.append('_');
                        sb.append(c82h2.A02);
                        c1i7.A04 = sb.toString();
                        c1i7.A01 = new Runnable() { // from class: X.956
                            public static final String __redex_internal_original_name = "ProactiveWarningDataLoader$startRequestForWarningData$1";

                            @Override // java.lang.Runnable
                            public final void run() {
                                C82g.A02(this.A00, c82h, anonymousClass952, z);
                            }
                        };
                        c1it.A03(c1i7.A01(), "ReplaceExisting");
                    } else {
                        A02(c82g, c82h, anonymousClass952, z);
                        c82g.A04(anonymousClass952);
                    }
                }
                if (reqContextA04 != null) {
                    reqContextA04.close();
                }
            } finally {
            }
        }
    }

    private final synchronized void A04(AnonymousClass952 anonymousClass952) {
        this.A0D.put(anonymousClass952, new AnonymousClass954(((InterfaceC17960lN) this.A02.A00.get()).now() + 60000));
    }

    public final C82h A05(ThreadSummary threadSummary) {
        EnumC113335Tj enumC113335TjA00 = ((C113325Ti) this.A06.A00.get()).A00(this.A01, threadSummary, C0RG.A0C);
        if (enumC113335TjA00 == null) {
            return null;
        }
        return new C82h(enumC113335TjA00, threadSummary, EnumC113315Th.A0H);
    }
}
