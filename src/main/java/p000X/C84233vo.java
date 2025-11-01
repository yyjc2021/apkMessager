package p000X;

import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.3vo */
/* loaded from: classes3.dex */
public final class C84233vo {
    public static final C84233vo A05 = new C84233vo();
    public final C06A A01 = new C06A(0);
    public final C06A A02 = new C06A(0);
    public final C84223vn A03 = C84223vn.A00;
    public final Handler A00 = new Handler(AbstractC29461Jl.A00);
    public volatile InterfaceC44591KzB A04 = new C84243vp();

    public static C118815if A00(C84233vo c84233vo, String str) {
        c84233vo.A02.remove(str);
        C118935ir c118935ir = C118935ir.A03;
        synchronized (c118935ir.A02) {
            c118935ir.A00.remove(str);
        }
        return (C118815if) c84233vo.A01.remove(str);
    }

    @NeverInline
    public static void A01(C84233vo c84233vo, C4N1 c4n1, Object obj) {
        c84233vo.A01.put(c4n1.A03(), obj);
    }

    public C82663sU A02(Context context, C4N1 c4n1, long j) {
        C82663sU c82663sU;
        C1279160u.A00();
        try {
            synchronized (this.A03) {
                if (A08(c4n1) == null) {
                    c82663sU = new C82663sU(null, false);
                } else {
                    C118815if c118815ifA06 = A06(c4n1);
                    if (c118815ifA06 != null) {
                        C118815if c118815if = new C118815if(c118815ifA06.A03, c118815ifA06.A00, j);
                        A01(this, c4n1, c118815if);
                        Object objA02 = c4n1.A02("SHOULD_REFRESH_STALE_DATA");
                        if (objA02 != null && Boolean.TRUE.equals(objA02)) {
                            this.A04.CVu(c4n1, 2);
                            c118815if.A03.ATL(2);
                        }
                        A0A(context, c4n1, j);
                        c82663sU = new C82663sU(c118815if.A03, false);
                    } else {
                        c82663sU = new C82663sU(A05(context, c4n1, j), AnonymousClass001.A0K());
                    }
                }
            }
            return c82663sU;
        } finally {
            C1279160u.A00();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C82663sU A03(C1279360w c1279360w, C4N1 c4n1) {
        InterfaceC164817mo interfaceC164817moA01;
        Context context = c1279360w.A00;
        C4N1 c4n12 = c1279360w.A01;
        boolean z = false;
        try {
            C118815if c118815ifA06 = A06(c4n1);
            if (c118815ifA06 == null) {
                if (c4n12 == null || c4n1.equals(c4n12)) {
                    C1279360w c1279360w2 = new C1279360w(context, c4n1);
                    this.A04.Cc5(c4n1);
                    interfaceC164817moA01 = c4n1.A06(c1279360w2).A01();
                } else {
                    interfaceC164817moA01 = c4n1.A06(new C1279360w(context, c4n1)).A01();
                }
                c118815ifA06 = new C118815if(interfaceC164817moA01, 0, AbstractC139986gr.A00(c4n1, 0L));
                z = true;
            } else {
                if (AbstractC139986gr.A00(c4n1, c118815ifA06.A02) == 0) {
                    c118815ifA06 = A07(c4n1);
                }
                if (c118815ifA06 == null) {
                }
            }
            try {
                this.A04.BzT(c4n1, c118815ifA06.A00, z);
                InterfaceC164817mo interfaceC164817mo = c118815ifA06.A03;
                long jA00 = AbstractC139986gr.A00(c4n1, c118815ifA06.A02);
                if (jA00 != 0) {
                    if (z) {
                        synchronized (this.A03) {
                            A01(this, c4n1, c118815ifA06);
                        }
                    }
                    if (jA00 != -1) {
                        A0A(context, c4n1, jA00);
                    }
                }
                return new C82663sU(interfaceC164817mo, Boolean.valueOf(z));
            } catch (Throwable th) {
                long jA002 = AbstractC139986gr.A00(c4n1, c118815ifA06.A02);
                if (jA002 == 0) {
                    throw th;
                }
                if (z) {
                    synchronized (this.A03) {
                        A01(this, c4n1, c118815ifA06);
                    }
                }
                if (jA002 == -1) {
                    throw th;
                }
                A0A(context, c4n1, jA002);
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x001b A[Catch: all -> 0x008f, TRY_LEAVE, TryCatch #3 {all -> 0x008f, blocks: (B:66:0x0005, B:68:0x000b, B:70:0x0015, B:72:0x001b), top: B:122:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InterfaceC164817mo A04(Context context, C4N1 c4n1) {
        int i;
        boolean z = false;
        try {
            C118815if c118815ifA06 = A06(c4n1);
            if (c118815ifA06 == null) {
                C1279360w c1279360w = new C1279360w(context, c4n1);
                this.A04.Cc5(c4n1);
                c118815ifA06 = new C118815if(c4n1.A06(c1279360w).A01(), 0, AbstractC139986gr.A00(c4n1, 0L));
                z = true;
            } else {
                if (AbstractC139986gr.A00(c4n1, c118815ifA06.A02) == 0) {
                    c118815ifA06 = A07(c4n1);
                }
                if (c118815ifA06 == null) {
                }
            }
            try {
                InterfaceC44591KzB interfaceC44591KzB = this.A04;
                int i2 = c118815ifA06.A00;
                interfaceC44591KzB.BzT(c4n1, i2, z);
                InterfaceC164817mo interfaceC164817mo = c118815ifA06.A03;
                long jA00 = AbstractC139986gr.A00(c4n1, c118815ifA06.A02);
                if (jA00 != 0) {
                    if (z) {
                        synchronized (this.A03) {
                            A01(this, c4n1, c118815ifA06);
                        }
                    }
                    if (jA00 != -1) {
                        A0A(context, c4n1, jA00);
                    }
                }
                if (!z || (i2 != 0 && i2 != 4)) {
                    i = i2 == 3 ? 2 : 0;
                    return interfaceC164817mo;
                }
                interfaceC164817mo.ATL(i);
                return interfaceC164817mo;
            } catch (Throwable th) {
                long jA002 = AbstractC139986gr.A00(c4n1, c118815ifA06.A02);
                if (jA002 == 0) {
                    throw th;
                }
                if (z) {
                    synchronized (this.A03) {
                        A01(this, c4n1, c118815ifA06);
                    }
                }
                if (jA002 == -1) {
                    throw th;
                }
                A0A(context, c4n1, jA002);
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public InterfaceC164817mo A05(Context context, C4N1 c4n1, long j) {
        this.A04.CVu(c4n1, 3);
        InterfaceC164817mo interfaceC164817moA01 = c4n1.A06(new C1279360w(context, c4n1)).A01();
        C118815if c118815if = new C118815if(interfaceC164817moA01, 3, j);
        synchronized (this.A03) {
            A01(this, c4n1, c118815if);
        }
        interfaceC164817moA01.ATL(3);
        this.A04.CLc(c4n1, c118815if.A01);
        A0A(context, c4n1, j);
        return interfaceC164817moA01;
    }

    public C118815if A06(C4N1 c4n1) {
        InterfaceC164817mo interfaceC164817mo;
        boolean z;
        String strA03 = c4n1.A03();
        synchronized (this.A03) {
            C118815if c118815if = (C118815if) this.A01.get(strA03);
            if (c118815if == null || (interfaceC164817mo = c118815if.A03) == null) {
                return null;
            }
            C4N1 c4n12 = interfaceC164817mo.AiV().A01;
            if (c4n12.A03().equals(c4n1.A03())) {
                c4n12.A09(c4n1);
                z = false;
            } else {
                A07(c4n1);
                z = true;
            }
            if (!z) {
                return c118815if;
            }
            interfaceC164817mo.destroy();
            return null;
        }
    }

    public C118815if A07(C4N1 c4n1) {
        C118815if c118815ifA00;
        synchronized (this.A03) {
            c118815ifA00 = A00(this, c4n1.A03());
        }
        return c118815ifA00;
    }

    public Long A08(C4N1 c4n1) {
        Long l;
        synchronized (this.A03) {
            l = (Long) this.A02.remove(c4n1.A03());
        }
        return l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x00b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A09(Context context, C4N1 c4n1) throws Throwable {
        C118815if c118815ifA06;
        boolean z;
        int i;
        C118815if c118815if;
        long j;
        long jA00;
        C118815if c118815if2;
        long jA002;
        C118815if c118815if3;
        C1279160u.A00();
        int i2 = 3;
        i = 3;
        i = 3;
        int i3 = 3;
        i = 3;
        i = 3;
        i = 3;
        int i4 = 3;
        int i5 = 0;
        try {
            c118815ifA06 = A06(c4n1);
            if (c118815ifA06 != null) {
                jA002 = AbstractC139986gr.A00(c4n1, c118815ifA06.A02);
                if (jA002 != 0 || c118815ifA06.A00 == 3) {
                    InterfaceC44591KzB interfaceC44591KzB = this.A04;
                    interfaceC44591KzB.CVu(c4n1, 0);
                    c118815if3 = c118815ifA06;
                    i3 = interfaceC44591KzB;
                }
                if (jA002 != 0 && jA002 != -1) {
                    A0A(context, c4n1, jA002);
                }
                C1279160u.A00();
            }
            try {
                this.A04.CVu(c4n1, 0);
                try {
                    C1279160u.A00();
                    InterfaceC164817mo interfaceC164817moA01 = c4n1.A06(new C1279360w(context, c4n1)).A01();
                    C1279160u.A00();
                    synchronized (this.A03) {
                        C118815if c118815ifA062 = A06(c4n1);
                        if (c118815ifA062 != null) {
                            interfaceC164817moA01.destroy();
                            jA002 = AbstractC139986gr.A00(c4n1, c118815ifA062.A02);
                            i5 = (jA002 > 0L ? 1 : (jA002 == 0L ? 0 : -1));
                            c118815if3 = c118815ifA062;
                            if (i5 == 0) {
                                i5 = c118815ifA062.A00;
                                c118815if3 = c118815ifA062;
                                c118815ifA06 = c118815ifA062;
                                if (i5 == 3) {
                                }
                            }
                        } else {
                            A08(c4n1);
                            C118815if c118815if4 = new C118815if(interfaceC164817moA01, 0, 0L);
                            int i6 = c118815if4.A01;
                            this.A01.put(c4n1.A03(), c118815if4);
                            interfaceC164817moA01.ATL(0);
                            this.A04.CJA(c4n1, i6);
                            jA002 = AbstractC139986gr.A00(c4n1, 0L);
                            c118815ifA06 = c118815ifA062;
                        }
                    }
                    if (jA002 != 0) {
                        A0A(context, c4n1, jA002);
                    }
                    C1279160u.A00();
                } catch (Throwable th) {
                    th = th;
                    z = true;
                    c118815if2 = c118815ifA06;
                    i2 = i4;
                    if (c118815ifA06 != null) {
                        j = c118815ifA06.A02;
                        c118815if = c118815ifA06;
                        i = i4;
                    } else {
                        j = 0;
                        c118815if = c118815if2;
                        i = i2;
                    }
                    jA00 = AbstractC139986gr.A00(c4n1, j);
                    if (jA00 != 0) {
                        if (!z) {
                        }
                        c118815if.A03.ATL(2);
                    }
                    if (jA00 != 0) {
                        A0A(context, c4n1, jA00);
                    }
                    C1279160u.A00();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                z = false;
                c118815if2 = c118815ifA06;
                j = 0;
                c118815if = c118815if2;
                i = i2;
                jA00 = AbstractC139986gr.A00(c4n1, j);
                if (jA00 != 0 ? c118815if != null : !(c118815if == null || c118815if.A00 != i)) {
                    if (!z) {
                        this.A04.CVu(c4n1, i5);
                    }
                    c118815if.A03.ATL(2);
                }
                if (jA00 != 0 && jA00 != -1) {
                    A0A(context, c4n1, jA00);
                }
                C1279160u.A00();
                throw th;
            }
            InterfaceC164817mo interfaceC164817mo = c118815if3.A03;
            interfaceC164817mo.ATL(2);
            c118815ifA06 = interfaceC164817mo;
            i4 = i3;
            if (jA002 != 0) {
            }
            C1279160u.A00();
        } catch (Throwable th3) {
            th = th3;
            c118815ifA06 = null;
        }
    }

    public void A0A(Context context, final C4N1 c4n1, long j) {
        if (j >= 0) {
            final String strA03 = c4n1.A03();
            C118935ir c118935ir = C118935ir.A03;
            synchronized (this.A03) {
                if (this.A01.containsKey(strA03) || this.A02.containsKey(strA03)) {
                    synchronized (c118935ir.A02) {
                        C06A c06a = c118935ir.A00;
                        c06a.put(strA03, Integer.valueOf(((Integer) c06a.getOrDefault(strA03, 0)).intValue() + 1));
                    }
                    if (Boolean.TRUE.equals(c4n1.A02("enable_scheduled_cleanup_removal"))) {
                        c4n1 = c4n1.A07(context.getApplicationContext(), c4n1.A05());
                    }
                    this.A00.postDelayed(new Runnable() { // from class: X.6CM
                        public static final String __redex_internal_original_name = "DataCache$1";

                        @Override // java.lang.Runnable
                        public void run() {
                            int iIntValue;
                            C118815if c118815ifA00;
                            C84233vo c84233vo = this.A00;
                            C84233vo c84233vo2 = C84233vo.A05;
                            synchronized (c84233vo.A03) {
                                C118935ir c118935ir2 = C118935ir.A03;
                                String str = strA03;
                                synchronized (c118935ir2.A02) {
                                    C06A c06a2 = c118935ir2.A00;
                                    iIntValue = ((Integer) c06a2.getOrDefault(str, AbstractC93734aB.A10())).intValue() - 1;
                                    if (iIntValue == 0) {
                                        c06a2.remove(str);
                                    } else if (iIntValue >= 1) {
                                        c06a2.put(str, Integer.valueOf(iIntValue));
                                    }
                                }
                                c118815ifA00 = iIntValue == 0 ? C84233vo.A00(c84233vo, str) : null;
                            }
                            if (c118815ifA00 != null) {
                                c84233vo.A04.BzK(c4n1, c118815ifA00.A01, c118815ifA00.A00);
                                c118815ifA00.A03.destroy();
                            }
                        }
                    }, j);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0B(C4N1 c4n1) {
        boolean z;
        String strA03 = c4n1.A03();
        synchronized (this.A03) {
            C118815if c118815if = (C118815if) this.A01.get(strA03);
            if (c118815if != null) {
                z = c118815if.A03 != null;
            }
        }
        return z;
    }

    public boolean A0C(C4N1 c4n1) {
        C1279160u.A00();
        try {
            String strA03 = c4n1.A03();
            synchronized (this.A03) {
                C06A c06a = this.A02;
                if (c06a.containsKey(strA03)) {
                    C1279160u.A00();
                    return false;
                }
                c06a.put(strA03, Long.valueOf(SystemClock.uptimeMillis()));
                C1279160u.A00();
                return true;
            }
        } catch (Throwable th) {
            C1279160u.A00();
            throw th;
        }
    }
}
