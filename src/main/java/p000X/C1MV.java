package p000X;

import android.content.Context;
import android.os.HandlerThread;
import com.facebook.analytics.NewAnalyticsSamplingPolicyConfig;
import com.facebook.analytics2.logger.interfaces.DefaultFalcoAcsProvider;
import com.facebook.analytics2.logger.interfaces.DefaultHandlerThreadFactory;
import com.facebook.analytics2.uploader.fbhttp.FbHttpUploader;
import com.facebook.flexiblesampling.SamplingPolicyConfig;
import com.facebook.flexiblesampling.SamplingResult;
import com.facebook.orca.R;
import java.util.concurrent.TimeUnit;

/* renamed from: X.1MV */
/* loaded from: classes2.dex */
public final class C1MV {
    public static final C1MW A0R;
    public static final C1MW A0S;
    public static final C1MW A0T;
    public static final C1MW A0U;
    public InterfaceC874445d A00;
    public InterfaceC89374Eu A01;
    public C4J7 A02;
    public InterfaceC79933nT A03;
    public C29871Ld A04;
    public C1MP A05;
    public C29901Li A06;
    public final InterfaceC09790Ms A07;
    public final C28431Er A08;
    public final C1MK A09;
    public final InterfaceC88444Ad A0A;
    public final C63082tI A0B;
    public final C30071Mb A0C;
    public final C30221Mr A0D;
    public final C4L1 A0E;
    public final InterfaceC881148p A0F;
    public final InterfaceC878347d A0G;
    public final C1LI A0H;
    public final C29921Ll A0I;
    public final C47l A0J;
    public final InterfaceC76433fJ A0K;
    public final AnonymousClass067 A0L;
    public final InterfaceC874745g A0M;
    public final C48X A0N;
    public final InterfaceC12750aj A0O;
    public final InterfaceC09680Lz A0P;
    public final Context A0Q;

    static {
        TimeUnit timeUnit = TimeUnit.MINUTES;
        A0U = new C1MW(timeUnit.toMillis(15L), timeUnit.toMillis(45L), 0L, timeUnit.toMillis(30L));
        A0T = new C1MW(0L, 0L, 0L, 0L);
        A0S = new C1MW(timeUnit.toMillis(15L), timeUnit.toMillis(45L), 0L, timeUnit.toMillis(30L));
        A0R = new C1MW(0L, 0L, 0L, 0L);
    }

    public C1MV(Context context, InterfaceC09790Ms interfaceC09790Ms, C28431Er c28431Er, C77963jl c77963jl, C77963jl c77963jl2, C1MK c1mk, C1MK c1mk2, InterfaceC88444Ad interfaceC88444Ad, InterfaceC80933pM interfaceC80933pM, InterfaceC874445d interfaceC874445d, InterfaceC89374Eu interfaceC89374Eu, C4L1 c4l1, AnonymousClass471 anonymousClass471, AnonymousClass471 anonymousClass4712, InterfaceC881148p interfaceC881148p, InterfaceC878847n interfaceC878847n, InterfaceC89474Fi interfaceC89474Fi, InterfaceC89474Fi interfaceC89474Fi2, InterfaceC878347d interfaceC878347d, C4J7 c4j7, InterfaceC90324Jj interfaceC90324Jj, InterfaceC90324Jj interfaceC90324Jj2, C29871Ld c29871Ld, C1MP c1mp, C77973jm c77973jm, C29901Li c29901Li, C1LM c1lm, C1LI c1li, C29921Ll c29921Ll, C47l c47l, InterfaceC76433fJ interfaceC76433fJ, InterfaceC09680Lz interfaceC09680Lz, InterfaceC874745g interfaceC874745g, C48X c48x, Class cls, Class cls2, Class cls3, Class cls4, Class cls5, InterfaceC12750aj interfaceC12750aj) {
        InterfaceC80933pM c1pr = interfaceC80933pM;
        InterfaceC89374Eu interfaceC89374Eu2 = interfaceC89374Eu;
        InterfaceC09790Ms interfaceC09790Ms2 = interfaceC09790Ms;
        C4J7 c4j72 = c4j7;
        InterfaceC88444Ad c70733Nf = interfaceC88444Ad;
        Class cls6 = cls3;
        Class cls7 = cls;
        C1MK c30061Ma = c1mk;
        C1MX.A01 = this;
        C1MX c1mx = C1MX.A02;
        if (c1mx == null) {
            c1mx = new C1MX();
            C1MX.A02 = c1mx;
        }
        this.A0B = c1mx;
        this.A07 = interfaceC09790Ms == null ? new AnonymousClass065(6) : interfaceC09790Ms2;
        this.A0F = interfaceC881148p;
        AnonymousClass066.A00(interfaceC09680Lz);
        this.A0P = interfaceC09680Lz;
        this.A08 = c28431Er;
        AnonymousClass067 anonymousClass067A00 = AnonymousClass067.A00();
        this.A0L = anonymousClass067A00;
        this.A0G = interfaceC878347d;
        AnonymousClass066.A00(c4l1);
        this.A0E = c4l1;
        this.A04 = c29871Ld;
        this.A06 = c29901Li;
        this.A05 = c1mp;
        this.A01 = interfaceC89374Eu == null ? new C1K4() : interfaceC89374Eu2;
        this.A02 = c4j7 == null ? new C70773Nk() : c4j72;
        this.A03 = new C1MY();
        this.A00 = interfaceC874445d;
        AnonymousClass066.A00(context);
        this.A0Q = context;
        this.A0J = c47l;
        AnonymousClass066.A00(c1li);
        this.A0H = c1li;
        this.A0M = interfaceC874745g;
        this.A0N = c48x;
        c1pr = interfaceC80933pM == null ? new C1PR() : c1pr;
        C1MS c1msA00 = C1MS.A00(c4l1, c47l.ALo());
        this.A0I = c29921Ll;
        this.A0K = interfaceC76433fJ;
        c70733Nf = interfaceC88444Ad == null ? new C70733Nf() : c70733Nf;
        this.A0A = c70733Nf;
        this.A0O = interfaceC12750aj;
        if (c1mk == null) {
            Class cls8 = cls3 == null ? DefaultHandlerThreadFactory.class : cls6;
            AnonymousClass066.A00(c1li);
            C1MZ c1mz = new C1MZ(c1pr, c1li, anonymousClass067A00, interfaceC874745g, c48x);
            C4J7 c4j73 = this.A02;
            boolean zDK5 = c47l.DK5();
            c30061Ma = new C1MK(context, c77963jl, c77963jl2, c1mk2, c70733Nf, c1msA00, anonymousClass4712, anonymousClass471, interfaceC881148p, interfaceC878847n, c1mz, interfaceC89474Fi2, interfaceC89474Fi, c4j73, interfaceC90324Jj2, interfaceC90324Jj, c77973jm, anonymousClass067A00, interfaceC09680Lz, FbHttpUploader.class, cls4, null, cls8, cls5, cls2, cls == null ? DefaultFalcoAcsProvider.class : cls7, interfaceC12750aj, c47l.Bj2(), c47l.BSf(), zDK5, c47l.BlZ(), c47l.AOQ(), c47l.DJz(), c47l.AQC()) { // from class: X.1Ma
                public C1UG A00;
                public C4eM A01;
                public C4eM A02;
                public C95014ca A03;
                public final int A04;
                public final long A05;
                public final Context A06;
                public final C77963jl A07;
                public final InterfaceC88444Ad A08;
                public final C1MS A09;
                public final AnonymousClass471 A0A;
                public final InterfaceC881148p A0B;
                public final InterfaceC878847n A0C;
                public final C1MZ A0D;
                public final InterfaceC89474Fi A0E;
                public final InterfaceC90324Jj A0F;
                public final AnonymousClass067 A0G;
                public final Class A0H;
                public final boolean A0I;
                public final boolean A0J;
                public final C77963jl A0K;
                public final C1MK A0L;
                public final AnonymousClass471 A0M;
                public final InterfaceC89474Fi A0N;
                public final C4J7 A0O;
                public final InterfaceC90324Jj A0P;
                public final C77973jm A0Q;
                public final InterfaceC09680Lz A0R;
                public final Class A0S;
                public final Class A0T;
                public final Class A0U;
                public final Class A0V;
                public final Class A0W;
                public final Class A0X;
                public final InterfaceC12750aj A0Y;
                public final boolean A0Z;
                public final boolean A0a;
                public final boolean A0b;

                public C30061Ma(Context context2, C77963jl c77963jl3, C77963jl c77963jl22, C1MK c1mk22, InterfaceC88444Ad c70733Nf2, C1MS c1msA002, AnonymousClass471 anonymousClass47122, AnonymousClass471 anonymousClass4713, InterfaceC881148p interfaceC881148p2, InterfaceC878847n interfaceC878847n2, C1MZ c1mz2, InterfaceC89474Fi interfaceC89474Fi22, InterfaceC89474Fi interfaceC89474Fi3, C4J7 c4j732, InterfaceC90324Jj interfaceC90324Jj22, InterfaceC90324Jj interfaceC90324Jj3, C77973jm c77973jm2, AnonymousClass067 anonymousClass067A002, InterfaceC09680Lz interfaceC09680Lz2, Class cls9, Class cls42, Class cls10, Class cls82, Class cls52, Class cls22, Class cls11, InterfaceC12750aj interfaceC12750aj2, int i, long j, boolean zDK52, boolean z, boolean z2, boolean z3, boolean z4) {
                    this.A06 = context2;
                    this.A0X = cls9;
                    this.A0A = anonymousClass47122;
                    this.A0M = anonymousClass4713;
                    this.A0U = cls42;
                    this.A0V = cls10;
                    this.A0H = cls82;
                    this.A0D = c1mz2;
                    this.A0K = c77963jl3;
                    this.A07 = c77963jl22;
                    this.A0G = anonymousClass067A002;
                    this.A0B = interfaceC881148p2;
                    this.A0F = interfaceC90324Jj22;
                    this.A0P = interfaceC90324Jj3;
                    this.A0E = interfaceC89474Fi22;
                    this.A0N = interfaceC89474Fi3;
                    this.A0O = c4j732;
                    this.A0C = interfaceC878847n2;
                    this.A0W = cls52;
                    this.A0J = zDK52;
                    this.A05 = j;
                    this.A0a = z;
                    this.A0T = cls22;
                    this.A04 = i;
                    this.A0Q = c77973jm2;
                    this.A0S = cls11;
                    this.A09 = c1msA002;
                    this.A0Y = interfaceC12750aj2;
                    this.A08 = c70733Nf2;
                    this.A0R = interfaceC09680Lz2;
                    this.A0Z = z2;
                    this.A0b = z3;
                    this.A0I = z4;
                    this.A0L = c1mk22;
                }

                private synchronized C4eM A00() {
                    if (this.A01 == null) {
                        Context context2 = this.A06;
                        C30081Mc c30081McA00 = C30081Mc.A00(context2);
                        Class cls9 = this.A0H;
                        HandlerThread handlerThreadAJW = c30081McA00.A04(cls9.getName()).AJW("Analytics-HighPri-Proc", 0);
                        Integer num = C0RG.A00;
                        AnonymousClass471 anonymousClass4713 = this.A0M;
                        InterfaceC89474Fi interfaceC89474Fi3 = this.A0N;
                        C94954cU c94954cU = new C94954cU(this.A0K, this.A0D);
                        AnonymousClass067 anonymousClass067 = this.A0G;
                        C94964cV c94964cVA03 = A03("ads");
                        InterfaceC881148p interfaceC881148p2 = this.A0B;
                        InterfaceC90324Jj interfaceC90324Jj3 = this.A0P;
                        boolean z = this.A0J;
                        int i = this.A04;
                        C1MS c1ms = this.A09;
                        InterfaceC88444Ad interfaceC88444Ad2 = this.A08;
                        C4eM c4eM = new C4eM(handlerThreadAJW, interfaceC88444Ad2, anonymousClass4713, this.A0C, interfaceC89474Fi3, new C95874eJ(context2, interfaceC88444Ad2, c1ms, interfaceC881148p2, interfaceC89474Fi3, c94954cU, c94964cVA03, interfaceC90324Jj3, anonymousClass067, cls9, "high", R.id.jobscheduler_analytics2_high_pri, i, z, this.A0I), num);
                        this.A01 = c4eM;
                        c4eM.A01(this.A00);
                    }
                    return this.A01;
                }

                private C4eM A01(long j) {
                    C4eM c4eM;
                    if (j == -2) {
                        return A00();
                    }
                    synchronized (this) {
                        if (this.A02 == null) {
                            Context context2 = this.A06;
                            C30081Mc c30081McA00 = C30081Mc.A00(context2);
                            Class cls9 = this.A0H;
                            HandlerThread handlerThreadAJW = c30081McA00.A04(cls9.getName()).AJW("Analytics-NormalPri-Proc", 10);
                            Integer num = C0RG.A01;
                            AnonymousClass471 anonymousClass4713 = this.A0A;
                            InterfaceC89474Fi interfaceC89474Fi3 = this.A0E;
                            C94954cU c94954cU = new C94954cU(this.A07, this.A0D);
                            AnonymousClass067 anonymousClass067 = this.A0G;
                            C94964cV c94964cVA03 = A03(AbstractC22351AkC.A00(181));
                            InterfaceC881148p interfaceC881148p2 = this.A0B;
                            InterfaceC90324Jj interfaceC90324Jj3 = this.A0F;
                            boolean z = this.A0J;
                            int i = this.A04;
                            C1MS c1ms = this.A09;
                            InterfaceC88444Ad interfaceC88444Ad2 = this.A08;
                            C4eM c4eM2 = new C4eM(handlerThreadAJW, interfaceC88444Ad2, anonymousClass4713, this.A0C, interfaceC89474Fi3, new C95874eJ(context2, interfaceC88444Ad2, c1ms, interfaceC881148p2, interfaceC89474Fi3, c94954cU, c94964cVA03, interfaceC90324Jj3, anonymousClass067, cls9, "normal", R.id.jobscheduler_analytics2_normal_pri, i, z, this.A0I), num);
                            this.A02 = c4eM2;
                            c4eM2.A01(this.A00);
                        }
                        c4eM = this.A02;
                    }
                    return c4eM;
                }

                private synchronized C95014ca A02() {
                    C4J7 c4j74 = this.A0O;
                    if (this.A03 == null) {
                        C94924cR c94924cR = new C94924cR(this.A0B, this.A0F, this.A0P, c4j74.B8v(), c4j74.B9G(), c4j74.Avh());
                        Context context2 = this.A06;
                        C30081Mc c30081McA00 = C30081Mc.A00(context2);
                        Class cls9 = this.A0H;
                        HandlerThread handlerThreadAJW = c30081McA00.A04(cls9.getName()).AJW("Analytics-MicroBatch-Proc", 10);
                        AnonymousClass471 anonymousClass4713 = this.A0A;
                        AnonymousClass471 anonymousClass4714 = this.A0M;
                        InterfaceC89474Fi interfaceC89474Fi3 = this.A0E;
                        C94954cU c94954cU = new C94954cU(this.A07, this.A0D);
                        AnonymousClass067 anonymousClass067 = this.A0G;
                        C94964cV c94964cVA03 = A03("micro_batch");
                        boolean z = this.A0J;
                        long j = this.A05;
                        int i = this.A04;
                        C77973jm c77973jm2 = this.A0Q;
                        C1MS c1ms = this.A09;
                        InterfaceC88444Ad interfaceC88444Ad2 = this.A08;
                        C95004cZ c95004cZ = new C95004cZ(context2, interfaceC88444Ad2, c1ms, interfaceC89474Fi3, c94954cU, c4j74, c94964cVA03, c94924cR, c77973jm2, anonymousClass067, cls9, i, j, z);
                        C95014ca c95014ca = new C95014ca(handlerThreadAJW, this.A0L, interfaceC88444Ad2, anonymousClass4713, anonymousClass4714, this.A0C, interfaceC89474Fi3, c4j74, c95004cZ, c94924cR);
                        this.A03 = c95014ca;
                        c95014ca.DCT(this.A00);
                    }
                    return this.A03;
                }

                private synchronized C94964cV A03(String str) {
                    boolean z;
                    z = this.A0b;
                    return new C94964cV(this.A0X, this.A0U, this.A0V, this.A0H, this.A0W, this.A0T, this.A0S, ((C4JX) this.A0Y.get()).getClass(), C0RG.A00, str, this.A0a, z);
                }

                @Override // p000X.C1MK
                public void APE(C1UH[] c1uhArr, int i) {
                }

                @Override // p000X.C1MK
                public void BTg() {
                }

                @Override // p000X.C1MK
                public boolean BZg() {
                    return false;
                }

                @Override // p000X.InterfaceC877246m
                public void Bmn(C1PK c1pk) {
                    if (!this.A0Z) {
                        C4eM c4eM = this.A01;
                        if (c4eM != null) {
                            HandlerC95954eU handlerC95954eU = c4eM.A06;
                            String str = c1pk != null ? c1pk.A02 : null;
                            HandlerC95954eU.A05(handlerC95954eU);
                            C18N.A1C(handlerC95954eU, str, 4);
                        }
                        C4eM c4eM2 = this.A02;
                        if (c4eM2 != null) {
                            HandlerC95954eU handlerC95954eU2 = c4eM2.A06;
                            String str2 = c1pk != null ? c1pk.A02 : null;
                            HandlerC95954eU.A05(handlerC95954eU2);
                            C18N.A1C(handlerC95954eU2, str2, 4);
                        }
                    }
                    C95014ca c95014ca = this.A03;
                    if (c95014ca != null) {
                        c95014ca.Bmn(c1pk);
                    }
                }

                @Override // p000X.InterfaceC877246m
                public void CjB(C1UH c1uh) {
                    long j;
                    String str = c1uh.A09;
                    C4J7 c4j74 = this.A0O;
                    if (c4j74.BXA(str)) {
                        j = -2;
                    } else {
                        if (c4j74.BZH()) {
                            A02().CjB(c1uh);
                            return;
                        }
                        j = c1uh.A00;
                    }
                    A01(j).A00(c1uh);
                }

                @Override // p000X.InterfaceC877246m
                public void CjC(C1UH c1uh) {
                    boolean z;
                    String str = c1uh.A09;
                    C4J7 c4j74 = this.A0O;
                    if (c4j74.BXA(str)) {
                        A00().A00(c1uh);
                        return;
                    }
                    if (c4j74.BZH()) {
                        A02().CjC(c1uh);
                        return;
                    }
                    HandlerC95954eU handlerC95954eU = A01(c1uh.A00).A06;
                    HandlerC95954eU.A06(handlerC95954eU, c1uh.A07, "event.queued", str, c1uh.A0A);
                    InterfaceC89474Fi interfaceC89474Fi3 = handlerC95954eU.A09.A04;
                    if (!interfaceC89474Fi3.Alh()) {
                        handlerC95954eU.sendMessage(handlerC95954eU.obtainMessage(1, 1, 0, c1uh));
                        return;
                    }
                    synchronized (handlerC95954eU.A07) {
                        C3LM c3lmA00 = handlerC95954eU.A01;
                        if (c3lmA00 == null || c3lmA00.A03 || c3lmA00.A04.length <= c3lmA00.A01) {
                            c3lmA00 = C3LM.A00(interfaceC89474Fi3.AYp());
                            handlerC95954eU.A01 = c3lmA00;
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!c3lmA00.A03) {
                            C1UH[] c1uhArr = c3lmA00.A04;
                            int length = c1uhArr.length;
                            int i = c3lmA00.A01;
                            if (length > i) {
                                c1uhArr[i] = c1uh;
                                c3lmA00.A01 = i + 1;
                                if (z) {
                                    handlerC95954eU.sendMessage(handlerC95954eU.obtainMessage(1, 2, 0, c3lmA00));
                                }
                            }
                        }
                        throw AnonymousClass001.A0P("Batch cannot accept more events");
                    }
                }

                @Override // p000X.C1MK
                public boolean Cv3(int i) {
                    C96064ef c96064ef;
                    InterfaceC164767mj interfaceC164767mj;
                    C95504dc c95504dc;
                    if (this.A0O.BZH()) {
                        C95014ca c95014ca = this.A03;
                        if (c95014ca == null || (c95504dc = c95014ca.A01) == null) {
                            return false;
                        }
                        interfaceC164767mj = c95504dc.A01;
                    } else {
                        C4eM c4eM = i != 1 ? this.A01 : this.A02;
                        if (c4eM == null || (c96064ef = c4eM.A00) == null) {
                            return false;
                        }
                        interfaceC164767mj = c96064ef.A01;
                    }
                    if (interfaceC164767mj == null) {
                        return false;
                    }
                    if (interfaceC164767mj instanceof C96034ec) {
                        ((C96034ec) interfaceC164767mj).A02();
                        return true;
                    }
                    ((C95394dR) interfaceC164767mj).A04();
                    return true;
                }

                @Override // p000X.C1MK
                public SamplingResult D86(String str) {
                    return this.A0R.D86(str);
                }

                @Override // p000X.InterfaceC877246m
                public void DCT(C1UG c1ug) {
                    this.A00 = c1ug;
                    if (!this.A0Z) {
                        C4eM c4eM = this.A01;
                        if (c4eM != null) {
                            c4eM.A01(c1ug);
                        }
                        C4eM c4eM2 = this.A02;
                        if (c4eM2 != null) {
                            c4eM2.A01(c1ug);
                        }
                    }
                    C95014ca c95014ca = this.A03;
                    if (c95014ca != null) {
                        c95014ca.DCT(c1ug);
                    }
                }

                @Override // p000X.InterfaceC877246m
                public void DFy() {
                    if (!this.A0Z) {
                        C4eM c4eM = this.A01;
                        if (c4eM != null) {
                            HandlerC95954eU handlerC95954eU = c4eM.A06;
                            HandlerC95954eU.A05(handlerC95954eU);
                            handlerC95954eU.sendMessage(handlerC95954eU.obtainMessage(9));
                        }
                        C4eM c4eM2 = this.A02;
                        if (c4eM2 != null) {
                            HandlerC95954eU handlerC95954eU2 = c4eM2.A06;
                            HandlerC95954eU.A05(handlerC95954eU2);
                            handlerC95954eU2.sendMessage(handlerC95954eU2.obtainMessage(9));
                        }
                    }
                    C95014ca c95014ca = this.A03;
                    if (c95014ca != null) {
                        c95014ca.DFy();
                    }
                }
            };
        }
        this.A09 = c30061Ma;
        C30071Mb c30071Mb = new C30071Mb(context2, c30061Ma, c70733Nf2, anonymousClass4713, interfaceC881148p2, this.A02, interfaceC90324Jj22, interfaceC90324Jj3, this.A05, c1lm, c29921Ll, interfaceC76433fJ, cls3 == null ? DefaultHandlerThreadFactory.class : cls6, c47l.ANT());
        this.A0C = c30071Mb;
        c47l.DK2();
        this.A0D = new C30221Mr(c30071Mb, c1msA002, c4l1, c47l.ALo(), c47l.DJn());
        if (cls42 != null) {
            c4l1.A02.registerObserver(new C45B(context2, cls42) { // from class: X.1Ms
                public final Context A00;
                public final Class A01;

                public C30231Ms(Context context2, Class cls42) {
                    this.A01 = cls42;
                    this.A00 = context2;
                }

                @Override // p000X.C45B
                public void DK7() {
                }

                @Override // p000X.C45B
                public void DK8(C1PK c1pk) {
                }

                @Override // p000X.C45B
                public void DK9() {
                    String name = this.A01.getName();
                    Context context2 = this.A00;
                    if (name != null) {
                        C30081Mc c30081McA00 = C30081Mc.A00(context2);
                        SamplingPolicyConfig samplingPolicyConfig = (SamplingPolicyConfig) C30081Mc.A02(c30081McA00, name, c30081McA00.A03);
                        if (samplingPolicyConfig != null) {
                            C06F c06fAQD = ((C1F2) ((NewAnalyticsSamplingPolicyConfig) samplingPolicyConfig).A00.get()).A05.AQD();
                            c06fAQD.A07("__fs_policy_config_checksum__");
                            c06fAQD.A05();
                        }
                    }
                }

                @Override // p000X.C45B
                public void onBackground() {
                }

                @Override // p000X.C45B
                public void onForeground() {
                }
            });
        }
    }

    public static C63082tI A00(C1MV c1mv, SamplingResult samplingResult, Integer num, String str, String str2, String str3, boolean z) {
        String strAni;
        C63082tI c63082tI = (C63082tI) c1mv.A07.A3k();
        if (c63082tI == null) {
            c63082tI = new C63082tI();
        }
        boolean z2 = z || !((strAni = ((C4JX) c1mv.A0O.get()).Ani()) == null || strAni.isEmpty());
        c63082tI.A04 = c1mv;
        c63082tI.A0C = str;
        c63082tI.A0B = str2;
        c63082tI.A09 = num;
        c63082tI.A0I = z2;
        c63082tI.A0F = str3;
        C06T c06tA02 = c1mv.A0L.A02();
        c63082tI.A05 = c06tA02;
        c06tA02.A0A(C06U.A00());
        String str4 = c63082tI.A0F;
        if (!str4.isEmpty()) {
            C06T.A00(c63082tI.A05, str4, "trace_id");
        }
        c63082tI.A07 = samplingResult;
        if (c63082tI.A0J) {
            throw AnonymousClass001.A0P("Expected immutability");
        }
        c63082tI.A0J = true;
        return c63082tI;
    }

    public static C63082tI A01(C1MV c1mv, SamplingResult samplingResult, Integer num, String str, boolean z) {
        String strAni = ((C4JX) c1mv.A0O.get()).Ani();
        String strA0e = (strAni == null || strAni.isEmpty()) ? "" : C18O.A0e();
        A03(c1mv, "event.logged", str, strA0e);
        C63082tI c63082tIA00 = A00(c1mv, samplingResult, num, null, str, strA0e, z);
        c63082tIA00.A0F();
        A04(c63082tIA00, samplingResult);
        return c63082tIA00;
    }

    public static C63082tI A02(C1MV c1mv, Integer num, String str, String str2, boolean z) {
        String str3;
        String strAni = ((C4JX) c1mv.A0O.get()).Ani();
        String strA0e = (strAni == null || strAni.isEmpty()) ? "" : C18O.A0e();
        A03(c1mv, "event.logged", str2, strA0e);
        C29871Ld c29871Ld = c1mv.A04;
        if (c29871Ld == null || !c29871Ld.A00.contains(str2)) {
            SamplingResult samplingResultD86 = c1mv.A09.D86(str2);
            if (!samplingResultD86.A01()) {
                str3 = "event.filters.sampling";
            } else {
                if (!c1mv.A01.Bbx(str2)) {
                    C63082tI c63082tIA00 = A00(c1mv, samplingResultD86, num, str, str2, strA0e, z);
                    A04(c63082tIA00, samplingResultD86);
                    return c63082tIA00;
                }
                str3 = "event.filters.throttling";
            }
        } else {
            str3 = "event.filters.blacklisting";
        }
        A03(c1mv, str3, str2, strA0e);
        return c1mv.A0B;
    }

    public static void A03(C1MV c1mv, String str, String str2, String str3) {
        InterfaceC88444Ad interfaceC88444Ad = c1mv.A0A;
        if (interfaceC88444Ad.BY7()) {
            interfaceC88444Ad.AW1().Bez(str, str2, str3);
        }
    }

    public static void A04(C63082tI c63082tI, SamplingResult samplingResult) {
        c63082tI.A0A = Integer.valueOf(samplingResult.A00);
        if (samplingResult.A01) {
            c63082tI.A03 = C1SA.A00(C0RG.A0u) | c63082tI.A03;
        }
        if (samplingResult.A03) {
            c63082tI.A03 = C1SA.A00(C0RG.A15) | c63082tI.A03;
        }
        if (samplingResult.A02) {
            c63082tI.A03 = C1SA.A00(C0RG.A1G) | c63082tI.A03;
        }
    }

    @Deprecated
    public C63082tI A05(C36591i1 c36591i1) {
        return A02(this, c36591i1.A00, c36591i1.A02, c36591i1.A01, c36591i1.A03);
    }

    public String A06() {
        C30221Mr c30221Mr = this.A0D;
        synchronized (c30221Mr) {
            C1UG c1ug = c30221Mr.A00;
            if (c1ug == null) {
                return null;
            }
            return c1ug.A02;
        }
    }

    public C1MV(C1MQ c1mq, C4L1 c4l1) {
        C1MX.A01 = this;
        C1MX c1mx = C1MX.A02;
        if (c1mx == null) {
            c1mx = new C1MX();
            C1MX.A02 = c1mx;
        }
        this.A0B = c1mx;
        C1ML c1ml = c1mq.A02;
        InterfaceC09790Ms interfaceC09790Ms = c1ml.A00;
        this.A07 = interfaceC09790Ms == null ? new AnonymousClass065(6) : interfaceC09790Ms;
        InterfaceC881148p interfaceC881148p = c1ml.A0E;
        AnonymousClass066.A00(interfaceC881148p);
        this.A0F = interfaceC881148p;
        InterfaceC09680Lz interfaceC09680Lz = c1ml.A0W;
        AnonymousClass066.A00(interfaceC09680Lz);
        this.A0P = interfaceC09680Lz;
        this.A08 = c1ml.A01;
        AnonymousClass067 anonymousClass067A00 = AnonymousClass067.A00();
        this.A0L = anonymousClass067A00;
        this.A0G = c1ml.A0I;
        AnonymousClass066.A00(c4l1);
        this.A0E = c4l1;
        Class cls = c1ml.A0d;
        this.A04 = c1ml.A0N;
        this.A06 = c1ml.A0Q;
        this.A05 = c1ml.A0O;
        InterfaceC89374Eu interfaceC89374Eu = c1ml.A09;
        this.A01 = interfaceC89374Eu == null ? new C1K4() : interfaceC89374Eu;
        C4J7 c4j7 = c1ml.A0J;
        this.A02 = c4j7 == null ? new C70773Nk() : c4j7;
        InterfaceC79933nT interfaceC79933nT = c1ml.A0K;
        this.A03 = interfaceC79933nT == null ? new C1MY() : interfaceC79933nT;
        this.A00 = c1ml.A08;
        Context context = c1ml.A0h;
        AnonymousClass066.A00(context);
        this.A0Q = context;
        C47l c70803Nn = c1ml.A0U;
        c70803Nn = c70803Nn == null ? new C70803Nn() : c70803Nn;
        this.A0J = c70803Nn;
        C1LI c1li = c1ml.A0S;
        AnonymousClass066.A00(c1li);
        this.A0H = c1li;
        InterfaceC874745g interfaceC874745g = c1ml.A0X;
        AnonymousClass066.A00(interfaceC874745g);
        this.A0M = interfaceC874745g;
        this.A0N = c1ml.A0Y;
        InterfaceC80933pM c1pr = c1ml.A07;
        c1pr = c1pr == null ? new C1PR() : c1pr;
        C1MS c1msA00 = c1ml.A0A;
        c1msA00 = c1msA00 == null ? C1MS.A00(c4l1, c70803Nn.ALo()) : c1msA00;
        InterfaceC90324Jj interfaceC90324Jj = c1ml.A0M;
        if (interfaceC90324Jj == null) {
            final C1MW c1mw = A0U;
            final C1MW c1mw2 = A0S;
            interfaceC90324Jj = new InterfaceC90324Jj(c1mw, c1mw2) { // from class: X.3Nl
                public final C1MW A00;
                public final C1MW A01;

                {
                    this.A01 = c1mw;
                    this.A00 = c1mw2;
                }

                @Override // p000X.InterfaceC90324Jj
                public C1MW Aaw() {
                    return this.A00;
                }

                @Override // p000X.InterfaceC90324Jj
                public C1MW ApS() {
                    return this.A01;
                }
            };
        }
        InterfaceC90324Jj interfaceC90324Jj2 = c1ml.A0L;
        if (interfaceC90324Jj2 == null) {
            final C1MW c1mw3 = A0T;
            final C1MW c1mw4 = A0R;
            interfaceC90324Jj2 = new InterfaceC90324Jj(c1mw3, c1mw4) { // from class: X.3Nl
                public final C1MW A00;
                public final C1MW A01;

                {
                    this.A01 = c1mw3;
                    this.A00 = c1mw4;
                }

                @Override // p000X.InterfaceC90324Jj
                public C1MW Aaw() {
                    return this.A00;
                }

                @Override // p000X.InterfaceC90324Jj
                public C1MW ApS() {
                    return this.A01;
                }
            };
        }
        C29921Ll c29921Ll = c1ml.A0T;
        this.A0I = c29921Ll;
        InterfaceC76433fJ interfaceC76433fJ = c1ml.A0V;
        this.A0K = interfaceC76433fJ;
        InterfaceC88444Ad c70733Nf = c1ml.A06;
        c70733Nf = c70733Nf == null ? new C70733Nf() : c70733Nf;
        this.A0A = c70733Nf;
        InterfaceC12750aj c62612sV = c1ml.A0g;
        c62612sV = c62612sV == null ? new C62612sV(0) : c62612sV;
        this.A0O = c62612sV;
        C1MK c30061Ma = c1ml.A04;
        if (c30061Ma == null) {
            Class cls2 = c1ml.A0f;
            AnonymousClass066.A00(cls2);
            AnonymousClass471 anonymousClass471 = c1ml.A0D;
            AnonymousClass471 anonymousClass4712 = c1ml.A0C;
            Class cls3 = c1ml.A0d;
            Class cls4 = c1ml.A0c;
            Class cls5 = c1ml.A0b;
            cls5 = cls5 == null ? DefaultHandlerThreadFactory.class : cls5;
            C1LI c1li2 = c1ml.A0S;
            AnonymousClass066.A00(c1li2);
            InterfaceC874745g interfaceC874745g2 = c1ml.A0X;
            AnonymousClass066.A00(interfaceC874745g2);
            C1MZ c1mz = new C1MZ(c1pr, c1li2, anonymousClass067A00, interfaceC874745g2, c1ml.A0Y);
            C77963jl c77963jl = c1ml.A02;
            C77963jl c77963jl2 = c1ml.A03;
            InterfaceC881148p interfaceC881148p2 = c1ml.A0E;
            InterfaceC89474Fi interfaceC89474Fi = c1ml.A0H;
            final int i = 50;
            interfaceC89474Fi = interfaceC89474Fi == null ? new InterfaceC89474Fi(i) { // from class: X.3Nj
                public final int A00;

                {
                    this.A00 = i;
                }

                @Override // p000X.InterfaceC89474Fi
                public int AYp() {
                    return 1;
                }

                @Override // p000X.InterfaceC89474Fi
                public int Aca() {
                    return 1024;
                }

                @Override // p000X.InterfaceC89474Fi
                public boolean Alh() {
                    return false;
                }

                @Override // p000X.InterfaceC89474Fi
                public boolean Alj() {
                    return false;
                }

                @Override // p000X.InterfaceC89474Fi
                public int Aqy() {
                    return 50;
                }

                @Override // p000X.InterfaceC89474Fi
                public int BEj() {
                    return this.A00;
                }
            } : interfaceC89474Fi;
            InterfaceC89474Fi interfaceC89474Fi2 = c1ml.A0G;
            if (interfaceC89474Fi2 == null) {
                final int i2 = 1;
                interfaceC89474Fi2 = new InterfaceC89474Fi(i2) { // from class: X.3Nj
                    public final int A00;

                    {
                        this.A00 = i2;
                    }

                    @Override // p000X.InterfaceC89474Fi
                    public int AYp() {
                        return 1;
                    }

                    @Override // p000X.InterfaceC89474Fi
                    public int Aca() {
                        return 1024;
                    }

                    @Override // p000X.InterfaceC89474Fi
                    public boolean Alh() {
                        return false;
                    }

                    @Override // p000X.InterfaceC89474Fi
                    public boolean Alj() {
                        return false;
                    }

                    @Override // p000X.InterfaceC89474Fi
                    public int Aqy() {
                        return 50;
                    }

                    @Override // p000X.InterfaceC89474Fi
                    public int BEj() {
                        return this.A00;
                    }
                };
            }
            C4J7 c4j72 = this.A02;
            InterfaceC878847n interfaceC878847n = c1ml.A0F;
            Class cls6 = c1ml.A0e;
            boolean zDK5 = c70803Nn.DK5();
            long jBSf = c70803Nn.BSf();
            Class cls7 = c1ml.A0a;
            boolean zBlZ = c70803Nn.BlZ();
            int iBj2 = c70803Nn.Bj2();
            C77973jm c77973jm = c1ml.A0P;
            Class cls8 = c1ml.A0Z;
            c30061Ma = new C1MK(context, c77963jl, c77963jl2, c1ml.A05, c70733Nf, c1msA00, anonymousClass471, anonymousClass4712, interfaceC881148p2, interfaceC878847n, c1mz, interfaceC89474Fi, interfaceC89474Fi2, c4j72, interfaceC90324Jj, interfaceC90324Jj2, c77973jm, anonymousClass067A00, interfaceC09680Lz, cls2, cls3, cls4, cls5, cls6, cls7, cls8 == null ? DefaultFalcoAcsProvider.class : cls8, c62612sV, iBj2, jBSf, zDK5, zBlZ, c70803Nn.AOQ(), c70803Nn.DJz(), c70803Nn.AQC()) { // from class: X.1Ma
                public C1UG A00;
                public C4eM A01;
                public C4eM A02;
                public C95014ca A03;
                public final int A04;
                public final long A05;
                public final Context A06;
                public final C77963jl A07;
                public final InterfaceC88444Ad A08;
                public final C1MS A09;
                public final AnonymousClass471 A0A;
                public final InterfaceC881148p A0B;
                public final InterfaceC878847n A0C;
                public final C1MZ A0D;
                public final InterfaceC89474Fi A0E;
                public final InterfaceC90324Jj A0F;
                public final AnonymousClass067 A0G;
                public final Class A0H;
                public final boolean A0I;
                public final boolean A0J;
                public final C77963jl A0K;
                public final C1MK A0L;
                public final AnonymousClass471 A0M;
                public final InterfaceC89474Fi A0N;
                public final C4J7 A0O;
                public final InterfaceC90324Jj A0P;
                public final C77973jm A0Q;
                public final InterfaceC09680Lz A0R;
                public final Class A0S;
                public final Class A0T;
                public final Class A0U;
                public final Class A0V;
                public final Class A0W;
                public final Class A0X;
                public final InterfaceC12750aj A0Y;
                public final boolean A0Z;
                public final boolean A0a;
                public final boolean A0b;

                public C30061Ma(Context context2, C77963jl c77963jl3, C77963jl c77963jl22, C1MK c1mk22, InterfaceC88444Ad c70733Nf2, C1MS c1msA002, AnonymousClass471 anonymousClass4713, AnonymousClass471 anonymousClass47122, InterfaceC881148p interfaceC881148p22, InterfaceC878847n interfaceC878847n2, C1MZ c1mz2, InterfaceC89474Fi interfaceC89474Fi3, InterfaceC89474Fi interfaceC89474Fi22, C4J7 c4j722, InterfaceC90324Jj interfaceC90324Jj3, InterfaceC90324Jj interfaceC90324Jj22, C77973jm c77973jm2, AnonymousClass067 anonymousClass067A002, InterfaceC09680Lz interfaceC09680Lz2, Class cls22, Class cls32, Class cls42, Class cls52, Class cls62, Class cls72, Class cls11, InterfaceC12750aj c62612sV2, int iBj22, long jBSf2, boolean zDK52, boolean zBlZ2, boolean z2, boolean z3, boolean z4) {
                    this.A06 = context2;
                    this.A0X = cls22;
                    this.A0A = anonymousClass4713;
                    this.A0M = anonymousClass47122;
                    this.A0U = cls32;
                    this.A0V = cls42;
                    this.A0H = cls52;
                    this.A0D = c1mz2;
                    this.A0K = c77963jl3;
                    this.A07 = c77963jl22;
                    this.A0G = anonymousClass067A002;
                    this.A0B = interfaceC881148p22;
                    this.A0F = interfaceC90324Jj3;
                    this.A0P = interfaceC90324Jj22;
                    this.A0E = interfaceC89474Fi3;
                    this.A0N = interfaceC89474Fi22;
                    this.A0O = c4j722;
                    this.A0C = interfaceC878847n2;
                    this.A0W = cls62;
                    this.A0J = zDK52;
                    this.A05 = jBSf2;
                    this.A0a = zBlZ2;
                    this.A0T = cls72;
                    this.A04 = iBj22;
                    this.A0Q = c77973jm2;
                    this.A0S = cls11;
                    this.A09 = c1msA002;
                    this.A0Y = c62612sV2;
                    this.A08 = c70733Nf2;
                    this.A0R = interfaceC09680Lz2;
                    this.A0Z = z2;
                    this.A0b = z3;
                    this.A0I = z4;
                    this.A0L = c1mk22;
                }

                private synchronized C4eM A00() {
                    if (this.A01 == null) {
                        Context context2 = this.A06;
                        C30081Mc c30081McA00 = C30081Mc.A00(context2);
                        Class cls9 = this.A0H;
                        HandlerThread handlerThreadAJW = c30081McA00.A04(cls9.getName()).AJW("Analytics-HighPri-Proc", 0);
                        Integer num = C0RG.A00;
                        AnonymousClass471 anonymousClass4713 = this.A0M;
                        InterfaceC89474Fi interfaceC89474Fi3 = this.A0N;
                        C94954cU c94954cU = new C94954cU(this.A0K, this.A0D);
                        AnonymousClass067 anonymousClass067 = this.A0G;
                        C94964cV c94964cVA03 = A03("ads");
                        InterfaceC881148p interfaceC881148p22 = this.A0B;
                        InterfaceC90324Jj interfaceC90324Jj3 = this.A0P;
                        boolean z = this.A0J;
                        int i3 = this.A04;
                        C1MS c1ms = this.A09;
                        InterfaceC88444Ad interfaceC88444Ad2 = this.A08;
                        C4eM c4eM = new C4eM(handlerThreadAJW, interfaceC88444Ad2, anonymousClass4713, this.A0C, interfaceC89474Fi3, new C95874eJ(context2, interfaceC88444Ad2, c1ms, interfaceC881148p22, interfaceC89474Fi3, c94954cU, c94964cVA03, interfaceC90324Jj3, anonymousClass067, cls9, "high", R.id.jobscheduler_analytics2_high_pri, i3, z, this.A0I), num);
                        this.A01 = c4eM;
                        c4eM.A01(this.A00);
                    }
                    return this.A01;
                }

                private C4eM A01(long j) {
                    C4eM c4eM;
                    if (j == -2) {
                        return A00();
                    }
                    synchronized (this) {
                        if (this.A02 == null) {
                            Context context2 = this.A06;
                            C30081Mc c30081McA00 = C30081Mc.A00(context2);
                            Class cls9 = this.A0H;
                            HandlerThread handlerThreadAJW = c30081McA00.A04(cls9.getName()).AJW("Analytics-NormalPri-Proc", 10);
                            Integer num = C0RG.A01;
                            AnonymousClass471 anonymousClass4713 = this.A0A;
                            InterfaceC89474Fi interfaceC89474Fi3 = this.A0E;
                            C94954cU c94954cU = new C94954cU(this.A07, this.A0D);
                            AnonymousClass067 anonymousClass067 = this.A0G;
                            C94964cV c94964cVA03 = A03(AbstractC22351AkC.A00(181));
                            InterfaceC881148p interfaceC881148p22 = this.A0B;
                            InterfaceC90324Jj interfaceC90324Jj3 = this.A0F;
                            boolean z = this.A0J;
                            int i3 = this.A04;
                            C1MS c1ms = this.A09;
                            InterfaceC88444Ad interfaceC88444Ad2 = this.A08;
                            C4eM c4eM2 = new C4eM(handlerThreadAJW, interfaceC88444Ad2, anonymousClass4713, this.A0C, interfaceC89474Fi3, new C95874eJ(context2, interfaceC88444Ad2, c1ms, interfaceC881148p22, interfaceC89474Fi3, c94954cU, c94964cVA03, interfaceC90324Jj3, anonymousClass067, cls9, "normal", R.id.jobscheduler_analytics2_normal_pri, i3, z, this.A0I), num);
                            this.A02 = c4eM2;
                            c4eM2.A01(this.A00);
                        }
                        c4eM = this.A02;
                    }
                    return c4eM;
                }

                private synchronized C95014ca A02() {
                    C4J7 c4j74 = this.A0O;
                    if (this.A03 == null) {
                        C94924cR c94924cR = new C94924cR(this.A0B, this.A0F, this.A0P, c4j74.B8v(), c4j74.B9G(), c4j74.Avh());
                        Context context2 = this.A06;
                        C30081Mc c30081McA00 = C30081Mc.A00(context2);
                        Class cls9 = this.A0H;
                        HandlerThread handlerThreadAJW = c30081McA00.A04(cls9.getName()).AJW("Analytics-MicroBatch-Proc", 10);
                        AnonymousClass471 anonymousClass4713 = this.A0A;
                        AnonymousClass471 anonymousClass4714 = this.A0M;
                        InterfaceC89474Fi interfaceC89474Fi3 = this.A0E;
                        C94954cU c94954cU = new C94954cU(this.A07, this.A0D);
                        AnonymousClass067 anonymousClass067 = this.A0G;
                        C94964cV c94964cVA03 = A03("micro_batch");
                        boolean z = this.A0J;
                        long j = this.A05;
                        int i3 = this.A04;
                        C77973jm c77973jm2 = this.A0Q;
                        C1MS c1ms = this.A09;
                        InterfaceC88444Ad interfaceC88444Ad2 = this.A08;
                        C95004cZ c95004cZ = new C95004cZ(context2, interfaceC88444Ad2, c1ms, interfaceC89474Fi3, c94954cU, c4j74, c94964cVA03, c94924cR, c77973jm2, anonymousClass067, cls9, i3, j, z);
                        C95014ca c95014ca = new C95014ca(handlerThreadAJW, this.A0L, interfaceC88444Ad2, anonymousClass4713, anonymousClass4714, this.A0C, interfaceC89474Fi3, c4j74, c95004cZ, c94924cR);
                        this.A03 = c95014ca;
                        c95014ca.DCT(this.A00);
                    }
                    return this.A03;
                }

                private synchronized C94964cV A03(String str) {
                    boolean z;
                    z = this.A0b;
                    return new C94964cV(this.A0X, this.A0U, this.A0V, this.A0H, this.A0W, this.A0T, this.A0S, ((C4JX) this.A0Y.get()).getClass(), C0RG.A00, str, this.A0a, z);
                }

                @Override // p000X.C1MK
                public void APE(C1UH[] c1uhArr, int i3) {
                }

                @Override // p000X.C1MK
                public void BTg() {
                }

                @Override // p000X.C1MK
                public boolean BZg() {
                    return false;
                }

                @Override // p000X.InterfaceC877246m
                public void Bmn(C1PK c1pk) {
                    if (!this.A0Z) {
                        C4eM c4eM = this.A01;
                        if (c4eM != null) {
                            HandlerC95954eU handlerC95954eU = c4eM.A06;
                            String str = c1pk != null ? c1pk.A02 : null;
                            HandlerC95954eU.A05(handlerC95954eU);
                            C18N.A1C(handlerC95954eU, str, 4);
                        }
                        C4eM c4eM2 = this.A02;
                        if (c4eM2 != null) {
                            HandlerC95954eU handlerC95954eU2 = c4eM2.A06;
                            String str2 = c1pk != null ? c1pk.A02 : null;
                            HandlerC95954eU.A05(handlerC95954eU2);
                            C18N.A1C(handlerC95954eU2, str2, 4);
                        }
                    }
                    C95014ca c95014ca = this.A03;
                    if (c95014ca != null) {
                        c95014ca.Bmn(c1pk);
                    }
                }

                @Override // p000X.InterfaceC877246m
                public void CjB(C1UH c1uh) {
                    long j;
                    String str = c1uh.A09;
                    C4J7 c4j74 = this.A0O;
                    if (c4j74.BXA(str)) {
                        j = -2;
                    } else {
                        if (c4j74.BZH()) {
                            A02().CjB(c1uh);
                            return;
                        }
                        j = c1uh.A00;
                    }
                    A01(j).A00(c1uh);
                }

                @Override // p000X.InterfaceC877246m
                public void CjC(C1UH c1uh) {
                    boolean z;
                    String str = c1uh.A09;
                    C4J7 c4j74 = this.A0O;
                    if (c4j74.BXA(str)) {
                        A00().A00(c1uh);
                        return;
                    }
                    if (c4j74.BZH()) {
                        A02().CjC(c1uh);
                        return;
                    }
                    HandlerC95954eU handlerC95954eU = A01(c1uh.A00).A06;
                    HandlerC95954eU.A06(handlerC95954eU, c1uh.A07, "event.queued", str, c1uh.A0A);
                    InterfaceC89474Fi interfaceC89474Fi3 = handlerC95954eU.A09.A04;
                    if (!interfaceC89474Fi3.Alh()) {
                        handlerC95954eU.sendMessage(handlerC95954eU.obtainMessage(1, 1, 0, c1uh));
                        return;
                    }
                    synchronized (handlerC95954eU.A07) {
                        C3LM c3lmA00 = handlerC95954eU.A01;
                        if (c3lmA00 == null || c3lmA00.A03 || c3lmA00.A04.length <= c3lmA00.A01) {
                            c3lmA00 = C3LM.A00(interfaceC89474Fi3.AYp());
                            handlerC95954eU.A01 = c3lmA00;
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!c3lmA00.A03) {
                            C1UH[] c1uhArr = c3lmA00.A04;
                            int length = c1uhArr.length;
                            int i3 = c3lmA00.A01;
                            if (length > i3) {
                                c1uhArr[i3] = c1uh;
                                c3lmA00.A01 = i3 + 1;
                                if (z) {
                                    handlerC95954eU.sendMessage(handlerC95954eU.obtainMessage(1, 2, 0, c3lmA00));
                                }
                            }
                        }
                        throw AnonymousClass001.A0P("Batch cannot accept more events");
                    }
                }

                @Override // p000X.C1MK
                public boolean Cv3(int i3) {
                    C96064ef c96064ef;
                    InterfaceC164767mj interfaceC164767mj;
                    C95504dc c95504dc;
                    if (this.A0O.BZH()) {
                        C95014ca c95014ca = this.A03;
                        if (c95014ca == null || (c95504dc = c95014ca.A01) == null) {
                            return false;
                        }
                        interfaceC164767mj = c95504dc.A01;
                    } else {
                        C4eM c4eM = i3 != 1 ? this.A01 : this.A02;
                        if (c4eM == null || (c96064ef = c4eM.A00) == null) {
                            return false;
                        }
                        interfaceC164767mj = c96064ef.A01;
                    }
                    if (interfaceC164767mj == null) {
                        return false;
                    }
                    if (interfaceC164767mj instanceof C96034ec) {
                        ((C96034ec) interfaceC164767mj).A02();
                        return true;
                    }
                    ((C95394dR) interfaceC164767mj).A04();
                    return true;
                }

                @Override // p000X.C1MK
                public SamplingResult D86(String str) {
                    return this.A0R.D86(str);
                }

                @Override // p000X.InterfaceC877246m
                public void DCT(C1UG c1ug) {
                    this.A00 = c1ug;
                    if (!this.A0Z) {
                        C4eM c4eM = this.A01;
                        if (c4eM != null) {
                            c4eM.A01(c1ug);
                        }
                        C4eM c4eM2 = this.A02;
                        if (c4eM2 != null) {
                            c4eM2.A01(c1ug);
                        }
                    }
                    C95014ca c95014ca = this.A03;
                    if (c95014ca != null) {
                        c95014ca.DCT(c1ug);
                    }
                }

                @Override // p000X.InterfaceC877246m
                public void DFy() {
                    if (!this.A0Z) {
                        C4eM c4eM = this.A01;
                        if (c4eM != null) {
                            HandlerC95954eU handlerC95954eU = c4eM.A06;
                            HandlerC95954eU.A05(handlerC95954eU);
                            handlerC95954eU.sendMessage(handlerC95954eU.obtainMessage(9));
                        }
                        C4eM c4eM2 = this.A02;
                        if (c4eM2 != null) {
                            HandlerC95954eU handlerC95954eU2 = c4eM2.A06;
                            HandlerC95954eU.A05(handlerC95954eU2);
                            handlerC95954eU2.sendMessage(handlerC95954eU2.obtainMessage(9));
                        }
                    }
                    C95014ca c95014ca = this.A03;
                    if (c95014ca != null) {
                        c95014ca.DFy();
                    }
                }
            };
        }
        this.A09 = c30061Ma;
        Class cls9 = c1ml.A0b;
        C30071Mb c30071Mb = new C30071Mb(context2, c30061Ma, c70733Nf2, c1ml.A0C, interfaceC881148p, this.A02, interfaceC90324Jj3, interfaceC90324Jj22, this.A05, c1ml.A0R, c29921Ll, interfaceC76433fJ, cls9 == null ? DefaultHandlerThreadFactory.class : cls9, c70803Nn.ANT());
        this.A0C = c30071Mb;
        c70803Nn.DK2();
        this.A0D = new C30221Mr(c30071Mb, c1msA002, c4l1, c70803Nn.ALo(), c70803Nn.DJn());
        if (cls != null) {
            c4l1.A02.registerObserver(new C45B(context2, cls) { // from class: X.1Ms
                public final Context A00;
                public final Class A01;

                public C30231Ms(Context context2, Class cls10) {
                    this.A01 = cls10;
                    this.A00 = context2;
                }

                @Override // p000X.C45B
                public void DK7() {
                }

                @Override // p000X.C45B
                public void DK8(C1PK c1pk) {
                }

                @Override // p000X.C45B
                public void DK9() {
                    String name = this.A01.getName();
                    Context context2 = this.A00;
                    if (name != null) {
                        C30081Mc c30081McA00 = C30081Mc.A00(context2);
                        SamplingPolicyConfig samplingPolicyConfig = (SamplingPolicyConfig) C30081Mc.A02(c30081McA00, name, c30081McA00.A03);
                        if (samplingPolicyConfig != null) {
                            C06F c06fAQD = ((C1F2) ((NewAnalyticsSamplingPolicyConfig) samplingPolicyConfig).A00.get()).A05.AQD();
                            c06fAQD.A07("__fs_policy_config_checksum__");
                            c06fAQD.A05();
                        }
                    }
                }

                @Override // p000X.C45B
                public void onBackground() {
                }

                @Override // p000X.C45B
                public void onForeground() {
                }
            });
        }
    }
}
