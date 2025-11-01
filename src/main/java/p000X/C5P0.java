package p000X;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* renamed from: X.5P0, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5P0 implements InterfaceC76643fi, InterfaceC76653fj {
    public static final long A0F = TimeUnit.HOURS.toMillis(2);
    public static final long A0G = TimeUnit.MINUTES.toMillis(30);
    public long A00;
    public long A01;
    public CountDownLatch A02;
    public final long A03;
    public final long A04;
    public final InterfaceC89704Gj A05;
    public final C49232Ez A06;
    public final InterfaceC164917my A07;
    public final C5P1 A08;
    public final C05E A09;
    public final InterfaceC17960lN A0A;
    public final Object A0B;
    public final Set A0C;
    public final long A0D;
    public final InterfaceC90494Kf A0E;

    public C5P0(InterfaceC89704Gj interfaceC89704Gj, InterfaceC90494Kf interfaceC90494Kf, C49232Ez c49232Ez, InterfaceC164917my interfaceC164917my, C4G8 c4g8, Executor executor, long j, long j2, long j3) {
        C24750yX.A0G(c49232Ez, 2);
        C24750yX.A0G(interfaceC89704Gj, 5);
        C24750yX.A0G(executor, 7);
        this.A07 = interfaceC164917my;
        this.A06 = c49232Ez;
        this.A0E = interfaceC90494Kf;
        this.A05 = interfaceC89704Gj;
        this.A0B = new Object();
        this.A04 = j3;
        this.A03 = j2;
        this.A01 = j2;
        this.A09 = C05E.A01();
        this.A00 = -1L;
        this.A0D = j;
        this.A08 = new C5P1();
        this.A0A = C17980lP.A00;
        this.A0C = new HashSet();
        if (c4g8 != null) {
            c4g8.CmE(this);
        }
        this.A02 = new CountDownLatch(0);
    }

    private final void A00(Integer num, long j) throws IOException {
        try {
            InterfaceC164917my interfaceC164917my = this.A07;
            Collection<InterfaceC164427m9> collectionAmQ = interfaceC164917my.AmQ();
            C24750yX.A0C(collectionAmQ);
            long jNow = this.A0A.now() + A0F;
            ArrayList arrayListA0u = AnonymousClass001.A0u(collectionAmQ.size());
            ArrayList arrayListA0u2 = AnonymousClass001.A0u(collectionAmQ.size());
            for (InterfaceC164427m9 interfaceC164427m9 : collectionAmQ) {
                if (interfaceC164427m9.getTimestamp() > jNow) {
                    arrayListA0u.add(interfaceC164427m9);
                } else {
                    arrayListA0u2.add(interfaceC164427m9);
                }
            }
            C0VB.A02(arrayListA0u2, new C187428rm(this.A06, 3));
            arrayListA0u.addAll(arrayListA0u2);
            C5P1 c5p1 = this.A08;
            long jA00 = c5p1.A00() - j;
            Iterator it = arrayListA0u.iterator();
            int i = 0;
            long j2 = 0;
            while (it.hasNext()) {
                InterfaceC164427m9 interfaceC164427m92 = (InterfaceC164427m9) it.next();
                if (j2 > jA00) {
                    break;
                }
                long jCnv = interfaceC164917my.Cnv(interfaceC164427m92);
                this.A0C.remove(interfaceC164427m92.getId());
                if (jCnv > 0) {
                    i++;
                    j2 += jCnv;
                    C54112bA c54112bAA00 = C54112bA.A00();
                    interfaceC164427m92.getId();
                    C24750yX.A0F(num);
                    c54112bAA00.A03 = num;
                    c54112bAA00.A00 = jCnv;
                    InterfaceC90494Kf interfaceC90494Kf = this.A0E;
                    if (interfaceC90494Kf != null) {
                        interfaceC90494Kf.C3k(c54112bAA00);
                    }
                    c54112bAA00.A01();
                }
            }
            c5p1.A02(-j2, -i);
            interfaceC164917my.Cjq();
        } catch (IOException e) {
            this.A05.Bfd(C5P0.class, C0RG.A06, AbstractC10760Rg.A1C("evictAboveSize: ", e), e);
            throw e;
        }
    }

    public static final boolean A01(C5P0 c5p0) {
        boolean z;
        long j;
        InterfaceC17960lN interfaceC17960lN = c5p0.A0A;
        long jNow = interfaceC17960lN.now();
        C5P1 c5p1 = c5p0.A08;
        synchronized (c5p1) {
            z = c5p1.A02;
        }
        if (z) {
            long j2 = c5p0.A00;
            if (j2 != -1 && jNow - j2 <= A0G) {
                return false;
            }
        }
        long jNow2 = interfaceC17960lN.now();
        long j3 = A0F + jNow2;
        try {
            Collection<InterfaceC164427m9> collectionAmQ = c5p0.A07.AmQ();
            C24750yX.A0C(collectionAmQ);
            long jBEF = 0;
            long jMax = -1;
            int iBEF = 0;
            boolean z2 = false;
            int i = 0;
            int i2 = 0;
            for (InterfaceC164427m9 interfaceC164427m9 : collectionAmQ) {
                i++;
                jBEF += interfaceC164427m9.BEF();
                if (interfaceC164427m9.getTimestamp() > j3) {
                    i2++;
                    iBEF += (int) interfaceC164427m9.BEF();
                    jMax = (long) Math.max(interfaceC164427m9.getTimestamp() - jNow2, jMax);
                    z2 = true;
                }
            }
            if (z2) {
                InterfaceC89704Gj interfaceC89704Gj = c5p0.A05;
                Integer num = C0RG.A0N;
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Future timestamp found in ");
                sbA0k.append(i2);
                sbA0k.append(" files , with a total size of ");
                sbA0k.append(iBEF);
                sbA0k.append(" bytes, and a maximum time delta of ");
                sbA0k.append(jMax);
                interfaceC89704Gj.Bfd(C5P0.class, num, AnonymousClass001.A0e("ms", sbA0k), null);
            }
            synchronized (c5p1) {
                try {
                    j = c5p1.A00;
                } catch (Throwable th) {
                    throw th;
                }
            }
            long j4 = i;
            if (j != j4 || c5p1.A00() != jBEF) {
                synchronized (c5p1) {
                    try {
                        c5p1.A00 = j4;
                        c5p1.A01 = jBEF;
                        c5p1.A02 = true;
                    } finally {
                    }
                }
            }
            c5p0.A00 = jNow2;
            return true;
        } catch (IOException e) {
            c5p0.A05.Bfd(C5P0.class, C0RG.A07, AbstractC10760Rg.A1C("calcFileCacheSize: ", e), e);
            return false;
        }
    }

    @Override // p000X.InterfaceC76643fi
    public void AFG() {
        InterfaceC90494Kf interfaceC90494Kf;
        synchronized (this.A0B) {
            try {
                try {
                    this.A07.AFG();
                    this.A0C.clear();
                    interfaceC90494Kf = this.A0E;
                } catch (NullPointerException e) {
                    this.A05.Bfd(C5P0.class, C0RG.A06, AbstractC10760Rg.A1C("clearAll: ", e), e);
                }
            } catch (IOException e2) {
                this.A05.Bfd(C5P0.class, C0RG.A06, AbstractC10760Rg.A1C("clearAll: ", e2), e2);
            }
            if (interfaceC90494Kf != null) {
                interfaceC90494Kf.Bua();
                this.A08.A01();
            } else {
                this.A08.A01();
            }
        }
    }

    @Override // p000X.InterfaceC76643fi
    public long AFk() {
        long jMax;
        synchronized (this.A0B) {
            try {
                long jNow = this.A0A.now();
                InterfaceC164917my interfaceC164917my = this.A07;
                Collection<InterfaceC164427m9> collectionAmQ = interfaceC164917my.AmQ();
                C24750yX.A0C(collectionAmQ);
                C5P1 c5p1 = this.A08;
                synchronized (c5p1) {
                }
                int i = 0;
                long j = 0;
                jMax = 0;
                for (InterfaceC164427m9 interfaceC164427m9 : collectionAmQ) {
                    try {
                        long jMax2 = (long) Math.max(1.0d, Math.abs(jNow - interfaceC164427m9.getTimestamp()));
                        if (jMax2 >= 5184000000L) {
                            long jCnv = interfaceC164917my.Cnv(interfaceC164427m9);
                            this.A0C.remove(interfaceC164427m9.getId());
                            if (jCnv > 0) {
                                i++;
                                j += jCnv;
                                C54112bA c54112bAA00 = C54112bA.A00();
                                interfaceC164427m9.getId();
                                c54112bAA00.A03 = C0RG.A01;
                                c54112bAA00.A00 = jCnv;
                                InterfaceC90494Kf interfaceC90494Kf = this.A0E;
                                if (interfaceC90494Kf != null) {
                                    interfaceC90494Kf.C3k(c54112bAA00);
                                }
                                c54112bAA00.A01();
                            }
                        } else {
                            jMax = (long) Math.max(jMax, jMax2);
                        }
                    } catch (IOException e) {
                        e = e;
                        this.A05.Bfd(C5P0.class, C0RG.A06, AbstractC10760Rg.A1C("clearOldEntries: ", e), e);
                        return jMax;
                    }
                }
                interfaceC164917my.Cjq();
                if (i > 0) {
                    A01(this);
                    c5p1.A02(-j, -i);
                }
            } catch (IOException e2) {
                e = e2;
                jMax = 0;
            }
        }
        return jMax;
    }

    @Override // p000X.InterfaceC76643fi
    public String B0B(InterfaceC90034Hy interfaceC90034Hy) {
        return null;
    }

    @Override // p000X.InterfaceC76643fi
    public InterfaceC76133eY BAh(InterfaceC90034Hy interfaceC90034Hy) {
        InterfaceC76133eY interfaceC76133eYBAk;
        C24750yX.A0G(interfaceC90034Hy, 0);
        C54112bA c54112bAA00 = C54112bA.A00();
        c54112bAA00.A01 = interfaceC90034Hy;
        try {
            synchronized (this.A0B) {
                ArrayList arrayListA01 = AbstractC54102b9.A01(interfaceC90034Hy);
                int size = arrayListA01.size();
                int i = 0;
                Object obj = null;
                interfaceC76133eYBAk = null;
                while (true) {
                    if (i >= size) {
                        InterfaceC90494Kf interfaceC90494Kf = this.A0E;
                        if (interfaceC90494Kf != null) {
                            interfaceC90494Kf.CFY(c54112bAA00);
                        }
                        this.A0C.remove(obj);
                    } else {
                        obj = arrayListA01.get(i);
                        if (obj == null) {
                            C24750yX.A0F(obj);
                        }
                        interfaceC76133eYBAk = this.A07.BAk(interfaceC90034Hy, (String) obj);
                        if (interfaceC76133eYBAk == null) {
                            i++;
                        } else {
                            if (obj == null) {
                                C0CO.A02(obj);
                                throw C0RU.createAndThrow();
                            }
                            InterfaceC90494Kf interfaceC90494Kf2 = this.A0E;
                            if (interfaceC90494Kf2 != null) {
                                interfaceC90494Kf2.C8U(c54112bAA00);
                            }
                            this.A0C.add(obj);
                        }
                    }
                }
            }
            return interfaceC76133eYBAk;
        } catch (IOException e) {
            this.A05.Bfd(C5P0.class, C0RG.A07, "getResource", e);
            c54112bAA00.A02 = e;
            InterfaceC90494Kf interfaceC90494Kf3 = this.A0E;
            if (interfaceC90494Kf3 != null) {
                interfaceC90494Kf3.CO7(c54112bAA00);
            }
            return null;
        } finally {
            c54112bAA00.A01();
        }
    }

    @Override // p000X.InterfaceC76643fi
    public long BEF() {
        return this.A08.A00();
    }

    @Override // p000X.InterfaceC76643fi
    public boolean BRV(InterfaceC90034Hy interfaceC90034Hy) {
        C24750yX.A0G(interfaceC90034Hy, 0);
        synchronized (this.A0B) {
            if (!BRW(interfaceC90034Hy)) {
                try {
                    ArrayList arrayListA01 = AbstractC54102b9.A01(interfaceC90034Hy);
                    int size = arrayListA01.size();
                    for (int i = 0; i < size; i++) {
                        String str = (String) arrayListA01.get(i);
                        if (this.A07.AI4(str, interfaceC90034Hy)) {
                            this.A0C.add(str);
                        }
                    }
                    return false;
                } catch (IOException unused) {
                    return false;
                }
            }
            return true;
        }
    }

    @Override // p000X.InterfaceC76643fi
    public boolean BRW(InterfaceC90034Hy interfaceC90034Hy) {
        synchronized (this.A0B) {
            ArrayList arrayListA01 = AbstractC54102b9.A01(interfaceC90034Hy);
            int size = arrayListA01.size();
            for (int i = 0; i < size; i++) {
                if (this.A0C.contains((String) arrayListA01.get(i))) {
                    return true;
                }
            }
            return false;
        }
    }

    @Override // p000X.InterfaceC76643fi
    public InterfaceC76133eY BUE(InterfaceC90034Hy interfaceC90034Hy, InterfaceC75553dF interfaceC75553dF) {
        String strA00;
        InterfaceC164917my interfaceC164917my;
        C5P1 c5p1;
        C114045Wp c114045WpAGw;
        File file;
        C54112bA c54112bAA00 = C54112bA.A00();
        c54112bAA00.A01 = interfaceC90034Hy;
        InterfaceC90494Kf interfaceC90494Kf = this.A0E;
        if (interfaceC90494Kf != null) {
            interfaceC90494Kf.Cez(c54112bAA00);
        }
        Object obj = this.A0B;
        synchronized (obj) {
            strA00 = AbstractC54102b9.A00(interfaceC90034Hy);
        }
        try {
            try {
                synchronized (obj) {
                    try {
                        boolean zA01 = A01(this);
                        interfaceC164917my = this.A07;
                        Integer num = interfaceC164917my.isExternal() ? C0RG.A01 : C0RG.A00;
                        C05E c05e = this.A09;
                        long j = this.A03;
                        c5p1 = this.A08;
                        if (c05e.A09(num, j - c5p1.A00())) {
                            this.A01 = this.A04;
                        } else {
                            this.A01 = j;
                        }
                        long jA00 = c5p1.A00();
                        if (jA00 > this.A01 && !zA01) {
                            c5p1.A01();
                            A01(this);
                        }
                        long j2 = this.A01;
                        if (jA00 > j2) {
                            A00(C0RG.A00, (j2 * 9) / 10);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                InterfaceC164117lc interfaceC164117lcBUF = interfaceC164917my.BUF(interfaceC90034Hy, strA00);
                C24750yX.A0C(interfaceC164117lcBUF);
                try {
                    interfaceC164117lcBUF.DMF(interfaceC75553dF);
                    synchronized (obj) {
                        c114045WpAGw = interfaceC164117lcBUF.AGw();
                        this.A0C.add(strA00);
                        file = c114045WpAGw.A00;
                        c5p1.A02(file.length(), 1L);
                    }
                    c54112bAA00.A00 = file.length();
                    synchronized (c5p1) {
                    }
                    if (interfaceC90494Kf != null) {
                        interfaceC90494Kf.Cf3(c54112bAA00);
                    }
                    if (!interfaceC164117lcBUF.AFA()) {
                        AbstractC17300kB.A00(C5P0.class, "Failed to delete temp file");
                    }
                    return c114045WpAGw;
                } catch (Throwable th2) {
                    if (interfaceC164117lcBUF.AFA()) {
                        throw th2;
                    }
                    AbstractC17300kB.A00(C5P0.class, "Failed to delete temp file");
                    throw th2;
                }
            } catch (IOException e) {
                c54112bAA00.A02 = e;
                if (interfaceC90494Kf != null) {
                    interfaceC90494Kf.Cf0(c54112bAA00);
                }
                InterfaceC17310kC interfaceC17310kC = AbstractC17300kB.A00;
                if (interfaceC17310kC.BYv(6)) {
                    interfaceC17310kC.mo2e(C5P0.class.getSimpleName(), "Failed inserting a file into the cache", e);
                }
                throw e;
            }
        } finally {
            c54112bAA00.A01();
        }
    }

    @Override // p000X.InterfaceC76643fi
    public void Cnz(InterfaceC90034Hy interfaceC90034Hy) {
        synchronized (this.A0B) {
            try {
                ArrayList arrayListA01 = AbstractC54102b9.A01(interfaceC90034Hy);
                int size = arrayListA01.size();
                for (int i = 0; i < size; i++) {
                    String str = (String) arrayListA01.get(i);
                    this.A07.Cnw(str);
                    this.A0C.remove(str);
                }
            } catch (IOException e) {
                this.A05.Bfd(C5P0.class, C0RG.A05, AbstractC10760Rg.A1C("delete: ", e), e);
            }
        }
    }

    @Override // p000X.InterfaceC76643fi
    public void D1M(InterfaceC90034Hy interfaceC90034Hy, String str) {
    }

    @Override // p000X.InterfaceC76653fj
    public void trimToMinimum() {
        synchronized (this.A0B) {
            A01(this);
            C5P1 c5p1 = this.A08;
            long jA00 = c5p1.A00();
            long j = this.A0D;
            if (j > 0 && jA00 > 0 && jA00 >= j) {
                double d = 1.0d - (j / jA00);
                if (d > 0.02d) {
                    try {
                        c5p1.A01();
                        A01(this);
                        long jA002 = c5p1.A00();
                        A00(C0RG.A0N, jA002 - ((long) (d * jA002)));
                    } catch (IOException e) {
                        this.A05.Bfd(C5P0.class, C0RG.A06, AbstractC10760Rg.A1C("trimBy: ", e), e);
                    }
                }
            }
        }
    }

    @Override // p000X.InterfaceC76653fj
    public void trimToNothing() {
        AFG();
    }
}
