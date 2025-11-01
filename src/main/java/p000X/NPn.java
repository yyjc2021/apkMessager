package p000X;

import android.location.Location;
import android.location.LocationManager;
import android.os.Parcel;
import android.os.SystemClock;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.google.android.gms.internal.location.zzdk;
import com.google.android.gms.internal.location.zzee;
import com.google.android.gms.internal.location.zzu;
import com.google.android.gms.internal.location.zzv;
import com.google.android.gms.location.LastLocationRequest;
import com.google.android.gms.location.LocationServices;
import com.google.common.base.Preconditions;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class NPn {
    public long A00;
    public OWR A01;
    public C48202Mvr A02;
    public C48673NGf A03;
    public String A04;
    public ExecutorService A05;
    public ScheduledFuture A06;
    public final C0Js A07;
    public final C59542mx A08;
    public final C59512ms A09;
    public final C59522mu A0A;
    public final NNS A0B;
    public final MWP A0C;
    public final LightweightQuickPerformanceLogger A0D;
    public final ScheduledExecutorService A0E;
    public final AtomicBoolean A0F;
    public final InterfaceC17960lN A0G;
    public final C99214kJ A0H;
    public final C42B A0I;
    public final C47173Mdd A0J;

    public NPn(InterfaceC17960lN interfaceC17960lN, C0Js c0Js, C99214kJ c99214kJ, C59542mx c59542mx, C59512ms c59512ms, C59522mu c59522mu, C42B c42b, C47173Mdd c47173Mdd, NNS nns, MWP mwp, LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger, ExecutorService executorService, ScheduledExecutorService scheduledExecutorService) {
        C24750yX.A0G(c99214kJ, 1);
        AbstractC22363AkO.A1V(interfaceC17960lN, c0Js, scheduledExecutorService, executorService, nns);
        C24750yX.A0G(c47173Mdd, 8);
        this.A0H = c99214kJ;
        this.A0G = interfaceC17960lN;
        this.A07 = c0Js;
        this.A0E = scheduledExecutorService;
        this.A05 = executorService;
        this.A0B = nns;
        this.A0I = c42b;
        this.A0J = c47173Mdd;
        this.A09 = c59512ms;
        this.A0A = c59522mu;
        this.A0C = mwp;
        this.A08 = c59542mx;
        this.A0D = lightweightQuickPerformanceLogger;
        this.A0F = new AtomicBoolean();
    }

    /* JADX WARN: Removed duplicated region for block: B:201:0x01b2 A[Catch: all -> 0x0332, TryCatch #1 {, blocks: (B:156:0x0005, B:158:0x0009, B:159:0x000f, B:161:0x0014, B:163:0x0018, B:165:0x001c, B:167:0x0038, B:168:0x0058, B:169:0x0077, B:171:0x007c, B:175:0x00eb, B:176:0x00f1, B:178:0x00f5, B:179:0x0107, B:181:0x010e, B:183:0x011d, B:184:0x0124, B:185:0x012b, B:186:0x0130, B:188:0x0139, B:190:0x015f, B:191:0x016e, B:193:0x0172, B:194:0x0190, B:196:0x0194, B:198:0x01a2, B:200:0x01a5, B:286:0x0331, B:201:0x01b2, B:203:0x01b6, B:206:0x01c0, B:208:0x01c6, B:212:0x01d6, B:214:0x01da, B:216:0x01de, B:217:0x01f1, B:219:0x01f6, B:221:0x0200, B:270:0x0302, B:271:0x030d, B:285:0x032b, B:222:0x021a, B:224:0x021e, B:265:0x02d9, B:284:0x0326), top: B:292:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:245:0x026f A[Catch: MM9 -> 0x02a4, all -> 0x0324, TryCatch #4 {MM9 -> 0x02a4, blocks: (B:241:0x0263, B:243:0x026b, B:246:0x0271, B:248:0x0279, B:250:0x027d, B:252:0x0283, B:253:0x0290, B:255:0x029c, B:256:0x02a3, B:254:0x0296, B:245:0x026f), top: B:297:0x0263, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:255:0x029c A[Catch: MM9 -> 0x02a4, all -> 0x0324, TryCatch #4 {MM9 -> 0x02a4, blocks: (B:241:0x0263, B:243:0x026b, B:246:0x0271, B:248:0x0279, B:250:0x027d, B:252:0x0283, B:253:0x0290, B:255:0x029c, B:256:0x02a3, B:254:0x0296, B:245:0x026f), top: B:297:0x0263, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0279 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final synchronized void A01(OWR owr, C48202Mvr c48202Mvr, String str, MJh mJh) {
        String str2;
        ExecutorService executorService;
        Runnable runnableC50003O7x;
        C48202Mvr c48202Mvr2;
        C112915Rb c112915RbA02;
        Set set;
        String str3;
        String str4;
        Long l;
        boolean zA1X;
        C59542mx c59542mx;
        C48202Mvr c48202Mvr3 = c48202Mvr;
        synchronized (this) {
            LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = this.A0D;
            if (lightweightQuickPerformanceLogger != null) {
                lightweightQuickPerformanceLogger.markerStart(794437326);
            }
            if (c48202Mvr3.A08 && (c59542mx = this.A08) != null && !c59542mx.A01) {
                Integer num = c48202Mvr3.A05;
                Long l2 = c48202Mvr3.A06;
                Float f = c48202Mvr3.A04;
                Long l3 = c48202Mvr3.A07;
                long j = c48202Mvr3.A03;
                float f2 = c48202Mvr3.A00;
                float f3 = c48202Mvr3.A01;
                boolean z = c48202Mvr3.A09;
                boolean z2 = c48202Mvr3.A0A;
                boolean z3 = c48202Mvr3.A0B;
                int i = c48202Mvr3.A02;
                boolean z4 = c48202Mvr3.A0C;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c48202Mvr3 = new C48202Mvr(f, num, l2, l3, f2, f3, i, j, false, z, z2, z3, z4);
            }
            A0E(AbstractC36434HSp.A00(286), str);
            A0E("caller_context", str);
            A0E("pdp_client_caller", mJh.callerName);
            Integer num2 = c48202Mvr3.A05;
            switch (num2.intValue()) {
                case 1:
                    str2 = "BALANCED_POWER_AND_ACCURACY";
                    break;
                case 2:
                    str2 = "HIGH_ACCURACY";
                    break;
                default:
                    str2 = "LOW_POWER";
                    break;
            }
            A0E("priority", str2);
            A05("age_limit_ms", c48202Mvr3.A06);
            A04("accuracy_limit_meters", c48202Mvr3.A04);
            A05("timeou_ms", c48202Mvr3.A07);
            A05("time_between_updates_ms", Long.valueOf(c48202Mvr3.A03));
            A04("distance_between_updates_meters", Float.valueOf(c48202Mvr3.A00));
            A05("significant_time_improvement_ms", 120000L);
            A04("significant_accuracy_improvement_ratio", Float.valueOf(c48202Mvr3.A01));
            String strA00 = C18M.A00(924);
            boolean z5 = c48202Mvr3.A08;
            A06(strA00, z5);
            A06("allow_subscriptions", c48202Mvr3.A0A);
            A06("force_fresh_location", c48202Mvr3.A0B);
            int i2 = c48202Mvr3.A02;
            if (lightweightQuickPerformanceLogger != null) {
                lightweightQuickPerformanceLogger.markerAnnotate(794437326, "num_updates", i2);
            }
            C59542mx c59542mx2 = this.A08;
            if (c59542mx2 != null) {
                A06("has_any_location_permission", c59542mx2.A01());
                A06("has_fine_location_permission", c59542mx2.A02());
            }
            if (A07(c48202Mvr3)) {
                AtomicBoolean atomicBoolean = this.A0F;
                if (atomicBoolean.getAndSet(true)) {
                    throw C18N.A0k();
                }
                this.A02 = c48202Mvr3;
                this.A01 = owr;
                this.A04 = str;
                this.A00 = this.A07.now();
                C112915Rb c112915RbA022 = this.A0H.A02(num2, true);
                Integer num3 = c112915RbA022.A01;
                Integer num4 = c112915RbA022.A00;
                Boolean boolValueOf = Boolean.valueOf(z5);
                C59522mu c59522mu = this.A0A;
                if (c59522mu != null) {
                    c59522mu.A00(boolValueOf, "FbLocationManager", "requestLocations", str, AbstractC47171Mdb.A00(num3), AbstractC47170Mda.A00(num4), false);
                }
                Integer num5 = C0RG.A0N;
                if (num3 != num5) {
                    MGF mgf = MGF.LOCATION_UNAVAILABLE;
                    A03(this, "LOCATION_UNAVAILABLE");
                    this.A05.execute(new OBF(new MM9(mgf), this));
                    A0E("end_reason", "location unavailable");
                } else {
                    MWP mwp = this.A0C;
                    if (mwp != null) {
                        synchronized (mwp) {
                            try {
                                zA1X = C18N.A1X(C1CO.A08(), 36310671429796995L);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        if (zA1X) {
                            atomicBoolean.set(false);
                            A0E("end_reason", "user or caller in ls holdout");
                        } else {
                            C59512ms c59512ms = this.A09;
                            if (c59512ms == null || C59512ms.A01(c59512ms) == C0RG.A00 || mwp == null || !mwp.A00(str)) {
                                C48202Mvr c48202Mvr4 = this.A02;
                                if (c48202Mvr4 != null && (l = c48202Mvr4.A07) != null) {
                                    this.A06 = this.A0E.schedule(new O81(this), l.longValue(), TimeUnit.MILLISECONDS);
                                }
                                if (this instanceof C46173Lsi) {
                                    C46173Lsi c46173Lsi = (C46173Lsi) this;
                                    if (c46173Lsi.A04.getAndSet(true)) {
                                        throw AnonymousClass001.A0P("operation already running");
                                    }
                                    c46173Lsi.A00 = c48202Mvr3.A03 + 1;
                                    c46173Lsi.A03 = c46173Lsi.A02.schedule(new O82(c46173Lsi), 0L, TimeUnit.MILLISECONDS);
                                } else {
                                    try {
                                        if (this instanceof C46174Lsj) {
                                            C46174Lsj c46174Lsj = (C46174Lsj) this;
                                            AtomicBoolean atomicBoolean2 = c46174Lsj.A06;
                                            if (atomicBoolean2.getAndSet(true)) {
                                                throw AnonymousClass001.A0P("operation already running");
                                            }
                                            c46174Lsj.A01 = c48202Mvr3;
                                            short s = 2;
                                            if (c46174Lsj.A0I()) {
                                                try {
                                                    C99214kJ c99214kJ = c46174Lsj.A02;
                                                    c48202Mvr2 = c46174Lsj.A01;
                                                    if (c48202Mvr2 != null || (num = c48202Mvr2.A05) == null) {
                                                        Integer num6 = C0RG.A00;
                                                    }
                                                    c112915RbA02 = c99214kJ.A02(num6, true);
                                                    if (c112915RbA02.A01 == num5) {
                                                        throw new MM9(MGF.LOCATION_UNAVAILABLE);
                                                    }
                                                    try {
                                                        LocationManager locationManager = c46174Lsj.A00;
                                                        if (locationManager == null || locationManager.getProvider("passive") == null) {
                                                            Set set2 = c112915RbA02.A03;
                                                            C24750yX.A0B(set2);
                                                            set = set2;
                                                        } else {
                                                            HashSet hashSetA0x = AnonymousClass001.A0x();
                                                            hashSetA0x.addAll(c112915RbA02.A03);
                                                            hashSetA0x.add("passive");
                                                            set = hashSetA0x;
                                                        }
                                                    } catch (SecurityException unused) {
                                                        set = c112915RbA02.A03;
                                                        C24750yX.A0F(set);
                                                    }
                                                    LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger2 = c46174Lsj.A0D;
                                                    if (lightweightQuickPerformanceLogger2 != null) {
                                                        lightweightQuickPerformanceLogger2.markerPoint(794437326, "os_subscribed");
                                                    }
                                                    c46174Lsj.A0G((short) 2);
                                                    executorService = c46174Lsj.A05;
                                                    runnableC50003O7x = new OBE(c46174Lsj, set);
                                                } catch (MM9 e) {
                                                    c46174Lsj.A0D(e);
                                                    atomicBoolean2.set(false);
                                                    c46174Lsj.A01 = null;
                                                    c46174Lsj.A0E("end_reason", AbstractC10760Rg.A1C("FbLocationManagerException: ", e));
                                                    s = 3;
                                                }
                                            } else {
                                                if (!c46174Lsj.A0H() || c46174Lsj.A0B.A05 == null) {
                                                    if (c46174Lsj.A0B.A05 != null && C18N.A1X(C1CO.A08(), 36310671429928068L)) {
                                                        str3 = "OS Subscriptions are disabled";
                                                        str4 = "end_reason";
                                                    }
                                                    C99214kJ c99214kJ2 = c46174Lsj.A02;
                                                    c48202Mvr2 = c46174Lsj.A01;
                                                    if (c48202Mvr2 != null) {
                                                        Integer num62 = C0RG.A00;
                                                        c112915RbA02 = c99214kJ2.A02(num62, true);
                                                        if (c112915RbA02.A01 == num5) {
                                                        }
                                                    }
                                                } else {
                                                    str3 = "cached location used and minimizeLocationAccess";
                                                    str4 = "end_reason";
                                                }
                                                c46174Lsj.A0E(str4, str3);
                                                c46174Lsj.A0G(s);
                                            }
                                        } else {
                                            C46175Lsk c46175Lsk = (C46175Lsk) this;
                                            Preconditions.checkState(!c46175Lsk.A06);
                                            c46175Lsk.A06 = true;
                                            c46175Lsk.A01 = c48202Mvr3;
                                            MWO mwo = c46175Lsk.A03;
                                            O2E o2e = c46175Lsk.A02;
                                            c46175Lsk.A04 = mwo.A00(c46175Lsk.A00, LocationServices.A00, o2e, o2e);
                                            executorService = c46175Lsk.A05;
                                            runnableC50003O7x = new RunnableC50003O7x(c46175Lsk);
                                        }
                                        executorService.execute(runnableC50003O7x);
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                                if (!z5 && c59512ms != null) {
                                    ScheduledExecutorService scheduledExecutorService = this.A0E;
                                    CopyOnWriteArrayList copyOnWriteArrayList = c59512ms.A03;
                                    copyOnWriteArrayList.add(AbstractC93734aB.A1C(this));
                                    synchronized (c59512ms) {
                                        try {
                                            c59512ms.A00 = scheduledExecutorService;
                                            if (copyOnWriteArrayList.size() == 1) {
                                                c59512ms.A01.registerActivityLifecycleCallbacks(c59512ms.A02);
                                            }
                                        } catch (Throwable th3) {
                                            throw th3;
                                        }
                                    }
                                }
                            } else {
                                atomicBoolean.set(false);
                                A0E("end_reason", "app in  background and caller in background holdout");
                            }
                        }
                    }
                }
            } else {
                Boolean boolValueOf2 = Boolean.valueOf(z5);
                C59522mu c59522mu2 = this.A0A;
                if (c59522mu2 != null) {
                    c59522mu2.A00(boolValueOf2, "FbLocationManager", "requestLocations", str, null, null, true);
                }
                A0E("end_reason", "request in background");
            }
            A0G((short) 3);
        }
    }

    public static void A02(C45197LWs c45197LWs) {
        c45197LWs.A09 = false;
        c45197LWs.A06.A0B();
        ScheduledFuture scheduledFuture = c45197LWs.A08;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
            c45197LWs.A08 = null;
        }
    }

    public static final void A03(NPn nPn, String str) {
        Integer num;
        C42B c42b = nPn.A0I;
        if (c42b != null) {
            long jNow = nPn.A07.now() - nPn.A00;
            String strA0Z = AbstractC10760Rg.A0Z(nPn.A04, str.length() == 0 ? "" : AbstractC10760Rg.A0N(str, '-'));
            if (AbstractC18140lj.A0d(strA0Z, AnonymousClass000.A00(27), false)) {
                strA0Z = AbstractC93734aB.A18(strA0Z, 13);
            }
            C48202Mvr c48202Mvr = nPn.A02;
            if (c48202Mvr == null || (num = c48202Mvr.A05) == null) {
                num = C0RG.A00;
            }
            int iIntValue = num.intValue();
            if (iIntValue == 2) {
                c42b.A00(strA0Z, jNow);
                return;
            }
            C24750yX.A0G(strA0Z, 0);
            C0Iy c0Iy = c42b.A00;
            synchronized (c0Iy) {
                if (iIntValue != 1) {
                    C0Iy.A00(c0Iy, strA0Z).A00 += jNow;
                    c0Iy.A00.coarseTimeMs += jNow;
                } else {
                    C0Iy.A00(c0Iy, strA0Z).A02 += jNow;
                    c0Iy.A00.mediumTimeMs += jNow;
                }
            }
        }
    }

    private final void A04(String str, Float f) {
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger;
        if (f == null || (lightweightQuickPerformanceLogger = this.A0D) == null) {
            return;
        }
        lightweightQuickPerformanceLogger.markerAnnotate(794437326, str, f.floatValue());
    }

    private final void A05(String str, Long l) {
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger;
        if (l == null || (lightweightQuickPerformanceLogger = this.A0D) == null) {
            return;
        }
        lightweightQuickPerformanceLogger.markerAnnotate(794437326, str, l.longValue());
    }

    private final void A06(String str, boolean z) {
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = this.A0D;
        if (lightweightQuickPerformanceLogger != null) {
            lightweightQuickPerformanceLogger.markerAnnotate(794437326, str, z);
        }
    }

    private final boolean A07(C48202Mvr c48202Mvr) {
        Integer num;
        C59512ms c59512ms = this.A09;
        if (c59512ms == null || c48202Mvr.A08) {
            return true;
        }
        boolean z = c48202Mvr.A09;
        Integer numA01 = C59512ms.A01(c59512ms);
        if (!z) {
            num = C0RG.A00;
        } else {
            if (numA01 == C0RG.A00) {
                return true;
            }
            num = C0RG.A01;
        }
        return numA01 == num;
    }

    private final boolean A08(C48673NGf c48673NGf, C48673NGf c48673NGf2) {
        Long lA03 = c48673NGf.A03();
        Long lA032 = c48673NGf2.A03();
        if (lA03 == null || lA032 == null) {
            return false;
        }
        long jLongValue = lA03.longValue();
        long jLongValue2 = lA032.longValue();
        if (jLongValue <= jLongValue2) {
            return jLongValue2 - jLongValue >= (this.A02 != null ? 120000L : 0L);
        }
        return false;
    }

    public final long A09(C48673NGf c48673NGf) {
        if (c48673NGf.A03() == null) {
            return Long.MIN_VALUE;
        }
        return this.A0G.now() - AbstractC93754aD.A0A(c48673NGf.A03());
    }

    public void A0A() {
        ScheduledFuture scheduledFuture;
        if (this instanceof C46173Lsi) {
            C46173Lsi c46173Lsi = (C46173Lsi) this;
            if (!c46173Lsi.A04.getAndSet(false) || (scheduledFuture = c46173Lsi.A03) == null) {
                return;
            }
            scheduledFuture.cancel(false);
            c46173Lsi.A03 = null;
            return;
        }
        if (this instanceof C46174Lsj) {
            C46174Lsj c46174Lsj = (C46174Lsj) this;
            synchronized (this) {
                c46174Lsj.A06.set(false);
                LocationManager locationManager = c46174Lsj.A00;
                if (locationManager != null) {
                    AbstractC12440a2.A01(c46174Lsj.A03, locationManager);
                }
                c46174Lsj.A01 = null;
            }
        }
        C46175Lsk c46175Lsk = (C46175Lsk) this;
        synchronized (this) {
            if (c46175Lsk.A06) {
                C46175Lsk.A00(c46175Lsk, true);
            }
        }
    }

    public synchronized void A0B() {
        if (this.A0F.getAndSet(false)) {
            ScheduledFuture scheduledFuture = this.A06;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
                this.A06 = null;
            }
            A0A();
            String str = this.A04;
            C59522mu c59522mu = this.A0A;
            if (c59522mu != null) {
                c59522mu.A00(null, "FbLocationManager", "stopLocations", str, null, null, false);
            }
            A03(this, "");
            this.A02 = null;
            this.A01 = null;
            this.A04 = null;
            this.A03 = null;
            this.A00 = this.A07.now();
            C59512ms c59512ms = this.A09;
            if (c59512ms != null) {
                c59512ms.A02(this);
                c59512ms.A02(this);
            }
        }
    }

    public synchronized void A0C(OWR owr, C48202Mvr c48202Mvr, String str, MJh mJh) {
        C24750yX.A0G(c48202Mvr, 0);
        C18Q.A0W(owr, str, mJh);
        A01(owr, c48202Mvr, str, mJh);
    }

    public final synchronized void A0D(MM9 mm9) {
        ScheduledFuture scheduledFuture = this.A06;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
            this.A06 = null;
        }
        this.A05.execute(new OBF(mm9, this));
    }

    public final void A0E(String str, String str2) {
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger;
        if (str2 == null || (lightweightQuickPerformanceLogger = this.A0D) == null) {
            return;
        }
        lightweightQuickPerformanceLogger.markerAnnotate(794437326, str, str2);
    }

    public synchronized void A0F(ExecutorService executorService) {
        C24750yX.A0G(executorService, 0);
        if (this.A0F.get()) {
            throw AnonymousClass001.A0P("Must call this before operation starts");
        }
        this.A05 = executorService;
    }

    public final void A0G(short s) {
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = this.A0D;
        if (lightweightQuickPerformanceLogger != null) {
            lightweightQuickPerformanceLogger.markerEnd(794437326, s);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:139:0x0165 A[Catch: all -> 0x0200, DONT_GENERATE, TRY_ENTER, TryCatch #0 {, blocks: (B:118:0x0050, B:120:0x0057, B:121:0x0074, B:122:0x0087, B:123:0x0089, B:125:0x0091, B:129:0x00f4, B:133:0x0136, B:139:0x0165, B:149:0x0183, B:150:0x0189, B:152:0x018f, B:154:0x019b, B:156:0x01a1, B:160:0x01c9, B:162:0x01e3, B:159:0x01c1, B:170:0x01fc, B:171:0x01ff, B:126:0x00c6, B:128:0x00d4, B:130:0x00f8, B:132:0x0119, B:146:0x0177, B:147:0x0180, B:134:0x014b, B:135:0x0154, B:137:0x015c), top: B:179:0x0050, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0181 A[PHI: r3
      0x0181: PHI (r3v1 boolean) = (r3v0 boolean), (r3v4 boolean) binds: [B:178:0x0181, B:140:0x0168] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x018f A[Catch: all -> 0x0200, TryCatch #0 {, blocks: (B:118:0x0050, B:120:0x0057, B:121:0x0074, B:122:0x0087, B:123:0x0089, B:125:0x0091, B:129:0x00f4, B:133:0x0136, B:139:0x0165, B:149:0x0183, B:150:0x0189, B:152:0x018f, B:154:0x019b, B:156:0x01a1, B:160:0x01c9, B:162:0x01e3, B:159:0x01c1, B:170:0x01fc, B:171:0x01ff, B:126:0x00c6, B:128:0x00d4, B:130:0x00f8, B:132:0x0119, B:146:0x0177, B:147:0x0180, B:134:0x014b, B:135:0x0154, B:137:0x015c), top: B:179:0x0050, inners: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A0H() {
        C48673NGf c48673NGfA00;
        LastLocationRequest lastLocationRequest;
        int iA03;
        int i;
        boolean z;
        Long l;
        String str = this.A04;
        if (this instanceof C46173Lsi) {
            return false;
        }
        if (this instanceof C46174Lsj) {
            C46174Lsj c46174Lsj = (C46174Lsj) this;
            NNS nns = c46174Lsj.A0B;
            C48202Mvr c48202Mvr = c46174Lsj.A01;
            c48673NGfA00 = NNS.A00(nns, str, MJh.A08, Float.MAX_VALUE, (c48202Mvr == null || (l = c48202Mvr.A06) == null) ? Long.MAX_VALUE : l.longValue(), true);
        } else {
            C46175Lsk c46175Lsk = (C46175Lsk) this;
            synchronized (c46175Lsk) {
                L7H l7h = c46175Lsk.A04;
                boolean zA1S = AnonymousClass001.A1S(l7h);
                C1ZW.A08(zA1S, "GoogleApiClient parameter is required.");
                M8t m8t = (M8t) l7h.A04(M86.A00);
                AtomicReference atomicReference = new AtomicReference();
                CountDownLatch countDownLatch = new CountDownLatch(1);
                AnonymousClass415 anonymousClass415 = new AnonymousClass415();
                try {
                    zA1S = false;
                    lastLocationRequest = new LastLocationRequest();
                    lastLocationRequest.A01 = Long.MAX_VALUE;
                    lastLocationRequest.A00 = 0;
                    lastLocationRequest.A03 = false;
                    lastLocationRequest.A02 = null;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                } catch (Exception unused) {
                }
                try {
                    if (M8t.A02(AbstractC47630MlZ.A09, m8t)) {
                        zzv zzvVar = (zzv) m8t.A04();
                        zzee zzeeVar = new zzee(null, null, new zzdk(anonymousClass415), null, 4);
                        zzu zzuVar = (zzu) zzvVar;
                        iA03 = C0DX.A03(-1098238361);
                        Parcel parcelA00 = zzuVar.A00();
                        NNv.A02(parcelA00, lastLocationRequest);
                        NNv.A02(parcelA00, zzeeVar);
                        zzuVar.A01(parcelA00, 90);
                        i = 1849577811;
                    } else {
                        boolean zA02 = M8t.A02(AbstractC47630MlZ.A05, m8t);
                        zzv zzvVar2 = (zzv) m8t.A04();
                        if (!zA02) {
                            zzu zzuVar2 = (zzu) zzvVar2;
                            int iA032 = C0DX.A03(107460975);
                            Parcel parcelA002 = zzuVar2.A00();
                            int iA033 = C0DX.A03(746866181);
                            Parcel parcelObtain = Parcel.obtain();
                            try {
                                try {
                                    zzuVar2.A00.transact(7, parcelA002, parcelObtain, 0);
                                    parcelObtain.readException();
                                    parcelA002.recycle();
                                    C0DX.A09(-510593109, iA033);
                                    Location location = (Location) NNv.A00(parcelObtain, Location.CREATOR);
                                    parcelObtain.recycle();
                                    C0DX.A09(-109020077, iA032);
                                    anonymousClass415.A02(location);
                                    AnonymousClass416 anonymousClass416 = anonymousClass415.A00;
                                    O3O o3o = new O3O();
                                    o3o.A01 = atomicReference;
                                    o3o.A00 = countDownLatch;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    anonymousClass416.A08(o3o);
                                    z = false;
                                    long nanos = TimeUnit.SECONDS.toNanos(30L);
                                    while (true) {
                                        try {
                                            break;
                                        } catch (InterruptedException unused2) {
                                            z = true;
                                            nanos = (System.nanoTime() + nanos) - System.nanoTime();
                                        }
                                    }
                                    Location location2 = !countDownLatch.await(nanos, TimeUnit.NANOSECONDS) ? (Location) atomicReference.get() : null;
                                    c48673NGfA00 = C48673NGf.A00(location2);
                                    if (c48673NGfA00 != null) {
                                        long elapsedRealtimeNanos = c48673NGfA00.A00.getElapsedRealtimeNanos();
                                        if (elapsedRealtimeNanos != 0 && Long.valueOf(elapsedRealtimeNanos) != null) {
                                            long seconds = TimeUnit.MILLISECONDS.toSeconds(SystemClock.elapsedRealtime()) - TimeUnit.NANOSECONDS.toSeconds(elapsedRealtimeNanos);
                                            C48202Mvr c48202Mvr2 = c46175Lsk.A01;
                                            Preconditions.checkNotNull(c48202Mvr2);
                                            long jLongValue = c48202Mvr2.A06 == null ? Long.MAX_VALUE : c46175Lsk.A01.A06.longValue();
                                            String str2 = ((NPn) c46175Lsk).A04;
                                            Boolean boolValueOf = Boolean.valueOf(zA1S);
                                            Long lValueOf = Long.valueOf(c46175Lsk.A09(c48673NGfA00));
                                            C59522mu c59522mu = c46175Lsk.A0A;
                                            if (c59522mu != null) {
                                                c59522mu.A00.A00("reportGeoApiInternalUse", new RunnableC73943aI(c59522mu, boolValueOf, lValueOf, "GooglePlayFbLocationManager", "getLastLocation", str2, "Cache", "GooglePlayLocationProvider"));
                                            }
                                            if (seconds > jLongValue) {
                                                c48673NGfA00 = null;
                                            }
                                        }
                                    }
                                    return false;
                                } catch (RuntimeException e) {
                                    parcelObtain.recycle();
                                    C0DX.A09(-1172418046, iA033);
                                    throw e;
                                }
                            } catch (Throwable th) {
                                parcelA002.recycle();
                                C0DX.A09(-1063154801, iA033);
                                throw th;
                            }
                        }
                        zzdk zzdkVar = new zzdk(anonymousClass415);
                        zzu zzuVar3 = (zzu) zzvVar2;
                        iA03 = C0DX.A03(2138847111);
                        Parcel parcelA003 = zzuVar3.A00();
                        NNv.A02(parcelA003, lastLocationRequest);
                        AbstractC44810L6p.A18(zzdkVar, parcelA003);
                        zzuVar3.A01(parcelA003, 82);
                        i = 2099059446;
                    }
                    long nanos2 = TimeUnit.SECONDS.toNanos(30L);
                    while (true) {
                        break;
                        break;
                    }
                    if (!countDownLatch.await(nanos2, TimeUnit.NANOSECONDS)) {
                    }
                    c48673NGfA00 = C48673NGf.A00(location2);
                    if (c48673NGfA00 != null) {
                    }
                    return false;
                } finally {
                    if (z) {
                        AnonymousClass001.A16();
                    }
                }
                C0DX.A09(i, iA03);
                AnonymousClass416 anonymousClass4162 = anonymousClass415.A00;
                O3O o3o2 = new O3O();
                o3o2.A01 = atomicReference;
                o3o2.A00 = countDownLatch;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                anonymousClass4162.A08(o3o2);
                z = false;
            }
        }
        if (c48673NGfA00 == null) {
            return false;
        }
        Location location3 = new Location(c48673NGfA00.A00);
        if (!location3.hasAccuracy()) {
            location3.setAccuracy(3333.0f);
        }
        C48673NGf c48673NGfA002 = C48673NGf.A00(location3);
        if (c48673NGfA002 != null) {
            return A0J(c48673NGfA002);
        }
        return false;
    }

    public final synchronized boolean A0I() {
        boolean z;
        try {
            C48202Mvr c48202Mvr = this.A02;
            if (c48202Mvr == null) {
                z = false;
            } else {
                if (!c48202Mvr.A0B) {
                    if (c48202Mvr.A0A) {
                    }
                    z = false;
                }
                z = true;
            }
        } finally {
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x0093 A[Catch: all -> 0x010f, TryCatch #0 {, blocks: (B:82:0x0004, B:84:0x0009, B:86:0x000f, B:89:0x0014, B:91:0x0025, B:93:0x0029, B:127:0x0093, B:129:0x0097, B:130:0x009d, B:97:0x0030, B:99:0x0034, B:102:0x0042, B:104:0x0046, B:105:0x0048, B:108:0x0050, B:110:0x005c, B:112:0x0061, B:114:0x0067, B:117:0x0073, B:119:0x007f, B:121:0x0083, B:123:0x0088, B:125:0x008d, B:131:0x00aa, B:133:0x00ae, B:136:0x00be, B:138:0x00c4, B:140:0x00ca, B:141:0x00db, B:143:0x00e3), top: B:153:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0097 A[Catch: all -> 0x010f, TryCatch #0 {, blocks: (B:82:0x0004, B:84:0x0009, B:86:0x000f, B:89:0x0014, B:91:0x0025, B:93:0x0029, B:127:0x0093, B:129:0x0097, B:130:0x009d, B:97:0x0030, B:99:0x0034, B:102:0x0042, B:104:0x0046, B:105:0x0048, B:108:0x0050, B:110:0x005c, B:112:0x0061, B:114:0x0067, B:117:0x0073, B:119:0x007f, B:121:0x0083, B:123:0x0088, B:125:0x008d, B:131:0x00aa, B:133:0x00ae, B:136:0x00be, B:138:0x00c4, B:140:0x00ca, B:141:0x00db, B:143:0x00e3), top: B:153:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x00aa A[Catch: all -> 0x010f, TryCatch #0 {, blocks: (B:82:0x0004, B:84:0x0009, B:86:0x000f, B:89:0x0014, B:91:0x0025, B:93:0x0029, B:127:0x0093, B:129:0x0097, B:130:0x009d, B:97:0x0030, B:99:0x0034, B:102:0x0042, B:104:0x0046, B:105:0x0048, B:108:0x0050, B:110:0x005c, B:112:0x0061, B:114:0x0067, B:117:0x0073, B:119:0x007f, B:121:0x0083, B:123:0x0088, B:125:0x008d, B:131:0x00aa, B:133:0x00ae, B:136:0x00be, B:138:0x00c4, B:140:0x00ca, B:141:0x00db, B:143:0x00e3), top: B:153:0x0004 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized boolean A0J(C48673NGf c48673NGf) {
        Long l;
        ScheduledFuture scheduledFuture;
        C48202Mvr c48202Mvr = this.A02;
        boolean z = false;
        if (c48202Mvr != null && !A07(c48202Mvr)) {
            A0B();
            return false;
        }
        this.A0B.A05(c48673NGf, "BaseFbLocationManager");
        if (this.A0F.get()) {
            C48202Mvr c48202Mvr2 = this.A02;
            if (c48202Mvr2 == null || !c48202Mvr2.A0C) {
                if (c48202Mvr2 == null || (l = c48202Mvr2.A06) == null || A09(c48673NGf) <= l.longValue()) {
                    C48202Mvr c48202Mvr3 = this.A02;
                    Float f = c48202Mvr3 != null ? c48202Mvr3.A04 : null;
                    Float fA02 = c48673NGf.A02();
                    if (f == null || fA02 == null || fA02.floatValue() <= f.floatValue()) {
                        C48673NGf c48673NGf2 = this.A03;
                        if (c48673NGf2 == null || A08(c48673NGf2, c48673NGf)) {
                            scheduledFuture = this.A06;
                            if (scheduledFuture != null) {
                                scheduledFuture.cancel(false);
                                this.A06 = null;
                            }
                            this.A03 = c48673NGf;
                            this.A05.execute(new OBG(c48673NGf, this));
                            z = true;
                        } else {
                            Float fA022 = c48673NGf.A02();
                            Float fA023 = c48673NGf2.A02();
                            if (fA022 == null || fA023 == null) {
                                C48202Mvr c48202Mvr4 = this.A02;
                                if (c48202Mvr4 != null) {
                                    Long lValueOf = Long.valueOf(c48202Mvr4.A03);
                                    Float fValueOf = Float.valueOf(c48202Mvr4.A00);
                                    if (lValueOf != null && fValueOf != null) {
                                        if (((c48673NGf2.A03() == null || c48673NGf.A03() == null) ? Long.MIN_VALUE : c48673NGf.A03().longValue() - c48673NGf2.A03().longValue()) > lValueOf.longValue()) {
                                            float[] fArr = new float[1];
                                            Location location = c48673NGf2.A00;
                                            double latitude = location.getLatitude();
                                            double longitude = location.getLongitude();
                                            Location location2 = c48673NGf.A00;
                                            Location.distanceBetween(latitude, longitude, location2.getLatitude(), location2.getLongitude(), fArr);
                                            if (fArr[0] > fValueOf.floatValue()) {
                                                scheduledFuture = this.A06;
                                                if (scheduledFuture != null) {
                                                }
                                                this.A03 = c48673NGf;
                                                this.A05.execute(new OBG(c48673NGf, this));
                                                z = true;
                                            }
                                        }
                                    }
                                }
                            } else {
                                float fFloatValue = fA023.floatValue();
                                float fFloatValue2 = fA022.floatValue();
                                if (fFloatValue >= fFloatValue2) {
                                    C48202Mvr c48202Mvr5 = this.A02;
                                    if (fFloatValue * (c48202Mvr5 != null ? c48202Mvr5.A01 : 1.0f) < fFloatValue2 || A08(c48673NGf, c48673NGf2)) {
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return z;
    }
}
