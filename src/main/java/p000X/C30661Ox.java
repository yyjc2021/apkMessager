package p000X;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.common.util.StringLocaleUtil;
import com.facebook.graphql.error.GraphQLError;
import com.facebook.graphql.error.GraphServicesExceptionMigrationAdapter;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.graphql.executor.OfflineMutationsManager;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import com.meta.analytics.dsp.correlation.p126fb.impl.FbDspCorrelationManagerImpl;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import redex.C$StoreFenceHelper;

/* renamed from: X.1Ox */
/* loaded from: classes2.dex */
public final class C30661Ox implements CallerContextable {
    public static final String __redex_internal_original_name = "MutationRunner";
    public InterfaceC76673fl A00;
    public final C0M4 A01;
    public final AnonymousClass469 A02;
    public final C1PO A03;
    public final C1CI A04;
    public final OfflineMutationsManager A05;
    public final C1PC A06;
    public final C1P8 A07;
    public final C1PD A08;
    public final C0M4 A09;
    public final FbDspCorrelationManagerImpl A0A;
    public final List A0B;
    public final List A0C;
    public final boolean A0D;
    public final boolean A0E;

    public C30661Ox(C45U c45u) {
        boolean zAcD;
        List listEmptyList;
        boolean zAcD2;
        List listEmptyList2;
        String strBGU;
        String strBGU2;
        this.A00 = c45u.BBz();
        AnonymousClass469 anonymousClass469 = (AnonymousClass469) C272118f.A01(16407);
        OfflineMutationsManager offlineMutationsManager = (OfflineMutationsManager) C272118f.A01(16593);
        C271818c c271818c = new C271818c(49617);
        C1CI c1ci = (C1CI) C272118f.A01(16424);
        C1P8 c1p8 = (C1P8) AbstractC272018e.A08(null, null, 67036);
        C1PC c1pc = (C1PC) AbstractC272018e.A08(null, null, 65748);
        C1PD c1pd = (C1PD) C272118f.A01(67713);
        C271918d c271918d = new C271918d((InterfaceC76673fl) null, 49522);
        C1PG c1pg = (C1PG) C272118f.A01(66150);
        FbDspCorrelationManagerImpl fbDspCorrelationManagerImpl = (FbDspCorrelationManagerImpl) C272118f.A01(66151);
        C1PN c1pn = (C1PN) C272118f.A01(66005);
        C1PO c1po = (C1PO) C272118f.A01(67636);
        this.A02 = anonymousClass469;
        this.A05 = offlineMutationsManager;
        this.A01 = c271818c;
        this.A04 = c1ci;
        this.A07 = c1p8;
        this.A06 = c1pc;
        this.A09 = c271918d;
        this.A08 = c1pd;
        if (c1pg.A07) {
            zAcD = c1pg.A06;
        } else {
            zAcD = ((MobileConfigUnsafeContext) c1pg.A0C).AcD(C1DO.A09, 36319119628516285L);
            c1pg.A06 = zAcD;
            c1pg.A07 = true;
        }
        this.A0D = zAcD;
        if (zAcD) {
            if (c1pg.A03) {
                strBGU2 = c1pg.A01;
            } else {
                strBGU2 = ((MobileConfigUnsafeContext) c1pg.A0C).BGU(C1DO.A09, 36882069581989176L);
                c1pg.A01 = strBGU2;
                c1pg.A03 = true;
            }
            listEmptyList = Arrays.asList(strBGU2.split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1));
        } else {
            listEmptyList = Collections.emptyList();
        }
        this.A0B = listEmptyList;
        this.A0A = fbDspCorrelationManagerImpl;
        if (c1pn.A07) {
            zAcD2 = c1pn.A06;
        } else {
            zAcD2 = ((MobileConfigUnsafeContext) c1pn.A0A).AcD(C1DO.A09, 36318462498518925L);
            c1pn.A06 = zAcD2;
            c1pn.A07 = true;
        }
        this.A0E = zAcD2;
        if (zAcD2) {
            if (c1pn.A01) {
                strBGU = c1pn.A00;
            } else {
                strBGU = ((MobileConfigUnsafeContext) c1pn.A0A).BGU(C1DO.A09, 36881412451992706L);
                c1pn.A00 = strBGU;
                c1pn.A01 = true;
            }
            listEmptyList2 = Arrays.asList(strBGU.split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1));
        } else {
            listEmptyList2 = Collections.emptyList();
        }
        this.A0C = listEmptyList2;
        this.A03 = c1po;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x0315: INVOKE (r0 I:X.55w) = (r10 I:X.55w) VIRTUAL call: X.55w.A02():X.55w A[Catch: all -> 0x0337, MD:():X.55w (m)], block:B:279:0x0310 */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0231: IGET (r0 I:X.1Ov) = (r3 I:X.562) A[Catch: all -> 0x0335] X.562.A01 X.1Ov, block:B:247:0x0231 */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0310: INVOKE (r3 I:X.562) VIRTUAL call: X.562.A00():void A[Catch: all -> 0x0337, MD:():void (m), TRY_ENTER], block:B:279:0x0310 */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x033a: IGET (r0 I:boolean) = (r3 I:X.562) X.562.A00 boolean, block:B:289:0x033a */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x021d: IGET (r0 I:X.0M4) = (r8 I:X.1Ox) A[Catch: all -> 0x0335, TRY_ENTER] X.1Ox.A01 X.0M4, block:B:242:0x021d */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x0319: INVOKE 
      (r1v24 ?? I:com.facebook.graphql.executor.OfflineMutationsManager)
      (r9 I:com.facebook.auth.usersession.FbUserSession)
      (r3 I:X.562)
      (r0 I:X.55w)
     VIRTUAL call: com.facebook.graphql.executor.OfflineMutationsManager.A02(com.facebook.auth.usersession.FbUserSession, X.562, X.55w):void A[Catch: all -> 0x0337, MD:(com.facebook.auth.usersession.FbUserSession, X.562, X.55w):void (m)], block:B:279:0x0310 */
    /* JADX WARN: Removed duplicated region for block: B:225:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x01f1 A[Catch: Exception -> 0x021c, all -> 0x0335, TryCatch #4 {Exception -> 0x021c, blocks: (B:162:0x0014, B:165:0x0028, B:167:0x0065, B:168:0x0071, B:170:0x0078, B:172:0x0082, B:173:0x008d, B:175:0x0091, B:177:0x009b, B:178:0x00ab, B:183:0x00d6, B:193:0x0130, B:195:0x0134, B:196:0x0152, B:198:0x0171, B:233:0x01ed, B:235:0x01f1, B:236:0x020f, B:238:0x0214, B:240:0x021b, B:239:0x0218), top: B:301:0x0014, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0214 A[Catch: Exception -> 0x021c, all -> 0x0335, TryCatch #4 {Exception -> 0x021c, blocks: (B:162:0x0014, B:165:0x0028, B:167:0x0065, B:168:0x0071, B:170:0x0078, B:172:0x0082, B:173:0x008d, B:175:0x0091, B:177:0x009b, B:178:0x00ab, B:183:0x00d6, B:193:0x0130, B:195:0x0134, B:196:0x0152, B:198:0x0171, B:233:0x01ed, B:235:0x01f1, B:236:0x020f, B:238:0x0214, B:240:0x021b, B:239:0x0218), top: B:301:0x0014, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0218 A[Catch: Exception -> 0x021c, all -> 0x0335, TryCatch #4 {Exception -> 0x021c, blocks: (B:162:0x0014, B:165:0x0028, B:167:0x0065, B:168:0x0071, B:170:0x0078, B:172:0x0082, B:173:0x008d, B:175:0x0091, B:177:0x009b, B:178:0x00ab, B:183:0x00d6, B:193:0x0130, B:195:0x0134, B:196:0x0152, B:198:0x0171, B:233:0x01ed, B:235:0x01f1, B:236:0x020f, B:238:0x0214, B:240:0x021b, B:239:0x0218), top: B:301:0x0014, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:291:0x033e  */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r16v0, types: [X.55s] */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v8 */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.562] */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.562] */
    /* JADX WARN: Type inference failed for: r8v0, types: [X.1Ox] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A00(FbUserSession fbUserSession, AnonymousClass562 anonymousClass562, C30661Ox c30661Ox, C99824lL c99824lL, C1081055s c1081055s, C1081455w c1081455w, SettableFuture settableFuture, ReadWriteLock readWriteLock) throws Throwable {
        ?? r3;
        ?? r8;
        ?? r32;
        GraphQLError graphQLErrorFromException;
        String str;
        AnonymousClass562 anonymousClass562A00;
        C1081455w c1081455wA02;
        FbUserSession fbUserSessionA02;
        Preconditions.checkNotNull(c99824lL, "A mutation is required");
        if (!readWriteLock.readLock().tryLock()) {
            throw new CancellationException("Unable to acquire run lock, runner is shut down");
        }
        boolean z = true;
        try {
            try {
                C0M4 c0m4 = c30661Ox.A09;
                c0m4.get();
                C84803wu c84803wu = (C84803wu) c99824lL.A0N;
                Preconditions.checkState(c84803wu.A05 != null, AbstractC10760Rg.A0Z(c84803wu.A08, "cannot be executed with GraphService"));
                c99824lL.A0C.add(StringLocaleUtil.A00("visitation_id=%s", c30661Ox.A08.A03()));
                ListenableFuture listenableFuture = null;
                AnonymousClass566 anonymousClass566 = (AnonymousClass566) C1C7.A01(null, c30661Ox.A00, fbUserSession, 68656);
                Set set = anonymousClass566.A00;
                C24750yX.A0F(set);
                c99824lL.A07("X-FB-Navigation-Chain", set.contains(c99824lL.getFriendlyName()) ? ((C55592e6) C273418w.A0D(anonymousClass566.A01)).A0A() : null);
                if (c30661Ox.A0D && c30661Ox.A0B.contains(c99824lL.A0A)) {
                    c99824lL.A07("X-DSP-Correlation-Id", c30661Ox.A0A.Agm());
                }
                if (c30661Ox.A0E && c30661Ox.A0C.contains(c99824lL.A0A)) {
                    C1PO c1po = c30661Ox.A03;
                    String strA00 = c1po.A00(C0RG.A0N);
                    c99824lL.A07("X-DSP-Trigger-Id", strA00);
                    c1po.A01(null, strA00);
                }
                AnonymousClass565 anonymousClass565 = (AnonymousClass565) c0m4.get();
                InterfaceC76673fl interfaceC76673fl = anonymousClass565.A00;
                C29931Lm c29931Lm = new C29931Lm(interfaceC76673fl, fbUserSession, 49556);
                C1OB c1ob = (C1OB) C1C7.A01(null, interfaceC76673fl, fbUserSession, 16586);
                C99824lL c99824lLA01 = c1081455w.A01();
                C84803wu c84803wu2 = (C84803wu) c99824lLA01.A0N;
                ?? r11 = c84803wu2.A05 != null ? 1 : 0;
                try {
                    Preconditions.checkState(r11);
                    C99824lL c99824lL2 = new C99824lL(c99824lLA01);
                    ((AbstractC62142rk) c99824lL2).A04 = AnonymousClass001.A0t();
                    ((AbstractC62142rk) c99824lL2).A01 = ((AbstractC62142rk) c99824lLA01).A01;
                    ((AbstractC62142rk) c99824lL2).A00 = ((AbstractC62142rk) c99824lLA01).A00;
                    ((AbstractC62142rk) c99824lL2).A03 = ((AbstractC62142rk) c99824lLA01).A03;
                    ((AbstractC62142rk) c99824lL2).A04 = ((AbstractC62142rk) c99824lLA01).A04;
                    c99824lL2.A01 = c84803wu2;
                    c99824lL2.A00 = c99824lLA01.A00;
                    r11 = 0;
                    listenableFutureA01 = null;
                    ListenableFuture listenableFutureA01 = null;
                    ((AbstractC62142rk) c99824lL2).A01 = null;
                    ((AbstractC62142rk) c99824lL2).A03 = null;
                    ((AbstractC62142rk) c99824lL2).A00 = null;
                    c99824lL2.A0B = c99824lLA01.A0B;
                    boolean z2 = true;
                    c1081055s = 1;
                    z2 = true;
                    z2 = true;
                    try {
                        InterfaceC161427h6 interfaceC161427h6 = ((AbstractC62142rk) c99824lLA01).A03;
                        ListenableFuture listenableFutureA012 = interfaceC161427h6 == null ? AnonymousClass565.A01(fbUserSession, anonymousClass565, ((AbstractC62142rk) c99824lLA01).A01, c1081455w) : AnonymousClass565.A02(fbUserSession, anonymousClass565, interfaceC161427h6, c1081455w);
                        try {
                            InterfaceC161427h6 interfaceC161427h62 = ((AbstractC62142rk) c99824lLA01).A02;
                            listenableFutureA01 = interfaceC161427h62 == null ? AnonymousClass565.A01(fbUserSession, anonymousClass565, ((AbstractC62142rk) c99824lLA01).A00, c1081455w) : AnonymousClass565.A02(fbUserSession, anonymousClass565, interfaceC161427h62, c1081455w);
                            GraphQLResult graphQLResult = (GraphQLResult) c1ob.A06(c99824lL2).get();
                            if (((AbstractC1081355v) c1081455w).A00 != 0) {
                                C3HA c3ha = (C3HA) c29931Lm.get();
                                String str2 = ((AbstractC1081355v) c1081455w).A05;
                                listenableFutureA012 = (ListenableFuture) c3ha.A01.remove(str2);
                                listenableFutureA01 = (ListenableFuture) ((C3HA) c29931Lm.get()).A00.remove(str2);
                            }
                            AnonymousClass565.A04(listenableFutureA012);
                            AnonymousClass565.A03(listenableFutureA01);
                            Lock lock = anonymousClass562.A01.A00;
                            lock.lock();
                            anonymousClass562.A00 = true;
                            anonymousClass562.A00();
                            settableFuture.set(graphQLResult);
                            if (((AbstractC1081355v) c1081455w).A02 > 0) {
                                ((C1081555x) c30661Ox.A01.get()).A01(c1081455w, null, "offline_mode_operation_retry_succeeded");
                            }
                            if (anonymousClass562.A00) {
                                lock.unlock();
                                anonymousClass562.A00 = false;
                            }
                            anonymousClass562.A00();
                            readWriteLock.readLock().unlock();
                        } catch (ExecutionException e) {
                            e = e;
                            listenableFuture = listenableFutureA01;
                            r11 = listenableFutureA012;
                            if (fbUserSession == null || !C18N.A1X(C1CO.A08(), 36315829685266739L)) {
                                C1081555x c1081555x = (C1081555x) anonymousClass565.A02.get();
                                if (c1081055s == C1081055s.A01 || !c1081555x.A02(e)) {
                                    z2 = false;
                                } else {
                                    try {
                                        if (((AbstractC1081355v) c1081455w).A00 == 0) {
                                            C3HA c3ha2 = (C3HA) c29931Lm.get();
                                            String str3 = ((AbstractC1081355v) c1081455w).A05;
                                            if (r11 != 0) {
                                                c3ha2.A01.put(str3, r11);
                                            }
                                            if (listenableFuture != null) {
                                                c3ha2.A00.put(str3, listenableFuture);
                                            }
                                        }
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                                try {
                                    throw ((Exception) e.getCause());
                                } catch (Throwable th2) {
                                    th = th2;
                                    boolean z3 = z2;
                                    c1081055s = 0;
                                    if (z3) {
                                        throw th;
                                    }
                                    ListenableFuture listenableFuture2 = r11;
                                    if (((AbstractC1081355v) c1081455w).A00 != 0) {
                                        C3HA c3ha3 = (C3HA) c29931Lm.get();
                                        String str4 = ((AbstractC1081355v) c1081455w).A05;
                                        ListenableFuture listenableFuture3 = (ListenableFuture) c3ha3.A01.remove(str4);
                                        listenableFuture = (ListenableFuture) ((C3HA) c29931Lm.get()).A00.remove(str4);
                                        listenableFuture2 = listenableFuture3;
                                    }
                                    AnonymousClass565.A04(listenableFuture2);
                                    if (c1081055s != 0) {
                                        AnonymousClass565.A03(listenableFuture);
                                        throw th;
                                    }
                                    AnonymousClass565.A04(listenableFuture);
                                    throw th;
                                }
                            }
                            ListenableFuture listenableFuture22 = r11;
                            if (((AbstractC1081355v) c1081455w).A00 != 0) {
                            }
                            AnonymousClass565.A04(listenableFuture22);
                            if (c1081055s != 0) {
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            listenableFuture = listenableFutureA01;
                            r11 = listenableFutureA012;
                            ListenableFuture listenableFuture222 = r11;
                            if (((AbstractC1081355v) c1081455w).A00 != 0) {
                            }
                            AnonymousClass565.A04(listenableFuture222);
                            if (c1081055s != 0) {
                            }
                        }
                    } catch (ExecutionException e2) {
                        e = e2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Exception e3) {
                C1081555x c1081555x2 = (C1081555x) r8.A01.get();
                if (c1081055s == C1081055s.A01 || !c1081555x2.A02(e3)) {
                    r32.A01.A00.lock();
                    r32.A00 = true;
                    r32.A00();
                    C1PC c1pc = r8.A06;
                    if (GraphServicesExceptionMigrationAdapter.isGraphServicesError(e3) && (graphQLErrorFromException = GraphServicesExceptionMigrationAdapter.getGraphQLErrorFromException(e3)) != null) {
                        Uri uri = AbstractC70253Kd.A00;
                        String str5 = graphQLErrorFromException.summary;
                        if (str5 != null && str5.length() != 0 && (str = graphQLErrorFromException.description) != null && str.length() != 0) {
                            C2R7 c2r7 = new C2R7("graphql_block_access_sentry_restriction");
                            c2r7.A0E("pigeon_reserved_keyword_module", "sentry");
                            C84803wu c84803wu3 = (C84803wu) c99824lL.A0N;
                            c2r7.A0E("query_name", c84803wu3.A08);
                            String str6 = c84803wu3.A06;
                            if (str6 == null) {
                                str6 = "";
                            }
                            c2r7.A0E("call_name", str6);
                            c2r7.A0C("code", graphQLErrorFromException.code);
                            c2r7.A0C(AbstractC93724aA.A00(953), graphQLErrorFromException.apiErrorCode);
                            C35291fi c35291fi = (C35291fi) c1pc.A02.get();
                            if (C66292zJ.A00 == null) {
                                synchronized (C66292zJ.class) {
                                    if (C66292zJ.A00 == null) {
                                        C66292zJ.A00 = new C66292zJ(c35291fi);
                                    }
                                }
                            }
                            C66292zJ.A00.A03(c2r7);
                        }
                        if (graphQLErrorFromException.apiErrorCode == 368) {
                            Bundle bundleA0G = C18N.A0G();
                            bundleA0G.putString("BlockAccessRestrictionSummary", graphQLErrorFromException.summary);
                            bundleA0G.putString("BlockAccessRestrictionDescription", graphQLErrorFromException.description);
                            bundleA0G.putSerializable("BlockAccessRestrictionUserInfo", graphQLErrorFromException.sentryBlockUserInfo);
                            bundleA0G.putString("GraphQLOperationName", ((C84803wu) c99824lL.A0N).A08);
                            bundleA0G.putInt("GraphqlErrorCode", graphQLErrorFromException.code);
                            bundleA0G.putBoolean("GraphqlIsSilent", graphQLErrorFromException.isSilent);
                            bundleA0G.putLong("BlockAccessRestrictionHelpCenterId", graphQLErrorFromException.helpCenterId);
                            c1pc.A01.Cur(new Intent().setAction("BlockAccessRestrictionForGraphQLAction").putExtras(bundleA0G));
                        }
                    }
                    z = false;
                } else {
                    try {
                        anonymousClass562A00.A00();
                        r8.A05.A02(fbUserSessionA02, anonymousClass562A00, c1081455wA02.A02());
                        if (c1081055s instanceof C1081155t) {
                            settableFuture.set((GraphQLResult) ((C1081155t) c1081055s).A00);
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        if (!z) {
                            if (r3.A00) {
                            }
                            r3.A00();
                        }
                        readWriteLock.readLock().unlock();
                        throw th;
                    }
                }
                C682339c c682339c = new C682339c(e3);
                c682339c.stashedUntilOnline = z;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                throw c682339c;
            }
        } catch (Throwable th6) {
            th = th6;
            if (r3.A00) {
                r3.A01.A00.unlock();
                r3.A00 = false;
            }
            r3.A00();
            readWriteLock.readLock().unlock();
            throw th;
        }
    }
}
