package p000X;

import android.os.Looper;
import android.util.SparseArray;
import androidx.media3.common.DrmInitData;
import com.facebook.common.dextricks.OdexSchemeArtXdex;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.io.EOFException;

/* renamed from: X.6Nw */
/* loaded from: classes4.dex */
public final class C133216Nw implements InterfaceC55965RtN {
    public int A00;
    public int A02;
    public int A03;
    public int A04;
    public long A07;
    public C132756Mc A09;
    public C132756Mc A0A;
    public InterfaceC55972RtY A0B;
    public InterfaceC161237gn A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public C132756Mc A0O;
    public final C6N2 A0Q;
    public final C6N3 A0R;
    public final C133356Ol A0S;
    public final C133376On A0U = new C133376On();
    public int A01 = SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
    public int[] A0K = new int[SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE];
    public long[] A0L = new long[SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE];
    public long[] A0M = new long[SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE];
    public int[] A0I = new int[SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE];
    public int[] A0J = new int[SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE];
    public C133386Oo[] A0N = new C133386Oo[SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE];
    public final C133396Op A0T = new C133396Op(new C50939OhL(0));
    public long A08 = Long.MIN_VALUE;
    public long A05 = Long.MIN_VALUE;
    public long A06 = Long.MIN_VALUE;
    public boolean A0H = true;
    public boolean A0P = true;

    public C133216Nw(C6N2 c6n2, C6N3 c6n3, InterfaceC163387kN interfaceC163387kN) {
        this.A0R = c6n3;
        this.A0Q = c6n2;
        this.A0S = new C133356Ol(interfaceC163387kN);
    }

    private int A00(int i, int i2, long j, boolean z) {
        int i3 = -1;
        for (int i4 = 0; i4 < i2; i4++) {
            long j2 = this.A0M[i];
            if (j2 > j) {
                break;
            }
            if (!z || (this.A0I[i] & 1) != 0) {
                i3 = i4;
                if (j2 == j) {
                    break;
                }
            }
            i++;
            if (i == this.A01) {
                i = 0;
            }
        }
        return i3;
    }

    private long A01(int i) {
        long jMax = Long.MIN_VALUE;
        if (i != 0) {
            int i2 = this.A04 + (i - 1);
            int i3 = this.A01;
            if (i2 >= i3) {
                i2 -= i3;
            }
            for (int i4 = 0; i4 < i; i4++) {
                jMax = Math.max(jMax, this.A0M[i2]);
                if ((this.A0I[i2] & 1) != 0) {
                    break;
                }
                i2--;
                if (i2 == -1) {
                    i2 = i3 - 1;
                }
            }
        }
        return jMax;
    }

    public static long A02(C133216Nw c133216Nw, int i) {
        c133216Nw.A05 = Math.max(c133216Nw.A05, c133216Nw.A01(i));
        c133216Nw.A02 -= i;
        int i2 = c133216Nw.A00 + i;
        c133216Nw.A00 = i2;
        int i3 = c133216Nw.A04 + i;
        c133216Nw.A04 = i3;
        int i4 = c133216Nw.A01;
        if (i3 >= i4) {
            c133216Nw.A04 = i3 - i4;
        }
        int i5 = c133216Nw.A03 - i;
        c133216Nw.A03 = i5;
        if (i5 < 0) {
            c133216Nw.A03 = 0;
        }
        C133396Op c133396Op = c133216Nw.A0T;
        int i6 = 0;
        while (true) {
            SparseArray sparseArray = c133396Op.A01;
            if (i6 >= sparseArray.size() - 1 || i2 < sparseArray.keyAt(i6 + 1)) {
                break;
            }
            c133396Op.A02.accept(sparseArray.valueAt(i6));
            sparseArray.removeAt(i6);
            int i7 = c133396Op.A00;
            if (i7 > 0) {
                c133396Op.A00 = i7 - 1;
            }
            i6++;
        }
        if (c133216Nw.A02 != 0) {
            return c133216Nw.A0L[c133216Nw.A04];
        }
        int i8 = c133216Nw.A04;
        if (i8 == 0) {
            i8 = c133216Nw.A01;
        }
        return c133216Nw.A0L[i8 - 1] + c133216Nw.A0J[r1];
    }

    public static void A03(C133216Nw c133216Nw, boolean z) {
        SparseArray sparseArray;
        C133356Ol c133356Ol = c133216Nw.A0S;
        C133356Ol.A04(c133356Ol.A01, c133356Ol);
        C133366Om c133366Om = c133356Ol.A01;
        if (c133366Om.A03 != null) {
            AbstractC116205dI.A06(false);
            throw C0RU.createAndThrow();
        }
        c133366Om.A01 = 0L;
        c133366Om.A00 = OdexSchemeArtXdex.STATE_DO_PERIODIC_PGO_COMP_FINISHED;
        c133356Ol.A02 = c133366Om;
        c133356Ol.A03 = c133366Om;
        c133356Ol.A00 = 0L;
        c133356Ol.A05.DFz();
        c133216Nw.A02 = 0;
        c133216Nw.A00 = 0;
        c133216Nw.A04 = 0;
        c133216Nw.A03 = 0;
        c133216Nw.A0P = true;
        c133216Nw.A08 = Long.MIN_VALUE;
        c133216Nw.A05 = Long.MIN_VALUE;
        c133216Nw.A06 = Long.MIN_VALUE;
        c133216Nw.A0D = false;
        C133396Op c133396Op = c133216Nw.A0T;
        int i = 0;
        while (true) {
            sparseArray = c133396Op.A01;
            if (i >= sparseArray.size()) {
                break;
            }
            c133396Op.A02.accept(sparseArray.valueAt(i));
            i++;
        }
        c133396Op.A00 = -1;
        sparseArray.clear();
        if (z) {
            c133216Nw.A0O = null;
            c133216Nw.A0A = null;
            c133216Nw.A0H = true;
        }
    }

    public final synchronized int A04(long j, boolean z) {
        int iA00;
        int i = this.A03;
        int i2 = this.A04 + i;
        int i3 = this.A01;
        if (i2 >= i3) {
            i2 -= i3;
        }
        int i4 = this.A02;
        if ((i != i4) && j >= this.A0M[i2]) {
            if (j <= this.A06 || !z) {
                iA00 = A00(i2, i4 - i, j, true);
                if (iA00 == -1) {
                }
            } else {
                iA00 = i4 - i;
            }
            return iA00;
        }
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:119:0x0088, code lost:
    
        if (r6 != r10.A09) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x0104, code lost:
    
        if (r5 == false) goto L160;
     */
    /* JADX WARN: Removed duplicated region for block: B:122:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0091 A[Catch: all -> 0x010d, TryCatch #0 {, blocks: (B:90:0x000b, B:92:0x0013, B:94:0x0022, B:96:0x0026, B:98:0x002f, B:99:0x0030, B:101:0x0034, B:103:0x003b, B:105:0x0044, B:111:0x0076, B:107:0x004c, B:109:0x005e, B:110:0x0063, B:120:0x008a, B:124:0x0093, B:126:0x009b, B:127:0x00ab, B:131:0x00b8, B:134:0x00bf, B:136:0x00c5, B:138:0x00d3, B:123:0x0091, B:113:0x007c, B:115:0x0080, B:118:0x0086, B:145:0x00dc), top: B:165:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x009b A[Catch: all -> 0x010d, TryCatch #0 {, blocks: (B:90:0x000b, B:92:0x0013, B:94:0x0022, B:96:0x0026, B:98:0x002f, B:99:0x0030, B:101:0x0034, B:103:0x003b, B:105:0x0044, B:111:0x0076, B:107:0x004c, B:109:0x005e, B:110:0x0063, B:120:0x008a, B:124:0x0093, B:126:0x009b, B:127:0x00ab, B:131:0x00b8, B:134:0x00bf, B:136:0x00c5, B:138:0x00d3, B:123:0x0091, B:113:0x007c, B:115:0x0080, B:118:0x0086, B:145:0x00dc), top: B:165:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x00d3 A[Catch: all -> 0x010d, TRY_LEAVE, TryCatch #0 {, blocks: (B:90:0x000b, B:92:0x0013, B:94:0x0022, B:96:0x0026, B:98:0x002f, B:99:0x0030, B:101:0x0034, B:103:0x003b, B:105:0x0044, B:111:0x0076, B:107:0x004c, B:109:0x005e, B:110:0x0063, B:120:0x008a, B:124:0x0093, B:126:0x009b, B:127:0x00ab, B:131:0x00b8, B:134:0x00bf, B:136:0x00c5, B:138:0x00d3, B:123:0x0091, B:113:0x007c, B:115:0x0080, B:118:0x0086, B:145:0x00dc), top: B:165:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x00e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int A05(C6KI c6ki, C6KH c6kh, int i, boolean z) {
        C132756Mc c132756Mc;
        C132756Mc c132756Mc2;
        DrmInitData drmInitData;
        C6N3 c6n3;
        C132756Mc c132756Mc3;
        InterfaceC55972RtY interfaceC55972RtY;
        boolean z2 = (i & 2) != 0;
        C133376On c133376On = this.A0U;
        synchronized (this) {
            c6ki.A03 = false;
            int i2 = this.A03;
            if (i2 == this.A02) {
                if (z || this.A0D) {
                    ((AbstractC50902Ogg) c6ki).A00 = 4;
                    if (!c6ki.A00(4)) {
                    }
                    return -4;
                }
                c132756Mc = this.A0A;
                if (c132756Mc != null) {
                    if (!z2) {
                    }
                    c132756Mc2 = this.A09;
                    if (c132756Mc2 != null) {
                    }
                    this.A09 = c132756Mc;
                    DrmInitData drmInitData2 = c132756Mc.A0T;
                    c6n3 = this.A0R;
                    if (c6n3 == null) {
                    }
                    c6kh.A00 = c132756Mc3;
                    c6kh.A01 = this.A0B;
                    if (c6n3 != null) {
                        interfaceC55972RtY = this.A0B;
                        C6N2 c6n2 = this.A0Q;
                        InterfaceC55972RtY interfaceC55972RtYA3t = c6n3.A3t(c132756Mc, c6n2);
                        this.A0B = interfaceC55972RtYA3t;
                        c6kh.A01 = interfaceC55972RtYA3t;
                        if (interfaceC55972RtY != null) {
                        }
                    }
                    return -5;
                }
                return -3;
            }
            c132756Mc = ((C6P9) this.A0T.A00(this.A00 + i2)).A00;
            if (!z2 && c132756Mc == this.A09) {
                int i3 = this.A04 + this.A03;
                int i4 = this.A01;
                if (i3 >= i4) {
                    i3 -= i4;
                }
                InterfaceC55972RtY interfaceC55972RtY2 = this.A0B;
                if (interfaceC55972RtY2 != null && interfaceC55972RtY2.BFJ() != 4 && ((this.A0I[i3] & Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING) != 0 || !this.A0B.ChM())) {
                    c6ki.A03 = true;
                    return -3;
                }
                int i5 = this.A0I[i3];
                ((AbstractC50902Ogg) c6ki).A00 = i5;
                long j = this.A0M[i3];
                c6ki.A00 = j;
                if (j < this.A08) {
                    ((AbstractC50902Ogg) c6ki).A00 = Integer.MIN_VALUE | i5;
                }
                c133376On.A00 = this.A0J[i3];
                c133376On.A01 = this.A0L[i3];
                c133376On.A02 = this.A0N[i3];
                if (!c6ki.A00(4)) {
                    z = (i & 1) != 0;
                    if ((i & 4) == 0) {
                        C133356Ol c133356Ol = this.A0S;
                        C133366Om c133366Om = c133356Ol.A02;
                        C6OJ c6oj = c133356Ol.A04;
                        if (!z) {
                            c133356Ol.A02 = C133356Ol.A01(c6oj, c6ki, c133366Om, c133376On);
                            this.A03++;
                            return -4;
                        }
                        C133356Ol.A01(c6oj, c6ki, c133366Om, c133376On);
                    }
                }
                return -4;
            }
            c132756Mc2 = this.A09;
            if (c132756Mc2 != null) {
                z = true;
                drmInitData = null;
            } else {
                drmInitData = c132756Mc2.A0T;
            }
            this.A09 = c132756Mc;
            DrmInitData drmInitData22 = c132756Mc.A0T;
            c6n3 = this.A0R;
            if (c6n3 == null) {
                int iAh6 = c6n3.Ah6(c132756Mc);
                C133136No c133136No = new C133136No(c132756Mc);
                c133136No.A05 = iAh6;
                c132756Mc3 = new C132756Mc(c133136No);
            } else {
                c132756Mc3 = c132756Mc;
            }
            c6kh.A00 = c132756Mc3;
            c6kh.A01 = this.A0B;
            if (c6n3 != null && ((z || !AbstractC57752iI.A00(drmInitData, drmInitData22)) && Looper.myLooper() != null)) {
                interfaceC55972RtY = this.A0B;
                C6N2 c6n22 = this.A0Q;
                InterfaceC55972RtY interfaceC55972RtYA3t2 = c6n3.A3t(c132756Mc, c6n22);
                this.A0B = interfaceC55972RtYA3t2;
                c6kh.A01 = interfaceC55972RtYA3t2;
                if (interfaceC55972RtY != null) {
                    interfaceC55972RtY.Cmj(c6n22);
                }
            }
            return -5;
        }
    }

    public final synchronized long A06() {
        return this.A02 == 0 ? Long.MIN_VALUE : this.A0M[this.A04];
    }

    public final synchronized long A07() {
        return this.A06;
    }

    public void A08() throws C155117Mh {
        InterfaceC55972RtY interfaceC55972RtY = this.A0B;
        if (interfaceC55972RtY == null || interfaceC55972RtY.BFJ() != 1) {
            return;
        }
        C155117Mh c155117MhAmY = this.A0B.AmY();
        AbstractC116205dI.A01(c155117MhAmY);
        throw c155117MhAmY;
    }

    public void A09() {
        A0B();
        InterfaceC55972RtY interfaceC55972RtY = this.A0B;
        if (interfaceC55972RtY != null) {
            interfaceC55972RtY.Cmj(this.A0Q);
            this.A0B = null;
            this.A09 = null;
        }
    }

    public void A0A() {
        A03(this, true);
        InterfaceC55972RtY interfaceC55972RtY = this.A0B;
        if (interfaceC55972RtY != null) {
            interfaceC55972RtY.Cmj(this.A0Q);
            this.A0B = null;
            this.A09 = null;
        }
    }

    public final void A0B() {
        long jA02;
        C133356Ol c133356Ol = this.A0S;
        synchronized (this) {
            int i = this.A02;
            jA02 = i == 0 ? -1L : A02(this, i);
        }
        c133356Ol.A05(jA02);
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0C(int i) {
        boolean z;
        long j;
        C133356Ol c133356Ol = this.A0S;
        int i2 = this.A00;
        int i3 = this.A02;
        int i4 = (i2 + i3) - i;
        boolean z2 = false;
        if (i4 >= 0) {
            z = i4 <= i3 - this.A03;
        }
        AbstractC116205dI.A05(z);
        int i5 = this.A02 - i4;
        this.A02 = i5;
        this.A06 = Math.max(this.A05, A01(i5));
        if (i4 == 0 && this.A0D) {
            z2 = true;
        }
        this.A0D = z2;
        C133396Op c133396Op = this.A0T;
        SparseArray sparseArray = c133396Op.A01;
        int size = sparseArray.size();
        while (true) {
            size--;
            if (size < 0 || i >= sparseArray.keyAt(size)) {
                break;
            }
            c133396Op.A02.accept(sparseArray.valueAt(size));
            sparseArray.removeAt(size);
        }
        c133396Op.A00 = sparseArray.size() > 0 ? Math.min(c133396Op.A00, sparseArray.size() - 1) : -1;
        int i6 = this.A02;
        if (i6 != 0) {
            int i7 = this.A04 + (i6 - 1);
            int i8 = this.A01;
            if (i7 >= i8) {
                i7 -= i8;
            }
            j = this.A0L[i7] + this.A0J[i7];
        } else {
            j = 0;
        }
        AbstractC116205dI.A05(j <= c133356Ol.A00);
        c133356Ol.A00 = j;
        if (j != 0) {
            C133366Om c133366Om = c133356Ol.A01;
            if (j != c133366Om.A01) {
                while (j > c133366Om.A00) {
                    c133366Om = c133366Om.A02;
                }
                C133366Om c133366Om2 = c133366Om.A02;
                AbstractC116205dI.A01(c133366Om2);
                C133356Ol.A04(c133366Om2, c133356Ol);
                C133366Om c133366Om3 = new C133366Om(c133366Om.A00);
                c133366Om.A02 = c133366Om3;
                if (c133356Ol.A00 == c133366Om.A00) {
                    c133366Om = c133366Om3;
                }
                c133356Ol.A03 = c133366Om;
                if (c133356Ol.A02 == c133366Om2) {
                    c133356Ol.A02 = c133366Om3;
                    return;
                }
                return;
            }
        }
        C133356Ol.A04(c133356Ol.A01, c133356Ol);
        C133366Om c133366Om4 = new C133366Om(c133356Ol.A00);
        c133356Ol.A01 = c133366Om4;
        c133356Ol.A02 = c133366Om4;
        c133356Ol.A03 = c133366Om4;
    }

    public final synchronized void A0D(int i) {
        if (i >= 0) {
            int i2 = this.A03 + i;
            if (i2 <= this.A02) {
                this.A03 = i2;
            }
        }
        AbstractC116205dI.A05(false);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0028 A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0E(long j, boolean z, boolean z2) {
        long jA02;
        int i;
        C133356Ol c133356Ol = this.A0S;
        synchronized (this) {
            int i2 = this.A02;
            if (i2 != 0) {
                long[] jArr = this.A0M;
                int i3 = this.A04;
                if (j < jArr[i3]) {
                    jA02 = -1;
                } else {
                    if (z2 && (i = this.A03) != i2) {
                        i2 = i + 1;
                    }
                    int iA00 = A00(i3, i2, j, z);
                    if (iA00 != -1) {
                        jA02 = A02(this, iA00);
                    }
                }
            }
        }
        c133356Ol.A05(jA02);
    }

    public final synchronized boolean A0F(long j, boolean z) {
        int iA00;
        this.A03 = 0;
        C133356Ol c133356Ol = this.A0S;
        c133356Ol.A02 = c133356Ol.A01;
        int i = this.A04;
        int i2 = this.A01;
        if (i >= i2) {
            i -= i2;
        }
        int i3 = this.A02;
        if (0 == i3 || j < this.A0M[i] || ((j > this.A06 && !z) || (iA00 = A00(i, i3, j, true)) == -1)) {
            return false;
        }
        this.A08 = j;
        this.A03 = iA00;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized boolean A0G(boolean z) {
        boolean z2;
        C132756Mc c132756Mc;
        int i = this.A03;
        z2 = true;
        if (i != this.A02) {
            if (((C6P9) this.A0T.A00(this.A00 + i)).A00 == this.A09) {
                int i2 = this.A04 + this.A03;
                int i3 = this.A01;
                if (i2 >= i3) {
                    i2 -= i3;
                }
                InterfaceC55972RtY interfaceC55972RtY = this.A0B;
                if (interfaceC55972RtY == null || interfaceC55972RtY.BFJ() == 4 || ((this.A0I[i2] & Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING) == 0 && this.A0B.ChM())) {
                    z2 = true;
                }
            }
        } else if (!z && !this.A0D && ((c132756Mc = this.A0A) == null || c132756Mc == this.A09)) {
            z2 = false;
        }
        return z2;
    }

    @Override // p000X.InterfaceC55965RtN
    public /* synthetic */ void AQB(long j) {
    }

    @Override // p000X.InterfaceC55965RtN
    public final void AVT(C132756Mc c132756Mc) {
        boolean z;
        C132756Mc c132756Mc2 = c132756Mc;
        long j = this.A07;
        if (j != 0) {
            long j2 = c132756Mc.A0R;
            if (j2 != Long.MAX_VALUE) {
                C133136No c133136No = new C133136No(c132756Mc);
                c133136No.A0P = j2 + j;
                c132756Mc2 = new C132756Mc(c133136No);
            }
        }
        this.A0G = false;
        this.A0O = c132756Mc;
        synchronized (this) {
            this.A0H = false;
            if (AbstractC57752iI.A00(c132756Mc2, this.A0A)) {
                z = false;
            } else {
                SparseArray sparseArray = this.A0T.A01;
                if (sparseArray.size() != 0 && ((C6P9) sparseArray.valueAt(sparseArray.size() - 1)).A00.equals(c132756Mc2)) {
                    c132756Mc2 = ((C6P9) sparseArray.valueAt(sparseArray.size() - 1)).A00;
                }
                this.A0A = c132756Mc2;
                this.A0F = AbstractC116985ea.A0A(c132756Mc2.A0b, c132756Mc2.A0W);
                this.A0E = false;
                z = true;
            }
        }
        InterfaceC161237gn interfaceC161237gn = this.A0C;
        if (interfaceC161237gn == null || !z) {
            return;
        }
        C133126Nn c133126Nn = (C133126Nn) interfaceC161237gn;
        c133126Nn.A0M.post(c133126Nn.A0U);
    }

    @Override // p000X.InterfaceC55965RtN
    public /* synthetic */ int CtI(InterfaceC55595RlI interfaceC55595RlI, int i, boolean z) {
        return CtO(interfaceC55595RlI, i, 0, z);
    }

    @Override // p000X.InterfaceC55965RtN
    public /* synthetic */ void CtJ(C6OJ c6oj, int i) {
        CtK(c6oj, i, 0);
    }

    @Override // p000X.InterfaceC55965RtN
    public final void CtK(C6OJ c6oj, int i, int i2) {
        C133356Ol c133356Ol = this.A0S;
        while (i > 0) {
            int iA00 = C133356Ol.A00(c133356Ol, i);
            C133366Om c133366Om = c133356Ol.A03;
            c6oj.A0a(c133366Om.A03.A00, (int) (c133356Ol.A00 - c133366Om.A01), iA00);
            i -= iA00;
            long j = c133356Ol.A00 + iA00;
            c133356Ol.A00 = j;
            C133366Om c133366Om2 = c133356Ol.A03;
            if (j == c133366Om2.A00) {
                c133356Ol.A03 = c133366Om2.A02;
            }
        }
    }

    @Override // p000X.InterfaceC55965RtN
    public final int CtO(InterfaceC55595RlI interfaceC55595RlI, int i, int i2, boolean z) throws EOFException {
        C133356Ol c133356Ol = this.A0S;
        int iA00 = C133356Ol.A00(c133356Ol, i);
        C133366Om c133366Om = c133356Ol.A03;
        int i3 = interfaceC55595RlI.read(c133366Om.A03.A00, (int) (c133356Ol.A00 - c133366Om.A01), iA00);
        if (i3 == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        long j = c133356Ol.A00 + i3;
        c133356Ol.A00 = j;
        C133366Om c133366Om2 = c133356Ol.A03;
        if (j == c133366Om2.A00) {
            c133356Ol.A03 = c133366Om2.A02;
        }
        return i3;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0075 A[Catch: all -> 0x019c, TryCatch #0 {, blocks: (B:100:0x0054, B:102:0x0058, B:104:0x0061, B:105:0x0062, B:107:0x0070, B:139:0x0111, B:140:0x0115, B:108:0x0075, B:111:0x007c, B:113:0x008d, B:114:0x008e, B:116:0x00b0, B:143:0x0127, B:145:0x0131, B:118:0x00c6, B:120:0x00ca, B:121:0x00d2, B:124:0x00df, B:126:0x00ea, B:128:0x00f0, B:138:0x010e, B:129:0x00f2, B:131:0x00f8, B:134:0x0104, B:141:0x0116, B:142:0x0124, B:137:0x010a, B:122:0x00da), top: B:152:0x0054 }] */
    @Override // p000X.InterfaceC55965RtN
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CtS(C133386Oo c133386Oo, int i, int i2, int i3, long j) {
        if (this.A0G) {
            C132756Mc c132756Mc = this.A0O;
            AbstractC116205dI.A02(c132756Mc);
            AVT(c132756Mc);
        }
        int i4 = i & 1;
        boolean z = i4 != 0;
        if (this.A0P) {
            if (!z) {
                return;
            } else {
                this.A0P = false;
            }
        }
        long j2 = this.A07 + j;
        if (this.A0F) {
            if (j2 < this.A08) {
                return;
            }
            if (i4 == 0) {
                if (!this.A0E) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("Overriding unexpected non-sync sample for format: ");
                    AbstractC116545dq.A04("SampleQueue", AnonymousClass001.A0b(this.A0A, sbA0k));
                    this.A0E = true;
                }
                i |= 1;
            }
        }
        long j3 = (this.A0S.A00 - i2) - i3;
        synchronized (this) {
            int i5 = this.A02;
            if (i5 > 0) {
                int i6 = this.A04 + (i5 - 1);
                int i7 = this.A01;
                if (i6 >= i7) {
                    i6 -= i7;
                }
                if (this.A0L[i6] + this.A0J[i6] > j3) {
                    AbstractC116205dI.A05(false);
                } else {
                    this.A0D = (536870912 & i) != 0;
                    this.A06 = Math.max(this.A06, j2);
                    int i8 = this.A04 + i5;
                    int i9 = this.A01;
                    if (i8 >= i9) {
                        i8 -= i9;
                    }
                    this.A0M[i8] = j2;
                    this.A0L[i8] = j3;
                    this.A0J[i8] = i2;
                    this.A0I[i8] = i;
                    this.A0N[i8] = c133386Oo;
                    this.A0K[i8] = 0;
                    C133396Op c133396Op = this.A0T;
                    SparseArray sparseArray = c133396Op.A01;
                    if (sparseArray.size() == 0 || !((C6P9) sparseArray.valueAt(sparseArray.size() - 1)).A00.equals(this.A0A)) {
                        C6N3 c6n3 = this.A0R;
                        C6P7 c6p7CiA = c6n3 != null ? c6n3.CiA(this.A0A, this.A0Q) : C6P7.A00;
                        int i10 = this.A00 + this.A02;
                        C132756Mc c132756Mc2 = this.A0A;
                        if (c132756Mc2 != null) {
                            C6P9 c6p9 = new C6P9(c132756Mc2, c6p7CiA);
                            if (c133396Op.A00 == -1) {
                                if (sparseArray.size() == 0) {
                                    c133396Op.A00 = 0;
                                } else {
                                    AbstractC116205dI.A06(false);
                                }
                            }
                            if (sparseArray.size() > 0) {
                                int iKeyAt = sparseArray.keyAt(sparseArray.size() - 1);
                                AbstractC116205dI.A05(i10 >= iKeyAt);
                                if (iKeyAt == i10) {
                                    c133396Op.A02.accept(sparseArray.valueAt(sparseArray.size() - 1));
                                }
                            }
                            sparseArray.append(i10, c6p9);
                        } else {
                            AbstractC116205dI.A01(c132756Mc2);
                        }
                    }
                    int i11 = this.A02 + 1;
                    this.A02 = i11;
                    int i12 = this.A01;
                    if (i11 == i12) {
                        int i13 = i12 + SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                        int[] iArr = new int[i13];
                        long[] jArr = new long[i13];
                        long[] jArr2 = new long[i13];
                        int[] iArr2 = new int[i13];
                        int[] iArr3 = new int[i13];
                        C133386Oo[] c133386OoArr = new C133386Oo[i13];
                        int i14 = this.A04;
                        int i15 = i12 - i14;
                        System.arraycopy(this.A0L, i14, jArr, 0, i15);
                        System.arraycopy(this.A0M, this.A04, jArr2, 0, i15);
                        System.arraycopy(this.A0I, this.A04, iArr2, 0, i15);
                        System.arraycopy(this.A0J, this.A04, iArr3, 0, i15);
                        System.arraycopy(this.A0N, this.A04, c133386OoArr, 0, i15);
                        System.arraycopy(this.A0K, this.A04, iArr, 0, i15);
                        int i16 = this.A04;
                        System.arraycopy(this.A0L, 0, jArr, i15, i16);
                        System.arraycopy(this.A0M, 0, jArr2, i15, i16);
                        System.arraycopy(this.A0I, 0, iArr2, i15, i16);
                        System.arraycopy(this.A0J, 0, iArr3, i15, i16);
                        System.arraycopy(this.A0N, 0, c133386OoArr, i15, i16);
                        System.arraycopy(this.A0K, 0, iArr, i15, i16);
                        this.A0L = jArr;
                        this.A0M = jArr2;
                        this.A0I = iArr2;
                        this.A0J = iArr3;
                        this.A0N = c133386OoArr;
                        this.A0K = iArr;
                        this.A04 = 0;
                        this.A01 = i13;
                    }
                }
            }
            throw C0RU.createAndThrow();
        }
    }
}
