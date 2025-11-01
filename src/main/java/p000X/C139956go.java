package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.common.util.TriState;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.graphservice.interfaces.Summary;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.traffic.ttrc.TrafficTtrcEventListener;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* renamed from: X.6go, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C139956go extends AnonymousClass796 {
    public C0M4 A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C44972LEx A04;
    public Integer A06;
    public boolean A07;
    public TriState A08;
    public final C1279360w A0B;
    public final C4N1 A0C;
    public final String A0D;
    public final String A0E;
    public final List A0F;
    public final Executor A0G;
    public final C30439ENc A0J;
    public volatile C36791HdL A0K;
    public volatile C152567Br A0L;
    public volatile ENZ A0M;
    public volatile C152577Bs A0N;
    public volatile boolean A0O;
    public volatile boolean A0P;
    public C96114ek A05 = (C96114ek) C272118f.A01(49157);
    public final C0M4 A0H = new C271818c(16795);
    public final C0M4 A0I = new C271818c(49376);
    public final C0M4 A0A = new C271818c(49371);
    public C0M4 A09 = new C271818c(65750);

    public C139956go(C1279360w c1279360w, C152567Br c152567Br, C44972LEx c44972LEx, Integer num) {
        this.A06 = num;
        Context context = c1279360w.A00;
        this.A01 = new C271918d(context, 49548);
        C271918d c271918d = new C271918d(context, 65552);
        this.A00 = new C271818c(65752);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) c271918d.get();
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        this.A03 = new C271918d(98545);
        this.A02 = new C271818c(98674);
        boolean z = this.A06 == C0RG.A01;
        C1279160u.A00();
        if (z) {
            C4N1 c4n1 = c1279360w.A01;
            this.A0C = c4n1;
            c44972LEx = new C154927Lg((InterfaceC163807l5) this.A02.get(), c4n1);
        } else {
            this.A0C = null;
        }
        this.A0B = c1279360w;
        String strA0Z = AbstractC10760Rg.A0Z("root_query_service_", AbstractC066106z.A00().toString());
        this.A0E = strA0Z;
        this.A0D = AbstractC10760Rg.A0Z(strA0Z, "_racer");
        this.A0P = false;
        this.A0G = AbstractC29461Jl.A01();
        this.A0F = new ArrayList();
        this.A0M = ENZ.A00();
        this.A0L = c152567Br;
        this.A0O = false;
        this.A08 = c152567Br.A06;
        C96114ek c96114ek = this.A05;
        C96114ek.A01(c96114ek).execute(new RunnableC36948Hfy(c152567Br, c96114ek, C96114ek.A00(c1279360w.A01)));
        this.A04 = c44972LEx;
        this.A0J = new C30439ENc(fbUserSessionA06, this);
        C1279160u.A00();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0153  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ENZ A00(ViewerContext viewerContext, GraphQLResult graphQLResult, C152577Bs c152577Bs, C139956go c139956go, Throwable th) {
        C36791HdL c36791HdLA00;
        Summary summary;
        if (c139956go.A0K == null) {
            throw AnonymousClass001.A0P("FetchSummary should not be null when a result is received");
        }
        ENZ enz = c139956go.A0M;
        GraphQLResult graphQLResult2 = ((graphQLResult == null || (summary = ((AbstractC1519679d) graphQLResult).A02) == null || !summary.rejectedFromAdaptiveFetch) && th == null) ? graphQLResult : enz == null ? null : enz.A02;
        if (graphQLResult != null) {
            long jNow = ((C0Js) c139956go.A09.get()).now();
            c36791HdLA00 = c139956go.A0K;
            Summary summary2 = ((AbstractC1519679d) graphQLResult).A02;
            if (summary2 != null) {
                String str = summary2.source;
                if ("consistency".equals(str) || c36791HdLA00.A01()) {
                    if (c36791HdLA00.A08 != null) {
                        c36791HdLA00 = C36791HdL.A00(c36791HdLA00, null);
                    }
                } else if ("cache".equals(str)) {
                    boolean zA1N = AnonymousClass001.A1N((c36791HdLA00.A01 > (-1L) ? 1 : (c36791HdLA00.A01 == (-1L) ? 0 : -1)));
                    boolean z = summary2.rejectedFromAdaptiveFetch;
                    if (!zA1N) {
                        c36791HdLA00 = new C36791HdL(summary2, c36791HdLA00.A05, c36791HdLA00.A06, c36791HdLA00.A07, null, c36791HdLA00.A00, c36791HdLA00.A02, jNow, -1L, c36791HdLA00.A09, c36791HdLA00.A0A);
                    } else if (z) {
                        c36791HdLA00 = new C36791HdL(summary2, c36791HdLA00.A05, c36791HdLA00.A06, c36791HdLA00.A07, null, c36791HdLA00.A00, c36791HdLA00.A02, c36791HdLA00.A01, jNow, c36791HdLA00.A09, c36791HdLA00.A0A);
                    }
                } else if (c36791HdLA00.A03 == -1) {
                }
            }
        } else {
            c36791HdLA00 = C36791HdL.A00(c139956go.A0K, th);
        }
        c139956go.A0K = c36791HdLA00;
        C36791HdL c36791HdL = c139956go.A0K;
        if (c36791HdL.A01()) {
            C4N1 c4n1 = c139956go.A0B.A01;
            C96114ek c96114ek = c139956go.A05;
            c96114ek.AQK(c4n1, AbstractC10760Rg.A0Z(c139956go.A0L.A00(), " completed"));
            if (graphQLResult == null || ((AbstractC1519679d) graphQLResult).A03 == null) {
                c96114ek.AQK(c4n1, AbstractC10760Rg.A0Z("no data: ", th != null ? th.getMessage() : "no errors given"));
            }
            C152567Br c152567Br = c36791HdL.A06;
            InterfaceC140006gt interfaceC140006gtA02 = ((C139996gs) c96114ek.A07.get()).A02(c4n1);
            if (interfaceC140006gtA02 != null) {
                long j = c36791HdL.A02;
                if (j > 0) {
                    interfaceC140006gtA02.Bim("firstFetchStarting", j);
                }
                long j2 = c36791HdL.A01;
                if (j2 > 0) {
                    interfaceC140006gtA02.Bim("firstCachedResultReceived", j2);
                }
                long j3 = c36791HdL.A03;
                if (j3 > 0) {
                    interfaceC140006gtA02.Bim("firstNetworkResultReceived", j3);
                }
            }
            C96114ek.A01(c96114ek).execute(new RunnableC36797HdR(c4n1, c36791HdL, c152567Br, c96114ek));
        }
        c139956go.A0M = new ENZ(viewerContext, graphQLResult2 != null ? ((AbstractC1519679d) graphQLResult2).A01 : EnumC94414bQ.A07, graphQLResult2, c139956go.A0K, enz, c152577Bs, th, 2, ((C112265Nr) enz).A00);
        return c139956go.A0M;
    }

    public static C139956go A01(C1279360w c1279360w, C152567Br c152567Br) {
        return new C139956go(c1279360w, c152567Br, new C44972LEx(c1279360w.A01), C0RG.A01);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A02(FbUserSession fbUserSession, GraphQLResult graphQLResult, C152567Br c152567Br, C152577Bs c152577Bs, C139956go c139956go) {
        InterfaceC140006gt interfaceC140006gtA02;
        ENZ enz;
        Summary summary;
        GraphQLResult graphQLResult2;
        if (c152577Bs.A00 == 3 && c139956go.A07 && ((enz = c139956go.A0M) == null || (graphQLResult2 = enz.A02) == null || ((AbstractC1519679d) graphQLResult2).A03 == null)) {
            if (graphQLResult != null && ((summary = ((AbstractC1519679d) graphQLResult).A02) == null || !summary.rejectedFromAdaptiveFetch)) {
            }
            A03(fbUserSession, c152567Br, c139956go, 0);
            interfaceC140006gtA02 = ((C139996gs) c139956go.A0A.get()).A02(c139956go.A0B.A01);
            if (interfaceC140006gtA02 == null) {
                interfaceC140006gtA02.markerPoint("Prefetch_Rejected");
                return;
            }
            return;
        }
        if (graphQLResult == null) {
            return;
        }
        Summary summary2 = ((AbstractC1519679d) graphQLResult).A02;
        if (summary2 == null || !summary2.elasticExecutionTimedOut) {
            return;
        }
        A03(fbUserSession, c152567Br, c139956go, 0);
        interfaceC140006gtA02 = ((C139996gs) c139956go.A0A.get()).A02(c139956go.A0B.A01);
        if (interfaceC140006gtA02 == null) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:97:0x0279, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x027d, code lost:
    
        throw r0;
     */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01a3 A[Catch: all -> 0x0279, TRY_ENTER, TryCatch #1 {all -> 0x0279, all -> 0x0274, blocks: (B:3:0x0005, B:5:0x0010, B:6:0x0015, B:37:0x00c0, B:39:0x00c7, B:40:0x00c9, B:43:0x00e2, B:45:0x00e8, B:47:0x00ec, B:49:0x00f0, B:51:0x0109, B:54:0x0117, B:56:0x0125, B:58:0x0129, B:59:0x012e, B:62:0x0161, B:64:0x0169, B:65:0x016c, B:67:0x0183, B:75:0x0198, B:78:0x01a3, B:80:0x01be, B:81:0x01da, B:90:0x0269, B:84:0x01f1, B:85:0x0226, B:87:0x0232, B:88:0x0234, B:91:0x026d, B:60:0x0142, B:50:0x00f8, B:95:0x0275, B:96:0x0278, B:7:0x0018, B:9:0x002a, B:11:0x002e, B:12:0x0034, B:14:0x0047, B:15:0x0049, B:17:0x0051, B:25:0x0070, B:26:0x0076, B:28:0x007a, B:29:0x007c, B:31:0x0080, B:32:0x0082, B:34:0x00a0, B:36:0x00a6, B:24:0x0065, B:18:0x0057), top: B:102:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0226 A[Catch: all -> 0x0279, TryCatch #1 {all -> 0x0279, all -> 0x0274, blocks: (B:3:0x0005, B:5:0x0010, B:6:0x0015, B:37:0x00c0, B:39:0x00c7, B:40:0x00c9, B:43:0x00e2, B:45:0x00e8, B:47:0x00ec, B:49:0x00f0, B:51:0x0109, B:54:0x0117, B:56:0x0125, B:58:0x0129, B:59:0x012e, B:62:0x0161, B:64:0x0169, B:65:0x016c, B:67:0x0183, B:75:0x0198, B:78:0x01a3, B:80:0x01be, B:81:0x01da, B:90:0x0269, B:84:0x01f1, B:85:0x0226, B:87:0x0232, B:88:0x0234, B:91:0x026d, B:60:0x0142, B:50:0x00f8, B:95:0x0275, B:96:0x0278, B:7:0x0018, B:9:0x002a, B:11:0x002e, B:12:0x0034, B:14:0x0047, B:15:0x0049, B:17:0x0051, B:25:0x0070, B:26:0x0076, B:28:0x007a, B:29:0x007c, B:31:0x0080, B:32:0x0082, B:34:0x00a0, B:36:0x00a6, B:24:0x0065, B:18:0x0057), top: B:102:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A03(FbUserSession fbUserSession, C152567Br c152567Br, C139956go c139956go, int i) {
        boolean zIsEmpty;
        C152577Bs c152577Bs;
        boolean z;
        int i2;
        String strA0Z;
        InterfaceC140006gt interfaceC140006gtA02;
        InterfaceC50457OTn interfaceC50457OTn;
        FbUserSession fbUserSessionA06 = fbUserSession;
        C1279160u.A00();
        try {
            if (c152567Br.A02()) {
                A05(c139956go);
            } else {
                C1279160u.A00();
                C44972LEx c44972LEx = c139956go.A04;
                String strA02 = ((C2TX) c139956go.A0H.get()).A02();
                C84783ws c84783ws = c152567Br.A0C;
                C84793wt c84793wtA00 = (c84783ws != null || (interfaceC50457OTn = c152567Br.A0D) == null) ? C84793wt.A00(c84783ws) : (C84793wt) interfaceC50457OTn.ACR();
                c84793wtA00.A0C(c152567Br.A01);
                c84793wtA00.A0B(c152567Br.A00);
                c84793wtA00.A0F(c152567Br.A0B);
                ViewerContext viewerContext = c152567Br.A04;
                if (viewerContext != null) {
                    c84793wtA00.A00 = viewerContext;
                }
                c84793wtA00.A0I = false;
                c84793wtA00.A0E = false;
                if (c152567Br.A0A) {
                    c84793wtA00.A0N.A0F = true;
                }
                if (i == 1) {
                    c84793wtA00.A04 = 0L;
                    ((AbstractC91064Mx) c84793wtA00).A03 = 0L;
                } else if (i == 3) {
                    c84793wtA00.A0C(c152567Br.A03);
                    c84793wtA00.A0B(c152567Br.A02);
                }
                C53582a8 c53582a8 = c152567Br.A05;
                if (c53582a8 != null) {
                    c84793wtA00.A07 = c53582a8;
                }
                String str = c152567Br.A09;
                if (str != null) {
                    c84793wtA00.A0A = str;
                }
                c44972LEx.A00(c84793wtA00, strA02, i);
                c84793wtA00.A0C.add("surfaces.fb.GraphServiceEmitter");
                C0M4 c0m4 = c139956go.A0A;
                C139996gs c139996gs = (C139996gs) c0m4.get();
                C4N1 c4n1 = c139956go.A0B.A01;
                InterfaceC140006gt interfaceC140006gtA022 = c139996gs.A02(c4n1);
                if (interfaceC140006gtA022 != null && interfaceC140006gtA022.BZ8()) {
                    c84793wtA00.A07("x-fb-qpl-ec", ((TrafficTtrcEventListener) c139956go.A0I.get()).getMarkerUuid(interfaceC140006gtA022.getMarkerId(), interfaceC140006gtA022.Atq()));
                }
                C1279160u.A00();
                EnumC84823wx enumC84823wx = c152567Br.A07;
                if (enumC84823wx != null) {
                    c84793wtA00.A08 = enumC84823wx;
                }
                boolean zAc4 = ((MobileConfigUnsafeContext) ((C30438ENb) c139956go.A03.get()).A00).Ac4(36323685180723768L);
                if (!zAc4 || i != 0 || !A07(c139956go) || c139956go.A0N == null) {
                    List list = c139956go.A0F;
                    zIsEmpty = list.isEmpty();
                    c152577Bs = new C152577Bs(i);
                    c139956go.A0N = c152577Bs;
                    list.add(c152577Bs);
                    z = false;
                } else if (!c139956go.A0P) {
                    c152577Bs = c139956go.A0N;
                    c139956go.A0P = true;
                    z = true;
                    zIsEmpty = true;
                }
                C36791HdL c36791HdL = c139956go.A0K;
                boolean z2 = c152567Br.A01 == c152567Br.A00;
                long jNow = ((C0Js) c139956go.A09.get()).now();
                if (c36791HdL == null) {
                    c36791HdL = new C36791HdL(null, c4n1, c152567Br, new C36943Hft(), null, i, jNow, -1L, -1L, z2, false);
                } else if (c36791HdL.A08 != null) {
                    c36791HdL = C36791HdL.A00(c36791HdL, null);
                }
                c139956go.A0K = c36791HdL;
                C4LW c30437ENa = new C30437ENa(fbUserSessionA06, c84793wtA00, c152567Br, c152577Bs, c139956go, zIsEmpty);
                if (zAc4) {
                    c30437ENa = new H8H(c139956go, c30437ENa, z);
                }
                if (!z) {
                    A05(c139956go);
                }
                boolean zA01 = ((C85033xJ) C1C7.A04(fbUserSessionA06, 81959)).A01(c139956go.A0L.A00());
                if (c84793wtA00.A00 != null) {
                    fbUserSessionA06 = C18O.A0C().A06(c84793wtA00.A00);
                }
                if (i == 0) {
                    i2 = 2;
                    ((AbstractC91064Mx) c84793wtA00).A01 = i2;
                    if (c152567Br.A08 != C0RG.A01) {
                        C95214d3 c95214d3 = (C95214d3) c139956go.A01.get();
                        String str2 = c139956go.A0E;
                        Executor executor = c139956go.A0G;
                        if (((C85033xJ) C272118f.A01(82901)).A00(c84793wtA00)) {
                            C4LW c4lwA00 = MdG.A00(c84793wtA00, c30437ENa);
                            ((C49382Nn8) C272118f.A01(132574)).ASc(new C63942v2(c4lwA00, 1), new L9K(c4lwA00, 9), c84793wtA00, executor);
                        } else {
                            C95214d3.A00(fbUserSessionA06, c95214d3, c84793wtA00, new C99574kw(c95214d3.A02, c95214d3, new C44881L9x(c30437ENa, 10), new L9K(c30437ENa, 10), c84793wtA00.getQuery(), str2, executor), c95214d3.A03.A01(c84793wtA00, true), str2, executor, true);
                        }
                        C139996gs c139996gs2 = (C139996gs) c0m4.get();
                        strA0Z = AbstractC10760Rg.A0Z("on_fetch_", c139956go.A0L.A00());
                        interfaceC140006gtA02 = c139996gs2.A02(c4n1);
                        if (interfaceC140006gtA02 != null) {
                            interfaceC140006gtA02.markerPoint(strA0Z);
                        }
                    } else {
                        c84793wtA00.A0M = zA01;
                        ((C95214d3) c139956go.A01.get()).A09(fbUserSessionA06, new C63942v2(c30437ENa, 1), new L9K(c30437ENa, 11), c84793wtA00, z ? c139956go.A0D : c139956go.A0E, c139956go.A0G);
                        C139996gs c139996gs3 = (C139996gs) c0m4.get();
                        strA0Z = AbstractC10760Rg.A0Z("on_fetch_", c139956go.A0L.A00());
                        interfaceC140006gtA02 = c139996gs3.A02(c4n1);
                        if (interfaceC140006gtA02 != null) {
                            interfaceC140006gtA02.markerPoint(strA0Z);
                        }
                    }
                } else {
                    if (i != 1) {
                        i2 = 1;
                        if (i == 2) {
                        }
                    } else {
                        i2 = 3;
                    }
                    ((AbstractC91064Mx) c84793wtA00).A01 = i2;
                    if (c152567Br.A08 != C0RG.A01) {
                    }
                }
            }
        } finally {
        }
    }

    public static void A04(ENZ enz, C139956go c139956go) {
        if (c139956go.A08.asBoolean(false)) {
            return;
        }
        C152577Bs c152577Bs = c139956go.A0N;
        if (c139956go.A0L.A02() || c152577Bs == null || c152577Bs.A02 || !c152577Bs.A01) {
            c139956go.A0A(enz);
        }
    }

    public static void A05(C139956go c139956go) {
        C0M4 c0m4 = c139956go.A01;
        ((C95214d3) c0m4.get()).A0E(c139956go.A0E);
        if (((MobileConfigUnsafeContext) ((C30438ENb) c139956go.A03.get()).A00).Ac4(36323685180723768L)) {
            ((C95214d3) c0m4.get()).A0E(c139956go.A0D);
        }
    }

    public static boolean A06(C152567Br c152567Br, C139956go c139956go) {
        TriState triState = c152567Br.A06;
        if (!triState.isSet()) {
            return false;
        }
        if (c139956go.A08 == triState) {
            return true;
        }
        c139956go.A08 = triState;
        return true;
    }

    public static boolean A07(C139956go c139956go) {
        C152577Bs c152577Bs = c139956go.A0N;
        return (c139956go.A0L.A02() || c152577Bs == null || c152577Bs.A02 || c152577Bs.A00 != 3) ? false : true;
    }
}
