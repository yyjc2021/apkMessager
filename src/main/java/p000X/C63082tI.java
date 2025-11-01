package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.flexiblesampling.SamplingResult;
import com.facebook.profilo.provider.qpl.QplEventsProvider;
import com.facebook.secure.strictmodedi.StrictModeDI;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* renamed from: X.2tI */
/* loaded from: classes2.dex */
public class C63082tI {
    public long A00;
    public long A02;
    public C1MV A04;
    public C06T A05;
    public C06T A06;
    public SamplingResult A07;
    public Boolean A08;
    public Integer A09;
    public Integer A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public volatile boolean A0J;
    public long A01 = -1;
    public long A03 = 0;

    @NeverInline
    private C1MV A00() {
        C1MV c1mv = this.A04;
        if (c1mv != null) {
            return c1mv;
        }
        throw AnonymousClass001.A0R("EventBuilder was not acquired: Analytics2Logger null.");
    }

    @NeverInline
    public static String A01(C63082tI c63082tI) {
        String str = c63082tI.A0B;
        if (str != null) {
            return str;
        }
        throw AnonymousClass001.A0R("EventBuilder was not acquired: Event name null");
    }

    private void A02() {
        long j;
        C1PK c1pk;
        C06T c06t = this.A05;
        if (c06t == null) {
            throw AnonymousClass001.A0R("EventBuilder was not acquired: BaseParameters null.");
        }
        c06t.A05 = false;
        C06T c06t2 = this.A06;
        if (c06t2 != null) {
            c06t2.A05 = false;
        }
        this.A0J = false;
        C30221Mr c30221Mr = A00().A0D;
        synchronized (c30221Mr) {
            if (!c30221Mr.A03) {
                c30221Mr.A03 = true;
                C4L1 c4l1 = c30221Mr.A06;
                synchronized (c4l1) {
                    if (!c4l1.A01) {
                        c4l1.A00 = c4l1.A00();
                        c4l1.A01 = true;
                    }
                    c1pk = c4l1.A00;
                }
                c30221Mr.A01 = c1pk;
                C30221Mr.A02(c30221Mr);
                c4l1.A02.registerObserver(c30221Mr);
            }
        }
        C06T c06t3 = this.A05;
        C06T c06t4 = c06t3;
        if (c06t3 == null) {
            c06t3 = null;
        } else {
            c06t3.A05 = false;
            this.A05 = null;
            c06t4 = null;
        }
        C06T c06t5 = this.A06;
        if (c06t5 != null) {
            c06t5.A05 = false;
            this.A06 = null;
        }
        if (c06t3 != null) {
            C1MV c1mv = this.A04;
            if (c1mv != null) {
                C29901Li c29901Li = c1mv.A06;
                j = c29901Li == null ? Long.MAX_VALUE : c29901Li.A00;
            } else {
                j = 0;
            }
            long j2 = this.A00;
            String strA01 = A01(this);
            if (j2 < j) {
                A06(c06t3, "event.captured", strA01);
                String strA012 = A01(this);
                long j3 = this.A02;
                String str = this.A0F;
                if (str == null) {
                    throw AnonymousClass001.A0R("EventBuilder was not acquired: Trace ID null");
                }
                SamplingResult samplingResult = this.A07;
                if (samplingResult == null) {
                    throw AnonymousClass001.A0R("Expected non null sampling result!");
                }
                A00().A0C.CjC(new C1UH(c06t3, samplingResult, strA012, str, j3, this.A03, this.A01, this.A0I));
            } else {
                A06(c06t4, "event.filters.exceeded_size", strA01);
            }
        }
        A03(this);
    }

    public static void A03(C63082tI c63082tI) {
        if (c63082tI.A0J) {
            throw AnonymousClass001.A0P("Expected immutability");
        }
        if (c63082tI.A05 != null || c63082tI.A06 != null) {
            throw AnonymousClass001.A0P("Must call ejectBaseParameters and ejectExtraParameters before release");
        }
        C1MV c1mv = c63082tI.A04;
        InterfaceC09790Ms interfaceC09790Ms = c1mv == null ? null : c1mv.A07;
        c63082tI.A0C = null;
        c63082tI.A0B = null;
        c63082tI.A09 = null;
        c63082tI.A0I = false;
        c63082tI.A0E = null;
        c63082tI.A08 = null;
        c63082tI.A01 = -1L;
        c63082tI.A04 = null;
        c63082tI.A0D = null;
        c63082tI.A0H = false;
        c63082tI.A00 = 0L;
        c63082tI.A03 = 0L;
        c63082tI.A0G = false;
        c63082tI.A0F = null;
        c63082tI.A07 = null;
        if (interfaceC09790Ms != null) {
            interfaceC09790Ms.Cmm(c63082tI);
        }
    }

    public static void A04(C63082tI c63082tI) {
        if (c63082tI.A0H) {
            if (!c63082tI.A0J) {
                throw AnonymousClass001.A0P("Expected mutability");
            }
        } else {
            String str = c63082tI.A0B;
            if (str == null) {
                str = XplatRemoteAsset.UNKNOWN;
            }
            throw C18O.A0X("isSampled was not invoked for ", str, ".");
        }
    }

    public static void A05(C63082tI c63082tI, InterfaceC880548h interfaceC880548h, C06T c06t, String str, StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr == null) {
            interfaceC880548h.CtV(c06t, str);
        } else {
            interfaceC880548h.CtW(c06t, str, stackTraceElementArr);
        }
        C06T c06t2 = c63082tI.A05;
        if (c06t2 == null) {
            throw AnonymousClass001.A0R("EventBuilder was not acquired: BaseParameters null.");
        }
        Integer num = c63082tI.A09;
        if (num == null) {
            throw AnonymousClass001.A0R("EventBuilder was not acquired: EventLogType null");
        }
        Object objA0F = c06t2.A0F(1 - num.intValue() != 0 ? "extra" : "result");
        if (!(objA0F instanceof C06T) && !(objA0F instanceof String)) {
            C18960nH.A0P("EventBuilder", "Extras is not a ParamsCollectionMap or String after sanitization, and is instead: %s.", objA0F == null ? StrictModeDI.empty : AnonymousClass001.A0Y(objA0F));
        }
        c63082tI.A02();
    }

    private void A06(C06T c06t, String str, String str2) {
        C1MV c1mvA00 = this.A04;
        if (c1mvA00 == null) {
            c1mvA00 = A00();
        }
        InterfaceC88444Ad interfaceC88444Ad = c1mvA00.A0A;
        if (interfaceC88444Ad.BY7()) {
            if (str.equals("event.captured") && interfaceC88444Ad.BZh()) {
                str = AbstractC10760Rg.A0Z(str, ".on_platform_layer");
            }
            InterfaceC76123eX interfaceC76123eXAW1 = interfaceC88444Ad.AW1();
            String str3 = this.A0F;
            if (str3 == null) {
                throw AnonymousClass001.A0R("EventBuilder was not acquired: Trace ID null");
            }
            interfaceC76123eXAW1.Bf1(str, str2, str3, new C50233OHt(c06t, 2));
        }
    }

    public C06T A07() {
        Integer num;
        if (!this.A0H || !this.A0J) {
            A04(this);
        }
        if (this.A06 == null) {
            C1MV c1mvA00 = this.A04;
            if (c1mvA00 == null) {
                c1mvA00 = A00();
            }
            C06T c06tA02 = c1mvA00.A0L.A02();
            this.A06 = c06tA02;
            C06T c06t = this.A05;
            if (c06t != null && (num = this.A09) != null) {
                c06t.A0I(c06tA02, 1 - num.intValue() != 0 ? "extra" : "result");
            }
        }
        return this.A06;
    }

    public void A08() {
        if ((this instanceof C1MX) || this.A0H) {
            return;
        }
        String str = this.A0B;
        if (str == null) {
            str = XplatRemoteAsset.UNKNOWN;
        }
        throw C18O.A0X("isSampled was not invoked for ", str, ".");
    }

    /* JADX WARN: Removed duplicated region for block: B:446:0x0153  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A09() {
        boolean z;
        C1MV c1mvA00;
        StackTraceElement[] stackTraceElementArr;
        String str;
        C29901Li c29901Li;
        InterfaceC878347d interfaceC878347d;
        C1MV c1mv;
        InterfaceC881148p interfaceC881148p;
        C1MV c1mv2;
        C28431Er c28431Er;
        String strA04;
        if (!this.A0H || !this.A0J) {
            A04(this);
        }
        if (this.A0E == null && (c1mv2 = this.A04) != null && (c28431Er = c1mv2.A08) != null && (strA04 = ((C17890lF) c28431Er.A00.get()).A04()) != null && strA04.equals("dash")) {
            this.A0E = AbstractC056202d.A00();
        }
        if (this.A08 == null && (c1mv = this.A04) != null && (interfaceC881148p = c1mv.A0F) != null) {
            this.A08 = Boolean.valueOf(interfaceC881148p.AWW());
        }
        if (this.A01 == -1) {
            this.A01 = System.currentTimeMillis();
        }
        C1MV c1mv3 = this.A04;
        if (c1mv3 != null && (interfaceC878347d = c1mv3.A0G) != null) {
            this.A0D = interfaceC878347d.AWO();
        }
        C4J7 c4j7 = A00().A02;
        A00();
        long jAms = c4j7.Ams(A01(this));
        if (jAms == -1) {
            String strA01 = A01(this);
            Map map = InterfaceC79933nT.A00;
            jAms = (map.isEmpty() || !map.containsKey(strA01)) ? -1L : AnonymousClass001.A07(map.get(strA01));
        }
        if (jAms > 0) {
            jAms = TimeUnit.SECONDS.toMillis(jAms);
        }
        boolean z2 = this.A0I;
        String strA012 = A01(this);
        long jAra = z2 ? c4j7.Ara(strA012) : c4j7.B2K(strA012);
        if (jAra > 0) {
            jAra = TimeUnit.SECONDS.toMillis(jAra);
        }
        if (jAra != -1) {
            jAms = jAra;
        }
        if (jAms == -1) {
            if (this.A0G) {
                jAms = this.A02;
            } else {
                C1MV c1mvA002 = this.A04;
                if (c1mvA002 == null) {
                    c1mvA002 = A00();
                }
                C4J7 c4j72 = c1mvA002.A02;
                String strA013 = this.A0B;
                if (strA013 == null) {
                    strA013 = A01(this);
                }
                boolean zBX9 = c4j72.BX9(strA013, this.A0I);
                boolean z3 = this.A0I;
                if (zBX9) {
                    jAms = z3 ? -4L : -5L;
                } else {
                    jAms = z3 ? -2L : -1L;
                }
            }
        }
        this.A02 = jAms;
        if (this.A0E != null) {
            C06T.A00(A07(), this.A0E, "process");
        }
        if (this.A0D != null) {
            C06T.A00(A07(), this.A0D, "radio_type");
        }
        C06T c06tA07 = A07();
        long j = this.A02;
        C06T.A00(c06tA07, Double.valueOf(j >= 0 ? C1Tv.A00(j) : j), "pigeon_reserved_keyword_requested_latency");
        if (this.A09 != null) {
            C06T.A00(A07(), 1 - this.A09.intValue() != 0 ? "client_event" : "experiment", "pigeon_reserved_keyword_log_type");
        }
        if (this.A08 != null) {
            C06T.A00(A07(), this.A08.booleanValue() ? "true" : "false", "pigeon_reserved_keyword_bg");
        }
        String str2 = this.A0C;
        if (str2 == null || str2.isEmpty()) {
            this.A0C = (String) A07().A0F("pigeon_reserved_keyword_module");
        } else {
            C06T.A00(A07(), this.A0C, "pigeon_reserved_keyword_module");
        }
        C06T c06t = this.A05;
        if (c06t == null) {
            throw AnonymousClass001.A0R("EventBuilder was not acquired: BaseParameters null.");
        }
        C1MV c1mv4 = this.A04;
        if (c1mv4 == null || (c29901Li = c1mv4.A06) == null) {
            z = false;
            Integer num = this.A09;
            if (num != null) {
                C06T.A00(c06t, 1 - num.intValue() != 0 ? "client_event" : "experiment", "log_type");
            }
            Boolean bool = this.A08;
            if (bool != null) {
                C06T.A00(c06t, bool.booleanValue() ? "true" : "false", "bg");
            }
        } else {
            z = true;
            if (!c29901Li.A01) {
            }
        }
        C06T.A00(c06t, Double.valueOf(C1Tv.A00(this.A01)), "time");
        if (!z && (str = this.A0C) != null) {
            C06T.A00(c06t, str, "module");
        }
        String strA014 = this.A0B;
        if (strA014 == null) {
            strA014 = A01(this);
        }
        C06T.A00(c06t, strA014, "name");
        Integer num2 = this.A0A;
        if (num2 != null) {
            C06T.A00(c06t, num2, "sampling_rate");
        }
        this.A03 = C1SA.A00(C0RG.A04) | this.A03;
        C1MV c1mvA003 = this.A04;
        if ((c1mvA003 != null ? c1mvA003 : A00()).A0K != null) {
            if (c1mvA003 == null) {
                c1mvA003 = A00();
            }
            InterfaceC76433fJ interfaceC76433fJ = c1mvA003.A0K;
            String strA015 = this.A0B;
            if (strA015 == null) {
                strA015 = A01(this);
            }
            if (interfaceC76433fJ.BX6(strA015)) {
                this.A03 = C1SA.A00(C0RG.A05) | this.A03;
            }
        }
        C06T.A00(c06t, Long.valueOf(this.A03 & C1Tw.A00), QplEventsProvider.TAG_IDENTIFIER);
        C1MV c1mvA004 = this.A04;
        if (c1mvA004 != null) {
            c1mvA00 = c1mvA004;
        } else {
            A00();
            A00();
            c1mvA00 = A00();
        }
        if (c1mvA00.A00 == null) {
            A02();
            return;
        }
        if (c1mvA004 == null) {
            c1mvA004 = A00();
        }
        InterfaceC874445d interfaceC874445d = c1mvA004.A00;
        C06T c06t2 = this.A05;
        if (c06t2 == null) {
            throw AnonymousClass001.A0R("EventBuilder was not acquired: BaseParameters null.");
        }
        InterfaceC880548h interfaceC880548hBBf = interfaceC874445d.BBf();
        Executor executor = (Executor) C272118f.A01(16437);
        int iIntValue = interfaceC874445d.ADK().intValue();
        if (iIntValue <= 0) {
            stackTraceElementArr = null;
        } else {
            int iMin = Math.min(iIntValue, 35);
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            if (stackTrace.length <= iMin) {
                stackTraceElementArr = stackTrace;
            } else {
                stackTraceElementArr = new StackTraceElement[iMin];
                System.arraycopy(stackTrace, 0, stackTraceElementArr, 0, iMin);
            }
        }
        if (executor == null) {
            A05(this, interfaceC880548hBBf, c06t2, A01(this), stackTraceElementArr);
        } else {
            executor.execute(new Runnable() { // from class: X.1Tx
                public static final String __redex_internal_original_name = "EventBuilder$$ExternalSyntheticLambda1";
                public final /* synthetic */ InterfaceC880548h A01;
                public final /* synthetic */ C06T A02;
                public final /* synthetic */ StackTraceElement[] A03;

                public /* synthetic */ C1Tx(InterfaceC880548h interfaceC880548hBBf2, C06T c06t22, StackTraceElement[] stackTraceElementArr2) {
                    interfaceC880548h = interfaceC880548hBBf2;
                    c06t = c06t22;
                    stackTraceElementArr = stackTraceElementArr2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    C63082tI c63082tI = this.A00;
                    InterfaceC880548h interfaceC880548h = interfaceC880548h;
                    C06T c06t3 = c06t;
                    StackTraceElement[] stackTraceElementArr2 = stackTraceElementArr;
                    String strA016 = c63082tI.A0B;
                    if (strA016 == null) {
                        strA016 = C63082tI.A01(c63082tI);
                    }
                    C63082tI.A05(c63082tI, interfaceC880548h, c06t3, strA016, stackTraceElementArr2);
                }
            });
        }
    }

    public void A0A(long j) {
        if (!this.A0H || !this.A0J) {
            A04(this);
        }
        this.A01 = j;
    }

    public void A0B(String str, Boolean bool) {
        if (!this.A0H || !this.A0J) {
            A04(this);
        }
        C06T.A00(A07(), bool, str);
        synchronized (this) {
            if (bool != null) {
                this.A00 += 4;
            }
        }
    }

    public void A0C(String str, Number number) {
        if (!this.A0H || !this.A0J) {
            A04(this);
        }
        C06T.A00(A07(), number, str);
        synchronized (this) {
            if (number != null) {
                this.A00 += 4;
            }
        }
    }

    public void A0D(String str, String str2) {
        if (!this.A0H || !this.A0J) {
            A04(this);
        }
        C06T.A00(A07(), str2, str);
        synchronized (this) {
            if (str2 != null) {
                this.A00 += str2.length();
            }
        }
    }

    public void A0E(Map map) {
        if (this instanceof C1MX) {
            return;
        }
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            A0D(AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
        }
    }

    public boolean A0F() {
        this.A0H = true;
        return true;
    }
}
