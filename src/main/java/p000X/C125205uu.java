package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: X.5uu */
/* loaded from: classes4.dex */
public final class C125205uu {
    public boolean A00;
    public final Map A04;
    public final Map A05;
    public final AtomicLong A06;
    public final OT2 A07;
    public final InterfaceC163457kU A08;
    public final C273418w A02 = C273518x.A00(65750);
    public final C273418w A01 = C273518x.A00(65727);
    public final C273418w A03 = C273518x.A00(115504);

    public C125205uu() {
        Map mapSynchronizedMap = Collections.synchronizedMap(new HashMap());
        C24750yX.A0C(mapSynchronizedMap);
        this.A04 = mapSynchronizedMap;
        Map mapSynchronizedMap2 = Collections.synchronizedMap(new HashMap());
        C24750yX.A0C(mapSynchronizedMap2);
        this.A05 = mapSynchronizedMap2;
        this.A06 = new AtomicLong(0L);
        this.A07 = new OT2() { // from class: X.5uv
            @Override // p000X.OT2
            public final long now() {
                return ((C0Js) this.A00.A02.A00.get()).now();
            }
        };
        this.A08 = new InterfaceC163457kU() { // from class: X.5uw
            @Override // p000X.InterfaceC163457kU
            public void Ck1(String str, String str2) {
                C24750yX.A0G(str2, 1);
                C273418w.A06(this.A00.A01).Ck2();
            }

            @Override // p000X.InterfaceC163457kU
            public void CqP(String str, String str2, Throwable th) {
                C24750yX.A0G(str, 0);
                C24750yX.A0G(str2, 1);
                ((C0NH) this.A00.A01.A00.get()).softReport(str, str2, th);
            }
        };
    }

    public static final C125245uy A00(C125205uu c125205uu, String str, int i, long j, boolean z) {
        Integer numValueOf;
        int iIntValue;
        synchronized (c125205uu) {
            long j2 = ((C1GO) C272118f.A01(65725)).A0d;
            AtomicLong atomicLong = c125205uu.A06;
            if (j2 != atomicLong.get()) {
                c125205uu.A05.clear();
                atomicLong.set(j2);
            }
        }
        synchronized (c125205uu) {
            Map map = c125205uu.A04;
            numValueOf = Integer.valueOf(i);
            Integer num = (Integer) map.get(numValueOf);
            iIntValue = num != null ? 1 + num.intValue() : 1;
            map.put(numValueOf, Integer.valueOf(iIntValue));
        }
        C110185Ej c110185Ej = (C110185Ej) C272118f.A01(66253);
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = (LightweightQuickPerformanceLogger) C272118f.A01(131128);
        InterfaceC17960lN interfaceC17960lN = (InterfaceC17960lN) C272118f.A01(131160);
        C81033pY c81033pY = (C81033pY) C272118f.A01(98443);
        C2TX c2tx = (C2TX) C272118f.A01(16795);
        Context contextA00 = FbInjector.A00();
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        C94804cE c94804cE = C94794cD.A05;
        C94794cD c94794cDA00 = c94804cE.A00();
        OT2 ot2 = c125205uu.A07;
        InterfaceC163457kU interfaceC163457kU = c125205uu.A08;
        C125235ux c125235ux = (C125235ux) c125205uu.A03.A00.get();
        synchronized (c125205uu) {
            Map map2 = c125205uu.A05;
            Integer num2 = (Integer) map2.get(numValueOf);
            map2.put(numValueOf, Integer.valueOf(num2 != null ? 1 + num2.intValue() : 1));
        }
        long j3 = c81033pY.A05;
        long j4 = c81033pY.A04;
        String str2 = c81033pY.A00;
        ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313866883506046L);
        C125245uy c125245uy = new C125245uy(c2tx, c110185Ej, c125235ux, ot2, interfaceC163457kU, c94794cDA00, fbUserSessionA06, interfaceC17960lN, lightweightQuickPerformanceLogger, str, str2, i, iIntValue, j, j3, j4, z);
        c94804cE.A00().A02(c125245uy);
        if (!c125205uu.A00) {
            c125205uu.A00 = true;
            if (!((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340387572945753L)) {
                Context contextA002 = FbInjector.A00();
                C24750yX.A0F(contextA002);
                C24750yX.A0G(contextA002, 1);
                C1Dq c1Dq = new C1Dq((C4DX) ((C49Y) C28231Dh.A01(contextA002, 65619)));
                c1Dq.A05(new InterfaceC09450Kv() { // from class: X.7Ad
                    @Override // p000X.InterfaceC09450Kv
                    public final void CO9(Context context, Intent intent, C0NL c0nl) {
                        int iA00 = C0D8.A00(-1476031057);
                        C94794cD.A05.A00().A01();
                        C0D8.A01(-1800787341, iA00);
                    }
                }, "com.facebook.common.appstate.AppStateManager.USER_LEFT_APP");
                c1Dq.A02().Cm1();
            }
        }
        return c125245uy;
    }

    public static InterfaceC140006gt A01(int i) {
        C4D5 c4d5;
        C94794cD c94794cDA00 = C94794cD.A05.A00();
        synchronized (c94794cDA00) {
            c4d5 = (C4D5) c94794cDA00.A00.get(i);
        }
        return (InterfaceC140006gt) c4d5;
    }

    @NeverInline
    public C125245uy A02(int i) {
        return A00(this, null, i, ((C0Js) this.A02.A00.get()).now(), true);
    }

    public C125245uy A03(int i) {
        return A00(this, null, i, ((C0Js) this.A02.A00.get()).now(), false);
    }
}
