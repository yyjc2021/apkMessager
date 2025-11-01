package p000X;

import androidx.media3.common.Timeline;
import androidx.media3.common.util.Util;
import com.google.common.base.Supplier;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;

/* renamed from: X.6N9, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6N9 implements InterfaceC55928Rse {
    public static final Supplier A08 = new C50943OhP(0);
    public static final Random A09 = new Random();
    public InterfaceC164407m7 A02;
    public String A03;
    public final Supplier A06 = A08;
    public final C6LW A05 = new C6LW();
    public final C6LS A04 = new C6LS();
    public final HashMap A07 = new HashMap();
    public Timeline A01 = Timeline.A00;
    public long A00 = -1;

    public static C6NN A00(C6N9 c6n9, C132726Lz c132726Lz, int i) {
        HashMap map = c6n9.A07;
        C6NN c6nn = null;
        long j = Long.MAX_VALUE;
        for (C6NN c6nn2 : map.values()) {
            c6nn2.A00(c132726Lz, i);
            if (c6nn2.A02(c132726Lz, i)) {
                long j2 = c6nn2.A01;
                if (j2 == -1 || j2 < j) {
                    c6nn = c6nn2;
                    j = j2;
                } else if (j2 == j && c6nn.A02 != null && c6nn2.A02 != null) {
                    c6nn = c6nn2;
                }
            }
        }
        if (c6nn != null) {
            return c6nn;
        }
        String str = (String) c6n9.A06.get();
        C6NN c6nn3 = new C6NN(c6n9, c132726Lz, str, i);
        map.put(str, c6nn3);
        return c6nn3;
    }

    private void A01(C6NK c6nk) {
        C132726Lz c132726Lz;
        if (c6nk.A07.A0D()) {
            String str = this.A03;
            if (str != null) {
                Object obj = this.A07.get(str);
                AbstractC116205dI.A01(obj);
                A02((C6NN) obj);
                return;
            }
            return;
        }
        C6NN c6nn = (C6NN) this.A07.get(this.A03);
        int i = c6nk.A01;
        C132726Lz c132726Lz2 = c6nk.A09;
        this.A03 = A00(this, c132726Lz2, i).A05;
        DJ9(c6nk);
        if (c132726Lz2 == null || !c132726Lz2.A00()) {
            return;
        }
        if (c6nn != null && c6nn.A01 == c132726Lz2.A03 && (c132726Lz = c6nn.A02) != null && c132726Lz.A00 == c132726Lz2.A00 && c132726Lz.A01 == c132726Lz2.A01) {
            return;
        }
        this.A02.BoE(A00(this, new C132726Lz(c132726Lz2.A04, -1, -1, -1, c132726Lz2.A03), i).A05);
    }

    private void A02(C6NN c6nn) {
        long j = c6nn.A01;
        if (j != -1) {
            this.A00 = j;
        }
        this.A03 = null;
    }

    @Override // p000X.InterfaceC55928Rse
    public synchronized boolean ABT(C6NK c6nk, String str) {
        C6NN c6nn = (C6NN) this.A07.get(str);
        if (c6nn == null) {
            return false;
        }
        int i = c6nk.A01;
        C132726Lz c132726Lz = c6nk.A09;
        c6nn.A00(c132726Lz, i);
        return c6nn.A02(c132726Lz, i);
    }

    @Override // p000X.InterfaceC55928Rse
    public synchronized void AUe(C6NK c6nk) {
        InterfaceC164407m7 interfaceC164407m7;
        String str = this.A03;
        if (str != null) {
            C6NN c6nn = (C6NN) this.A07.get(str);
            AbstractC116205dI.A01(c6nn);
            A02(c6nn);
        }
        Iterator itA11 = AnonymousClass001.A11(this.A07);
        while (itA11.hasNext()) {
            C6NN c6nn2 = (C6NN) itA11.next();
            itA11.remove();
            if (c6nn2.A04 && (interfaceC164407m7 = this.A02) != null) {
                interfaceC164407m7.CTk(c6nk, c6nn2.A05, false);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002c A[Catch: all -> 0x00ee, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0007, B:8:0x0011, B:10:0x0015, B:12:0x0023, B:18:0x0035, B:20:0x003f, B:22:0x0047, B:15:0x002c, B:25:0x004f, B:27:0x0059, B:29:0x005f, B:31:0x0065, B:33:0x0081, B:34:0x00c0, B:36:0x00c4, B:37:0x00ce, B:39:0x00d8, B:41:0x00dc, B:44:0x00e6, B:45:0x00ed), top: B:49:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004f A[Catch: all -> 0x00ee, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0007, B:8:0x0011, B:10:0x0015, B:12:0x0023, B:18:0x0035, B:20:0x003f, B:22:0x0047, B:15:0x002c, B:25:0x004f, B:27:0x0059, B:29:0x005f, B:31:0x0065, B:33:0x0081, B:34:0x00c0, B:36:0x00c4, B:37:0x00ce, B:39:0x00d8, B:41:0x00dc, B:44:0x00e6, B:45:0x00ed), top: B:49:0x0003 }] */
    @Override // p000X.InterfaceC55928Rse
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void DJ9(C6NK c6nk) {
        C6NN c6nn;
        InterfaceC164407m7 interfaceC164407m7 = this.A02;
        if (interfaceC164407m7 == null) {
            AbstractC116205dI.A01(interfaceC164407m7);
            throw C0RU.createAndThrow();
        }
        Timeline timeline = c6nk.A07;
        if (!timeline.A0D()) {
            C132726Lz c132726Lz = c6nk.A09;
            if (c132726Lz != null) {
                long j = c132726Lz.A03;
                HashMap map = this.A07;
                C6NN c6nn2 = (C6NN) map.get(this.A03);
                if (c6nn2 != null) {
                    long j2 = c6nn2.A01;
                    if (j2 == -1) {
                        j2 = this.A00 + 1;
                    }
                    if (j >= j2 && ((c6nn = (C6NN) map.get(this.A03)) == null || c6nn.A01 != -1 || c6nn.A00 == c6nk.A01)) {
                        int i = c6nk.A01;
                        C6NN c6nnA00 = A00(this, c132726Lz, i);
                        if (this.A03 == null) {
                            this.A03 = c6nnA00.A05;
                        }
                        if (c132726Lz != null && c132726Lz.A00()) {
                            Object obj = c132726Lz.A04;
                            C132726Lz c132726Lz2 = new C132726Lz(obj, -1, -1, c132726Lz.A00, c132726Lz.A03);
                            C6NN c6nnA002 = A00(this, c132726Lz2, i);
                            if (!c6nnA002.A04) {
                                c6nnA002.A04 = true;
                                C6LS c6ls = this.A04;
                                timeline.A0B(c6ls, obj);
                                long jMax = Math.max(0L, Util.A0C(c6ls.A02));
                                this.A02.CTh(new C6NK(timeline, c6nk.A06, c132726Lz2, c6nk.A08, i, c6nk.A00, c6nk.A04, jMax, c6nk.A02, c6nk.A05), c6nnA002.A05);
                            }
                        }
                        if (!c6nnA00.A04) {
                            c6nnA00.A04 = true;
                            this.A02.CTh(c6nk, c6nnA00.A05);
                        }
                        String str = c6nnA00.A05;
                        if (str.equals(this.A03) && !c6nnA00.A03) {
                            c6nnA00.A03 = true;
                            this.A02.CTf(c6nk, str);
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003e A[Catch: all -> 0x004c, PHI: r1
      0x003e: PHI (r1v2 boolean) = (r1v0 boolean), (r1v3 boolean) binds: [B:18:0x003c, B:16:0x0039] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x000b, B:6:0x0011, B:8:0x0017, B:10:0x0023, B:12:0x002a, B:15:0x0036, B:19:0x003e, B:20:0x0041, B:21:0x0047), top: B:27:0x0001 }] */
    @Override // p000X.InterfaceC55928Rse
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void DJB(C6NK c6nk, int i) {
        boolean z;
        AbstractC116205dI.A01(this.A02);
        boolean zA1P = AnonymousClass001.A1P(i, 5);
        Iterator itA11 = AnonymousClass001.A11(this.A07);
        while (itA11.hasNext()) {
            C6NN c6nn = (C6NN) itA11.next();
            if (c6nn.A01(c6nk)) {
                itA11.remove();
                if (c6nn.A04) {
                    String str = c6nn.A05;
                    boolean zEquals = str.equals(this.A03);
                    if (zA1P && zEquals) {
                        z = true;
                        if (!c6nn.A03) {
                        }
                    } else {
                        z = false;
                        if (zEquals) {
                            A02(c6nn);
                        }
                        this.A02.CTk(c6nk, str, z);
                    }
                }
            }
        }
        A01(c6nk);
    }

    @Override // p000X.InterfaceC55928Rse
    public synchronized void DJC(C6NK c6nk) {
        C132726Lz c132726Lz;
        InterfaceC164407m7 interfaceC164407m7 = this.A02;
        if (interfaceC164407m7 == null) {
            AbstractC116205dI.A01(interfaceC164407m7);
            throw C0RU.createAndThrow();
        }
        Timeline timeline = this.A01;
        this.A01 = c6nk.A07;
        Iterator it = this.A07.values().iterator();
        while (it.hasNext()) {
            C6NN c6nn = (C6NN) it.next();
            Timeline timeline2 = this.A01;
            int i = c6nn.A00;
            if (i < timeline.A02()) {
                C6N9 c6n9 = c6nn.A06;
                C6LW c6lw = c6n9.A05;
                timeline.A0F(c6lw, i, 0L);
                for (int i2 = c6lw.A00; i2 <= c6lw.A01; i2++) {
                    int iA06 = timeline2.A06(timeline.A0C(i2));
                    if (iA06 != -1) {
                        i = timeline2.A0E(c6n9.A04, iA06, false).A00;
                        break;
                    }
                }
                i = -1;
            } else if (i >= timeline2.A02()) {
                i = -1;
            }
            c6nn.A00 = i;
            if (i == -1 || (((c132726Lz = c6nn.A02) != null && timeline2.A06(c132726Lz.A04) == -1) || c6nn.A01(c6nk))) {
                it.remove();
                if (c6nn.A04) {
                    String str = c6nn.A05;
                    if (str.equals(this.A03)) {
                        A02(c6nn);
                    }
                    this.A02.CTk(c6nk, str, false);
                }
            }
        }
        A01(c6nk);
    }
}
