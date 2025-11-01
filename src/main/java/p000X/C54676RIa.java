package p000X;

import android.util.SparseArray;
import androidx.media3.common.DrmInitData;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.io.EOFException;
import java.util.Arrays;
import redex.C$StoreFenceHelper;

/* renamed from: X.RIa */
/* loaded from: classes10.dex */
public class C54676RIa implements InterfaceC56102Rvs {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public long A05;
    public long A06;
    public C132756Mc A07;
    public C132756Mc A08;
    public InterfaceC55890Rrr A09;
    public RIF A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public int[] A0F;
    public int[] A0G;
    public long[] A0H;
    public long[] A0I;
    public long[] A0J;
    public C52826Pu5[] A0K;
    public long A0L;
    public C132756Mc A0M;
    public boolean A0N;
    public final QRm A0O;
    public final InterfaceC56091Rvg A0P;
    public final C53981QkJ A0Q;
    public final QJC A0R;
    public final QJB A0S;

    public C54676RIa(QRm qRm, InterfaceC56091Rvg interfaceC56091Rvg, C52620PqR c52620PqR) {
        this.A0P = interfaceC56091Rvg;
        this.A0O = qRm;
        C53981QkJ c53981QkJ = new C53981QkJ();
        c53981QkJ.A06 = c52620PqR;
        int i = c52620PqR.A02;
        c53981QkJ.A00 = i;
        c53981QkJ.A02 = AbstractC50863Ofy.A0R(32);
        C52619PqQ c52619PqQ = new C52619PqQ();
        AbstractC116205dI.A06(AnonymousClass001.A1T(c52619PqQ.A03));
        c52619PqQ.A01 = 0L;
        c52619PqQ.A00 = i;
        c53981QkJ.A03 = c52619PqQ;
        c53981QkJ.A04 = c52619PqQ;
        c53981QkJ.A05 = c52619PqQ;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0Q = c53981QkJ;
        this.A0S = new QJB();
        this.A01 = SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
        this.A0I = new long[SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE];
        this.A0H = new long[SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE];
        this.A0J = new long[SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE];
        this.A0F = new int[SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE];
        this.A0G = new int[SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE];
        this.A0K = new C52826Pu5[SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE];
        C54213QyR c54213QyR = new C54213QyR(0);
        QJC qjc = new QJC();
        qjc.A01 = AbstractC36435HSq.A0f();
        qjc.A02 = c54213QyR;
        qjc.A00 = -1;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0R = qjc;
        this.A06 = Long.MIN_VALUE;
        this.A0L = Long.MIN_VALUE;
        this.A05 = Long.MIN_VALUE;
        this.A0E = true;
        this.A0N = true;
        this.A0B = true;
    }

    public static long A00(C54676RIa c54676RIa, int i) {
        long j = c54676RIa.A0L;
        long jMax = Long.MIN_VALUE;
        int i2 = c54676RIa.A04;
        int i3 = i2 + (i - 1);
        int i4 = c54676RIa.A01;
        if (i3 >= i4) {
            i3 -= i4;
        }
        for (int i5 = 0; i5 < i; i5++) {
            jMax = Math.max(jMax, c54676RIa.A0J[i3]);
            if ((c54676RIa.A0F[i3] & 1) != 0) {
                break;
            }
            i3--;
            if (i3 == -1) {
                i3 = i4 - 1;
            }
        }
        c54676RIa.A0L = Math.max(j, jMax);
        c54676RIa.A02 -= i;
        int i6 = c54676RIa.A00 + i;
        c54676RIa.A00 = i6;
        int i7 = i2 + i;
        c54676RIa.A04 = i7;
        if (i7 >= i4) {
            c54676RIa.A04 = i7 - i4;
        }
        int i8 = c54676RIa.A03 - i;
        c54676RIa.A03 = i8;
        if (i8 < 0) {
            c54676RIa.A03 = 0;
        }
        QJC qjc = c54676RIa.A0R;
        int i9 = 0;
        while (true) {
            SparseArray sparseArray = qjc.A01;
            if (i9 >= sparseArray.size() - 1 || i6 < sparseArray.keyAt(i9 + 1)) {
                break;
            }
            qjc.A02.accept(sparseArray.valueAt(i9));
            sparseArray.removeAt(i9);
            int i10 = qjc.A00;
            if (i10 > 0) {
                qjc.A00 = i10 - 1;
            }
            i9++;
        }
        if (c54676RIa.A02 != 0) {
            return c54676RIa.A0H[c54676RIa.A04];
        }
        int i11 = c54676RIa.A04;
        if (i11 == 0) {
            i11 = c54676RIa.A01;
        }
        return c54676RIa.A0H[i11 - 1] + c54676RIa.A0G[r1];
    }

    public static void A01(C54676RIa c54676RIa, boolean z) {
        SparseArray sparseArray;
        C53981QkJ c53981QkJ = c54676RIa.A0Q;
        C52619PqQ c52619PqQ = c53981QkJ.A03;
        if (c52619PqQ.A03 != null) {
            C52620PqR c52620PqR = c53981QkJ.A06;
            C52619PqQ c52619PqQ2 = c52619PqQ;
            synchronized (c52620PqR) {
                do {
                    C52412Pmt[] c52412PmtArr = c52620PqR.A03;
                    int i = c52620PqR.A01;
                    c52620PqR.A01 = i + 1;
                    C52412Pmt c52412Pmt = c52619PqQ2.A03;
                    AbstractC116205dI.A01(c52412Pmt);
                    c52412PmtArr[i] = c52412Pmt;
                    c52620PqR.A00--;
                    c52619PqQ2 = c52619PqQ2.A02;
                    if (c52619PqQ2 == null) {
                        break;
                    }
                } while (c52619PqQ2.A03 != null);
                c52620PqR.notifyAll();
            }
            c52619PqQ.A03 = null;
            c52619PqQ.A02 = null;
        }
        C52619PqQ c52619PqQ3 = c53981QkJ.A03;
        int i2 = c53981QkJ.A00;
        AbstractC116205dI.A06(AnonymousClass001.A1T(c52619PqQ3.A03));
        c52619PqQ3.A01 = 0L;
        c52619PqQ3.A00 = i2;
        c53981QkJ.A04 = c52619PqQ3;
        c53981QkJ.A05 = c52619PqQ3;
        c53981QkJ.A01 = 0L;
        C52620PqR c52620PqR2 = c53981QkJ.A06;
        synchronized (c52620PqR2) {
            int i3 = c52620PqR2.A02;
            int iMax = Math.max(0, ((i3 - 1) / i3) - c52620PqR2.A00);
            int i4 = c52620PqR2.A01;
            if (iMax < i4) {
                Arrays.fill(c52620PqR2.A03, iMax, i4, (Object) null);
                c52620PqR2.A01 = iMax;
            }
        }
        c54676RIa.A02 = 0;
        c54676RIa.A00 = 0;
        c54676RIa.A04 = 0;
        c54676RIa.A03 = 0;
        c54676RIa.A0N = true;
        c54676RIa.A06 = Long.MIN_VALUE;
        c54676RIa.A0L = Long.MIN_VALUE;
        c54676RIa.A05 = Long.MIN_VALUE;
        c54676RIa.A0C = false;
        QJC qjc = c54676RIa.A0R;
        int i5 = 0;
        while (true) {
            sparseArray = qjc.A01;
            if (i5 >= sparseArray.size()) {
                break;
            }
            qjc.A02.accept(sparseArray.valueAt(i5));
            i5++;
        }
        qjc.A00 = -1;
        sparseArray.clear();
        if (z) {
            c54676RIa.A0M = null;
            c54676RIa.A08 = null;
            c54676RIa.A0E = true;
            c54676RIa.A0B = true;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:154:0x00df, code lost:
    
        if (r9 == false) goto L155;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x00f0, code lost:
    
        if (r6 != r10.A07) goto L162;
     */
    /* JADX WARN: Removed duplicated region for block: B:144:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x00f9 A[Catch: all -> 0x013d, TryCatch #0 {, blocks: (B:102:0x000b, B:104:0x0011, B:111:0x002b, B:108:0x001f, B:110:0x0027, B:112:0x002e, B:114:0x003a, B:116:0x0042, B:117:0x0049, B:119:0x0055, B:121:0x0059, B:123:0x0062, B:124:0x0063, B:126:0x0067, B:128:0x006e, B:130:0x0077, B:132:0x007f, B:134:0x008d, B:136:0x0091, B:137:0x0096, B:162:0x00f2, B:166:0x00fc, B:168:0x0104, B:169:0x0112, B:173:0x011f, B:176:0x0126, B:178:0x0134, B:165:0x00f9, B:138:0x00af, B:140:0x00b3, B:157:0x00e8, B:160:0x00ee), top: B:188:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0104 A[Catch: all -> 0x013d, TryCatch #0 {, blocks: (B:102:0x000b, B:104:0x0011, B:111:0x002b, B:108:0x001f, B:110:0x0027, B:112:0x002e, B:114:0x003a, B:116:0x0042, B:117:0x0049, B:119:0x0055, B:121:0x0059, B:123:0x0062, B:124:0x0063, B:126:0x0067, B:128:0x006e, B:130:0x0077, B:132:0x007f, B:134:0x008d, B:136:0x0091, B:137:0x0096, B:162:0x00f2, B:166:0x00fc, B:168:0x0104, B:169:0x0112, B:173:0x011f, B:176:0x0126, B:178:0x0134, B:165:0x00f9, B:138:0x00af, B:140:0x00b3, B:157:0x00e8, B:160:0x00ee), top: B:188:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0134 A[Catch: all -> 0x013d, TRY_LEAVE, TryCatch #0 {, blocks: (B:102:0x000b, B:104:0x0011, B:111:0x002b, B:108:0x001f, B:110:0x0027, B:112:0x002e, B:114:0x003a, B:116:0x0042, B:117:0x0049, B:119:0x0055, B:121:0x0059, B:123:0x0062, B:124:0x0063, B:126:0x0067, B:128:0x006e, B:130:0x0077, B:132:0x007f, B:134:0x008d, B:136:0x0091, B:137:0x0096, B:162:0x00f2, B:166:0x00fc, B:168:0x0104, B:169:0x0112, B:173:0x011f, B:176:0x0126, B:178:0x0134, B:165:0x00f9, B:138:0x00af, B:140:0x00b3, B:157:0x00e8, B:160:0x00ee), top: B:188:0x000b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int A02(C53865Qhc c53865Qhc, QI8 qi8, int i) {
        C132756Mc c132756Mc;
        C132756Mc c132756Mc2;
        boolean z;
        DrmInitData drmInitData;
        InterfaceC56091Rvg interfaceC56091Rvg;
        C132756Mc c132756McA0O;
        InterfaceC55890Rrr interfaceC55890Rrr;
        SparseArray sparseArray;
        boolean zA1N = AnonymousClass001.A1N(i & 2);
        QJB qjb = this.A0S;
        synchronized (this) {
            int i2 = this.A03;
            if (i2 == this.A02) {
                if (this.A0C) {
                    c53865Qhc.A00 = 4;
                    c53865Qhc.A01 = Long.MIN_VALUE;
                    if ((c53865Qhc.A00 & 4) != 4) {
                    }
                    return -4;
                }
                c132756Mc = this.A08;
                if (c132756Mc != null) {
                    if (!zA1N) {
                    }
                    c132756Mc2 = this.A07;
                    if (c132756Mc2 != null) {
                    }
                    this.A07 = c132756Mc;
                    DrmInitData drmInitData2 = c132756Mc.A0T;
                    interfaceC56091Rvg = this.A0P;
                    if (interfaceC56091Rvg == null) {
                    }
                    qi8.A00 = c132756McA0O;
                    qi8.A01 = this.A09;
                    if (interfaceC56091Rvg != null) {
                        interfaceC55890Rrr = this.A09;
                        QRm qRm = this.A0O;
                        InterfaceC55890Rrr interfaceC55890RrrA3u = interfaceC56091Rvg.A3u(c132756Mc, qRm);
                        this.A09 = interfaceC55890RrrA3u;
                        qi8.A01 = interfaceC55890RrrA3u;
                        if (interfaceC55890Rrr != null) {
                        }
                    }
                    return -5;
                }
                return -3;
            }
            QJC qjc = this.A0R;
            int i3 = this.A00 + i2;
            int i4 = qjc.A00;
            if (i4 == -1) {
                i4 = 0;
                qjc.A00 = 0;
            }
            while (i4 > 0 && i3 < qjc.A01.keyAt(i4)) {
                i4 = qjc.A00 - 1;
                qjc.A00 = i4;
            }
            while (true) {
                int i5 = qjc.A00;
                sparseArray = qjc.A01;
                if (i5 >= sparseArray.size() - 1 || i3 < sparseArray.keyAt(i5 + 1)) {
                    break;
                }
                qjc.A00++;
            }
            c132756Mc = ((C52500PoS) sparseArray.valueAt(qjc.A00)).A00;
            if (!zA1N && c132756Mc == this.A07) {
                int i6 = this.A04 + this.A03;
                int i7 = this.A01;
                if (i6 >= i7) {
                    i6 -= i7;
                }
                InterfaceC55890Rrr interfaceC55890Rrr2 = this.A09;
                if (interfaceC55890Rrr2 == null || interfaceC55890Rrr2.BFJ() == 4 || ((this.A0F[i6] & Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING) == 0 && this.A09.ChM())) {
                    int i8 = this.A0F[i6];
                    c53865Qhc.A00 = i8;
                    if (this.A03 == this.A02 - 1 && this.A0C) {
                        c53865Qhc.A00 = 536870912 | i8;
                    }
                    c53865Qhc.A01 = this.A0J[i6];
                    qjb.A00 = this.A0G[i6];
                    qjb.A01 = this.A0H[i6];
                    qjb.A02 = this.A0K[i6];
                    if ((c53865Qhc.A00 & 4) != 4) {
                        boolean z2 = (i & 1) != 0;
                        if ((i & 4) == 0) {
                            C53981QkJ c53981QkJ = this.A0Q;
                            C52619PqQ c52619PqQ = c53981QkJ.A04;
                            C6OJ c6oj = c53981QkJ.A02;
                            if (!z2) {
                                c53981QkJ.A04 = C53981QkJ.A01(c6oj, c53865Qhc, c52619PqQ, qjb);
                                this.A03++;
                                return -4;
                            }
                            C53981QkJ.A01(c6oj, c53865Qhc, c52619PqQ, qjb);
                        }
                    }
                    return -4;
                }
                return -3;
            }
            c132756Mc2 = this.A07;
            if (c132756Mc2 != null) {
                z = true;
                drmInitData = null;
            } else {
                z = false;
                drmInitData = c132756Mc2.A0T;
            }
            this.A07 = c132756Mc;
            DrmInitData drmInitData22 = c132756Mc.A0T;
            interfaceC56091Rvg = this.A0P;
            if (interfaceC56091Rvg == null) {
                int iAh6 = interfaceC56091Rvg.Ah6(c132756Mc);
                C133136No c133136NoA0N = AbstractC50863Ofy.A0N(c132756Mc);
                c133136NoA0N.A05 = iAh6;
                c132756McA0O = AbstractC50863Ofy.A0O(c133136NoA0N);
            } else {
                c132756McA0O = c132756Mc;
            }
            qi8.A00 = c132756McA0O;
            qi8.A01 = this.A09;
            if (interfaceC56091Rvg != null && (z || !AbstractC57752iI.A00(drmInitData, drmInitData22))) {
                interfaceC55890Rrr = this.A09;
                QRm qRm2 = this.A0O;
                InterfaceC55890Rrr interfaceC55890RrrA3u2 = interfaceC56091Rvg.A3u(c132756Mc, qRm2);
                this.A09 = interfaceC55890RrrA3u2;
                qi8.A01 = interfaceC55890RrrA3u2;
                if (interfaceC55890Rrr != null) {
                    interfaceC55890Rrr.Cmk(qRm2);
                }
            }
            return -5;
        }
    }

    public final synchronized C132756Mc A03() {
        return this.A0E ? null : this.A08;
    }

    public C132756Mc A04(C132756Mc c132756Mc) {
        return c132756Mc;
    }

    @Override // p000X.InterfaceC56102Rvs
    public final void AVT(C132756Mc c132756Mc) {
        boolean z;
        C132756Mc c132756McA04 = A04(c132756Mc);
        this.A0M = c132756Mc;
        synchronized (this) {
            this.A0E = false;
            if (AbstractC57752iI.A00(c132756McA04, this.A08)) {
                z = false;
            } else {
                QJC qjc = this.A0R;
                SparseArray sparseArray = qjc.A01;
                if (sparseArray.size() != 0 && ((C52500PoS) sparseArray.valueAt(sparseArray.size() - 1)).A00.equals(c132756McA04)) {
                    c132756McA04 = ((C52500PoS) qjc.A01.valueAt(r1.size() - 1)).A00;
                }
                this.A08 = c132756McA04;
                this.A0B &= AbstractC116985ea.A0A(c132756McA04.A0b, c132756McA04.A0W);
                this.A0D = false;
                z = true;
            }
        }
        RIF rif = this.A0A;
        if (rif == null || !z) {
            return;
        }
        rif.A07.post(rif.A0N);
    }

    @Override // p000X.InterfaceC56102Rvs
    public /* synthetic */ void CtJ(C6OJ c6oj, int i) {
        CtK(c6oj, i, 0);
    }

    @Override // p000X.InterfaceC56102Rvs
    public final void CtK(C6OJ c6oj, int i, int i2) {
        C53981QkJ c53981QkJ = this.A0Q;
        while (i > 0) {
            int iA00 = C53981QkJ.A00(c53981QkJ, i);
            C52619PqQ c52619PqQ = c53981QkJ.A05;
            c6oj.A0a(c52619PqQ.A03.A00, (int) (c53981QkJ.A01 - c52619PqQ.A01), iA00);
            i -= iA00;
            long j = c53981QkJ.A01 + iA00;
            c53981QkJ.A01 = j;
            C52619PqQ c52619PqQ2 = c53981QkJ.A05;
            if (j == c52619PqQ2.A00) {
                c53981QkJ.A05 = c52619PqQ2.A02;
            }
        }
    }

    @Override // p000X.InterfaceC56102Rvs
    /* renamed from: CtP */
    public final int CtI(InterfaceC55595RlI interfaceC55595RlI, int i, boolean z) throws EOFException {
        C53981QkJ c53981QkJ = this.A0Q;
        int iA00 = C53981QkJ.A00(c53981QkJ, i);
        C52619PqQ c52619PqQ = c53981QkJ.A05;
        int i2 = interfaceC55595RlI.read(c52619PqQ.A03.A00, (int) (c53981QkJ.A01 - c52619PqQ.A01), iA00);
        if (i2 == -1) {
            if (z) {
                return -1;
            }
            throw AbstractC50863Ofy.A0c();
        }
        long j = c53981QkJ.A01 + i2;
        c53981QkJ.A01 = j;
        C52619PqQ c52619PqQ2 = c53981QkJ.A05;
        if (j == c52619PqQ2.A00) {
            c53981QkJ.A05 = c52619PqQ2.A02;
        }
        return i2;
    }

    @Override // p000X.InterfaceC56102Rvs
    public void CtU(C52826Pu5 c52826Pu5, int i, int i2, int i3, long j) {
        int i4 = i & 1;
        boolean zA1N = AnonymousClass001.A1N(i4);
        if (this.A0N) {
            if (!zA1N) {
                return;
            } else {
                this.A0N = false;
            }
        }
        if (this.A0B) {
            if (j < this.A06) {
                return;
            }
            if (i4 == 0) {
                if (!this.A0D) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append(AbstractC93724aA.A00(822));
                    AbstractC116545dq.A04("SampleQueue", AnonymousClass001.A0b(this.A08, sbA0k));
                    this.A0D = true;
                }
                i |= 1;
            }
        }
        long j2 = (this.A0Q.A01 - i2) - i3;
        synchronized (this) {
            int i5 = this.A02;
            if (i5 > 0) {
                int i6 = this.A04 + (i5 - 1);
                int i7 = this.A01;
                if (i6 >= i7) {
                    i6 -= i7;
                }
                AbstractC116205dI.A05(ECH.A1Z(((this.A0H[i6] + this.A0G[i6]) > j2 ? 1 : ((this.A0H[i6] + this.A0G[i6]) == j2 ? 0 : -1))));
            }
            this.A0C = AnonymousClass001.A1N(536870912 & i);
            this.A05 = Math.max(this.A05, j);
            int i8 = this.A04 + this.A02;
            int i9 = this.A01;
            if (i8 >= i9) {
                i8 -= i9;
            }
            this.A0J[i8] = j;
            this.A0H[i8] = j2;
            this.A0G[i8] = i2;
            this.A0F[i8] = i;
            this.A0K[i8] = c52826Pu5;
            this.A0I[i8] = 0;
            QJC qjc = this.A0R;
            SparseArray sparseArray = qjc.A01;
            if (sparseArray.size() == 0 || !((C52500PoS) sparseArray.valueAt(sparseArray.size() - 1)).A00.equals(this.A08)) {
                C132756Mc c132756Mc = this.A08;
                AbstractC116205dI.A01(c132756Mc);
                InterfaceC56091Rvg interfaceC56091Rvg = this.A0P;
                InterfaceC56072RvM interfaceC56072RvMCiB = interfaceC56091Rvg != null ? interfaceC56091Rvg.CiB(c132756Mc, this.A0O) : InterfaceC56072RvM.A00;
                int i10 = this.A00 + this.A02;
                C52500PoS c52500PoS = new C52500PoS();
                c52500PoS.A00 = c132756Mc;
                c52500PoS.A01 = interfaceC56072RvMCiB;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                if (qjc.A00 == -1) {
                    AbstractC116205dI.A06(AnonymousClass001.A1O(qjc.A01.size()));
                    qjc.A00 = 0;
                }
                SparseArray sparseArray2 = qjc.A01;
                if (sparseArray2.size() > 0) {
                    int iKeyAt = sparseArray2.keyAt(sparseArray2.size() - 1);
                    AbstractC116205dI.A05(i10 >= iKeyAt);
                    if (iKeyAt == i10) {
                        qjc.A02.accept(sparseArray2.valueAt(sparseArray2.size() - 1));
                    }
                }
                sparseArray2.append(i10, c52500PoS);
            }
            int i11 = this.A02 + 1;
            this.A02 = i11;
            int i12 = this.A01;
            if (i11 == i12) {
                int i13 = i12 + SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                long[] jArr = new long[i13];
                long[] jArr2 = new long[i13];
                long[] jArr3 = new long[i13];
                int[] iArr = new int[i13];
                int[] iArr2 = new int[i13];
                C52826Pu5[] c52826Pu5Arr = new C52826Pu5[i13];
                int i14 = this.A04;
                int i15 = i12 - i14;
                System.arraycopy(this.A0H, i14, jArr2, 0, i15);
                System.arraycopy(this.A0J, this.A04, jArr3, 0, i15);
                System.arraycopy(this.A0F, this.A04, iArr, 0, i15);
                System.arraycopy(this.A0G, this.A04, iArr2, 0, i15);
                System.arraycopy(this.A0K, this.A04, c52826Pu5Arr, 0, i15);
                System.arraycopy(this.A0I, this.A04, jArr, 0, i15);
                int i16 = this.A04;
                System.arraycopy(this.A0H, 0, jArr2, i15, i16);
                System.arraycopy(this.A0J, 0, jArr3, i15, i16);
                System.arraycopy(this.A0F, 0, iArr, i15, i16);
                System.arraycopy(this.A0G, 0, iArr2, i15, i16);
                System.arraycopy(this.A0K, 0, c52826Pu5Arr, i15, i16);
                System.arraycopy(this.A0I, 0, jArr, i15, i16);
                this.A0H = jArr2;
                this.A0J = jArr3;
                this.A0F = iArr;
                this.A0G = iArr2;
                this.A0K = c52826Pu5Arr;
                this.A0I = jArr;
                this.A04 = 0;
                this.A01 = i13;
            }
        }
    }
}
