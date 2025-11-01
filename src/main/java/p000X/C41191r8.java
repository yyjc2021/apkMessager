package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.analytics.perf.events.events.ShowThread;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.navigation.plugins.armadillothreadview.threadviewlauncher.ArmadilloThreadViewLauncher;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.systrace.Systrace;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.1r8 */
/* loaded from: classes2.dex */
public final class C41191r8 {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A09;
    public final C41281rH A0B;
    public final C41241rD A0C;
    public final C273418w A04 = C273518x.A00(67915);
    public final C273418w A06 = C273518x.A00(66919);
    public final C273418w A07 = C273518x.A00(66920);
    public final C41201r9 A0A = (C41201r9) C272118f.A01(100097);
    public final C273418w A08 = C273518x.A00(67333);
    public final C273418w A05 = C273518x.A00(66918);

    public C41191r8(Context context, FbUserSession fbUserSession, InterfaceC875145m interfaceC875145m) {
        this.A00 = context;
        this.A01 = fbUserSession;
        C273418w c273418wA00 = C273318u.A00(67241);
        this.A09 = c273418wA00;
        this.A03 = C273318u.A00(67240);
        c273418wA00.A00.get();
        this.A0C = new C41241rD((C41221rB) C1Y5.A00("com_facebook_messaging_navigation_plugins_interfaces_threadviewlauncher_ThreadViewLauncherSpec", "All", new Object[]{fbUserSession, interfaceC875145m}));
        this.A03.A00.get();
        this.A0B = new C41281rH((C41261rF) C1Y5.A00("com_facebook_messaging_navigation_plugins_interfaces_armadillothreadviewlauncher_ArmadilloThreadViewLauncherSpec", "All", new Object[]{fbUserSession}));
        this.A02 = C273518x.A00(67762);
    }

    /* JADX WARN: Removed duplicated region for block: B:196:0x01a7 A[Catch: all -> 0x0256, TryCatch #2 {all -> 0x0256, blocks: (B:170:0x012b, B:172:0x012f, B:194:0x019f, B:196:0x01a7, B:229:0x0238, B:238:0x0252, B:239:0x0255, B:197:0x01ad, B:199:0x01b3, B:211:0x0209, B:212:0x020d, B:214:0x0215, B:235:0x0247, B:200:0x01bb, B:202:0x01c1, B:204:0x01c9, B:207:0x01dd, B:209:0x01ff, B:233:0x0245, B:173:0x0139, B:175:0x0141, B:189:0x0176, B:191:0x0191, B:193:0x019d, B:192:0x019b, B:176:0x0146, B:178:0x014c, B:180:0x0150, B:181:0x0155, B:187:0x016e, B:184:0x015b, B:186:0x016b, B:223:0x022d, B:224:0x0230, B:226:0x0232, B:227:0x0236), top: B:252:0x012b, inners: #0, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0209 A[Catch: all -> 0x0256, TRY_ENTER, TryCatch #2 {all -> 0x0256, blocks: (B:170:0x012b, B:172:0x012f, B:194:0x019f, B:196:0x01a7, B:229:0x0238, B:238:0x0252, B:239:0x0255, B:197:0x01ad, B:199:0x01b3, B:211:0x0209, B:212:0x020d, B:214:0x0215, B:235:0x0247, B:200:0x01bb, B:202:0x01c1, B:204:0x01c9, B:207:0x01dd, B:209:0x01ff, B:233:0x0245, B:173:0x0139, B:175:0x0141, B:189:0x0176, B:191:0x0191, B:193:0x019d, B:192:0x019b, B:176:0x0146, B:178:0x014c, B:180:0x0150, B:181:0x0155, B:187:0x016e, B:184:0x015b, B:186:0x016b, B:223:0x022d, B:224:0x0230, B:226:0x0232, B:227:0x0236), top: B:252:0x012b, inners: #0, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:212:0x020d A[Catch: all -> 0x0256, TryCatch #2 {all -> 0x0256, blocks: (B:170:0x012b, B:172:0x012f, B:194:0x019f, B:196:0x01a7, B:229:0x0238, B:238:0x0252, B:239:0x0255, B:197:0x01ad, B:199:0x01b3, B:211:0x0209, B:212:0x020d, B:214:0x0215, B:235:0x0247, B:200:0x01bb, B:202:0x01c1, B:204:0x01c9, B:207:0x01dd, B:209:0x01ff, B:233:0x0245, B:173:0x0139, B:175:0x0141, B:189:0x0176, B:191:0x0191, B:193:0x019d, B:192:0x019b, B:176:0x0146, B:178:0x014c, B:180:0x0150, B:181:0x0155, B:187:0x016e, B:184:0x015b, B:186:0x016b, B:223:0x022d, B:224:0x0230, B:226:0x0232, B:227:0x0236), top: B:252:0x012b, inners: #0, #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(C41191r8 c41191r8, C34041dG c34041dG, ThreadViewParams threadViewParams, boolean z) throws ClassNotFoundException {
        boolean zContains;
        long j;
        int i;
        boolean z2;
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        long j2;
        ThreadKey threadKey = threadViewParams.A08;
        EnumC141786kC enumC141786kC = threadKey.A1J() ? EnumC141786kC.A0C : z ? EnumC141786kC.A0G : null;
        String strA00 = AbstractC141016ig.A00(((C2B0) c41191r8.A08.A00.get()).A00);
        FbUserSession fbUserSession = c41191r8.A01;
        C120105lO c120105lO = (C120105lO) AbstractC29061Hl.A06(fbUserSession, 68017);
        Context context = c41191r8.A00;
        C40601pw c40601pw = (C40601pw) AbstractC29061Hl.A04(context, fbUserSession, 68132);
        C25W.A00(fbUserSession, context);
        C140056gy c140056gyA00 = AbstractC141026ih.A00();
        c140056gyA00.A0C = threadKey.A06.toString();
        String strName = threadViewParams.A0E.name();
        c140056gyA00.A09 = strName;
        c140056gyA00.A01 = Boolean.valueOf(((C462121l) c41191r8.A04.A00.get()).A01() == C21n.A04);
        if (threadKey.A1W()) {
            c140056gyA00.A0B = "SELF_OPEN";
        }
        int iHashCode = threadKey.A0z().hashCode();
        Set set = c120105lO.A01;
        synchronized (set) {
            zContains = set.contains(threadKey);
        }
        C25W.A01(c140056gyA00, new ShowThread(threadViewParams, enumC141786kC, Boolean.valueOf(zContains), strA00, iHashCode, c40601pw.A05()));
        C1ON.A00().Cjl(new com.facebook.messaging.analytics.ttrc.surface.threadview.event.ShowThread(threadKey, strName, z));
        synchronized (c41191r8.A06.A00.get()) {
            C24750yX.A0G(strName, 1);
        }
        synchronized (c41191r8.A07.A00.get()) {
        }
        C21O c21o = (C21O) AbstractC29061Hl.A04(context, fbUserSession, 66002);
        MessagingPerformanceLogger messagingPerformanceLogger = (MessagingPerformanceLogger) c41191r8.A05.A00.get();
        c21o.A00(threadKey);
        messagingPerformanceLogger.A0U(fbUserSession, threadKey, strName, null, -1);
        if (!((C34781ei) c41191r8.A02.A00.get()).A1M(fbUserSession, threadKey, threadViewParams.A03 > 0)) {
            C41241rD c41241rD = c41191r8.A0C;
            C0Kf c0Kf = C2TA.A02;
            if (c41241rD.A00(context, c0Kf, fbUserSession, threadViewParams)) {
                C34011dC c34011dC = c34041dG.A00;
                if (c34011dC.A0H()) {
                    c34011dC.A0N.BSa();
                    c34011dC.A0A();
                    return;
                }
                return;
            }
            C41271rG c41271rG = c41191r8.A0B.A00.A00;
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c41271rG.A04;
            c1ye.A05("messaging.navigation.armadillothreadviewlauncher.ArmadilloThreadViewLauncherSpec", "launchThreadView");
            try {
                if (c41271rG.A01 == null) {
                    atomicInteger.getAndIncrement();
                    c1ye.A02("messaging.navigation.armadillothreadview.threadviewlauncher.ArmadilloThreadViewLauncher");
                    try {
                        try {
                            Boolean boolBZU = c41271rG.A03.BZU("com.facebook.messaging.navigation.plugins.armadillothreadview.NavigationArmadillothreadviewKillSwitch");
                            if (boolBZU != null) {
                                zBooleanValue = boolBZU.booleanValue();
                            } else {
                                int i2 = C1Y5.A00;
                                int i3 = AbstractC141076io.A00;
                                if (i3 != i2 || (bool = AbstractC141076io.A01) == null) {
                                    if (AbstractC141076io.A01 == null || i3 != i2) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A03("messaging.navigation.armadillothreadview.NavigationArmadillothreadviewKillSwitch");
                                        try {
                                            try {
                                                AbstractC141076io.A01 = true;
                                                AbstractC141076io.A00 = i2;
                                            } finally {
                                                c1ye.A01();
                                            }
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    }
                                    zBooleanValue = AbstractC141076io.A01.booleanValue();
                                } else {
                                    zBooleanValue = bool.booleanValue();
                                }
                            }
                            if (zBooleanValue) {
                                FbUserSession fbUserSession2 = c41271rG.A02;
                                if (!((MobileConfigUnsafeContext) ((InterfaceC90164Io) ArmadilloThreadViewLauncher.A01.A00.get())).Ac4(36316448160164975L)) {
                                    c41271rG.A00 = new ArmadilloThreadViewLauncher(fbUserSession2);
                                    obj = C1Y5.A02;
                                }
                                c41271rG.A01 = obj;
                                j2 = c1ye.A00;
                                if (Systrace.A0F(j2)) {
                                    C0CT.A00(j2, -1763805368);
                                }
                            }
                            obj = C1Y5.A03;
                            c41271rG.A01 = obj;
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                            }
                        } catch (Exception e2) {
                            c41271rG.A01 = C1Y5.A03;
                            throw e2;
                        }
                    } catch (Throwable th) {
                        th = th;
                        j = c1ye.A00;
                        if (!Systrace.A0F(j)) {
                            throw th;
                        }
                        i = -1763805368;
                        C0CT.A00(j, i);
                        throw th;
                    }
                }
                if (c41271rG.A01 != C1Y5.A03) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.navigation.armadillothreadview.threadviewlauncher.ArmadilloThreadViewLauncher", "launchThreadView");
                    try {
                        try {
                            if (EnumC28021Bz.A1r == threadViewParams.A0E) {
                                ThreadKey threadKey2 = threadViewParams.A08;
                                if (ThreadKey.A0q(threadKey2) || !C18N.A1X((InterfaceC90164Io) C273418w.A0D(ArmadilloThreadViewLauncher.A01), 36321907062229423L)) {
                                    ((C2BR) AbstractC272018e.A08(context, null, 66826)).A00(context, fbUserSession, C18N.A0a(String.valueOf(threadKey2.A02))).A02(new ENA(context, fbUserSession, c34041dG, threadViewParams));
                                    z2 = true;
                                    if (c0Kf.test(Boolean.valueOf(z2))) {
                                        C18P.A18(c1ye);
                                        if (z2) {
                                            return;
                                        }
                                    } else {
                                        long j3 = c1ye.A00;
                                        if (Systrace.A0F(j3)) {
                                            C0CT.A00(j3, 820237276);
                                        }
                                    }
                                } else {
                                    z2 = false;
                                    if (c0Kf.test(Boolean.valueOf(z2))) {
                                    }
                                }
                            } else {
                                z2 = false;
                                if (c0Kf.test(Boolean.valueOf(z2))) {
                                }
                            }
                        } catch (Exception e3) {
                            throw e3;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        j = c1ye.A00;
                        if (!Systrace.A0F(j)) {
                            throw th;
                        }
                        i = 820237276;
                        C0CT.A00(j, i);
                        throw th;
                    }
                }
            } finally {
                c1ye.A00();
            }
        }
        C34011dC.A05(c34041dG.A00, threadViewParams);
    }
}
