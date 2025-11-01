package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quicklog.QuickPerformanceLogger;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function0;

/* renamed from: X.1T1 */
/* loaded from: classes2.dex */
public final class C1T1 {
    public C1T2 A00;
    public C1T2 A01;
    public final long A02;
    public final Context A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0B;
    public final InterfaceC90154In A0D;
    public final C4M4 A0E;
    public final InterfaceC90274Jd A0F;
    public final InterfaceC09490Kz A0G;
    public final boolean A0H;
    public final boolean A0I;
    public final boolean A0J;
    public final Context A0K;
    public final C273418w A0C = C273318u.A00(65552);
    public final C273418w A0A = C273518x.A00(131091);
    public final C273418w A0L = C273518x.A00(16494);

    public C1T1() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A0K = contextA00;
        this.A05 = C27791Ba.A00(contextA00, 131196);
        this.A03 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A06 = C273518x.A00(65725);
        this.A0J = ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A0A.A00.get())).Ac4(36313287063313361L);
        this.A0I = ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A0A.A00.get())).Ac4(36313287063378898L);
        this.A0H = ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A0A.A00.get())).Ac4(36313287065672672L);
        this.A02 = ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A0A.A00.get())).AxI(36594762039757244L);
        this.A07 = C273518x.A00(65824);
        this.A0B = C273518x.A00(65750);
        this.A08 = C273518x.A00(67806);
        this.A09 = C273518x.A00(67803);
        this.A04 = C273518x.A00(67800);
        C1T2 c1t2 = new C1T2();
        c1t2.A00 = 1;
        c1t2.A01 = 0;
        c1t2.A05 = null;
        c1t2.A06 = null;
        c1t2.A02 = 0;
        c1t2.A07 = false;
        c1t2.A04 = 0L;
        c1t2.A03 = 0L;
        this.A01 = c1t2;
        C1T2 c1t22 = new C1T2();
        c1t22.A00 = 1;
        c1t22.A01 = 0;
        c1t22.A05 = null;
        c1t22.A06 = null;
        c1t22.A02 = 0;
        c1t22.A07 = false;
        c1t22.A04 = 0L;
        c1t22.A03 = 0L;
        this.A00 = c1t22;
        this.A0G = new C62352s5(this, 0);
        this.A0F = new InterfaceC90274Jd() { // from class: X.1T3
            public C1T3() {
            }

            @Override // p000X.InterfaceC90274Jd
            public void Bu8(String str, int i, String str2) {
            }

            @Override // p000X.InterfaceC90274Jd
            public void Bu9() {
            }

            @Override // p000X.InterfaceC90274Jd
            public void BuA(String str, String str2, int i, int i2, int i3, int i4, int i5) {
                FbUserSession fbUserSession = C19p.A07;
                C1T1 c1t1 = this.A00;
                C1T1.A04(c1t1, new C82573sK(C273418w.A04(c1t1.A0C), c1t1.A01, c1t1, String.valueOf(i), String.valueOf(i2), String.valueOf(i4), String.valueOf(i3), str2, 1, i5), 1);
            }

            @Override // p000X.InterfaceC90274Jd
            public void BuB(int i, int i2, int i3) {
                C1T1 c1t1 = this.A00;
                C1T1.A04(c1t1, new C62052rZ(c1t1, c1t1.A01, String.valueOf(i), String.valueOf(i2), String.valueOf(i3), 1, 1), 1);
            }

            @Override // p000X.InterfaceC90274Jd
            public void BuC(int i, int i2, String str, int i3, String str2) {
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
                FbUserSession fbUserSession = C19p.A07;
                C1BN.A06(interfaceC90234Iy);
                C1T1 c1t1 = this.A00;
                C1T1.A04(c1t1, new C62042rY(c1t1, c1t1.A01, str, str2, 1, i, i2, i3, 1), 1);
            }
        };
        this.A0D = new C63232tZ(this, 0);
        this.A0E = new C4M4() { // from class: X.1T4
            public C1T4() {
            }

            @Override // p000X.C4M4
            public void BnA(long j, long j2, long j3, long j4) {
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
                FbUserSession fbUserSession = C19p.A07;
                C1BN.A06(interfaceC90234Iy);
                C1T1 c1t1 = this.A00;
                C1T1.A03(c1t1, new C79903nQ(c1t1, j, j2, j3, j4));
            }

            @Override // p000X.C4M4
            public void BnB() {
                FbUserSession fbUserSession = C19p.A07;
                C1T1 c1t1 = this.A00;
                C1T1.A03(c1t1, new C61862rG(12, C1BN.A06((InterfaceC90234Iy) c1t1.A0C.A00.get()), c1t1));
            }

            @Override // p000X.C4M4
            public void CDe(int i, int i2) {
                FbUserSession fbUserSession = C19p.A07;
                C1T1 c1t1 = this.A00;
                C1T1.A03(c1t1, new C61902rK(c1t1, i, C1BN.A06((InterfaceC90234Iy) c1t1.A0C.A00.get()), i2, 1));
            }

            @Override // p000X.C4M4
            public void CDf(boolean z, int i) {
            }

            @Override // p000X.C4M4
            public void CHj(int i) {
            }
        };
    }

    public static final QuickPerformanceLogger A00(C1T1 c1t1) {
        return (QuickPerformanceLogger) c1t1.A0L.A00.get();
    }

    @NeverInline
    public static final void A01(C1T2 c1t2, C1T1 c1t1, int i) {
        A02(c1t2, c1t1, i);
        A00(c1t1).markerEnd(729351308, i, (short) 2);
        c1t2.A00 = 1;
        c1t2.A01 = 0;
        c1t2.A05 = null;
        c1t2.A06 = null;
    }

    public static final void A02(C1T2 c1t2, C1T1 c1t1, int i) {
        A00(c1t1).markerAnnotate(729351308, i, "connection_count", c1t2.A00);
        A00(c1t1).markerAnnotate(729351308, i, "end_connection_state", c1t2.A07);
        A00(c1t1).markerAnnotate(729351308, i, "notification_count", c1t2.A01);
        C56902gk.A01((C1GO) C273418w.A0D(c1t1.A06), (FbNetworkManager) C273418w.A0D(c1t1.A07), A00(c1t1), 729351308, i);
        if (c1t2.A05 != null) {
            A00(c1t1).markerAnnotate(729351308, i, "atid", c1t2.A05);
        }
        if (c1t2.A06 != null) {
            A00(c1t1).markerAnnotate(729351308, i, "connection_caller", c1t2.A06);
        }
    }

    public static final void A03(C1T1 c1t1, Function0 function0) {
        if (c1t1.A0I || c1t1.A0J) {
            synchronized (c1t1) {
                function0.invoke();
            }
        }
    }

    public static final void A04(C1T1 c1t1, Function0 function0, int i) {
        if (i == 2) {
            if (!c1t1.A0I) {
                return;
            }
        } else if (!c1t1.A0J) {
            return;
        }
        synchronized (c1t1) {
            function0.invoke();
        }
    }

    public static final boolean A05(C1T1 c1t1, int i) {
        return A00(c1t1).isMarkerOn(729351308, i);
    }
}
