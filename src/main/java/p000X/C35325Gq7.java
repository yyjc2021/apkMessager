package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gq7 */
/* loaded from: classes7.dex */
public final class C35325Gq7 implements InterfaceC36393HQs, InterfaceC36275HMb {
    public int A00;
    public FbUserSession A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public C0M4 A08;
    public G9E A09;
    public DataSourceIdentifier A0A;
    public C2B8 A0B;
    public GK7 A0C;
    public C30239EEm A0D;
    public C35326Gq8 A0E;
    public String A0F;
    public String A0G;
    public String A0H;
    public List A0I;
    public ScheduledFuture A0J;

    /* JADX WARN: Code restructure failed: missing block: B:296:0x009d, code lost:
    
        if (p000X.C18N.A1X(p000X.AbstractC93734aB.A0o(r35.A01, 0), 72342084082802909L) != false) goto L281;
     */
    /* JADX WARN: Removed duplicated region for block: B:357:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:415:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:446:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:482:0x042a A[Catch: all -> 0x04b9, TryCatch #0 {, blocks: (B:300:0x00a5, B:302:0x00ac, B:303:0x00b3, B:305:0x00b9, B:306:0x00bd, B:308:0x00bf, B:310:0x00cb, B:311:0x00d0, B:313:0x00de, B:315:0x00e2, B:317:0x00e8, B:319:0x00ee, B:321:0x00f8, B:326:0x0103, B:327:0x0107, B:329:0x010d, B:332:0x0118, B:334:0x0126, B:335:0x0128, B:341:0x0151, B:343:0x015f, B:345:0x0167, B:347:0x016f, B:349:0x0177, B:351:0x017f, B:353:0x0199, B:355:0x01a1, B:358:0x01ad, B:367:0x01de, B:373:0x01fe, B:375:0x0204, B:385:0x021c, B:387:0x0222, B:391:0x0230, B:397:0x023f, B:399:0x0245, B:402:0x024f, B:407:0x025e, B:416:0x0277, B:418:0x027d, B:423:0x028b, B:428:0x029f, B:431:0x02ab, B:435:0x02b6, B:437:0x02c3, B:442:0x02d0, B:444:0x02d8, B:447:0x02e2, B:449:0x02eb, B:453:0x02f3, B:454:0x031c, B:456:0x0371, B:457:0x0382, B:459:0x0386, B:461:0x038c, B:462:0x0393, B:463:0x039a, B:465:0x03a9, B:466:0x03b6, B:468:0x03f2, B:470:0x03fa, B:472:0x03fe, B:474:0x0402, B:476:0x0406, B:488:0x044f, B:490:0x0453, B:492:0x0457, B:494:0x045b, B:496:0x045f, B:498:0x0463, B:500:0x0467, B:502:0x046b, B:506:0x0473, B:508:0x0477, B:510:0x047b, B:515:0x0491, B:483:0x042c, B:484:0x0449, B:512:0x047f, B:480:0x041b, B:482:0x042a, B:478:0x040a, B:516:0x0494, B:518:0x04a3, B:425:0x0293, B:413:0x026d, B:361:0x01ba, B:363:0x01c2, B:366:0x01cc, B:340:0x0135, B:338:0x012d, B:331:0x0112), top: B:525:0x00a5 }] */
    /* JADX WARN: Removed duplicated region for block: B:486:0x044b  */
    @Override // p000X.InterfaceC36393HQs
    /* renamed from: A00 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public EMV D02(final G65 g65, String str) {
        int iA00;
        C31768EsK c31768EsK;
        boolean z;
        boolean zA1X;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        C0M4 c0m4;
        String str2;
        EMV emvA0T;
        G8Y g8y;
        if (g65 != null && (g8y = g65.A01) != null && g8y.A00(str)) {
            return ECI.A0U();
        }
        C35326Gq8 c35326Gq8 = this.A0E;
        if (c35326Gq8 != null && g65 != null) {
            int i = g65.A00;
            if (i == AbstractC33070FjS.A00(C0RG.A04)) {
                this.A05.get();
                if (!C18N.A1X(AbstractC93734aB.A0o(this.A01, 0), 72342084081688783L)) {
                }
                return c35326Gq8.D02(g65, str);
            }
            if (i == AbstractC33070FjS.A00(C0RG.A09)) {
                this.A05.get();
                if (!C18N.A1X(AbstractC93734aB.A0o(this.A01, 0), 72342084082606299L)) {
                }
                return c35326Gq8.D02(g65, str);
            }
            if (i == AbstractC33070FjS.A00(C0RG.A08)) {
                this.A05.get();
                if (!C18N.A1X(AbstractC93734aB.A0o(this.A01, 0), 72342084082737372L)) {
                }
                return c35326Gq8.D02(g65, str);
            }
            if (i == AbstractC33070FjS.A00(C0RG.A06)) {
                this.A05.get();
            }
        }
        FbUserSession fbUserSession = this.A01;
        synchronized (this) {
            ScheduledFuture scheduledFuture = this.A0J;
            boolean z8 = false;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
                this.A0J = null;
            }
            if (AbstractC29281Ij.A09(str) || "DOUBLE_SERVER_QUERY_SECONDARY".equals(this.A0C.A01)) {
                emvA0T = ECI.A0T();
            } else {
                C5TV c5tv = (C5TV) this.A07.get();
                if (!c5tv.A0Q() || (str2 = c5tv.A03) == null || str.equals(str2)) {
                    final String strA00 = C5Q9.A00(str.trim());
                    String str3 = g65 != null ? g65.A04 : "";
                    List list = g65 != null ? g65.A08 : null;
                    this.A0F = strA00;
                    if (g65 == null || (iA00 = g65.A00) == -1) {
                        iA00 = this.A0B.A00();
                    }
                    this.A00 = iA00;
                    C2B8 c2b8 = this.A0B;
                    String strA002 = c2b8._loggingName.contains("omnipicker") ? c2b8._loggingName : AbstractC34258GFc.A00(iA00);
                    String str4 = this.A0G;
                    if (str4 == null) {
                        c31768EsK = null;
                    } else {
                        int length = strA00.length();
                        DataSourceIdentifier dataSourceIdentifier = this.A0A;
                        Preconditions.checkNotNull(dataSourceIdentifier);
                        c31768EsK = new C31768EsK(dataSourceIdentifier, str4, str3, strA002, AnonymousClass001.A0t(), length, 0, false);
                    }
                    C0M4 c0m42 = this.A05;
                    if (!ECF.A0u(c0m42).A06() || iA00 == AbstractC33070FjS.A00(C0RG.A07) || iA00 == AbstractC33070FjS.A00(C0RG.A09) || iA00 == AbstractC33070FjS.A00(C0RG.A06) || iA00 == AbstractC33070FjS.A00(C0RG.A0D)) {
                        z = false;
                    } else {
                        C41321rL c41321rLA0u = ECF.A0u(c0m42);
                        C24750yX.A0G(fbUserSession, 0);
                        if (C18N.A1X(C273418w.A09(c41321rLA0u.A05), 36323779667841684L) || !c2b8.equals(C2B8.A03)) {
                            z = true;
                            if (iA00 == AbstractC33070FjS.A00(C0RG.A0A)) {
                            }
                        }
                    }
                    C0M4 c0m43 = this.A02;
                    c0m43.get();
                    if (!GJT.A00(fbUserSession)) {
                        zA1X = false;
                    } else if (iA00 == C2B8.A0e.A00() || iA00 == AbstractC33070FjS.A00(C0RG.A04)) {
                        c0m43.get();
                        zA1X = C18N.A1X(C1CO.A0B(fbUserSession, 0), 36325123994179713L);
                    } else {
                        zA1X = true;
                    }
                    boolean zA0D = ECF.A0u(c0m42).A0D(fbUserSession);
                    String str5 = this.A0G;
                    boolean zA0p = false;
                    C2B8 c2b82 = C2B8.A0S;
                    boolean zEquals = c2b8.equals(C2B8.A03);
                    if (zEquals || iA00 == 5 || iA00 == 11 || iA00 == c2b82.A00()) {
                        z2 = true;
                    } else {
                        z2 = false;
                        if (iA00 == C2B8.A0e.A00()) {
                        }
                    }
                    if (zEquals || ((iA00 == 5 || iA00 == 11) && !zA1X)) {
                        z3 = true;
                    } else if (iA00 != c2b82.A00()) {
                        z3 = false;
                        if (iA00 == C2B8.A0e.A00()) {
                        }
                    }
                    boolean z9 = zEquals || (!c2b8.equals(C2B8.A0H) && (iA00 == 5 || iA00 == 11)) || iA00 == c2b82.A00() || ((iA00 == C2B8.A0e.A00() && !zA0D) || (iA00 == C2B8.A0a.A00() && zA0D));
                    boolean zEquals2 = c2b8.equals(C2B8.A0H);
                    if (zEquals2 || (iA00 != 5 && iA00 != 11)) {
                        z4 = iA00 == c2b82.A00();
                    }
                    int iA002 = c2b82.A00();
                    if (iA00 != iA002) {
                        z5 = iA00 == C2B8.A0d.A00();
                    }
                    if (zEquals || iA00 == iA002 || iA00 == C2B8.A0Y.A00()) {
                        z6 = ECF.A0u(c0m42).A07() ? false : true;
                    }
                    boolean z10 = !ECF.A0u(c0m42).A07() && (iA00 == iA002 || iA00 == C2B8.A0Y.A00());
                    boolean z11 = false;
                    if (!ECF.A0u(this.A05).A07() && (iA00 == C2B8.A0Y.A00() || iA00 == iA002)) {
                        z11 = true;
                    }
                    C2B8 c2b83 = C2B8.A0b;
                    if (iA00 != c2b83.A00()) {
                        z7 = iA00 == C2B8.A0c.A00();
                    }
                    c0m42.get();
                    boolean zA00 = AbstractC33311FnR.A00(c2b8);
                    if (!zEquals2) {
                        c0m42.get();
                        if (zA00) {
                            z8 = true;
                        }
                    }
                    if (iA00 == iA002) {
                        zA0p = C41321rL.A00(ECF.A0u(c0m42)).A0p();
                        C41321rL c41321rLA0u2 = ECF.A0u(c0m42);
                        C24750yX.A0G(fbUserSession, 0);
                        C41321rL.A00(c41321rLA0u2);
                        ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36321052377498782L);
                    }
                    C32831Fcy c32831Fcy = new C32831Fcy();
                    c32831Fcy.A02 = strA00;
                    c32831Fcy.A03 = str5;
                    c32831Fcy.A01 = c2b8;
                    c32831Fcy.A00 = iA00;
                    c32831Fcy.A06 = z;
                    c32831Fcy.A0G = zA0p;
                    c32831Fcy.A0B = z2;
                    c32831Fcy.A0H = z3;
                    c32831Fcy.A0D = z9;
                    c32831Fcy.A0I = z4;
                    c32831Fcy.A09 = z6;
                    c32831Fcy.A0F = z10;
                    c32831Fcy.A0A = z11;
                    c32831Fcy.A0E = z5;
                    c32831Fcy.A04 = null;
                    c32831Fcy.A0J = z7;
                    c32831Fcy.A08 = zA00;
                    c32831Fcy.A07 = z8;
                    c32831Fcy.A0C = zA1X;
                    c32831Fcy.A05 = list;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C30233EEf c30233EEf = (C30233EEf) this.A06.get();
                    boolean z12 = c32831Fcy.A0G;
                    if (c30233EEf.A09 == strA00.hashCode()) {
                        C273418w.A0C(c30233EEf.A02).markerAnnotate(C30233EEf.A00(c30233EEf), c30233EEf.A09, "has_meta_ai", z12);
                    }
                    G9E g9e = this.A09;
                    if (g9e != null) {
                        if (!AbstractC34258GFc.A01(iA00)) {
                            g9e.A00(c31768EsK, "search started");
                        }
                        g9e.A00(c31768EsK, "issue query server start");
                    }
                    long millis = TimeUnit.SECONDS.toMillis(C18N.A1X(ECI.A0b(c0m42), 36324393848755743L) ? C18N.A0B(ECI.A0b(c0m42), 36605868825386811L) : C18N.A1X(ECI.A0b(c0m42), 36324149036471560L) ? C18N.A0B(ECI.A0b(c0m42), 36605624013496032L) : 30L);
                    final C31768EsK c31768EsK2 = c31768EsK;
                    final int i2 = iA00;
                    Runnable runnable = new Runnable() { // from class: X.HEz
                        public static final String __redex_internal_original_name = "ServerBlendedSearchItemDataSource$$ExternalSyntheticLambda0";

                        @Override // java.lang.Runnable
                        public final void run() {
                            C35325Gq7 c35325Gq7 = this;
                            String str6 = strA00;
                            int i3 = i2;
                            C31768EsK c31768EsK3 = c31768EsK2;
                            G65 g652 = g65;
                            ((C30233EEf) c35325Gq7.A06.get()).A08(str6, C0RG.A00);
                            if (c35325Gq7.A0F.equals(str6) && c35325Gq7.A00 == i3) {
                                G9E g9e2 = c35325Gq7.A09;
                                if (g9e2 != null) {
                                    g9e2.A00(c31768EsK3, "issue server query timeout");
                                }
                                c35325Gq7.A0D.BzG(ECG.A0Z(ImmutableList.copyOf((Collection) c35325Gq7.A0I)), c35325Gq7, g652, str6);
                            }
                        }
                    };
                    ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) C272118f.A01(16431);
                    TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                    C35301Gpj c35301Gpj = new C35301Gpj(fbUserSession, c31768EsK2, g65, this, strA00, scheduledExecutorService.schedule(runnable, millis, timeUnit), iA00);
                    C2B8 c2b84 = this.A0B;
                    C24750yX.A0G(c2b84, 0);
                    if (C2B8.A0K == c2b84 || C2B8.A0L.equals(c2b84) || C2B8.A0O == c2b84 || C2B8.A0M == c2b84 || C2B8.A0P == c2b84 || C2B8.A0N == c2b84) {
                        C0M4 c0m44 = this.A05;
                        if (C18N.A1X(ECI.A0b(c0m44), 36324393848886817L)) {
                            c0m4 = !C18N.A1X(ECI.A0b(c0m44), 36324393848362522L) ? this.A08 : this.A04;
                        } else {
                            if (c2b82 == c2b84 || C2B8.A0W == c2b84 || C2B8.A0X == c2b84 || C2B8.A0U == c2b84 || C2B8.A0V == c2b84 || C2B8.A0T == c2b84 || C2B8.A0Y == c2b84 || C2B8.A0e == c2b84 || C2B8.A0d == c2b84 || c2b83 == c2b84 || C2B8.A0c == c2b84 || C2B8.A0f == c2b84 || C2B8.A0a == c2b84) {
                                c0m44 = this.A05;
                                if (C18N.A1X(ECI.A0b(c0m44), 36324393848821280L)) {
                                    if (!C18N.A1X(ECI.A0b(c0m44), 36324393848362522L)) {
                                    }
                                }
                            }
                        }
                    }
                    this.A0J = ((ScheduledExecutorService) c0m4.get()).schedule(new CallableC43219Kb1(c35301Gpj, this, c31768EsK2, g65, c32831Fcy, strA00, 1), 0L, timeUnit);
                    return EMV.A05;
                }
                emvA0T = ECI.A0T();
            }
            return emvA0T;
        }
    }

    @Override // p000X.InterfaceC36393HQs
    public void A5S(HNX hnx) {
        this.A0D.A00(hnx);
        C35326Gq8 c35326Gq8 = this.A0E;
        if (c35326Gq8 != null) {
            c35326Gq8.A5S(hnx);
        }
    }

    @Override // p000X.InterfaceC36393HQs
    public DataSourceIdentifier Aie() {
        return this.A0A;
    }

    @Override // p000X.InterfaceC36393HQs
    public void CoM(HNX hnx) {
        this.A0D.A01(hnx);
        C35326Gq8 c35326Gq8 = this.A0E;
        if (c35326Gq8 != null) {
            c35326Gq8.CoM(hnx);
        }
    }

    @Override // p000X.InterfaceC36275HMb
    public void D4X(String str) {
        if (AbstractC29281Ij.A0B(str, this.A0G)) {
            return;
        }
        this.A0G = str;
        C35326Gq8 c35326Gq8 = this.A0E;
        if (c35326Gq8 != null) {
            c35326Gq8.A0B = str;
        }
    }

    @Override // p000X.InterfaceC36393HQs
    public String getFriendlyName() {
        return this.A0H;
    }

    public String toString() {
        return this.A0H;
    }
}
