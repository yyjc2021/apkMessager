package p000X;

import android.opengl.EGLConfig;
import android.os.Handler;
import android.view.Surface;
import com.facebook.common.time.AwakeTimeSinceBootClock;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;

/* loaded from: classes10.dex */
public final class R6H implements InterfaceC55910RsC, InterfaceC56016RuM, InterfaceC55682Rmj {
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public long A04;
    public InterfaceC55992Rtt A05;
    public QjH A06;
    public TimeUnit A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public int A0B;
    public int A0C;
    public C53541QNg A0D;
    public final QYK A0E;
    public final C53777Qau A0F;
    public final AwakeTimeSinceBootClock A0G;
    public final InterfaceC55683Rmk A0H;
    public final AbstractC54072Qnj A0I;
    public final C53909QiR A0J;
    public volatile AbstractC51048OjA A0K;
    public volatile boolean A0L;

    public R6H(QYK qyk, C53777Qau c53777Qau) {
        this(null, qyk, null, c53777Qau);
    }

    private void A00() {
        synchronized (this.A0F) {
            AbstractC51048OjA abstractC51048OjA = this.A0K;
            this.A0K = null;
            if (abstractC51048OjA != null) {
                abstractC51048OjA.A02();
            }
        }
    }

    @Override // p000X.InterfaceC55910RsC
    public void AAP(InterfaceC55992Rtt interfaceC55992Rtt) {
        C193819Cy c193819CyA08;
        C8DN c8dnAkx;
        this.A05 = interfaceC55992Rtt;
        this.A08 = false;
        this.A0L = false;
        if (interfaceC55992Rtt != null) {
            C53429QGy c53429QGy = interfaceC55992Rtt.BHD().A01;
            C53777Qau c53777Qau = this.A0F;
            Object objA00 = c53777Qau.A0C;
            if (objA00 == null) {
                objA00 = c53777Qau.A00();
            }
            if (objA00 != null) {
                HashMap map = C53429QGy.A01;
                synchronized (map) {
                    R6H r6h = (R6H) map.remove(objA00);
                    if (r6h != null) {
                        r6h.A00();
                    }
                    map.put(objA00, this);
                    C52453Pnd c52453Pnd = c53429QGy.A00;
                    synchronized (c53777Qau) {
                        Surface surfaceA00 = c53777Qau.A00();
                        C06D.A02(surfaceA00);
                        if (surfaceA00.isValid()) {
                            InterfaceC55992Rtt interfaceC55992Rtt2 = this.A05;
                            if (interfaceC55992Rtt2 == null || (c8dnAkx = interfaceC55992Rtt2.Akx()) == null || (c8dnAkx.A00 & 32) == 0 || this.A00 == 7) {
                                c193819CyA08 = c52453Pnd.A00.Akx().A08(surfaceA00);
                            } else {
                                C8DN c8dnAky = c52453Pnd.A00.Aky();
                                Object obj = c8dnAky.A07;
                                if (obj != null) {
                                    synchronized (obj) {
                                        c193819CyA08 = new C193819Cy(c8dnAky);
                                        C8DN c8dn = c193819CyA08.A01;
                                        EGLConfig eGLConfigA01 = c8dn.A02;
                                        try {
                                            eGLConfigA01 = C8DN.A01(c8dn, 5);
                                        } catch (RuntimeException unused) {
                                        }
                                        c193819CyA08.A00 = C8DN.A02(eGLConfigA01, surfaceA00, c8dn);
                                    }
                                } else {
                                    c193819CyA08 = new C193819Cy(c8dnAky);
                                    C8DN c8dn2 = c193819CyA08.A01;
                                    EGLConfig eGLConfigA012 = c8dn2.A02;
                                    try {
                                        eGLConfigA012 = C8DN.A01(c8dn2, 5);
                                    } catch (RuntimeException unused2) {
                                    }
                                    c193819CyA08.A00 = C8DN.A02(eGLConfigA012, surfaceA00, c8dn2);
                                }
                            }
                            this.A0K = c193819CyA08;
                        }
                    }
                }
            }
        }
    }

    @Override // p000X.InterfaceC55910RsC
    public void AO1() {
        Handler handler;
        InterfaceC55992Rtt interfaceC55992Rtt = this.A05;
        this.A05 = null;
        this.A08 = false;
        this.A0L = false;
        if (interfaceC55992Rtt != null) {
            interfaceC55992Rtt.BHD();
            C53777Qau c53777Qau = this.A0F;
            Object objA00 = c53777Qau.A0C;
            if (objA00 == null) {
                objA00 = c53777Qau.A00();
            }
            if (objA00 != null) {
                HashMap map = C53429QGy.A01;
                synchronized (map) {
                    if (equals((R6H) map.get(objA00))) {
                        map.remove(objA00);
                    }
                    A00();
                }
            }
        }
        QjH qjH = this.A06;
        if (qjH == null || (handler = qjH.A09.A00) == null) {
            return;
        }
        handler.removeMessages(1, this);
    }

    @Override // p000X.InterfaceC56016RuM
    public int Af8() {
        return this.A00;
    }

    @Override // p000X.InterfaceC55682Rmj
    public String AlN() {
        return "GlSurfaceOutput";
    }

    @Override // p000X.InterfaceC56016RuM
    public Object Awo() {
        return this.A0F;
    }

    @Override // p000X.InterfaceC56016RuM
    public int B3k() {
        C8DN c8dnAkx;
        InterfaceC55992Rtt interfaceC55992Rtt = this.A05;
        if (interfaceC55992Rtt == null || (c8dnAkx = interfaceC55992Rtt.Akx()) == null || (c8dnAkx.A00 & 32) == 0) {
            return 3;
        }
        return this.A01;
    }

    @Override // p000X.InterfaceC56016RuM
    public int B3q() {
        int i = this.A0F.A08;
        if (i == 1) {
            return 1;
        }
        if (i != 3) {
            return i != 4 ? 0 : 4;
        }
        return 3;
    }

    @Override // p000X.InterfaceC55910RsC
    public void BTP(QjH qjH) {
        this.A06 = qjH;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005f A[Catch: all -> 0x008b, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x001f, B:8:0x0029, B:10:0x0035, B:12:0x0039, B:14:0x003f, B:18:0x004a, B:20:0x004e, B:22:0x0054, B:42:0x0089, B:26:0x005f, B:28:0x0063, B:30:0x0069, B:32:0x0071, B:34:0x0075, B:36:0x007b), top: B:47:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0071 A[Catch: all -> 0x008b, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x001f, B:8:0x0029, B:10:0x0035, B:12:0x0039, B:14:0x003f, B:18:0x004a, B:20:0x004e, B:22:0x0054, B:42:0x0089, B:26:0x005f, B:28:0x0063, B:30:0x0069, B:32:0x0071, B:34:0x0075, B:36:0x007b), top: B:47:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0088  */
    @Override // p000X.InterfaceC56016RuM
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean BWu(InterfaceC55999Ru2 interfaceC55999Ru2) {
        boolean z;
        C53777Qau c53777Qau = this.A0F;
        synchronized (c53777Qau) {
            long jA03 = this.A0J.A03(interfaceC55999Ru2.BJs(), interfaceC55999Ru2.BaT(), Integer.valueOf(c53777Qau.A0A), interfaceC55999Ru2.getTimestamp());
            if (this.A0K != null && c53777Qau.A04(jA03, interfaceC55999Ru2.getTimestamp())) {
                long timestamp = interfaceC55999Ru2.getTimestamp();
                TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                if (timestamp >= 0) {
                    TimeUnit timeUnit2 = this.A07;
                    if (timeUnit2 != null) {
                        long j = this.A04;
                        long jConvert = j >= 0 ? timeUnit.convert(j, timeUnit2) : -1L;
                        if (timestamp < jConvert) {
                            TimeUnit timeUnit3 = this.A07;
                            if (timeUnit3 != null) {
                                long j2 = this.A03;
                                if (j2 < 0 || timeUnit.convert(j2, timeUnit3) < 0) {
                                    TimeUnit timeUnit4 = this.A07;
                                    if (timeUnit4 != null) {
                                        long j3 = this.A04;
                                        long jConvert2 = j3 >= 0 ? timeUnit.convert(j3, timeUnit4) : -1L;
                                        z = timestamp >= jConvert2;
                                    }
                                }
                            }
                        } else {
                            TimeUnit timeUnit5 = this.A07;
                            if (timeUnit5 != null) {
                                long j4 = this.A03;
                                long jConvert3 = j4 >= 0 ? timeUnit.convert(j4, timeUnit5) : -1L;
                                if (timestamp > jConvert3) {
                                }
                            }
                        }
                    }
                }
            }
        }
        return z;
    }

    @Override // p000X.InterfaceC56016RuM
    public boolean BZi() {
        return this.A09;
    }

    @Override // p000X.InterfaceC56016RuM
    public boolean Bc8() {
        return this.A0F.A00;
    }

    @Override // p000X.InterfaceC56016RuM
    public Exception Bi2() {
        synchronized (this.A0F) {
            AbstractC51048OjA abstractC51048OjA = this.A0K;
            if (abstractC51048OjA == null) {
                this.A0E.A00(PhV.A0f);
                e = AnonymousClass001.A0P("Gl surface is null");
            } else {
                try {
                    abstractC51048OjA.A05();
                    return null;
                } catch (C55182Rc2 e) {
                    e = e;
                    this.A0E.A00(PhV.A0L);
                }
            }
            return e;
        }
    }

    @Override // p000X.InterfaceC56016RuM
    public void CxS(int i) {
        this.A00 = i;
    }

    @Override // p000X.InterfaceC56016RuM
    public void D21(C53541QNg c53541QNg) {
        this.A0D = c53541QNg;
    }

    @Override // p000X.InterfaceC56016RuM
    public void D5D(int i) {
        this.A01 = i;
    }

    @Override // p000X.InterfaceC56016RuM
    public C53554QNu DId(InterfaceC55999Ru2 interfaceC55999Ru2) {
        return DIf(interfaceC55999Ru2, null, null);
    }

    @Override // p000X.InterfaceC56016RuM
    public C53554QNu DIe(InterfaceC55999Ru2 interfaceC55999Ru2, AbstractC54072Qnj abstractC54072Qnj) {
        return DIf(interfaceC55999Ru2, abstractC54072Qnj, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0066 A[Catch: all -> 0x0090, TryCatch #0 {, blocks: (B:4:0x0004, B:6:0x000b, B:8:0x0011, B:9:0x0018, B:11:0x001a, B:13:0x001e, B:14:0x0026, B:18:0x003a, B:19:0x003e, B:22:0x0043, B:31:0x0066, B:32:0x0068, B:34:0x0078, B:37:0x007e, B:23:0x0057, B:17:0x0035, B:38:0x0087), top: B:43:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0078 A[Catch: all -> 0x0090, TryCatch #0 {, blocks: (B:4:0x0004, B:6:0x000b, B:8:0x0011, B:9:0x0018, B:11:0x001a, B:13:0x001e, B:14:0x0026, B:18:0x003a, B:19:0x003e, B:22:0x0043, B:31:0x0066, B:32:0x0068, B:34:0x0078, B:37:0x007e, B:23:0x0057, B:17:0x0035, B:38:0x0087), top: B:43:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007d  */
    @Override // p000X.InterfaceC56016RuM
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C53554QNu DIf(InterfaceC55999Ru2 interfaceC55999Ru2, AbstractC54072Qnj abstractC54072Qnj, Long l) {
        C53554QNu c53554QNuA09;
        AbstractC54072Qnj abstractC54072Qnj2 = abstractC54072Qnj;
        C53777Qau c53777Qau = this.A0F;
        synchronized (c53777Qau) {
            C53554QNu c53554QNuBOC = interfaceC55999Ru2.BOC();
            c53554QNuA09 = null;
            if (c53554QNuBOC == null) {
                this.A0E.A00(PhV.A0k);
            } else if (c53554QNuBOC.A00()) {
                AbstractC51048OjA abstractC51048OjA = this.A0K;
                if (abstractC51048OjA != null) {
                    this.A0C = abstractC51048OjA.A01();
                    this.A0B = abstractC51048OjA.A00();
                    long jLongValue = l != null ? l.longValue() : interfaceC55999Ru2.getTimestamp();
                    int i = c53777Qau.A0A;
                    if (i == 0) {
                        abstractC51048OjA.A04(jLongValue);
                        if (abstractC54072Qnj == null) {
                            abstractC54072Qnj2 = this.A0I;
                        }
                        int i2 = c53554QNuBOC.A01;
                        int i3 = c53554QNuBOC.A00;
                        int i4 = this.A0C;
                        int i5 = this.A0B;
                        int i6 = c53777Qau.A07;
                        if (!interfaceC55999Ru2.BXs()) {
                            boolean z = c53777Qau.A0E;
                            abstractC54072Qnj2.A0A(i2, i3, i4, i5, i6, z, false);
                            c53554QNuA09 = abstractC54072Qnj2.A09();
                        }
                    } else {
                        if (i == 2 || i == 3 || i == 4) {
                            jLongValue = this.A0J.A03(interfaceC55999Ru2.BJs(), interfaceC55999Ru2.BaT(), Integer.valueOf(c53777Qau.A0A), jLongValue);
                            abstractC51048OjA.A04(jLongValue);
                        }
                        if (abstractC54072Qnj == null) {
                        }
                        int i22 = c53554QNuBOC.A01;
                        int i32 = c53554QNuBOC.A00;
                        int i42 = this.A0C;
                        int i52 = this.A0B;
                        int i62 = c53777Qau.A07;
                        if (!interfaceC55999Ru2.BXs()) {
                        }
                    }
                }
                this.A0E.A00(PhV.A0i);
            } else {
                this.A0E.A00(PhV.A0j);
            }
        }
        return c53554QNuA09;
    }

    @Override // p000X.InterfaceC56016RuM
    public boolean contains(Object obj) {
        return this.A0F == obj;
    }

    @Override // p000X.InterfaceC55910RsC
    public void release() {
        Handler handler;
        C53777Qau c53777Qau = this.A0F;
        synchronized (c53777Qau) {
            c53777Qau.A01();
            this.A0L = false;
        }
        QjH qjH = this.A06;
        if (qjH == null || (handler = qjH.A09.A00) == null) {
            return;
        }
        handler.removeMessages(1, this);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0021 A[Catch: all -> 0x0065, TryCatch #0 {, blocks: (B:4:0x0003, B:10:0x0011, B:11:0x001c, B:13:0x0021, B:24:0x0042, B:26:0x0046, B:28:0x004a, B:29:0x0050, B:31:0x005a, B:14:0x0025, B:16:0x0029, B:19:0x002f, B:21:0x003b, B:20:0x0033, B:22:0x003e, B:30:0x0053), top: B:39:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0025 A[Catch: all -> 0x0065, TryCatch #0 {, blocks: (B:4:0x0003, B:10:0x0011, B:11:0x001c, B:13:0x0021, B:24:0x0042, B:26:0x0046, B:28:0x004a, B:29:0x0050, B:31:0x005a, B:14:0x0025, B:16:0x0029, B:19:0x002f, B:21:0x003b, B:20:0x0033, B:22:0x003e, B:30:0x0053), top: B:39:0x0003 }] */
    @Override // p000X.InterfaceC56016RuM
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void swapBuffers() {
        InterfaceC55683Rmk interfaceC55683Rmk;
        AwakeTimeSinceBootClock awakeTimeSinceBootClock;
        synchronized (this.A0F) {
            C53541QNg c53541QNg = this.A0D;
            AbstractC51048OjA abstractC51048OjA = this.A0K;
            boolean z = this.A0L;
            if (c53541QNg != null) {
                if (abstractC51048OjA != null) {
                    c53541QNg.A00(abstractC51048OjA.A01(), abstractC51048OjA.A00());
                    if (this.A0A) {
                        int i = this.A02;
                        if (i != 0) {
                            InterfaceC55992Rtt interfaceC55992Rtt = this.A05;
                            if (interfaceC55992Rtt == null) {
                                this.A0E.A00(PhV.A0g);
                            } else if (i != 1) {
                                interfaceC55992Rtt.flush();
                            } else {
                                interfaceC55992Rtt.AUb();
                            }
                        }
                        this.A08 = true;
                    } else {
                        abstractC51048OjA.A03();
                    }
                    if (!z && (interfaceC55683Rmk = this.A0H) != null && (awakeTimeSinceBootClock = this.A0G) != null) {
                        awakeTimeSinceBootClock.nowNanos();
                        interfaceC55683Rmk.C6C();
                    }
                    this.A0L = true;
                }
                this.A0E.A00(PhV.A0h);
            } else {
                if (abstractC51048OjA != null) {
                    if (this.A0A) {
                    }
                    if (!z) {
                        awakeTimeSinceBootClock.nowNanos();
                        interfaceC55683Rmk.C6C();
                    }
                    this.A0L = true;
                }
                this.A0E.A00(PhV.A0h);
            }
        }
        QjH qjH = this.A06;
        if (qjH != null) {
            qjH.A09.A00(this);
        }
    }

    public R6H(AwakeTimeSinceBootClock awakeTimeSinceBootClock, QYK qyk, InterfaceC55683Rmk interfaceC55683Rmk, C53777Qau c53777Qau) {
        AbstractC54072Qnj c51789P2u;
        this.A0E = qyk;
        this.A0F = c53777Qau;
        if (c53777Qau.A09 != 1) {
            c51789P2u = new C51788P2t();
        } else {
            c51789P2u = new C51789P2u();
        }
        this.A0I = c51789P2u;
        this.A0H = interfaceC55683Rmk;
        this.A0G = awakeTimeSinceBootClock;
        c51789P2u.A00 = "glSurfaceOutput";
        this.A0A = true;
        this.A0L = false;
        this.A02 = 0;
        this.A01 = 0;
        this.A0J = new C53909QiR();
    }

    public R6H() {
    }
}
