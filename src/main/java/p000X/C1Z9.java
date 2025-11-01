package p000X;

import android.content.Context;
import android.os.Handler;
import android.os.Process;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.MobileConfigManagerParamsHolder;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.1Z9 */
/* loaded from: classes2.dex */
public final class C1Z9 implements InterfaceC90414Jv, C45X {
    public Context A00;
    public ScheduledFuture A01;
    public boolean A02;
    public boolean A03;
    public final Context A04;
    public final C0M4 A05;
    public final C0M4 A06;
    public final C0M4 A07;
    public final C0M4 A08;
    public final C0M4 A09;
    public final C0M4 A0A;
    public final AtomicBoolean A0B;
    public final C0M4 A0C;
    public final C0M4 A0D;
    public final C0M4 A0E;
    public final C0M4 A0F;
    public final C1ZI A0G;
    public final C1ZG A0H;
    public final Runnable A0I;
    public final Set A0J;
    public final Set A0K;
    public volatile boolean A0L;

    public C1Z9() {
        this.A04 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A05 = new C271818c(65725);
        this.A0A = new C271818c(131128);
        this.A0J = C272118f.A02(51);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A00 = contextA00;
        this.A06 = new C27801Bb(contextA00, 65619);
        this.A09 = new C271918d(66299);
        this.A0D = new C271818c(65727);
        this.A07 = new C271818c(32856);
        this.A0F = new C271818c(16667);
        this.A08 = new C27801Bb(contextA00, 16844);
        this.A0E = new C271918d(66250);
        this.A0C = new C271818c(16679);
        this.A0K = new HashSet();
        this.A0L = false;
        this.A0B = new AtomicBoolean(false);
        this.A0I = new L7C() { // from class: X.1ZB
            public static final String __redex_internal_original_name = "MqttPushServiceManager$1";

            public C1ZB() {
                super(C1Z9.class, "stopMqtt");
            }

            @Override // java.lang.Runnable
            public void run() {
                ((C36331ha) this.A00.A08.get()).A02();
            }
        };
        this.A0H = new C1ZG(this);
        this.A0G = ((C1ZH) C272118f.A01(16645)).A00("mqtt_instance");
    }

    public static EnumC32881av A00() {
        ((C19p) C272118f.A01(66011)).A02();
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36310765917963614L) ? EnumC32881av.APP_USE : (EnumC32881av) AbstractC272018e.A05(32858);
    }

    private synchronized void A01() {
        ScheduledFuture scheduledFuture = this.A01;
        if (scheduledFuture != null) {
            if (!scheduledFuture.isDone()) {
                this.A01.cancel(false);
            }
            this.A01 = null;
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r9v0 X.1Z9) */
    public static synchronized void A02(C1Z9 c1z9) {
        synchronized (c1z9) {
            ScheduledFuture scheduledFuture = c1z9.A01;
            if (scheduledFuture == null || scheduledFuture.isDone()) {
                ((C19p) C272118f.A01(66011)).A02();
                ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36592240894804601L);
                try {
                    ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) c1z9.A0E.get();
                    Runnable runnable = c1z9.A0I;
                    ((C19p) C272118f.A01(66011)).A02();
                    c1z9.A01 = scheduledExecutorService.schedule(runnable, C18N.A0B(C1CO.A08(), 36592240894804601L) * 60 * 1000, TimeUnit.MILLISECONDS);
                } catch (Throwable th) {
                    C18960nH.A09(C1Z9.class, "Failed to schedule stopping service, trying to stop it now", th, C18N.A1Z());
                    C18P.A12(C18N.A0I(c1z9.A0D), "MqttPushServiceManager", AnonymousClass001.A0Z(th, "stopServiceDelayed got exception ", AnonymousClass001.A0k()));
                    ((Handler) c1z9.A07.get()).post(c1z9.A0I);
                }
            }
        }
    }

    public static void A03(C1Z9 c1z9, String str) {
        C0M4 c0m4 = c1z9.A0A;
        if (((LightweightQuickPerformanceLogger) c0m4.get()).isMarkerOn(5505203, true)) {
            Set set = c1z9.A0K;
            if (set.contains(str)) {
                return;
            }
            set.add(str);
            ((LightweightQuickPerformanceLogger) c0m4.get()).markerPoint(5505203, str);
        }
    }

    public static void A04(C1Z9 c1z9, String str) {
        HashMap map = new HashMap();
        map.put("event", str);
        map.put("pid", String.valueOf(Process.myPid()));
        if (str.equals("doInit")) {
            map.put("persistent_level", A00().name());
        }
        c1z9.A0G.Beu(MobileConfigManagerParamsHolder.SERVICE_MANAGER_NAME, map);
    }

    public static void A05(C1Z9 c1z9, String str) {
        ((C36841iS) c1z9.A0C.get()).A00(str);
        c1z9.A01();
        C0M4 c0m4 = c1z9.A0A;
        if (((LightweightQuickPerformanceLogger) c0m4.get()).isMarkerOn(5505203, true)) {
            ((LightweightQuickPerformanceLogger) c0m4.get()).markerEnd(5505203, (short) 2);
        }
        ((C36331ha) c1z9.A08.get()).A01();
    }

    @NeverInline
    public static void A06(C1Z9 c1z9, boolean z) {
        if (((C17890lF) c1z9.A09.get()).A05()) {
            A07(c1z9, z);
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r2v0 X.1Z9) */
    public static synchronized void A07(C1Z9 c1z9, boolean z) {
        synchronized (c1z9) {
            boolean zA05 = ((C17890lF) c1z9.A09.get()).A05();
            if (!zA05) {
                Preconditions.checkState(zA05);
                throw C0RU.createAndThrow();
            }
            boolean z2 = c1z9.A02;
            if (z2 != z) {
                c1z9.A02 = z;
                z2 = z;
            }
            if (z2) {
                c1z9.A0L = false;
            }
            if (A08(c1z9)) {
                A05(c1z9, "setEnabledForAllowedProcesses");
            } else if (z) {
                A02(c1z9);
            } else {
                c1z9.A01();
                ((C36331ha) c1z9.A08.get()).A02();
            }
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r6v0 X.1Z9) */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized boolean A08(C1Z9 c1z9) {
        synchronized (c1z9) {
            boolean z = false;
            if (!c1z9.A02) {
                return false;
            }
            EnumC32881av enumC32881avA00 = A00();
            int iOrdinal = enumC32881avA00.ordinal();
            boolean z2 = true;
            if (iOrdinal != 1) {
                if (iOrdinal != 0) {
                    C18960nH.A0C(C1Z9.class, "Invalid value from HighestMqttPersistenceProvider: %s", enumC32881avA00);
                    throw AnonymousClass001.A0L("Invalid MqttServicePersistence");
                }
                boolean z3 = c1z9.A0B.get();
                C0M4 c0m4 = c1z9.A05;
                if (((C1GO) c0m4.get()).A0L()) {
                    boolean z4 = ((C1GO) c0m4.get()).A0J();
                    if (!z3 && !z4) {
                        Iterator it = c1z9.A0J.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            if (((C4K2) it.next()).BV1()) {
                                z = true;
                                break;
                            }
                        }
                        z2 = z;
                    }
                }
            }
            return z2;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ProcessVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Method arg registers not loaded: X.1hY.<init>(com.facebook.auth.usersession.FbUserSession, X.1ZG, X.1hV, int):void, class status: NOT_LOADED
        	at jadx.core.dex.nodes.MethodNode.getArgRegs(MethodNode.java:291)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.isArgUnused(ProcessVariables.java:146)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.lambda$isVarUnused$0(ProcessVariables.java:131)
        	at jadx.core.utils.ListUtils.allMatch(ListUtils.java:194)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.isVarUnused(ProcessVariables.java:131)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.processBlock(ProcessVariables.java:82)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:64)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables.removeUnusedResults(ProcessVariables.java:73)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables.visit(ProcessVariables.java:48)
        */
    public void A09() {
        /*
            r9 = this;
            r9.init()
            X.0M4 r0 = r9.A0F
            java.lang.Object r6 = r0.get()
            X.1hV r6 = (p000X.C36281hV) r6
            X.1ZG r8 = r9.A0H
            monitor-enter(r6)
            int r0 = r6.A00     // Catch: java.lang.Throwable -> L68
            r1 = 1
            int r2 = r0 + 1
            r6.A00 = r2     // Catch: java.lang.Throwable -> L68
            java.util.concurrent.atomic.AtomicBoolean r0 = r6.A03     // Catch: java.lang.Throwable -> L68
            boolean r7 = r0.getAndSet(r1)     // Catch: java.lang.Throwable -> L68
            java.util.concurrent.ScheduledFuture r1 = r6.A01     // Catch: java.lang.Throwable -> L68
            if (r1 == 0) goto L23
            r0 = 0
            r1.cancel(r0)     // Catch: java.lang.Throwable -> L68
        L23:
            r5 = 65552(0x10010, float:9.1858E-41)
            java.lang.Object r1 = p000X.AbstractC272018e.A05(r5)     // Catch: java.lang.Throwable -> L68
            X.4Iy r1 = (p000X.InterfaceC90234Iy) r1     // Catch: java.lang.Throwable -> L68
            com.facebook.auth.usersession.FbUserSession r0 = p000X.C19p.A07     // Catch: java.lang.Throwable -> L68
            com.facebook.auth.usersession.FbUserSession r0 = p000X.C1BN.A06(r1)     // Catch: java.lang.Throwable -> L68
            java.util.concurrent.ScheduledExecutorService r4 = r6.A02     // Catch: java.lang.Throwable -> L68
            X.1hY r3 = new X.1hY     // Catch: java.lang.Throwable -> L68
            r3.<init>()     // Catch: java.lang.Throwable -> L68
            X.1Z9 r0 = r8.A00     // Catch: java.lang.Throwable -> L68
            X.0M4 r0 = r0.A08     // Catch: java.lang.Throwable -> L68
            r0.get()     // Catch: java.lang.Throwable -> L68
            r1 = 10
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.SECONDS     // Catch: java.lang.Throwable -> L68
            java.util.concurrent.ScheduledFuture r0 = r4.schedule(r3, r1, r0)     // Catch: java.lang.Throwable -> L68
            r6.A01 = r0     // Catch: java.lang.Throwable -> L68
            monitor-exit(r6)
            if (r7 != 0) goto L67
            java.lang.Object r0 = p000X.AbstractC272018e.A05(r5)
            X.4Iy r0 = (p000X.InterfaceC90234Iy) r0
            com.facebook.auth.usersession.FbUserSession r2 = p000X.C1BN.A06(r0)
            X.0M4 r0 = r9.A07
            java.lang.Object r1 = r0.get()
            android.os.Handler r1 = (android.os.Handler) r1
            X.1he r0 = new X.1he
            r0.<init>()
            r1.post(r0)
        L67:
            return
        L68:
            r0 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L68
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000X.C1Z9.A09():void");
    }

    @Override // p000X.C45X
    public String BEC() {
        return "MqttPushServiceManager";
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ProcessVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Method arg registers not loaded: X.1ak.<init>(com.facebook.auth.usersession.FbUserSession, X.1Z9):void, class status: NOT_LOADED
        	at jadx.core.dex.nodes.MethodNode.getArgRegs(MethodNode.java:291)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.isArgUnused(ProcessVariables.java:146)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.lambda$isVarUnused$0(ProcessVariables.java:131)
        	at jadx.core.utils.ListUtils.allMatch(ListUtils.java:194)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.isVarUnused(ProcessVariables.java:131)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.processBlock(ProcessVariables.java:82)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:64)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1116)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables.removeUnusedResults(ProcessVariables.java:73)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables.visit(ProcessVariables.java:48)
        */
    @Override // p000X.C45X
    public synchronized void init() {
        /*
            r12 = this;
            monitor-enter(r12)
            r0 = 1540512798(0x5bd25c1e, float:1.1842206E17)
            int r2 = p000X.C0DX.A03(r0)     // Catch: java.lang.Throwable -> La4
            boolean r0 = r12.A03     // Catch: java.lang.Throwable -> La4
            if (r0 != 0) goto L94
            r0 = 1
            r12.A03 = r0     // Catch: java.lang.Throwable -> La4
            r0 = 65552(0x10010, float:9.1858E-41)
            java.lang.Object r1 = p000X.AbstractC272018e.A05(r0)     // Catch: java.lang.Throwable -> La4
            X.4Iy r1 = (p000X.InterfaceC90234Iy) r1     // Catch: java.lang.Throwable -> La4
            com.facebook.auth.usersession.FbUserSession r0 = p000X.C19p.A07     // Catch: java.lang.Throwable -> La4
            com.facebook.auth.usersession.FbUserSession r5 = p000X.C1BN.A06(r1)     // Catch: java.lang.Throwable -> La4
            X.0M4 r0 = r12.A09     // Catch: java.lang.Throwable -> La4
            java.lang.Object r0 = r0.get()     // Catch: java.lang.Throwable -> La4
            X.0lF r0 = (p000X.C17890lF) r0     // Catch: java.lang.Throwable -> La4
            boolean r0 = r0.A05()     // Catch: java.lang.Throwable -> La4
            if (r0 == 0) goto L9c
            X.0M4 r4 = r12.A07     // Catch: java.lang.Throwable -> La4
            java.lang.Object r1 = r4.get()     // Catch: java.lang.Throwable -> La4
            android.os.Handler r1 = (android.os.Handler) r1     // Catch: java.lang.Throwable -> La4
            X.1ak r0 = new X.1ak     // Catch: java.lang.Throwable -> La4
            r0.<init>()     // Catch: java.lang.Throwable -> La4
            r1.post(r0)     // Catch: java.lang.Throwable -> La4
            android.content.IntentFilter r8 = new android.content.IntentFilter     // Catch: java.lang.Throwable -> La4
            r8.<init>()     // Catch: java.lang.Throwable -> La4
            java.lang.String r3 = "com.facebook.rti.mqtt.intent.ACTION_WAKEUP"
            r8.addAction(r3)     // Catch: java.lang.Throwable -> La4
            r1 = 10
            X.2vI r0 = new X.2vI     // Catch: java.lang.Throwable -> La4
            r0.<init>(r5, r12, r1)     // Catch: java.lang.Throwable -> La4
            X.2tB r6 = new X.2tB     // Catch: java.lang.Throwable -> La4
            r6.<init>(r0, r3)     // Catch: java.lang.Throwable -> La4
            android.content.Context r7 = r12.A04     // Catch: java.lang.Throwable -> La4
            java.lang.Object r9 = r4.get()     // Catch: java.lang.Throwable -> La4
            android.os.Handler r9 = (android.os.Handler) r9     // Catch: java.lang.Throwable -> La4
            r11 = 0
            r10 = 0
            p000X.C03Z.A01(r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> La4
            X.0M4 r0 = r12.A06     // Catch: java.lang.Throwable -> La4
            java.lang.Object r0 = r0.get()     // Catch: java.lang.Throwable -> La4
            X.49Y r0 = (p000X.C49Y) r0     // Catch: java.lang.Throwable -> La4
            X.4DX r0 = (p000X.C4DX) r0     // Catch: java.lang.Throwable -> La4
            X.1Dq r6 = new X.1Dq     // Catch: java.lang.Throwable -> La4
            r6.<init>(r0)     // Catch: java.lang.Throwable -> La4
            r0 = 11
            X.2vI r1 = new X.2vI     // Catch: java.lang.Throwable -> La4
            r1.<init>(r5, r12, r0)     // Catch: java.lang.Throwable -> La4
            java.lang.String r0 = "ACTION_MQTT_FORCE_REBIND"
            r6.A05(r1, r0)     // Catch: java.lang.Throwable -> La4
            r1 = 12
            X.2vI r0 = new X.2vI     // Catch: java.lang.Throwable -> La4
            r0.<init>(r5, r12, r1)     // Catch: java.lang.Throwable -> La4
            r6.A05(r0, r3)     // Catch: java.lang.Throwable -> La4
            java.lang.Object r0 = r4.get()     // Catch: java.lang.Throwable -> La4
            android.os.Handler r0 = (android.os.Handler) r0     // Catch: java.lang.Throwable -> La4
            r6.A04(r0)     // Catch: java.lang.Throwable -> La4
            X.1Dr r0 = r6.A02()     // Catch: java.lang.Throwable -> La4
            r0.Cm1()     // Catch: java.lang.Throwable -> La4
        L94:
            r0 = -2135534346(0xffffffff80b654f6, float:-1.6744539E-38)
            p000X.C0DX.A09(r0, r2)     // Catch: java.lang.Throwable -> La4
            monitor-exit(r12)
            return
        L9c:
            com.google.common.base.Preconditions.checkState(r0)     // Catch: java.lang.Throwable -> La4
            X.0RU r0 = p000X.C0RU.createAndThrow()     // Catch: java.lang.Throwable -> La4
            throw r0     // Catch: java.lang.Throwable -> La4
        La4:
            r0 = move-exception
            monitor-exit(r12)     // Catch: java.lang.Throwable -> La4
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000X.C1Z9.init():void");
    }

    @Override // p000X.InterfaceC90414Jv
    public void onAppActive() {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        A04(this, "onAppActive");
        A03(this, "appActive");
        this.A0B.set(true);
        if (A08(this)) {
            A05(this, "onAppActive");
        }
    }

    @Override // p000X.InterfaceC90414Jv
    public void onAppPaused() {
    }

    @Override // p000X.InterfaceC90414Jv
    public void onAppStopped() {
        C1BN.A0B();
        A04(this, "onAppStopped");
        this.A0B.set(false);
        if (A08(this)) {
            return;
        }
        A02(this);
    }

    @Override // p000X.InterfaceC90414Jv
    public void onDeviceActive() {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        A04(this, "onDeviceActive");
        if (A08(this)) {
            A05(this, "onDeviceActive");
        }
    }

    @Override // p000X.InterfaceC90414Jv
    public void onDeviceStopped() {
        C1BN.A0B();
        A04(this, "onDeviceStopped");
        if (A08(this)) {
            return;
        }
        A02(this);
    }
}
