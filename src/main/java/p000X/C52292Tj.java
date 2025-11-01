package p000X;

import com.facebook.fury.context.ReqContext;
import dalvik.annotation.optimization.NeverInline;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;

/* renamed from: X.2Tj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C52292Tj {
    public final InterfaceC76643fi A00;
    public final C2EF A01;
    public final InterfaceC89734Gm A02;
    public final C52302Tk A03;
    public final C2EG A04;
    public final Executor A05;
    public final Function0 A06;
    public final boolean A07;
    public final boolean A08;
    public final Executor A09;

    public C52292Tj(InterfaceC76643fi interfaceC76643fi, C2EF c2ef, InterfaceC89734Gm interfaceC89734Gm, C2EG c2eg, Executor executor, Executor executor2, Function0 function0, boolean z, boolean z2) {
        C24750yX.A0G(interfaceC76643fi, 1);
        C24750yX.A0G(c2ef, 3);
        C24750yX.A0G(executor, 4);
        C24750yX.A0G(executor2, 5);
        C24750yX.A0G(interfaceC89734Gm, 6);
        this.A00 = interfaceC76643fi;
        this.A04 = c2eg;
        this.A01 = c2ef;
        this.A05 = executor;
        this.A09 = executor2;
        this.A02 = interfaceC89734Gm;
        this.A07 = z;
        this.A08 = z2;
        this.A06 = function0;
        this.A03 = new C52302Tk();
    }

    private final C53032Yd A00(final InterfaceC90034Hy interfaceC90034Hy, final AtomicBoolean atomicBoolean) {
        try {
            final ReqContext reqContextA01 = AbstractC29731Ko.A01("BufferedDiskCache_getAsync");
            return C53032Yd.A03(new Callable() { // from class: X.2Yb
                @Override // java.util.concurrent.Callable
                public /* bridge */ /* synthetic */ Object call() {
                    String strB0B;
                    Function0 function0;
                    Object obj = reqContextA01;
                    ReqContext reqContextA00 = AbstractC29731Ko.A00(obj);
                    try {
                        if (atomicBoolean.get()) {
                            throw new CancellationException();
                        }
                        C52292Tj c52292Tj = this;
                        C52302Tk c52302Tk = c52292Tj.A03;
                        InterfaceC90034Hy interfaceC90034Hy2 = interfaceC90034Hy;
                        C2CF c2cfA00 = c52302Tk.A00(interfaceC90034Hy2);
                        if (c2cfA00 != null) {
                            interfaceC90034Hy2.BMF();
                            c52292Tj.A02.CVh();
                        } else {
                            try {
                                interfaceC90034Hy2.BMF();
                                InterfaceC89734Gm interfaceC89734Gm = c52292Tj.A02;
                                interfaceC89734Gm.CVi();
                                try {
                                    interfaceC90034Hy2.BMF();
                                    InterfaceC76643fi interfaceC76643fi = c52292Tj.A00;
                                    InterfaceC76133eY interfaceC76133eYBAh = interfaceC76643fi.BAh(interfaceC90034Hy2);
                                    if (interfaceC76133eYBAh == null) {
                                        interfaceC90034Hy2.BMF();
                                        interfaceC89734Gm.C0x();
                                        return null;
                                    }
                                    interfaceC90034Hy2.BMF();
                                    interfaceC89734Gm.C0w();
                                    InputStream inputStreamCg3 = interfaceC76133eYBAh.Cg3();
                                    try {
                                        C54292bT c54292bTA00 = c52292Tj.A04.A00(inputStreamCg3, (int) interfaceC76133eYBAh.size());
                                        inputStreamCg3.close();
                                        interfaceC90034Hy2.BMF();
                                        C2D2 c2d2A03 = C2D2.A03(c54292bTA00);
                                        C24750yX.A0C(c2d2A03);
                                        try {
                                            c2cfA00 = new C2CF(c2d2A03);
                                            if ((c52292Tj.A08 || (function0 = c52292Tj.A06) == null || !((Boolean) function0.invoke()).booleanValue()) && c52292Tj.A07 && (strB0B = interfaceC76643fi.B0B(interfaceC90034Hy2)) != null) {
                                                c2cfA00.Ck4("smart_query", strB0B);
                                            }
                                        } finally {
                                            c2d2A03.close();
                                        }
                                    } catch (Throwable th) {
                                        inputStreamCg3.close();
                                        throw th;
                                    }
                                } catch (IOException e) {
                                    AbstractC17300kB.A03(C52292Tj.class, "Exception reading from cache for %s", e, interfaceC90034Hy2.BMF());
                                    interfaceC89734Gm.C0v();
                                    throw e;
                                }
                            } catch (Exception unused) {
                                return null;
                            }
                        }
                        if (!Thread.interrupted()) {
                            return c2cfA00;
                        }
                        c2cfA00.close();
                        throw new InterruptedException();
                    } catch (Throwable th2) {
                        try {
                            AbstractC29731Ko.A04(obj, th2);
                            throw th2;
                        } finally {
                            AbstractC29731Ko.A03(reqContextA00);
                        }
                    }
                }
            }, this.A05);
        } catch (Exception e) {
            C53032Yd c53032YdA01 = A01(e, "Failed to schedule disk-cache read for %s", new Object[]{interfaceC90034Hy.BMF()});
            C24750yX.A0F(c53032YdA01);
            return c53032YdA01;
        }
    }

    @NeverInline
    public static C53032Yd A01(Exception exc, String str, Object[] objArr) {
        AbstractC17300kB.A03(C52292Tj.class, str, exc, objArr);
        ExecutorService executorService = C53032Yd.A0C;
        C54082b7 c54082b7 = new C54082b7();
        c54082b7.A01(exc);
        return c54082b7.A00;
    }

    public static final boolean A02(InterfaceC90034Hy interfaceC90034Hy, C52292Tj c52292Tj) {
        C2CF c2cfA00 = c52292Tj.A03.A00(interfaceC90034Hy);
        if (c2cfA00 != null) {
            c2cfA00.close();
            interfaceC90034Hy.BMF();
            c52292Tj.A02.CVh();
            return true;
        }
        interfaceC90034Hy.BMF();
        c52292Tj.A02.CVi();
        try {
            return c52292Tj.A00.BRV(interfaceC90034Hy);
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A03(InterfaceC90034Hy interfaceC90034Hy, C52292Tj c52292Tj) {
        C52302Tk c52302Tk = c52292Tj.A03;
        synchronized (c52302Tk) {
            Map map = c52302Tk.A00;
            if (map.containsKey(interfaceC90034Hy)) {
                C2CF c2cf = (C2CF) map.get(interfaceC90034Hy);
                synchronized (c2cf) {
                    if (!c2cf.A09()) {
                        map.remove(interfaceC90034Hy);
                        AbstractC17300kB.A04(C52302Tk.class, "Found closed reference %d for key %s (%d)", Integer.valueOf(System.identityHashCode(c2cf)), interfaceC90034Hy.BMF(), Integer.valueOf(System.identityHashCode(interfaceC90034Hy)));
                        if (c52292Tj.A00.BRW(interfaceC90034Hy)) {
                            return false;
                        }
                    }
                }
            } else if (c52292Tj.A00.BRW(interfaceC90034Hy)) {
            }
        }
        return true;
    }

    public final C53032Yd A04(InterfaceC90034Hy interfaceC90034Hy) {
        C24750yX.A0G(interfaceC90034Hy, 0);
        if (A03(interfaceC90034Hy, this)) {
            C53032Yd c53032YdA02 = C53032Yd.A02(AnonymousClass001.A0K());
            C24750yX.A0F(c53032YdA02);
            return c53032YdA02;
        }
        try {
            return C53032Yd.A03(new LA0(0, interfaceC90034Hy, this, AbstractC29731Ko.A01("BufferedDiskCache_containsAsync")), this.A05);
        } catch (Exception e) {
            C53032Yd c53032YdA01 = A01(e, "Failed to schedule disk-cache read for %s", new Object[]{interfaceC90034Hy.BMF()});
            C24750yX.A0F(c53032YdA01);
            return c53032YdA01;
        }
    }

    public final C53032Yd A05(InterfaceC90034Hy interfaceC90034Hy, AtomicBoolean atomicBoolean) {
        C53032Yd c53032YdA00;
        C24750yX.A0G(interfaceC90034Hy, 0);
        if (!C2B6.A00().Bc3()) {
            C2CF c2cfA00 = this.A03.A00(interfaceC90034Hy);
            if (c2cfA00 == null) {
                return A00(interfaceC90034Hy, atomicBoolean);
            }
            interfaceC90034Hy.BMF();
            this.A02.CVh();
            C53032Yd c53032YdA02 = C53032Yd.A02(c2cfA00);
            C24750yX.A0C(c53032YdA02);
            return c53032YdA02;
        }
        C2B6.A03("BufferedDiskCache#get");
        try {
            C2CF c2cfA002 = this.A03.A00(interfaceC90034Hy);
            if (c2cfA002 != null) {
                interfaceC90034Hy.BMF();
                this.A02.CVh();
                c53032YdA00 = C53032Yd.A02(c2cfA002);
                C24750yX.A0C(c53032YdA00);
            } else {
                c53032YdA00 = A00(interfaceC90034Hy, atomicBoolean);
            }
            return c53032YdA00;
        } finally {
            C2B6.A02();
        }
    }

    public final void A06() {
        this.A03.A01();
        try {
            C24750yX.A0F(C53032Yd.A03(new CallableC62262rw(AbstractC29731Ko.A01("BufferedDiskCache_clearAll"), this, 1), this.A09));
        } catch (Exception e) {
            C24750yX.A0F(A01(e, "Failed to schedule disk-cache clear", C18N.A1Z()));
        }
    }

    public final void A07(InterfaceC90034Hy interfaceC90034Hy) {
        C24750yX.A0G(interfaceC90034Hy, 0);
        this.A03.A02(interfaceC90034Hy);
        try {
            C24750yX.A0F(C53032Yd.A03(new LA0(1, interfaceC90034Hy, this, AbstractC29731Ko.A01("BufferedDiskCache_remove")), this.A09));
        } catch (Exception e) {
            C24750yX.A0F(A01(e, "Failed to schedule disk-cache remove for %s", new Object[]{interfaceC90034Hy.BMF()}));
        }
    }

    public final void A08(final InterfaceC90034Hy interfaceC90034Hy, C2CF c2cf) {
        C24750yX.A0G(interfaceC90034Hy, 0);
        if (!C2B6.A00().Bc3()) {
            if (!c2cf.A09()) {
                throw AnonymousClass001.A0P("Check failed.");
            }
            C52302Tk c52302Tk = this.A03;
            c52302Tk.A03(interfaceC90034Hy, c2cf);
            final C2CF c2cfA01 = C2CF.A01(c2cf);
            try {
                final ReqContext reqContextA01 = AbstractC29731Ko.A01("BufferedDiskCache_putAsync");
                this.A09.execute(new Runnable() { // from class: X.5Gr
                    public static final String __redex_internal_original_name = "BufferedDiskCache$put$1$1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        Object obj = reqContextA01;
                        ReqContext reqContextA00 = AbstractC29731Ko.A00(obj);
                        try {
                            final C52292Tj c52292Tj = this;
                            final InterfaceC90034Hy interfaceC90034Hy2 = interfaceC90034Hy;
                            final C2CF c2cf2 = c2cfA01;
                            interfaceC90034Hy2.BMF();
                            try {
                                c52292Tj.A00.BUE(interfaceC90034Hy2, new InterfaceC75553dF() { // from class: X.5Gs
                                    @Override // p000X.InterfaceC75553dF
                                    public final void DM5(OutputStream outputStream) {
                                        String strA0t;
                                        Function0 function0;
                                        C24750yX.A0G(outputStream, 0);
                                        C2CF c2cf3 = c2cf2;
                                        if (c2cf3 == null) {
                                            C24750yX.A0F(c2cf3);
                                        }
                                        InputStream inputStreamA06 = c2cf3.A06();
                                        if (inputStreamA06 == null) {
                                            throw AnonymousClass001.A0O();
                                        }
                                        C52292Tj c52292Tj2 = c52292Tj;
                                        c52292Tj2.A01.A00(inputStreamA06, outputStream);
                                        InterfaceC90034Hy interfaceC90034Hy3 = interfaceC90034Hy2;
                                        if ((c52292Tj2.A08 || (function0 = c52292Tj2.A06) == null || !((Boolean) function0.invoke()).booleanValue()) && c52292Tj2.A07 && (strA0t = AbstractC93744aC.A0t("smart_query", c2cf3.A0D)) != null) {
                                            c52292Tj2.A00.D1M(interfaceC90034Hy3, strA0t);
                                        }
                                    }
                                });
                                interfaceC90034Hy2.BMF();
                            } catch (IOException e) {
                                AbstractC17300kB.A03(C52292Tj.class, "Failed to write to disk-cache for key %s", e, interfaceC90034Hy2.BMF());
                            }
                            C52302Tk c52302Tk2 = c52292Tj.A03;
                            if (c2cf2 == null) {
                                C24750yX.A0F(c2cf2);
                            }
                            c52302Tk2.A04(interfaceC90034Hy2, c2cf2);
                            if (c2cf2 != null) {
                                c2cf2.close();
                            }
                            AbstractC29731Ko.A03(reqContextA00);
                        } catch (Throwable th) {
                            try {
                                AbstractC29731Ko.A04(obj, th);
                                throw th;
                            } catch (Throwable th2) {
                                C52302Tk c52302Tk3 = this.A03;
                                InterfaceC90034Hy interfaceC90034Hy3 = interfaceC90034Hy;
                                C2CF c2cf3 = c2cfA01;
                                C24750yX.A0F(c2cf3);
                                c52302Tk3.A04(interfaceC90034Hy3, c2cf3);
                                if (c2cf3 != null) {
                                    c2cf3.close();
                                }
                                AbstractC29731Ko.A03(reqContextA00);
                                throw th2;
                            }
                        }
                    }
                });
                return;
            } catch (Exception e) {
                AbstractC17300kB.A03(C52292Tj.class, "Failed to schedule disk-cache write for %s", e, interfaceC90034Hy.BMF());
                c52302Tk.A04(interfaceC90034Hy, c2cf);
                if (c2cfA01 != null) {
                    c2cfA01.close();
                    return;
                }
                return;
            }
        }
        C2B6.A03("BufferedDiskCache#put");
        try {
            if (!c2cf.A09()) {
                throw AnonymousClass001.A0P("Check failed.");
            }
            C52302Tk c52302Tk2 = this.A03;
            c52302Tk2.A03(interfaceC90034Hy, c2cf);
            final C2CF c2cfA012 = C2CF.A01(c2cf);
            try {
                final ReqContext reqContextA012 = AbstractC29731Ko.A01("BufferedDiskCache_putAsync");
                this.A09.execute(new Runnable() { // from class: X.5Gr
                    public static final String __redex_internal_original_name = "BufferedDiskCache$put$1$1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        Object obj = reqContextA012;
                        ReqContext reqContextA00 = AbstractC29731Ko.A00(obj);
                        try {
                            final C52292Tj c52292Tj = this;
                            final InterfaceC90034Hy interfaceC90034Hy2 = interfaceC90034Hy;
                            final C2CF c2cf2 = c2cfA012;
                            interfaceC90034Hy2.BMF();
                            try {
                                c52292Tj.A00.BUE(interfaceC90034Hy2, new InterfaceC75553dF() { // from class: X.5Gs
                                    @Override // p000X.InterfaceC75553dF
                                    public final void DM5(OutputStream outputStream) {
                                        String strA0t;
                                        Function0 function0;
                                        C24750yX.A0G(outputStream, 0);
                                        C2CF c2cf3 = c2cf2;
                                        if (c2cf3 == null) {
                                            C24750yX.A0F(c2cf3);
                                        }
                                        InputStream inputStreamA06 = c2cf3.A06();
                                        if (inputStreamA06 == null) {
                                            throw AnonymousClass001.A0O();
                                        }
                                        C52292Tj c52292Tj2 = c52292Tj;
                                        c52292Tj2.A01.A00(inputStreamA06, outputStream);
                                        InterfaceC90034Hy interfaceC90034Hy3 = interfaceC90034Hy2;
                                        if ((c52292Tj2.A08 || (function0 = c52292Tj2.A06) == null || !((Boolean) function0.invoke()).booleanValue()) && c52292Tj2.A07 && (strA0t = AbstractC93744aC.A0t("smart_query", c2cf3.A0D)) != null) {
                                            c52292Tj2.A00.D1M(interfaceC90034Hy3, strA0t);
                                        }
                                    }
                                });
                                interfaceC90034Hy2.BMF();
                            } catch (IOException e2) {
                                AbstractC17300kB.A03(C52292Tj.class, "Failed to write to disk-cache for key %s", e2, interfaceC90034Hy2.BMF());
                            }
                            C52302Tk c52302Tk22 = c52292Tj.A03;
                            if (c2cf2 == null) {
                                C24750yX.A0F(c2cf2);
                            }
                            c52302Tk22.A04(interfaceC90034Hy2, c2cf2);
                            if (c2cf2 != null) {
                                c2cf2.close();
                            }
                            AbstractC29731Ko.A03(reqContextA00);
                        } catch (Throwable th) {
                            try {
                                AbstractC29731Ko.A04(obj, th);
                                throw th;
                            } catch (Throwable th2) {
                                C52302Tk c52302Tk3 = this.A03;
                                InterfaceC90034Hy interfaceC90034Hy3 = interfaceC90034Hy;
                                C2CF c2cf3 = c2cfA012;
                                C24750yX.A0F(c2cf3);
                                c52302Tk3.A04(interfaceC90034Hy3, c2cf3);
                                if (c2cf3 != null) {
                                    c2cf3.close();
                                }
                                AbstractC29731Ko.A03(reqContextA00);
                                throw th2;
                            }
                        }
                    }
                });
            } catch (Exception e2) {
                AbstractC17300kB.A03(C52292Tj.class, "Failed to schedule disk-cache write for %s", e2, interfaceC90034Hy.BMF());
                c52302Tk2.A04(interfaceC90034Hy, c2cf);
                if (c2cfA012 != null) {
                    c2cfA012.close();
                }
            }
        } finally {
            C2B6.A02();
        }
    }
}
