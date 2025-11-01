package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.userinteraction.UserInteractionHistory;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;

/* renamed from: X.4yX */
/* loaded from: classes4.dex */
public final class C105974yX {
    public static final long A0Q;
    public static final long A0R;
    public static final long A0S;
    public int A00;
    public C4BJ A01;
    public C1GO A02;
    public C0NH A03;
    public C99234kL A04;
    public InterfaceC17960lN A05;
    public C0Js A06;
    public UserInteractionHistory A07;
    public C105984yY A08;
    public C106024yc A09;
    public C105944yT A0A;
    public String A0B;
    public List A0C;
    public Set A0D;
    public Set A0E;
    public ExecutorService A0F;
    public List A0G;
    public final C106004ya A0H;
    public final C35291fi A0I;
    public final C27951Br A0J;
    public final C106014yb A0K;
    public final C105964yV A0L;
    public final C105994yZ A0M;
    public final C0M4 A0N;
    public final InterfaceC90164Io A0O;
    public final Map A0P;

    static {
        TimeUnit timeUnit = TimeUnit.HOURS;
        A0S = timeUnit.toHours(3L);
        A0Q = timeUnit.toMillis(6L);
        A0R = timeUnit.toMillis(1L);
    }

    public C105974yX() {
        C1GO c1go = (C1GO) C272118f.A01(65725);
        C105944yT c105944yT = (C105944yT) C272118f.A01(49207);
        C4BJ c4bj = (C4BJ) C272118f.A01(66262);
        C99234kL c99234kL = (C99234kL) C272118f.A01(49167);
        InterfaceC17960lN interfaceC17960lN = (InterfaceC17960lN) C272118f.A01(131160);
        C105984yY c105984yY = (C105984yY) C272118f.A01(49210);
        ExecutorService executorService = (ExecutorService) C272118f.A01(16422);
        C0NH c0nh = (C0NH) C272118f.A01(65727);
        UserInteractionHistory userInteractionHistory = (UserInteractionHistory) C272118f.A01(49206);
        C35291fi c35291fi = (C35291fi) C272118f.A01(65723);
        C0Js c0Js = (C0Js) C272118f.A01(65750);
        C27951Br c27951Br = (C27951Br) C272118f.A01(16463);
        C105964yV c105964yV = (C105964yV) C272118f.A01(49208);
        C105994yZ c105994yZ = (C105994yZ) C272118f.A01(49211);
        C271818c c271818c = new C271818c(49167);
        this.A0H = new C106004ya();
        this.A0P = new HashMap();
        this.A0O = C1CO.A08();
        this.A02 = c1go;
        this.A0A = c105944yT;
        this.A01 = c4bj;
        this.A04 = c99234kL;
        this.A0D = C28961Hb.A00(AbstractC272018e.A0B(FbInjector.A00(), 28), C272118f.A02(55));
        this.A05 = interfaceC17960lN;
        this.A08 = c105984yY;
        this.A0F = executorService;
        this.A03 = c0nh;
        this.A07 = userInteractionHistory;
        this.A0I = c35291fi;
        this.A06 = c0Js;
        this.A0J = c27951Br;
        this.A0L = c105964yV;
        this.A0M = c105994yZ;
        this.A0N = c271818c;
        this.A0K = new C106014yb(c0Js);
    }

    private long A00() {
        if (this.A0D.isEmpty()) {
            return Long.MAX_VALUE;
        }
        InterfaceC17960lN interfaceC17960lN = this.A05;
        long jNow = interfaceC17960lN.now();
        long jMin = Math.min(A03(this.A0E.iterator(), jNow), A03(this.A0G.iterator(), jNow));
        if (jMin < Long.MAX_VALUE) {
            return Math.max(jMin - interfaceC17960lN.now(), TimeUnit.SECONDS.toMillis(300L));
        }
        return Long.MAX_VALUE;
    }

    private long A01(InterfaceC93454Zf interfaceC93454Zf) {
        long jAuI;
        long millis = TimeUnit.SECONDS.toMillis(300L);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        if (!interfaceC93454Zf.BL6().A00()) {
            return millis;
        }
        try {
            jAuI = interfaceC93454Zf.AuI(fbUserSessionA06);
        } catch (Exception e) {
            C18960nH.A05(C105974yX.class, "getIntervalInMilliseconds", e);
            this.A03.softReport(AbstractC10760Rg.A0Z("CWExecutor-Interval-", interfaceC93454Zf.getFriendlyName()), e);
            jAuI = A0S;
        }
        return Math.max(jAuI, millis);
    }

    private long A02(InterfaceC93454Zf interfaceC93454Zf, long j) {
        long jA01;
        C105984yY c105984yY = this.A08;
        C28051Cd c28051CdA06 = c105984yY.A01.A06(AbstractC28041Cc.A0B, "conditionalWorker/", true);
        String friendlyName = interfaceC93454Zf.getFriendlyName();
        C28051Cd c28051Cd = (C28051Cd) c28051CdA06.A06(friendlyName);
        FbSharedPreferences fbSharedPreferences = c105984yY.A00;
        long jAxM = fbSharedPreferences.AxM(c28051Cd, 0L);
        int iAtr = fbSharedPreferences.Atr((C28051Cd) C105984yY.A01(c105984yY).A06(friendlyName), 0);
        if (jAxM > j) {
            c105984yY.A02(interfaceC93454Zf, j);
        } else {
            j = jAxM;
        }
        if (iAtr > 0) {
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 65552);
            FbUserSession fbUserSession = C19p.A07;
            C1BN.A06(interfaceC90234Iy);
            C0M4 c0m4 = this.A0L.A00;
            if (((MobileConfigUnsafeContext) ((InterfaceC88924Cq) c0m4.get())).Ac4(36310366487707926L)) {
                jA01 = TimeUnit.SECONDS.toMillis(((long) iAtr) < C18N.A0B(C18N.A0N(c0m4), 36591841464287412L) ? 300L : C18N.A0B(C18N.A0N(c0m4), 36591841464352949L));
            } else {
                jA01 = Math.min(TimeUnit.MINUTES.toMillis((1 << (Math.min(iAtr, 8) - 1)) * 5), !interfaceC93454Zf.BL6().A00() ? A0R : A0Q);
            }
            if (interfaceC93454Zf.BL6().A00()) {
                jA01 = Math.min(jA01, A01(interfaceC93454Zf));
            }
        } else {
            jA01 = A01(interfaceC93454Zf);
        }
        return j + jA01;
    }

    private long A03(Iterator it, long j) {
        long jMin = Long.MAX_VALUE;
        while (it.hasNext()) {
            InterfaceC93454Zf interfaceC93454Zf = (InterfaceC93454Zf) it.next();
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 65552);
            FbUserSession fbUserSession = C19p.A07;
            C1BN.A06(interfaceC90234Iy);
            if (AnonymousClass501.STATE_CHANGE.equals(interfaceC93454Zf.BL6())) {
                C105984yY c105984yY = this.A08;
                if (!c105984yY.A03(interfaceC93454Zf)) {
                    if (c105984yY.A00.Atr((C28051Cd) C105984yY.A01(c105984yY).A06(interfaceC93454Zf.getFriendlyName()), 0) <= 0) {
                    }
                }
            }
            if (interfaceC93454Zf.BL6().A00()) {
                long jA02 = A02(interfaceC93454Zf, j);
                if (j < jA02 && A07(interfaceC93454Zf)) {
                    jMin = Math.min(jA02, jMin);
                }
            }
        }
        return jMin;
    }

    private ArrayList A04() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.A0C.iterator();
        while (it.hasNext()) {
            arrayList.add(new C51K(this.A06, (InterfaceC93454Zf) it.next(), this.A0K, this.A09, ((MobileConfigUnsafeContext) this.A0O).Ac4(36313098084293173L)));
        }
        return arrayList;
    }

    private void A05(InterfaceC93454Zf interfaceC93454Zf, Throwable th, long j, boolean z) {
        C105984yY c105984yY;
        String friendlyName;
        if (z) {
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 65552);
            FbUserSession fbUserSession = C19p.A07;
            C1BN.A06(interfaceC90234Iy);
            if (AnonymousClass501.STATE_CHANGE.equals(interfaceC93454Zf.BL6()) || AnonymousClass501.RUN_ONCE.equals(interfaceC93454Zf.BL6())) {
                C105984yY c105984yY2 = this.A08;
                C18N.A1I(c105984yY2.A00.edit(), C18N.A0S(C105984yY.A00(c105984yY2), interfaceC93454Zf.getFriendlyName()), true);
            }
            c105984yY = this.A08;
            C28051Cd c28051CdA01 = C105984yY.A01(c105984yY);
            friendlyName = interfaceC93454Zf.getFriendlyName();
            C28051Cd c28051Cd = (C28051Cd) c28051CdA01.A06(friendlyName);
            C48c c48cEdit = c105984yY.A00.edit();
            c48cEdit.Co4(c28051Cd);
            c48cEdit.commit();
        } else {
            c105984yY = this.A08;
            C28051Cd c28051CdA012 = C105984yY.A01(c105984yY);
            friendlyName = interfaceC93454Zf.getFriendlyName();
            C28051Cd c28051CdA0S = C18N.A0S(c28051CdA012, friendlyName);
            FbSharedPreferences fbSharedPreferences = c105984yY.A00;
            C18O.A1H(fbSharedPreferences.edit(), c28051CdA0S, C18N.A05(fbSharedPreferences, c28051CdA0S));
            if (th != null) {
                this.A03.softReport(AbstractC10760Rg.A0Z("CWExecutor-Execute-", friendlyName), th);
            }
        }
        long jLongValue = ((Number) this.A0P.get(friendlyName)).longValue();
        String str = this.A0B;
        C106004ya c106004ya = this.A0H;
        c106004ya.A01(this.A0I.A00);
        AbstractC62122ri abstractC62122riA3q = c106004ya.A00.A3q("conditional_worker_execution_info");
        if (abstractC62122riA3q.A0C()) {
            abstractC62122riA3q.A09("name", friendlyName);
            abstractC62122riA3q.A08("execution_time", j);
            abstractC62122riA3q.A08("should_run_execution_time", jLongValue);
            abstractC62122riA3q.A0A("success", z);
            abstractC62122riA3q.A0A("background", this.A02.A0I());
            abstractC62122riA3q.A09("execution_reason", str);
            abstractC62122riA3q.A09("charging_state", AbstractC110565Gk.A00(((C99234kL) this.A0N.get()).A02()));
            abstractC62122riA3q.A03();
        }
        c105984yY.A02(interfaceC93454Zf, this.A05.now());
    }

    private void A06(String str, String str2, int i, long j, long j2) {
        C106004ya c106004ya = this.A0H;
        c106004ya.A01(this.A0I.A00);
        AbstractC62122ri abstractC62122riA3q = c106004ya.A00.A3q("conditional_worker_invocation");
        if (abstractC62122riA3q.A0C()) {
            abstractC62122riA3q.A09("execution_reason", str);
            abstractC62122riA3q.A07("num_executed", i);
            abstractC62122riA3q.A08("execution_time", j);
            abstractC62122riA3q.A08("next_execution_delay", j2);
            abstractC62122riA3q.A09("reason_for_deferral", str2);
            abstractC62122riA3q.A03();
        }
    }

    private boolean A07(InterfaceC93454Zf interfaceC93454Zf) {
        C0Js c0Js = this.A06;
        long jNow = c0Js.now();
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        boolean zD7l = false;
        try {
            try {
                if (!AnonymousClass501.RUN_ONCE.equals(interfaceC93454Zf.BL6()) || !this.A08.A03(interfaceC93454Zf)) {
                    zD7l = interfaceC93454Zf.D7l(fbUserSessionA06);
                }
            } catch (Exception e) {
                this.A03.softReport(AbstractC10760Rg.A0Z("CWExecutor-Should-", interfaceC93454Zf.getFriendlyName()), e);
            }
            String friendlyName = interfaceC93454Zf.getFriendlyName();
            long jNow2 = c0Js.now() - jNow;
            Long lValueOf = Long.valueOf(jNow2);
            Map map = this.A0P;
            Number number = (Number) map.get(friendlyName);
            if (number == null) {
                number = lValueOf;
            }
            map.put(friendlyName, Long.valueOf(Math.max(jNow2, number.longValue())));
            return zD7l;
        } catch (Throwable th) {
            String friendlyName2 = interfaceC93454Zf.getFriendlyName();
            long jNow3 = c0Js.now() - jNow;
            Long lValueOf2 = Long.valueOf(jNow3);
            Map map2 = this.A0P;
            Number numberA0m = C18N.A0m(friendlyName2, map2);
            if (numberA0m == null) {
                numberA0m = lValueOf2;
            }
            AnonymousClass001.A1B(friendlyName2, Math.max(jNow3, numberA0m.longValue()), map2);
            throw th;
        }
    }

    public synchronized void A08(Context context, String str) {
        Throwable th;
        C105974yX c105974yX;
        InterfaceC93454Zf interfaceC93454Zf;
        long j;
        boolean z;
        Object obj;
        ConcurrentHashMap concurrentHashMap;
        boolean zContainsKey;
        long jNow;
        C48c c48cEdit;
        Set set = this.A0D;
        if (set.isEmpty()) {
            A00();
        } else {
            this.A0B = str;
            C0Js c0Js = this.A06;
            long jNow2 = c0Js.now();
            int i = 0;
            this.A00 = 0;
            this.A0P.clear();
            AbstractC33001b8.A00(context);
            this.A09 = new C106024yc(this.A01, this.A02, this.A04, this.A07, this.A0A, this.A0M);
            HashSet hashSet = new HashSet(set);
            this.A0E = hashSet;
            this.A0C = new ArrayList(hashSet.size());
            this.A0G = new ArrayList(this.A0E.size());
            C0M4 c0m4 = this.A0L.A00;
            if (((MobileConfigUnsafeContext) ((InterfaceC88924Cq) c0m4.get())).Ac4(36310366486003989L) && ((C27961Bs) this.A0J.A00.get()).A03()) {
                A06(str, "UserInteracting", 0, 0L, 0L);
                A00();
            } else {
                while (!this.A0E.isEmpty()) {
                    C106024yc c106024yc = this.A09;
                    C106104yk c106104yk = new C106104yk();
                    EnumC106114yl enumC106114yl = c106024yc.A01.A0J() ? EnumC106114yl.FOREGROUND : EnumC106114yl.BACKGROUND;
                    Set set2 = c106104yk.A01;
                    set2.add(enumC106114yl);
                    set2.add(EnumC106114yl.FOREGROUND_OR_BACKGROUND);
                    EnumC106214yv enumC106214yvA00 = C105944yT.A00(c106024yc.A04);
                    if (enumC106214yvA00 != null) {
                        set2.add(EnumC106214yv.CONNECTED);
                        set2.add(enumC106214yvA00);
                    }
                    C4BJ c4bj = c106024yc.A00;
                    if (c4bj.BYw() && !c4bj.BZ1()) {
                        set2.add(EnumC106204yu.A01);
                    }
                    if (!c106024yc.A02.A04(15)) {
                        set2.add(EnumC106124ym.A01);
                    }
                    C106024yc.A00(c106024yc, c106104yk);
                    C106024yc.A02(c106024yc, c106104yk);
                    C106024yc.A01(c106024yc, c106104yk);
                    long jNow3 = this.A05.now();
                    InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 65552);
                    FbUserSession fbUserSession = C19p.A07;
                    FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
                    Iterator it = this.A0E.iterator();
                    while (it.hasNext()) {
                        InterfaceC93454Zf interfaceC93454Zf2 = (InterfaceC93454Zf) it.next();
                        if (interfaceC93454Zf2 == null) {
                            C18960nH.A02(C105974yX.class, "ConditionalWorkerInfo is null");
                            C0NH c0nh = this.A03;
                            int size = this.A0E.size();
                            int size2 = set.size();
                            String str2 = this.A0B;
                            StringBuilder sbA0n = AnonymousClass001.A0n("ConditionalWorkerInfo is null. Remaining: ");
                            sbA0n.append(size);
                            sbA0n.append(" / ");
                            sbA0n.append(size2);
                            sbA0n.append(". Execution reason: ");
                            c0nh.DBJ("CWExecutor-CWInfoNull", AnonymousClass001.A0e(str2, sbA0n), 10);
                        } else {
                            C106134yn c106134ynBAc = interfaceC93454Zf2.BAc(fbUserSessionA06);
                            if (interfaceC93454Zf2.BL6().equals(AnonymousClass501.STATE_CHANGE) && !set2.containsAll(c106134ynBAc.A00.A01)) {
                                C105984yY c105984yY = this.A08;
                                if (c105984yY.A03(interfaceC93454Zf2)) {
                                    c48cEdit = c105984yY.A00.edit().putBoolean((C28051Cd) C105984yY.A00(c105984yY).A06(interfaceC93454Zf2.getFriendlyName()), false);
                                } else {
                                    C28051Cd c28051Cd = (C28051Cd) C105984yY.A01(c105984yY).A06(interfaceC93454Zf2.getFriendlyName());
                                    c48cEdit = c105984yY.A00.edit();
                                    c48cEdit.Co4(c28051Cd);
                                }
                                c48cEdit.commit();
                            }
                            long jA02 = A02(interfaceC93454Zf2, jNow3);
                            if (C18960nH.A01.BYv(2)) {
                                AbstractC70323Km.A00(A01(interfaceC93454Zf2));
                                if (jA02 != jNow3) {
                                    AbstractC70323Km.A00(Math.abs(jA02 - jNow3));
                                }
                            }
                            if (jNow3 >= jA02) {
                                C106104yk c106104yk2 = c106134ynBAc.A00;
                                if (set2.containsAll(c106104yk2.A01) && !this.A08.A03(interfaceC93454Zf2) && c106104yk2.A00.intValue() >= c106104yk.A00.intValue() && A07(interfaceC93454Zf2)) {
                                    MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) this.A0O;
                                    if (mobileConfigUnsafeContext.Ac4(36313098084293173L)) {
                                        C106014yb c106014yb = this.A0K;
                                        Class<?> cls = interfaceC93454Zf2.getClass();
                                        synchronized (c106014yb) {
                                            try {
                                                concurrentHashMap = c106014yb.A01;
                                                zContainsKey = concurrentHashMap.containsKey(cls);
                                            } catch (Throwable th2) {
                                                throw th2;
                                            }
                                        }
                                        if (zContainsKey) {
                                            C0NH c0nh2 = this.A03;
                                            String strA0Z = AbstractC10760Rg.A0Z("CWExecutor-Registry-", interfaceC93454Zf2.getFriendlyName());
                                            synchronized (c106014yb) {
                                                try {
                                                    Long l = (Long) concurrentHashMap.get(cls);
                                                    jNow = l == null ? -1L : c106014yb.A00.now() - l.longValue();
                                                } finally {
                                                }
                                            }
                                            c0nh2.DBI(strA0Z, AbstractC10760Rg.A0X("Worker is already running for ", jNow, "milliseconds"));
                                            if (mobileConfigUnsafeContext.Ac4(36313098084227636L)) {
                                            }
                                        }
                                    }
                                    this.A0C.add(interfaceC93454Zf2);
                                }
                            } else {
                                continue;
                            }
                        }
                        it.remove();
                    }
                    if (i >= 5 || this.A0C.isEmpty()) {
                        break;
                    }
                    try {
                        if (((MobileConfigUnsafeContext) ((InterfaceC88924Cq) c0m4.get())).Ac4(36310366487773463L)) {
                            ArrayList arrayListA04 = A04();
                            ArrayList arrayListA0u = AnonymousClass001.A0u(arrayListA04.size());
                            long jNow4 = c0Js.now();
                            try {
                                Iterator it2 = arrayListA04.iterator();
                                while (it2.hasNext()) {
                                    arrayListA0u.add(this.A0F.submit((C51K) it2.next()));
                                }
                            } catch (RejectedExecutionException e) {
                                C18960nH.A05(C105974yX.class, "ExecutorService.submit()", e);
                            }
                            Iterator it3 = arrayListA0u.iterator();
                            int i2 = 0;
                            while (it3.hasNext()) {
                                Future future = (Future) it3.next();
                                C4AM c4am = null;
                                if (future.isCancelled()) {
                                    e = null;
                                } else {
                                    try {
                                        long jNow5 = c0Js.now() - jNow4;
                                        boolean z2 = false;
                                        try {
                                            long nanos = TimeUnit.MILLISECONDS.toNanos(jNow5 >= 0 ? 300000 - jNow5 : 300000L);
                                            long jNanoTime = System.nanoTime() + nanos;
                                            while (true) {
                                                try {
                                                    obj = future.get(nanos, TimeUnit.NANOSECONDS);
                                                    break;
                                                } catch (InterruptedException unused) {
                                                    z2 = true;
                                                    nanos = jNanoTime - System.nanoTime();
                                                }
                                            }
                                            if (z2) {
                                                AnonymousClass001.A16();
                                            }
                                            e = null;
                                            c4am = (C4AM) obj;
                                        } catch (Throwable th3) {
                                            if (z2) {
                                                AnonymousClass001.A16();
                                            }
                                            throw th3;
                                        }
                                    } catch (ExecutionException | Exception e2) {
                                        e = e2;
                                        C18960nH.A05(C105974yX.class, "getUninterruptibly", e);
                                    }
                                    this.A00++;
                                    if (c4am != null) {
                                        A05(c4am.A01, null, c4am.A00, c4am.A02);
                                    }
                                    i2++;
                                }
                                A05(((C51K) arrayListA04.get(i2)).A01, e, 300000L, false);
                                i2++;
                            }
                        } else {
                            C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A07(context, 65552));
                            ArrayList arrayListA042 = A04();
                            try {
                                int i3 = 0;
                                for (Future future2 : this.A0F.invokeAll(arrayListA042, 300000L, TimeUnit.MILLISECONDS)) {
                                    C4AM c4am2 = null;
                                    if (future2.isCancelled()) {
                                        e = null;
                                    } else {
                                        try {
                                            C4AM c4am3 = (C4AM) C1FZ.A00(future2);
                                            e = null;
                                            c4am2 = c4am3;
                                        } catch (ExecutionException | Exception e3) {
                                            e = e3;
                                            C18960nH.A05(C105974yX.class, "getUninterruptibly", e);
                                        }
                                        this.A00++;
                                        if (c4am2 != null) {
                                            InterfaceC93454Zf interfaceC93454Zf3 = c4am2.A01;
                                            boolean z3 = c4am2.A02;
                                            th = null;
                                            c105974yX = this;
                                            interfaceC93454Zf = interfaceC93454Zf3;
                                            j = c4am2.A00;
                                            z = z3;
                                        }
                                        c105974yX.A05(interfaceC93454Zf, th, j, z);
                                        i3++;
                                    }
                                    z = false;
                                    c105974yX = this;
                                    interfaceC93454Zf = ((C51K) arrayListA042.get(i3)).A01;
                                    th = e;
                                    j = 300000;
                                    c105974yX.A05(interfaceC93454Zf, th, j, z);
                                    i3++;
                                }
                            } catch (InterruptedException e4) {
                                C18960nH.A05(C105974yX.class, "ExecutorService.invokeAll()", e4);
                            }
                        }
                        this.A0G.addAll(this.A0C);
                        this.A0C.clear();
                        i++;
                    } catch (RejectedExecutionException e5) {
                        C18960nH.A05(C105974yX.class, "executeConditionalWorkersAndStoreResult", e5);
                    }
                }
                if (i >= 5 && !this.A0C.isEmpty()) {
                    this.A0G.addAll(this.A0C);
                    C0NH c0nh3 = this.A03;
                    String simpleName = C105974yX.class.getSimpleName();
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append('[');
                    for (InterfaceC93454Zf interfaceC93454Zf4 : this.A0C) {
                        if (sbA0k.length() > 1) {
                            AnonymousClass001.A1G(sbA0k);
                        }
                        sbA0k.append(interfaceC93454Zf4.getFriendlyName());
                    }
                    c0nh3.DBI(simpleName, AbstractC10760Rg.A0Z("Remaining executable ConditionalWorkerInfo after 5 execution passes: ", C18P.A0p(sbA0k)));
                }
                A06(str, "", this.A00, c0Js.now() - jNow2, A00());
            }
        }
    }
}
