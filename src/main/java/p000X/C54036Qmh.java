package p000X;

import android.content.Context;
import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import redex.C$StoreFenceHelper;

/* renamed from: X.Qmh, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54036Qmh {
    public int A00;
    public int A01;
    public Context A02;
    public Handler A03;
    public C1Ae A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public C273418w A0C;
    public C273418w A0D;
    public C273418w A0E;
    public C273418w A0F;
    public C273418w A0G;
    public QF9 A0H;
    public ListenableFuture A0I;
    public Boolean A0J;
    public Boolean A0K;
    public Boolean A0L;
    public Boolean A0M;
    public Boolean A0N;
    public Boolean A0O;
    public Boolean A0P;
    public Boolean A0Q;
    public Boolean A0R;
    public Runnable A0S;
    public String A0T;
    public String A0U;
    public HashMap A0V;
    public boolean A0W;
    public long A0X;
    public long A0Y;
    public volatile C6J2 A0Z;
    public volatile String A0a;
    public volatile boolean A0b;
    public static final String A0e = AbstractC10760Rg.A0Z("LiveStatusPoller", "_poll_leak");
    public static final String A0d = AbstractC10760Rg.A0Z("LiveStatusPoller", "_over_polling");
    public static final String A0c = AbstractC10760Rg.A0Z("LiveStatusPoller", "_bg_thread_updating_ui");
    public static final String A0f = AbstractC10760Rg.A0Z("LiveStatusPoller", "_schedule_leak");

    public static final void A00(FbUserSession fbUserSession, C54036Qmh c54036Qmh) {
        A01(fbUserSession, c54036Qmh);
        c54036Qmh.A0T = "polling";
        c54036Qmh.A0X = C273418w.A00(c54036Qmh.A08) - c54036Qmh.A0Y;
        c54036Qmh.A0Y = C273418w.A00(c54036Qmh.A08);
        A04(c54036Qmh);
        N2B n2b = (N2B) C273418w.A0D(c54036Qmh.A0G);
        String str = c54036Qmh.A0a;
        if (str == null) {
            str = "";
        }
        n2b.A01(C0RG.A00, str, "Live status polling started", new Object[0]);
        Boolean boolA0b = c54036Qmh.A0M;
        if (boolA0b == null) {
            boolA0b = C18P.A0b(C1CO.A08(), 36311298492926960L);
            c54036Qmh.A0M = boolA0b;
        }
        C24750yX.A0K(boolA0b, "null cannot be cast to non-null type kotlin.Boolean");
        if (boolA0b.booleanValue()) {
            ((C4C8) C273418w.A0D(c54036Qmh.A0D)).Chn(new RTI(fbUserSession, fbUserSession, c54036Qmh));
            return;
        }
        String str2 = c54036Qmh.A0a;
        if (str2 == null || str2.length() == 0) {
            return;
        }
        C64352vo c64352vo = new C64352vo(17);
        c64352vo.A08(TraceFieldType.VideoId, str2);
        c64352vo.A0B("enable_read_only_viewer_count", AbstractC50864Ofz.A1X(c54036Qmh.A0b ? 1 : 0));
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        C84793wt c84793wtA00 = C84793wt.A00(c64352vo);
        AbstractC93754aD.A1B(c84793wtA00, false);
        c84793wtA00.A00 = null;
        C85303yD c85303yDA03 = c1obA02.A03(c84793wtA00);
        ((C5LB) C273418w.A0D(c54036Qmh.A0E)).A04(new C51732Oza(fbUserSession, c54036Qmh), c85303yDA03, AbstractC10760Rg.A0Z("liveStatusPoller", c54036Qmh.A0a));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(FbUserSession fbUserSession, C54036Qmh c54036Qmh) {
        boolean z;
        RunnableC54723RKg runnableC54723RKg;
        String str = c54036Qmh.A0a;
        if (str == null || str.length() == 0) {
            return;
        }
        if (c54036Qmh.A0b) {
            z = c54036Qmh.A0Z != C6J2.LIVE;
        }
        Handler handler = c54036Qmh.A03;
        C0NH c0nhA06 = C273418w.A06(c54036Qmh.A0B);
        C24750yX.A0G(c0nhA06, 3);
        if (z) {
            C24750yX.A0G(fbUserSession, 4);
            RunnableC54724RKh runnableC54724RKh = new RunnableC54724RKh();
            runnableC54724RKh.A01 = c0nhA06;
            runnableC54724RKh.A00 = fbUserSession;
            runnableC54724RKh.A02 = AbstractC93734aB.A1C(c54036Qmh);
            runnableC54723RKg = runnableC54724RKh;
        } else {
            C24750yX.A0G(fbUserSession, 4);
            RunnableC54723RKg runnableC54723RKg2 = new RunnableC54723RKg();
            runnableC54723RKg2.A01 = c0nhA06;
            runnableC54723RKg2.A00 = fbUserSession;
            runnableC54723RKg2.A02 = AbstractC93734aB.A1C(c54036Qmh);
            runnableC54723RKg = runnableC54723RKg2;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        handler.postDelayed(runnableC54723RKg, 3000L);
    }

    public static final void A02(FbUserSession fbUserSession, C54036Qmh c54036Qmh) {
        String str = c54036Qmh.A0a;
        if (str == null || str.length() == 0) {
            return;
        }
        if (((C95214d3) C273418w.A0D(c54036Qmh.A0C)).A0F(AbstractC10760Rg.A0Z("liveStatusPoller", c54036Qmh.A0a))) {
            C18960nH.A0O("LiveStatusPoller", "Live query for live video broadcast status (videoId=%s) already started", str);
            return;
        }
        GraphQlQueryParamSet graphQlQueryParamSet = new GraphQlQueryParamSet();
        graphQlQueryParamSet.A06(TraceFieldType.VideoId, str);
        graphQlQueryParamSet.A04("enable_read_only_viewer_count", Boolean.valueOf(c54036Qmh.A0b));
        C84783ws c84783ws = new C84783ws(C30685EaK.class, null, "FetchVideoBroadcastLiveQuery", null, "fbandroid", null, -2119031016, 0, 932769695L, 932769695L, false, true);
        c84783ws.A00 = graphQlQueryParamSet;
        C84793wt c84793wtA00 = C84793wt.A00(c84783ws);
        C24750yX.A0F(c84793wtA00);
        C51733Ozb c51733Ozb = new C51733Ozb(fbUserSession, c54036Qmh);
        ((C95214d3) C273418w.A0D(c54036Qmh.A0C)).A09(fbUserSession, new C49374Nmy((Object) c51733Ozb, 12), new C44962LEl((Object) c51733Ozb, 7), c84793wtA00, AbstractC10760Rg.A0Z("liveStatusPoller", c54036Qmh.A0a), C273418w.A0E(c54036Qmh.A0F));
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00e1 A[Catch: all -> 0x010d, TryCatch #0 {all -> 0x010d, blocks: (B:3:0x0008, B:5:0x000c, B:6:0x001b, B:8:0x0026, B:11:0x0030, B:13:0x0043, B:14:0x0049, B:16:0x004f, B:18:0x0053, B:19:0x0065, B:21:0x006e, B:22:0x0076, B:43:0x00e6, B:45:0x00f2, B:46:0x00f6, B:23:0x007d, B:25:0x0081, B:26:0x0093, B:28:0x009c, B:30:0x00a3, B:31:0x00b2, B:33:0x00bb, B:34:0x00bd, B:35:0x00c2, B:37:0x00c6, B:38:0x00d5, B:40:0x00de, B:41:0x00e1, B:47:0x00ff), top: B:55:0x0008 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A03(FbUserSession fbUserSession, C54036Qmh c54036Qmh, String str) {
        int i;
        C273418w c273418w;
        ExecutorService executorServiceA18;
        C02M.A05("LiveStatusPoller.startPollingInner", 2091882178);
        try {
            Boolean boolA0b = c54036Qmh.A0J;
            if (boolA0b == null) {
                boolA0b = C18P.A0b(C1CO.A08(), 36311298493123570L);
                c54036Qmh.A0J = boolA0b;
            }
            C24750yX.A0K(boolA0b, "null cannot be cast to non-null type kotlin.Boolean");
            if (boolA0b.booleanValue() && C24750yX.areEqual(c54036Qmh.A0a, str)) {
                i = 683275640;
            } else {
                c54036Qmh.A0a = str;
                c54036Qmh.A03.removeCallbacksAndMessages(null);
                c54036Qmh.A00 = -1;
                c54036Qmh.A0Z = C6J2.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
                Boolean boolA0g = c54036Qmh.A0Q;
                if (boolA0g == null) {
                    boolA0g = C18N.A0g();
                    c54036Qmh.A0Q = boolA0g;
                }
                if (boolA0g.booleanValue()) {
                    Boolean boolA0b2 = c54036Qmh.A0P;
                    if (boolA0b2 == null) {
                        C1BN.A0A();
                        boolA0b2 = C18P.A0b(C1CO.A08(), 36311298493516791L);
                        c54036Qmh.A0P = boolA0b2;
                    }
                    C24750yX.A0K(boolA0b2, "null cannot be cast to non-null type kotlin.Boolean");
                    if (boolA0b2.booleanValue()) {
                        executorServiceA18 = (C28371Dz) C273418w.A0D(c54036Qmh.A07);
                    } else {
                        Boolean boolA0b3 = c54036Qmh.A0O;
                        if (boolA0b3 == null) {
                            C1BN.A0A();
                            boolA0b3 = C18P.A0b(C1CO.A08(), 36311298493451254L);
                            c54036Qmh.A0O = boolA0b3;
                        }
                        C24750yX.A0K(boolA0b3, "null cannot be cast to non-null type kotlin.Boolean");
                        if (!boolA0b3.booleanValue()) {
                            C1BN.A0A();
                            Boolean boolA0b4 = c54036Qmh.A0K;
                            if (boolA0b4 == null) {
                                boolA0b4 = C18P.A0b(C1CO.A08(), 36311298493189107L);
                                c54036Qmh.A0K = boolA0b4;
                            }
                            C24750yX.A0K(boolA0b4, "null cannot be cast to non-null type kotlin.Boolean");
                            if (boolA0b4.booleanValue()) {
                                c273418w = c54036Qmh.A0F;
                            } else {
                                Boolean boolA0b5 = c54036Qmh.A0N;
                                if (boolA0b5 == null) {
                                    boolA0b5 = C18P.A0b(C1CO.A08(), 36311298493385717L);
                                    c54036Qmh.A0N = boolA0b5;
                                }
                                C24750yX.A0K(boolA0b5, "null cannot be cast to non-null type kotlin.Boolean");
                                c273418w = boolA0b5.booleanValue() ? c54036Qmh.A06 : c54036Qmh.A0A;
                            }
                            executorServiceA18 = ECH.A18(c273418w);
                        }
                    }
                    if (executorServiceA18 == ECH.A18(c54036Qmh.A0F) && C273418w.A07(c54036Qmh.A05).A0A()) {
                        A02(fbUserSession, c54036Qmh);
                    } else {
                        executorServiceA18.execute(new RQW(fbUserSession, c54036Qmh));
                    }
                } else {
                    A00(fbUserSession, c54036Qmh);
                }
                i = -223335316;
            }
            C02M.A00(i);
        } catch (Throwable th) {
            C02M.A00(-455337583);
            throw th;
        }
    }

    public static final void A04(C54036Qmh c54036Qmh) {
        if (C273418w.A0B(((NFR) C273418w.A0D(c54036Qmh.A09)).A05).Ac7(AbstractC29191Ia.A0L, false)) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append(c54036Qmh.A00);
            sbA0k.append(" viewers");
            sbA0k.append("\nreadOnly: ");
            sbA0k.append(c54036Qmh.A0b);
            sbA0k.append("\ndurationBetweenLastPolls: ");
            sbA0k.append(c54036Qmh.A0X / 1000.0f);
            sbA0k.append(" sec");
            sbA0k.append("\nstatus: ");
            sbA0k.append(c54036Qmh.A0T);
            ((NFR) C273418w.A0D(c54036Qmh.A09)).A00("LiveStatusPoller", sbA0k, c54036Qmh.A0a);
        }
    }

    public final void A05() {
        synchronized (this) {
            ListenableFuture listenableFuture = this.A0I;
            if (listenableFuture != null && !listenableFuture.isDone()) {
                ListenableFuture listenableFuture2 = this.A0I;
                if (listenableFuture2 != null) {
                    listenableFuture2.cancel(false);
                }
                this.A0I = null;
            }
        }
        ((C5LB) C273418w.A0D(this.A0E)).A06(AbstractC10760Rg.A0Z("liveStatusPoller", this.A0a));
        ((C4C8) C273418w.A0D(this.A0D)).CoP();
        this.A03.removeCallbacksAndMessages(null);
        if (this.A0S != null) {
            C273418w.A07(this.A05).A05(this.A0S);
            this.A0S = null;
        }
        Boolean bool = this.A0Q;
        if (bool == null) {
            bool = false;
            this.A0Q = bool;
        }
        if (bool.booleanValue()) {
            ((C95214d3) C273418w.A0D(this.A0C)).A0C();
        }
        this.A0Z = C6J2.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
        this.A0b = true;
        C1BN.A0A();
        Boolean boolA0b = this.A0J;
        if (boolA0b == null) {
            boolA0b = C18P.A0b(C1CO.A08(), 36311298493123570L);
            this.A0J = boolA0b;
        }
        C24750yX.A0K(boolA0b, "null cannot be cast to non-null type kotlin.Boolean");
        if (boolA0b.booleanValue()) {
            this.A0a = null;
        }
    }
}
