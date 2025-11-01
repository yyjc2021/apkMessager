package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.google.common.util.concurrent.ListenableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.Executor;

/* renamed from: X.18w */
/* loaded from: classes2.dex */
public final class C273418w implements C0M4 {
    public final C0M4 A00;

    public C273418w(C0M4 c0m4) {
        this.A00 = c0m4;
    }

    public static long A00(C273418w c273418w) {
        return ((InterfaceC17960lN) c273418w.A00.get()).now();
    }

    public static long A01(C273418w c273418w) {
        return ((C0Js) c273418w.A00.get()).now();
    }

    public static AbstractC62122ri A02(C70343Kp c70343Kp, String str) {
        C35291fi c35291fi = (C35291fi) c70343Kp.A00.A00.get();
        if (C66282zI.A00 == null) {
            synchronized (C66282zI.class) {
                if (C66282zI.A00 == null) {
                    C66282zI.A00 = new C66282zI(c35291fi);
                }
            }
        }
        return C66282zI.A00.A00.A3q(str);
    }

    public static InterfaceC12540aG A03(C273418w c273418w) {
        return (InterfaceC12540aG) c273418w.A00.get();
    }

    public static FbUserSession A04(C273418w c273418w) {
        return C1BN.A06((InterfaceC90234Iy) c273418w.A00.get());
    }

    public static FbUserSession A05(C273418w c273418w) {
        return ((C19p) c273418w.A00.get()).A02();
    }

    @NeverInline
    public static C0NH A06(C273418w c273418w) {
        return (C0NH) c273418w.A00.get();
    }

    public static C1CI A07(C273418w c273418w) {
        return (C1CI) c273418w.A00.get();
    }

    @NeverInline
    public static InterfaceC90164Io A08(C273418w c273418w) {
        return C53222Yx.A00((C53222Yx) c273418w.A00.get());
    }

    public static InterfaceC90164Io A09(C273418w c273418w) {
        c273418w.A00.get();
        return C1CO.A08();
    }

    public static C48c A0A(C273418w c273418w) {
        return ((FbSharedPreferences) c273418w.A00.get()).edit();
    }

    public static FbSharedPreferences A0B(C273418w c273418w) {
        return (FbSharedPreferences) c273418w.A00.get();
    }

    public static QuickPerformanceLogger A0C(C273418w c273418w) {
        return (QuickPerformanceLogger) c273418w.A00.get();
    }

    public static Object A0D(C273418w c273418w) {
        return c273418w.A00.get();
    }

    public static Executor A0E(C273418w c273418w) {
        return (Executor) c273418w.A00.get();
    }

    @NeverInline
    public static void A0F(C1IR c1ir, C273418w c273418w) {
        ((C1IT) c273418w.A00.get()).A03(c1ir, "KeepExisting");
    }

    public static void A0G(C273418w c273418w) {
        c273418w.A00.get();
    }

    @NeverInline
    public static void A0H(C273418w c273418w) {
        ((InterfaceC17960lN) c273418w.A00.get()).now();
    }

    @NeverInline
    public static void A0I(C273418w c273418w, int i) {
        ((C29321Iv) c273418w.A00.get()).A05(i, (short) 2);
    }

    public static void A0J(C273418w c273418w, C4LW c4lw, ListenableFuture listenableFuture) {
        C1E6.A0E(c4lw, listenableFuture, (Executor) c273418w.A00.get());
    }

    public static boolean A0K(C273418w c273418w) {
        return ((Boolean) c273418w.A00.get()).booleanValue();
    }

    public final Object A0L() {
        return this.A00.get();
    }

    public final Object A0M() {
        return this.A00.get();
    }

    @Override // p000X.C0M4, p000X.InterfaceC12750aj
    public Object get() {
        return this.A00.get();
    }
}
