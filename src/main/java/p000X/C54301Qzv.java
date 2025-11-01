package p000X;

import android.os.SystemClock;
import android.util.Log;
import androidx.media3.common.util.Util;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.Qzv */
/* loaded from: classes10.dex */
public final class C54301Qzv implements InterfaceC55948Rt3, InterfaceC133076Ni, InterfaceC164417m8, InterfaceC161817hj {
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public long A04;
    public OlL A05;
    public C127345zI A06;
    public C6N1 A07;
    public C133216Nw A08;
    public InterfaceC55605RlS A09;
    public AbstractC51458Otf A0A;
    public C54302Qzw A0B;
    public C54302Qzw A0C;
    public R0D A0D;
    public QH4 A0E;
    public InterfaceC55852Rr4 A0F;
    public InterfaceC55610RlX A0G;
    public C133166Nr A0H;
    public C7ZD A0I;
    public InterfaceC55558RkR A0J;
    public ArrayList A0K;
    public List A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;
    public boolean A0P;
    public boolean A0Q;
    public boolean A0R;
    public int[] A0S;
    public C132756Mc[] A0T;
    public C133216Nw[] A0U;
    public boolean[] A0V;
    public C132756Mc A0W;

    public static int A00(C54301Qzv c54301Qzv, int i, int i2) {
        while (true) {
            i2++;
            ArrayList arrayList = c54301Qzv.A0K;
            if (i2 >= arrayList.size()) {
                i2 = arrayList.size();
                break;
            }
            int[] iArr = ((AbstractC51458Otf) arrayList.get(i2)).A03;
            AbstractC116205dI.A02(iArr);
            if (iArr[0] > i) {
                break;
            }
        }
        return i2 - 1;
    }

    private AbstractC51458Otf A01(int i) {
        ArrayList arrayList = this.A0K;
        AbstractC51458Otf abstractC51458Otf = (AbstractC51458Otf) arrayList.get(i);
        int size = arrayList.size();
        if (i < 0 || size > arrayList.size() || i > size) {
            throw AbstractC50863Ofy.A0f();
        }
        if (i != size) {
            arrayList.subList(i, size).clear();
        }
        this.A00 = Math.max(this.A00, arrayList.size());
        C133216Nw c133216Nw = this.A08;
        int i2 = 0;
        while (true) {
            int[] iArr = abstractC51458Otf.A03;
            AbstractC116205dI.A02(iArr);
            c133216Nw.A0C(iArr[i2]);
            C133216Nw[] c133216NwArr = this.A0U;
            if (i2 >= c133216NwArr.length) {
                return abstractC51458Otf;
            }
            c133216Nw = c133216NwArr[i2];
            i2++;
        }
    }

    private void A02(int i) {
        C132756Mc c132756Mc;
        if (this.A0R && this.A0K.isEmpty()) {
            return;
        }
        R0D r0d = (R0D) this.A0K.get(i);
        C132756Mc c132756Mc2 = r0d.A04;
        if ((!c132756Mc2.equals(this.A0W) && !this.A0I.A0k) || (this.A0I.A0k && ((c132756Mc = this.A0W) == null || !c132756Mc2.A0Y.equals(c132756Mc.A0Y)))) {
            this.A07.A05(c132756Mc2, r0d.A07, this.A01, r0d.A00, r0d.A03);
        }
        this.A0W = c132756Mc2;
    }

    private boolean A03(int i) {
        AbstractC51458Otf abstractC51458Otf = (AbstractC51458Otf) this.A0K.get(i);
        C133216Nw c133216Nw = this.A08;
        int i2 = c133216Nw.A00 + c133216Nw.A03;
        int[] iArr = abstractC51458Otf.A03;
        AbstractC116205dI.A02(iArr);
        if (i2 <= iArr[0]) {
            int i3 = 0;
            while (true) {
                C133216Nw[] c133216NwArr = this.A0U;
                if (i3 >= c133216NwArr.length) {
                    return false;
                }
                C133216Nw c133216Nw2 = c133216NwArr[i3];
                if (c133216Nw2.A00 + c133216Nw2.A03 > iArr[i3 + 1]) {
                    break;
                }
                i3++;
            }
        }
        return true;
    }

    public boolean A04() {
        return this.A03 != -9223372036854775807L;
    }

    /* JADX WARN: Removed duplicated region for block: B:160:0x009a A[Catch: all -> 0x01aa, TryCatch #0 {all -> 0x01aa, blocks: (B:124:0x0004, B:126:0x0010, B:128:0x0016, B:130:0x001c, B:131:0x0022, B:133:0x0026, B:134:0x002c, B:139:0x004d, B:142:0x0054, B:144:0x005c, B:146:0x0068, B:148:0x006e, B:151:0x007c, B:153:0x0082, B:150:0x0079, B:161:0x00b3, B:162:0x00c5, B:171:0x00d5, B:173:0x00d9, B:174:0x00e1, B:181:0x00ec, B:183:0x00fa, B:185:0x0102, B:187:0x0108, B:189:0x010d, B:191:0x0115, B:193:0x011e, B:194:0x0125, B:196:0x0129, B:198:0x0135, B:199:0x0141, B:207:0x016f, B:217:0x0185, B:218:0x018a, B:219:0x018c, B:222:0x0196, B:224:0x019a, B:227:0x019f, B:213:0x017c, B:200:0x0149, B:202:0x0155, B:206:0x016d, B:203:0x0161, B:205:0x0165, B:156:0x0089, B:160:0x009a, B:135:0x002f, B:136:0x0034), top: B:235:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x00d4 A[PHI: r16
      0x00d4: PHI (r16v2 boolean) = (r16v0 boolean), (r16v0 boolean), (r16v3 boolean) binds: [B:167:0x00cf, B:169:0x00d2, B:165:0x00cb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:180:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0195  */
    @Override // p000X.InterfaceC55948Rt3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean AIC(C6OA c6oa) {
        List listEmptyList;
        long j;
        QH4 qh4;
        boolean z;
        boolean z2;
        int i;
        int i2;
        long j2 = c6oa.A02;
        try {
            AbstractC115865ce.A01("continueLoading");
            if (!this.A0P) {
                C133166Nr c133166Nr = this.A0H;
                if (c133166Nr.A00 == null) {
                    boolean zA04 = A04();
                    if (zA04) {
                        listEmptyList = Collections.emptyList();
                        j = this.A03;
                    } else {
                        listEmptyList = this.A0L;
                        j = ((R0D) ((AbstractC51458Otf) AbstractC50864Ofz.A0w(this.A0K))).A02;
                    }
                    long jAcf = this.A0M ? Acf() - j2 : Acc(j2);
                    long j3 = this.A04;
                    long j4 = -1;
                    boolean zA1N = AnonymousClass001.A1N((j3 > (-1L) ? 1 : (j3 == (-1L) ? 0 : -1)));
                    if (j3 == -1) {
                        if (j3 != -1 || Acc(j2) >= this.A0I.A0D) {
                            if (!zA1N) {
                                InterfaceC55852Rr4 interfaceC55852Rr4 = this.A0F;
                                long j5 = this.A04;
                                List listEmptyList2 = Collections.emptyList();
                                qh4 = this.A0E;
                                interfaceC55852Rr4.B1u(qh4, listEmptyList2, j2, j5, 0L);
                                z = true;
                            }
                            z2 = qh4.A01;
                            if (!z2) {
                                boolean z3 = true;
                                if (!zA1N) {
                                    z3 = false;
                                    if (z2) {
                                        boolean z4 = zA1N ? false : true;
                                        R0D r0d = qh4.A00;
                                        boolean z5 = r0d != null ? C6OD.A00(r0d.A05).A0V : false;
                                        if (!this.A0Q) {
                                            boolean z6 = z5;
                                            this.A0Q = z6;
                                            qh4.A00 = null;
                                            qh4.A01 = false;
                                            if (z4) {
                                                this.A03 = -9223372036854775807L;
                                                this.A0P = z;
                                            } else if (r0d != null) {
                                                this.A0D = r0d;
                                                boolean z7 = r0d instanceof AbstractC51458Otf;
                                                if (z7) {
                                                    AbstractC51458Otf abstractC51458Otf = (AbstractC51458Otf) r0d;
                                                    if (zA04) {
                                                        long j6 = ((R0D) abstractC51458Otf).A03;
                                                        long j7 = this.A03;
                                                        if (j6 != j7) {
                                                            this.A08.A08 = j7;
                                                            for (C133216Nw c133216Nw : this.A0U) {
                                                                c133216Nw.A08 = j7;
                                                            }
                                                        }
                                                        this.A03 = -9223372036854775807L;
                                                    }
                                                    if (zA1N) {
                                                        C54302Qzw c54302Qzw = this.A0C;
                                                        abstractC51458Otf.A02 = c54302Qzw;
                                                        C133216Nw[] c133216NwArr = c54302Qzw.A01;
                                                        int length = c133216NwArr.length;
                                                        int[] iArr = new int[length];
                                                        for (int i3 = 0; i3 < length; i3++) {
                                                            C133216Nw c133216Nw2 = c133216NwArr[i3];
                                                            iArr[i3] = c133216Nw2.A00 + c133216Nw2.A02;
                                                        }
                                                        abstractC51458Otf.A03 = iArr;
                                                    } else {
                                                        C54302Qzw c54302Qzw2 = this.A0B;
                                                        abstractC51458Otf.A02 = c54302Qzw2;
                                                        C133216Nw[] c133216NwArr2 = c54302Qzw2.A01;
                                                        int length2 = c133216NwArr2.length;
                                                        int[] iArr2 = new int[length2];
                                                        for (int i4 = 0; i4 < length2; i4++) {
                                                            C133216Nw c133216Nw3 = c133216NwArr2[i4];
                                                            iArr2[i4] = c133216Nw3.A00 + c133216Nw3.A02;
                                                        }
                                                        abstractC51458Otf.A03 = iArr2;
                                                        this.A0K.add(abstractC51458Otf);
                                                    }
                                                } else if (r0d instanceof C51460Oth) {
                                                    ((C51460Oth) r0d).A00 = this.A0B;
                                                }
                                                C7ZD c7zd = this.A0I;
                                                if (c7zd.A0K && z7 && zA1N && !z3) {
                                                    j4 = ((AbstractC51459Otg) r0d).A02;
                                                } else {
                                                    if (this.A04 == -1 || zA1N) {
                                                    }
                                                    i = ((C132986Mz) this.A0G).A00;
                                                    if (i == -1) {
                                                        i = 3;
                                                    }
                                                    if (c7zd.A0a && (i2 = c7zd.A08) >= 0) {
                                                        i = i2;
                                                    }
                                                    c133166Nr.A01(this, r0d, i);
                                                }
                                                this.A04 = j4;
                                                i = ((C132986Mz) this.A0G).A00;
                                                if (i == -1) {
                                                }
                                                if (c7zd.A0a) {
                                                    i = i2;
                                                }
                                                c133166Nr.A01(this, r0d, i);
                                            }
                                            return z;
                                        }
                                    }
                                }
                            }
                        } else {
                            zA1N = false;
                        }
                        InterfaceC55852Rr4 interfaceC55852Rr42 = this.A0F;
                        qh4 = this.A0E;
                        z = true;
                        interfaceC55852Rr42.B1u(qh4, listEmptyList, j2, j, jAcf);
                        z2 = qh4.A01;
                        if (!z2) {
                        }
                    } else {
                        if (this.A0I.A0Y) {
                            int i5 = 0;
                            while (true) {
                                ArrayList arrayList = this.A0K;
                                if (i5 >= arrayList.size()) {
                                    break;
                                }
                                AbstractC51458Otf abstractC51458Otf2 = (AbstractC51458Otf) arrayList.get(i5);
                                if (((R0D) abstractC51458Otf2).A03 <= j3 && ((R0D) abstractC51458Otf2).A02 >= j3 && abstractC51458Otf2.A01 == -9223372036854775807L) {
                                    break;
                                }
                                if (((R0D) abstractC51458Otf2).A03 > j3) {
                                    break;
                                }
                                i5++;
                            }
                            if (j3 != -1) {
                            }
                            if (!zA1N) {
                                InterfaceC55852Rr4 interfaceC55852Rr422 = this.A0F;
                                qh4 = this.A0E;
                                z = true;
                                interfaceC55852Rr422.B1u(qh4, listEmptyList, j2, j, jAcf);
                            }
                            z2 = qh4.A01;
                            if (!z2) {
                            }
                        }
                        this.A04 = -1L;
                        zA1N = false;
                        InterfaceC55852Rr4 interfaceC55852Rr4222 = this.A0F;
                        qh4 = this.A0E;
                        z = true;
                        interfaceC55852Rr4222.B1u(qh4, listEmptyList, j2, j, jAcf);
                        z2 = qh4.A01;
                        if (!z2) {
                        }
                    }
                }
            }
            return false;
        } finally {
            AbstractC115865ce.A00();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x005d A[PHI: r4
      0x005d: PHI (r4v3 X.R0D) = (r4v2 X.R0D), (r4v6 X.R0D) binds: [B:52:0x0044, B:56:0x005b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.InterfaceC55948Rt3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long Acc(long j) {
        long jMax;
        Iterator it = this.A0K.iterator();
        long j2 = 0;
        while (it.hasNext()) {
            R0D r0d = (R0D) it.next();
            if (A04()) {
                jMax = this.A03;
            } else {
                long jMax2 = this.A02;
                R0D r0d2 = (AbstractC51459Otg) AbstractC50864Ofz.A0w(this.A0K);
                if (!(r0d2 instanceof C51457Ote ? ((C51457Ote) r0d2).A06 : ((C51455Otc) r0d2).A02)) {
                    ArrayList arrayList = this.A0K;
                    if (arrayList.size() > 1 && (r0d2 = (R0D) arrayList.get(arrayList.size() - 2)) != null) {
                        jMax2 = Math.max(jMax2, r0d2.A02);
                    }
                    jMax = Math.max(jMax2, this.A08.A07());
                }
            }
            long jMin = Math.min(jMax, r0d.A02) - Math.max(r0d.A03, j);
            if (jMin > 0) {
                j2 += jMin;
            }
        }
        AbstractC51458Otf abstractC51458Otf = this.A0A;
        if (abstractC51458Otf == null) {
            return j2;
        }
        long j3 = ((R0D) abstractC51458Otf).A03;
        if (j3 > j) {
            return j2;
        }
        long j4 = ((R0D) abstractC51458Otf).A02;
        return j <= j4 ? j2 + (j4 - Math.max(j3, j)) : j2;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x003c A[PHI: r4
      0x003c: PHI (r4v2 X.R0D) = (r4v1 X.R0D), (r4v5 X.R0D) binds: [B:35:0x0023, B:39:0x003a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.InterfaceC55948Rt3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long Acf() {
        if (this.A0P) {
            return Long.MIN_VALUE;
        }
        if (A04()) {
            return this.A03;
        }
        long jMax = this.A02;
        R0D r0d = (AbstractC51459Otg) AbstractC50864Ofz.A0w(this.A0K);
        if (!(r0d instanceof C51457Ote ? ((C51457Ote) r0d).A06 : ((C51455Otc) r0d).A02)) {
            ArrayList arrayList = this.A0K;
            if (arrayList.size() > 1 && (r0d = (R0D) arrayList.get(arrayList.size() - 2)) != null) {
                jMax = Math.max(jMax, r0d.A02);
            }
        }
        return Math.max(jMax, this.A08.A07());
    }

    @Override // p000X.InterfaceC55948Rt3
    public long B20() {
        if (A04()) {
            return this.A03;
        }
        if (this.A0P) {
            return Long.MIN_VALUE;
        }
        return ((R0D) AbstractC50864Ofz.A0w(this.A0K)).A02;
    }

    @Override // p000X.InterfaceC55948Rt3
    public boolean BYo() {
        return this.A0H.A00 != null;
    }

    @Override // p000X.InterfaceC133076Ni
    public boolean BaO() {
        return !A04() && this.A08.A0G(this.A0P);
    }

    @Override // p000X.InterfaceC133076Ni
    public void Bji() throws IOException {
        C133166Nr c133166Nr = this.A0H;
        c133166Nr.Bji();
        this.A08.A08();
        if (c133166Nr.A00 == null) {
            RDO rdo = (RDO) this.A0F;
            IOException iOException = rdo.A0c;
            if (iOException != null) {
                throw iOException;
            }
            rdo.A0M.Bji();
        }
    }

    @Override // p000X.InterfaceC164417m8
    public /* bridge */ /* synthetic */ void CC4(InterfaceC163397kO interfaceC163397kO, boolean z) {
        R0D r0d = (R0D) interfaceC163397kO;
        this.A0D = null;
        C6O1 c6o1A0Z = AbstractC50864Ofz.A0Z(r0d.A05, r0d.A06);
        this.A07.A03(r0d.A04, c6o1A0Z, r0d.A07, r0d.A01, this.A01, r0d.A00, r0d.A03, r0d.A02);
        if (z) {
            return;
        }
        if (A04()) {
            C133216Nw.A03(this.A08, false);
            for (C133216Nw c133216Nw : this.A0U) {
                C133216Nw.A03(c133216Nw, false);
            }
        }
        this.A09.ByI(this);
    }

    @Override // p000X.InterfaceC164417m8
    public /* bridge */ /* synthetic */ void CC6(InterfaceC163397kO interfaceC163397kO, long j, long j2) {
        R0D r0d = (R0D) interfaceC163397kO;
        this.A0D = null;
        this.A05 = null;
        this.A06 = null;
        this.A0F.BuO(r0d);
        C6O1 c6o1A0Z = AbstractC50864Ofz.A0Z(r0d.A05, r0d.A06);
        C6N1 c6n1 = this.A07;
        int i = r0d.A01;
        int i2 = this.A01;
        c6n1.A04(r0d.A04, c6o1A0Z, r0d.A07, i, i2, r0d.A00, r0d.A03, r0d.A02);
        this.A09.ByI(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:297:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:421:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:428:0x038d A[LOOP:3: B:426:0x0387->B:428:0x038d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:432:0x03ae A[LOOP:4: B:430:0x03a8->B:432:0x03ae, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:438:0x03cf  */
    /* JADX WARN: Removed duplicated region for block: B:453:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:456:0x03fc  */
    /* JADX WARN: Removed duplicated region for block: B:459:0x0403  */
    /* JADX WARN: Removed duplicated region for block: B:487:0x0537  */
    /* JADX WARN: Removed duplicated region for block: B:538:0x0606  */
    @Override // p000X.InterfaceC164417m8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ C133176Ns CCE(InterfaceC163397kO interfaceC163397kO, IOException iOException, int i, long j, long j2) throws NumberFormatException {
        boolean z;
        long j3;
        C6OO c6oo;
        QS4 qs4;
        C53892Qi8 c53892Qi8;
        C52825Pu4 c52825Pu4A02;
        List list;
        int length;
        int i2;
        int i3;
        int size;
        ArrayList arrayListA00;
        int i4;
        int size2;
        int i5;
        String str;
        C127345zI c127345zI;
        int i6;
        char c;
        long j4;
        InterfaceC162887jY interfaceC162887jY;
        String str2;
        QS4 qs42;
        long jBCc;
        String str3;
        String str4;
        int i7;
        C6OO c6oo2;
        C133176Ns c133176Ns;
        int i8;
        boolean z2;
        InterfaceC162887jY interfaceC162887jY2;
        R0D r0d = (R0D) interfaceC163397kO;
        if (iOException instanceof C127345zI) {
            this.A06 = (C127345zI) iOException;
        } else if (iOException instanceof OlL) {
            this.A05 = (OlL) iOException;
        }
        C133246Nz c133246Nz = r0d.A06;
        long j5 = c133246Nz.A00;
        boolean z3 = r0d instanceof AbstractC51458Otf;
        boolean z4 = false;
        if (!this.A0N && (r0d instanceof C51457Ote)) {
            z4 = ((C51457Ote) r0d).A07;
        }
        ArrayList arrayList = this.A0K;
        int iA06 = ECF.A06(arrayList);
        if ((j5 != 0 || z4) && z3) {
            z = A03(iA06) ? false : true;
        }
        C6OB c6ob = r0d.A05;
        C6O1 c6o1A0Z = AbstractC50864Ofz.A0Z(c6ob, c133246Nz);
        int i9 = r0d.A01;
        int i10 = this.A01;
        C132756Mc c132756Mc = r0d.A04;
        int i11 = r0d.A00;
        Object obj = r0d.A07;
        long j6 = r0d.A03;
        long jA0C = Util.A0C(j6);
        long j7 = r0d.A02;
        QJS qjs = new QJS(c6o1A0Z, new C6O3(c132756Mc, obj, i9, i10, i11, jA0C, Util.A0C(j7)), iOException, i);
        InterfaceC55852Rr4 interfaceC55852Rr4 = this.A0F;
        InterfaceC55610RlX interfaceC55610RlX = this.A0G;
        RDO rdo = (RDO) interfaceC55852Rr4;
        HashMap mapA06 = rdo.A06();
        rdo.A07(mapA06);
        mapA06.put("is_predicted", Boolean.valueOf(C6OD.A00(c6ob).A0U));
        mapA06.put("segment_predicted_number", Long.valueOf(C6OD.A00(c6ob).A0C));
        final IOException iOException2 = qjs.A03;
        if (iOException2 != null) {
            mapA06.put("exception", iOException2.getLocalizedMessage());
            StringWriter stringWriter = new StringWriter();
            iOException2.printStackTrace(new PrintWriter(stringWriter));
            AbstractC93744aC.A1M(stringWriter, AnonymousClass000.A00(10), mapA06);
        }
        boolean zASR = false;
        if (z) {
            C7ZD c7zd = rdo.A0R;
            boolean z5 = c7zd.A0M;
            if (!z5) {
                rdo.A0G++;
            }
            boolean zA1N = AnonymousClass001.A1N((rdo.A09 > j7 ? 1 : (rdo.A09 == j7 ? 0 : -1)));
            rdo.A09 = j7;
            boolean z6 = iOException2 instanceof C127345zI;
            if (z6) {
                C127345zI c127345zI2 = (C127345zI) iOException2;
                boolean zA02 = C158077bC.A02(c127345zI2.headerFields, c7zd.A01);
                mapA06.put(C18M.A00(563), Integer.valueOf(c127345zI2.responseCode));
                int i12 = c127345zI2.responseCode;
                if (i12 == 404) {
                    if (z5) {
                        rdo.A0G++;
                    }
                    if (z3) {
                        long j8 = C6OD.A00(c6ob).A0C;
                        if (j8 > 0) {
                            try {
                                List listA0y = AbstractC44810L6p.A0y("x-fb-next-valid-segment-id", c127345zI2.headerFields);
                                if (listA0y != null && listA0y.size() > 0) {
                                    long j9 = Long.parseLong(C18N.A0w(listA0y, 0));
                                    if (j9 > j8) {
                                        int i13 = rdo.A0R.A09;
                                        while (i13 > 0 && j9 > j8) {
                                            AbstractC93734aB.A1T(Long.valueOf(j8), rdo.A0e, j9);
                                            i13--;
                                            j8++;
                                        }
                                    }
                                }
                            } catch (NumberFormatException unused) {
                            }
                        }
                    }
                }
                if (i12 == 404) {
                    if (rdo.A0G < 5) {
                        C6OO c6oo3 = rdo.A0Z;
                        if (c6oo3 != null) {
                            zASR = true;
                            if (c6oo3.A00(r0d, true)) {
                                rdo.A0i = true;
                                mapA06.put("cancel", "true");
                                mapA06.put("reason", "requested_manifest_refresh");
                                rdo.A0Q.BfW("on_chunk_load_error", "DefaultDashChunkSourceUpgraded", mapA06);
                            }
                        }
                        if (rdo.A0b.A0Q) {
                            mapA06.put("cancel", "true");
                            mapA06.put("reason", "dynamic_manifest");
                            rdo.A0Q.BfW("on_chunk_load_error", "DefaultDashChunkSourceUpgraded", mapA06);
                            zASR = true;
                        }
                    }
                    if (!rdo.A0b.A0Q && C6OD.A00(c6ob).A0U && c7zd.A0f) {
                        str2 = "static_manifest_and_predicted";
                    } else {
                        rdo.A0c = c127345zI2;
                        str2 = "fatal";
                    }
                    mapA06.put("reason", str2);
                    zASR = true;
                } else {
                    if (i12 != 410 && i12 != 417 && i12 != 403) {
                        if (i12 == 504 && (c6oo2 = rdo.A0Z) != null && c6oo2.A00(r0d, zA1N)) {
                            zASR = true;
                            rdo.A0i = true;
                            mapA06.put("reason", "504");
                        } else {
                            zASR = true;
                            if (rdo.A0G >= 5) {
                                rdo.A0c = c127345zI2;
                                mapA06.put("reason", "too_many_retries");
                                AbstractC93734aB.A1U("cancel", mapA06, true);
                                mapA06.put("exception", c127345zI2);
                                rdo.A0Q.BfW("on_chunk_load_error", "DefaultDashChunkSourceUpgraded", mapA06);
                            } else {
                                if (i12 == 503) {
                                    if (zA02 || c7zd.A0p) {
                                        rdo.A02++;
                                        mapA06.put("reason", "one_503");
                                        InterfaceC55707Rn8 interfaceC55707Rn8 = rdo.A0Q;
                                        interfaceC55707Rn8.BfW("on_chunk_load_error", "DefaultDashChunkSourceUpgraded", mapA06);
                                        if (rdo.A07 == 3 || (i7 = c7zd.A04) <= 0 || rdo.A02 < i7) {
                                            zASR = false;
                                            AbstractC93734aB.A1U("cancel", mapA06, false);
                                            str4 = "retrying_503_limit_NOT_reached";
                                        } else {
                                            rdo.A0c = c127345zI2;
                                            AbstractC93734aB.A1U("cancel", mapA06, true);
                                            mapA06.put("exception", c127345zI2);
                                            str4 = "retrying_503_limit_reached";
                                        }
                                        interfaceC55707Rn8.BfW(str4, "DefaultDashChunkSourceUpgraded", mapA06);
                                    }
                                } else if (i12 != 416) {
                                    if (i12 != 500 && zA02 && c7zd.A0X) {
                                        str = "one_semantics";
                                    }
                                    mapA06.put("reason", str);
                                    zASR = false;
                                } else if (zA02) {
                                    str3 = "416";
                                }
                                j3 = c7zd.A0B;
                                if (j3 > 0 || !(iOException2 instanceof OlL)) {
                                    c6oo = rdo.A0Z;
                                    if (c6oo == null && c6oo.A00(r0d, false)) {
                                        str2 = "fall_through_manifest_refrsh";
                                    } else {
                                        if (!rdo.A0b.A0Q && (r0d instanceof AbstractC51459Otg) && z6 && ((C127345zI) iOException2).responseCode == 404) {
                                            qs42 = rdo.A0p[rdo.A0L.BT8(c132756Mc)];
                                            jBCc = qs42.A02.BCc(qs42.A00);
                                            if (jBCc != -1 && jBCc != 0) {
                                                if (((AbstractC51459Otg) r0d).A00() > ((qs42.A02.Aow() + qs42.A01) + jBCc) - 1) {
                                                    zASR = true;
                                                    rdo.A0m = true;
                                                    str3 = "missing_segment_workaround";
                                                }
                                            }
                                        }
                                        int iBT8 = rdo.A0L.BT8(c132756Mc);
                                        QS4[] qs4Arr = rdo.A0p;
                                        qs4 = qs4Arr[iBT8];
                                        c53892Qi8 = rdo.A0W;
                                        c52825Pu4A02 = c53892Qi8.A02(qs4.A03.A05);
                                        if (c52825Pu4A02 != null || qs4.A07.equals(c52825Pu4A02)) {
                                            InterfaceC132646Lr interfaceC132646Lr = rdo.A0L;
                                            list = qs4.A03.A05;
                                            long jElapsedRealtime = SystemClock.elapsedRealtime();
                                            length = interfaceC132646Lr.length();
                                            int i14 = 0;
                                            for (i2 = 0; i2 < length; i2++) {
                                                if (interfaceC132646Lr.Bc4(i2, jElapsedRealtime)) {
                                                    i14++;
                                                }
                                            }
                                            HashSet hashSetA0x = AnonymousClass001.A0x();
                                            for (i3 = 0; i3 < list.size(); i3++) {
                                                AnonymousClass001.A1J(hashSetA0x, ((C52825Pu4) list.get(i3)).A00);
                                            }
                                            size = hashSetA0x.size();
                                            HashSet hashSetA0x2 = AnonymousClass001.A0x();
                                            arrayListA00 = C53892Qi8.A00(c53892Qi8, list);
                                            for (i4 = 0; i4 < arrayListA00.size(); i4++) {
                                                AnonymousClass001.A1J(hashSetA0x2, ((C52825Pu4) arrayListA00.get(i4)).A00);
                                            }
                                            size2 = size - hashSetA0x2.size();
                                            i5 = length - i14;
                                            if (i5 <= 1 || size - size2 > 1) {
                                                if (z6 && ((i6 = (c127345zI = (C127345zI) iOException2).responseCode) == 403 || i6 == 404 || i6 == 410 || i6 == 416 || i6 == 500 || i6 == 503)) {
                                                    c = 1;
                                                    if (size - size2 > 1) {
                                                        c = 2;
                                                        j4 = i5 > 1 ? 60000L : 300000L;
                                                    }
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    if (c != 1) {
                                                        size = length;
                                                        size2 = i14;
                                                    }
                                                    if (size - size2 > 1) {
                                                        if (c == 2) {
                                                            InterfaceC132646Lr interfaceC132646Lr2 = rdo.A0L;
                                                            zASR = interfaceC132646Lr2.ASR(interfaceC132646Lr2.BT8(c132756Mc), j4);
                                                        } else {
                                                            C52825Pu4 c52825Pu4 = qs4.A07;
                                                            long jElapsedRealtime2 = SystemClock.elapsedRealtime() + j4;
                                                            String str5 = c52825Pu4.A02;
                                                            Map map = c53892Qi8.A01;
                                                            long jMax = jElapsedRealtime2;
                                                            if (map.containsKey(str5)) {
                                                                jMax = Math.max(jElapsedRealtime2, AnonymousClass001.A07(map.get(str5)));
                                                            }
                                                            AnonymousClass001.A1B(str5, jMax, map);
                                                            int i15 = c52825Pu4.A00;
                                                            if (i15 != Integer.MIN_VALUE) {
                                                                Integer numValueOf = Integer.valueOf(i15);
                                                                Map map2 = c53892Qi8.A00;
                                                                if (map2.containsKey(numValueOf)) {
                                                                    jElapsedRealtime2 = Math.max(jElapsedRealtime2, AnonymousClass001.A07(map2.get(numValueOf)));
                                                                }
                                                                AnonymousClass001.A1B(numValueOf, jElapsedRealtime2, map2);
                                                            }
                                                            zASR = true;
                                                        }
                                                        Boolean boolValueOf = Boolean.valueOf(zASR);
                                                        Log.w("DefaultDashChunkSourceUpgraded", String.format("Track: blockListed=%s, chunk.trackFormat=%s, responseCode=%s", C18O.A1a(boolValueOf, c132756Mc, c127345zI.responseCode)));
                                                        if (Boolean.FALSE.equals(boolValueOf) && (interfaceC162887jY = C157817af.A02.A00) != null) {
                                                            String strValueOf = String.valueOf(c127345zI.responseCode);
                                                            StringBuilder sbA0k = AnonymousClass001.A0k();
                                                            sbA0k.append(iOException2.getMessage());
                                                            sbA0k.append(", format=");
                                                            sbA0k.append(c132756Mc);
                                                            interfaceC162887jY.C3V("HERO_SERVICE", strValueOf, AnonymousClass001.A0e(", blocklisting failed", sbA0k), iOException2, null);
                                                        }
                                                        rdo.A01 = zASR ? iBT8 : -1;
                                                        rdo.A0d = iOException2;
                                                        final String str6 = qs4Arr[iBT8].A07.A03;
                                                        Integer numValueOf2 = Integer.valueOf(iBT8);
                                                        final String str7 = String.format("Track:[%b, %d of %d, %s]", boolValueOf, numValueOf2, Integer.valueOf(rdo.A0L.length()), c132756Mc.toString());
                                                        InterfaceC56100Rvq interfaceC56100Rvq = new InterfaceC56100Rvq() { // from class: X.QyW
                                                            @Override // p000X.InterfaceC56100Rvq
                                                            public final void accept(Object obj2) {
                                                                IOException iOException3 = iOException2;
                                                                String str8 = str6;
                                                                String str9 = str7;
                                                                C6K2 c6k2 = (C6K2) obj2;
                                                                try {
                                                                    InterfaceC56023RuT interfaceC56023RuT = c6k2.A09;
                                                                    C53860QhX c53860QhXAIR = interfaceC56023RuT.AIR(Ot0.A01(iOException3, 2000), EnumC51121OkR.A0E);
                                                                    interfaceC56023RuT.BDJ().C3Y(c53860QhXAIR.A01.value, c53860QhXAIR.A00.name(), c53860QhXAIR.A02, c53860QhXAIR.A03, str8, str9, "");
                                                                } catch (Exception e) {
                                                                    AbstractC116665e2.A00(c6k2.A09, "onErrorRecoveryAttempt: caught exception, reason=%s, errorMsg=%s, url=%s", e, str9, iOException3 != null ? iOException3.getMessage() : "null IOException", str8);
                                                                }
                                                            }
                                                        };
                                                        C6N1 c6n1 = rdo.A0J;
                                                        if (c6n1 != null) {
                                                            c6n1.A06(new C54214QyS(interfaceC56100Rvq, 1));
                                                        }
                                                        if (c7zd.A0O) {
                                                            mapA06.put("track_index", numValueOf2);
                                                            mapA06.put("track_format", c132756Mc.toString());
                                                            mapA06.put("track_selection", Integer.valueOf(rdo.A0L.hashCode()));
                                                            mapA06.put("block_succeeded", boolValueOf);
                                                            mapA06.put(AbstractC76793hO.A00(4), Integer.valueOf(c127345zI.responseCode));
                                                            rdo.A0Q.BfW("blockListedTrack", "DefaultDashChunkSourceUpgraded", mapA06);
                                                        }
                                                        mapA06.put("cancel", boolValueOf);
                                                        rdo.A0Q.BfW("on_chunk_load_error", "DefaultDashChunkSourceUpgraded", mapA06);
                                                    }
                                                }
                                                str = "no_fallback_resources_are_available";
                                            } else {
                                                str = "no_fallback_options_are_available";
                                            }
                                            mapA06.put("reason", str);
                                            zASR = false;
                                        } else {
                                            str2 = "base_url_has_changed";
                                        }
                                    }
                                    mapA06.put("reason", str2);
                                    zASR = true;
                                } else {
                                    rdo.A0F++;
                                    long j10 = C6OD.A00(c6ob).A0C - 1;
                                    HashMap map3 = rdo.A0e;
                                    Object obj2 = map3.get(Long.valueOf(j10));
                                    int i16 = 0;
                                    while (obj2 != null) {
                                        j10--;
                                        i16++;
                                        obj2 = map3.get(Long.valueOf(j10));
                                    }
                                    if (rdo.A0F > j3) {
                                        zASR = ((long) i16) <= c7zd.A0C;
                                        mapA06.put("reason", "http_data_error");
                                        AbstractC93734aB.A1U("cancel", mapA06, zASR);
                                        mapA06.put("expected_predicted_number", Long.valueOf(C6OD.A00(c6ob).A0C));
                                        mapA06.put("partially_delivered", Long.valueOf(rdo.A0F));
                                        AnonymousClass001.A1E("segments_advanced", mapA06, i16);
                                        mapA06.put("error_count", Long.valueOf(rdo.A0F));
                                        rdo.A0Q.BfW("on_chunk_load_error", "DefaultDashChunkSourceUpgraded", mapA06);
                                        if (zASR) {
                                            rdo.A0F = 0L;
                                            AbstractC93734aB.A1T(Long.valueOf(C6OD.A00(c6ob).A0C), rdo.A0e, C6OD.A00(c6ob).A0C + 1);
                                            C6OD.A00(c6ob);
                                            C6OO c6oo4 = rdo.A0Z;
                                            if (c6oo4 != null) {
                                                c6oo4.A00(r0d, true);
                                            }
                                            C52748Psj c52748Psj = rdo.A0O;
                                            if (c52748Psj != null) {
                                                StringWriter stringWriter2 = new StringWriter();
                                                iOException2.printStackTrace(new PrintWriter(stringWriter2));
                                                c52748Psj.A00("NETWORK_SOURCE", "ERROR_IO", String.format("SkipSegmentOnError: PredictedNumber=%s, Exception=%s", Long.valueOf(C6OD.A00(c6ob).A0C), stringWriter2.toString()));
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    rdo.A0c = c127345zI2;
                    str2 = "fatal";
                    mapA06.put("reason", str2);
                    zASR = true;
                }
                AbstractC93734aB.A1U("cancel", mapA06, zASR);
                rdo.A0Q.BfW("on_chunk_load_error", "DefaultDashChunkSourceUpgraded", mapA06);
            } else {
                j3 = c7zd.A0B;
                if (j3 > 0) {
                    c6oo = rdo.A0Z;
                    if (c6oo == null) {
                        if (!rdo.A0b.A0Q) {
                            qs42 = rdo.A0p[rdo.A0L.BT8(c132756Mc)];
                            jBCc = qs42.A02.BCc(qs42.A00);
                            if (jBCc != -1) {
                                if (((AbstractC51459Otg) r0d).A00() > ((qs42.A02.Aow() + qs42.A01) + jBCc) - 1) {
                                }
                            }
                        }
                        int iBT82 = rdo.A0L.BT8(c132756Mc);
                        QS4[] qs4Arr2 = rdo.A0p;
                        qs4 = qs4Arr2[iBT82];
                        c53892Qi8 = rdo.A0W;
                        c52825Pu4A02 = c53892Qi8.A02(qs4.A03.A05);
                        if (c52825Pu4A02 != null) {
                        }
                        InterfaceC132646Lr interfaceC132646Lr3 = rdo.A0L;
                        list = qs4.A03.A05;
                        long jElapsedRealtime3 = SystemClock.elapsedRealtime();
                        length = interfaceC132646Lr3.length();
                        int i142 = 0;
                        while (i2 < length) {
                        }
                        HashSet hashSetA0x3 = AnonymousClass001.A0x();
                        while (i3 < list.size()) {
                        }
                        size = hashSetA0x3.size();
                        HashSet hashSetA0x22 = AnonymousClass001.A0x();
                        arrayListA00 = C53892Qi8.A00(c53892Qi8, list);
                        while (i4 < arrayListA00.size()) {
                        }
                        size2 = size - hashSetA0x22.size();
                        i5 = length - i142;
                        if (i5 <= 1) {
                            if (z6) {
                                c = 1;
                                if (size - size2 > 1) {
                                }
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                if (c != 1) {
                                }
                                if (size - size2 > 1) {
                                }
                            }
                            str = "no_fallback_resources_are_available";
                            mapA06.put("reason", str);
                            zASR = false;
                            AbstractC93734aB.A1U("cancel", mapA06, zASR);
                            rdo.A0Q.BfW("on_chunk_load_error", "DefaultDashChunkSourceUpgraded", mapA06);
                        }
                    }
                }
            }
            if (!zASR) {
                long jBAx = interfaceC55610RlX.BAx(qjs);
                c133176Ns = jBAx == -9223372036854775807L ? new C133176Ns(0, jBAx) : C133166Nr.A04;
            } else if (z) {
                c133176Ns = (!this.A0I.A0L || ((RDO) interfaceC55852Rr4).A0c == null) ? C133166Nr.A03 : C133166Nr.A04;
                if (z3) {
                    if (A01(iA06) != r0d && (interfaceC162887jY2 = C157817af.A02.A00) != null) {
                        interfaceC162887jY2.C3V("HERO_SERVICE", "UnMatchedLoadOnDiscard", AbstractC10760Rg.A0k(iOException.getMessage(), "_videoId_", (c6ob.A07 == null || C6OD.A00(c6ob).A0H == null) ? "" : C6OD.A00(c6ob).A0H.A02), iOException, null);
                    }
                    if (arrayList.isEmpty()) {
                        this.A03 = this.A02;
                    }
                }
            } else {
                Log.w("ChunkSampleStream", "Ignoring attempt to cancel non-cancelable load.");
                long jBAx2 = interfaceC55610RlX.BAx(qjs);
                if (jBAx2 == -9223372036854775807L) {
                }
            }
            i8 = c133176Ns.A00;
            z2 = true;
            if (i8 != 0 && i8 != 1) {
                z2 = false;
            }
            this.A07.A01(c132756Mc, c6o1A0Z, iOException, obj, i9, i10, i11, j6, j7, !z2);
            if (!z2) {
                this.A0D = null;
                this.A09.ByI(this);
            }
            this.A0O = z2;
            return c133176Ns;
        }
        str3 = "non_cancelable";
        mapA06.put("reason", str3);
        AbstractC93734aB.A1U("cancel", mapA06, zASR);
        rdo.A0Q.BfW("on_chunk_load_error", "DefaultDashChunkSourceUpgraded", mapA06);
        if (!zASR) {
        }
        i8 = c133176Ns.A00;
        z2 = true;
        if (i8 != 0) {
            z2 = false;
        }
        this.A07.A01(c132756Mc, c6o1A0Z, iOException, obj, i9, i10, i11, j6, j7, !z2);
        if (!z2) {
        }
        this.A0O = z2;
        return c133176Ns;
    }

    @Override // p000X.InterfaceC164417m8
    public /* bridge */ /* synthetic */ void CCg(InterfaceC163397kO interfaceC163397kO, int i) {
        R0D r0d = (R0D) interfaceC163397kO;
        C6O1 c6o1A0Z = AbstractC50864Ofz.A0Z(r0d.A05, r0d.A06);
        C6N1 c6n1 = this.A07;
        int i2 = r0d.A01;
        int i3 = this.A01;
        c6n1.A02(r0d.A04, c6o1A0Z, r0d.A07, i2, i3, r0d.A00, i, r0d.A03, r0d.A02);
    }

    @Override // p000X.InterfaceC161817hj
    public void CD0() {
        this.A08.A0A();
        for (C133216Nw c133216Nw : this.A0U) {
            c133216Nw.A0A();
        }
        for (QS4 qs4 : ((RDO) this.A0F).A0p) {
            InterfaceC55607RlU interfaceC55607RlU = qs4.A05;
            if (interfaceC55607RlU != null) {
                ((R0T) interfaceC55607RlU).A03.release();
            }
        }
        InterfaceC55558RkR interfaceC55558RkR = this.A0J;
        if (interfaceC55558RkR != null) {
            C54287Qzh c54287Qzh = (C54287Qzh) interfaceC55558RkR;
            synchronized (c54287Qzh) {
                C6OO c6oo = (C6OO) c54287Qzh.A0L.remove(this);
                if (c6oo != null) {
                    c6oo.A03.A0A();
                }
            }
        }
    }

    @Override // p000X.InterfaceC133076Ni
    public int Cks(C6KI c6ki, C6KH c6kh, int i) {
        if (A04()) {
            return -3;
        }
        C133216Nw c133216Nw = this.A08;
        int iA05 = c133216Nw.A05(c6ki, c6kh, i, this.A0P);
        if (iA05 != -4) {
            return iA05;
        }
        if (!this.A0I.A0x) {
            int iA00 = A00(this, (c133216Nw.A00 + c133216Nw.A03) - 1, 0);
            while (iA00 <= iA00) {
                A02(iA00);
                iA00++;
            }
            return iA05;
        }
        C133216Nw c133216Nw2 = this.A08;
        int iA002 = A00(this, c133216Nw2.A00 + c133216Nw2.A03, this.A00 - 1);
        while (true) {
            int i2 = this.A00;
            if (i2 > iA002) {
                return iA05;
            }
            this.A00 = i2 + 1;
            A02(i2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x00ea  */
    @Override // p000X.InterfaceC55948Rt3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Cln(long j) {
        int iASG;
        ArrayList arrayList;
        int iA06;
        C133166Nr c133166Nr = this.A0H;
        if (c133166Nr.A01 != null || A04()) {
            return;
        }
        InterfaceC55852Rr4 interfaceC55852Rr4 = this.A0F;
        R0D r0d = this.A0D;
        List list = this.A0L;
        PLy pLy = (PLy) interfaceC55852Rr4;
        C7ZD c7zd = pLy.A0R;
        if (c7zd.A0c || c7zd.A0o) {
            InterfaceC132646Lr interfaceC132646Lr = pLy.A0L;
            if (interfaceC132646Lr instanceof InterfaceC55708Rn9) {
                ((InterfaceC55708Rn9) interfaceC132646Lr).Bly(new QGV(pLy));
            }
        }
        if (pLy.A0c == null && c7zd.A0Q && pLy.A0L.D7T(r0d, list, j) && (iA06 = ECF.A06((arrayList = this.A0K))) >= 0 && Acc(j) >= 4000000) {
            AbstractC51459Otg abstractC51459Otg = (AbstractC51459Otg) arrayList.get(iA06);
            if (!(abstractC51459Otg instanceof C51457Ote ? ((C51457Ote) abstractC51459Otg).A06 : ((C51455Otc) abstractC51459Otg).A02)) {
                C133166Nr c133166Nr2 = this.A0H;
                if (c133166Nr2.A00 != null && !A03(iA06)) {
                    arrayList.remove(iA06);
                    if (arrayList.isEmpty()) {
                        this.A03 = abstractC51459Otg.A03;
                    }
                    c133166Nr2.A00();
                }
            }
        }
        if (c133166Nr.A00 == null) {
            RDO rdo = (RDO) interfaceC55852Rr4;
            if (rdo.A0c == null) {
                InterfaceC132646Lr interfaceC132646Lr2 = rdo.A0L;
                iASG = interfaceC132646Lr2.length() >= 2 ? interfaceC132646Lr2.ASG(list, j) : list.size();
            }
            if (iASG < this.A0K.size()) {
                ArrayList arrayList2 = this.A0K;
                int size = arrayList2.size();
                while (iASG < size) {
                    if (!A03(iASG)) {
                        if (iASG != -1) {
                            long j2 = ((R0D) AbstractC50864Ofz.A0w(this.A0K)).A02;
                            AbstractC51458Otf abstractC51458OtfA01 = A01(iASG);
                            if (arrayList2.isEmpty()) {
                                this.A03 = this.A02;
                            }
                            this.A0P = false;
                            C6N1 c6n1 = this.A07;
                            c6n1.A0C(new C6O3(null, null, 1, this.A01, 3, C6N1.A00(c6n1, ((R0D) abstractC51458OtfA01).A03), C6N1.A00(c6n1, j2)));
                            return;
                        }
                        return;
                    }
                    iASG++;
                }
            }
        }
    }

    @Override // p000X.InterfaceC133076Ni
    public int DB4(long j) {
        if (A04()) {
            return 0;
        }
        C133216Nw c133216Nw = this.A08;
        int iA04 = c133216Nw.A04(j, this.A0P);
        c133216Nw.A0D(iA04);
        if (iA04 <= 0) {
            return iA04;
        }
        if (!this.A0I.A0x) {
            int i = c133216Nw.A00 + c133216Nw.A03;
            int iA00 = A00(this, i - iA04, 0);
            int iA002 = iA04 == 1 ? iA00 : A00(this, i - 1, iA00);
            while (iA00 <= iA002) {
                A02(iA00);
                iA00++;
            }
            return iA04;
        }
        C133216Nw c133216Nw2 = this.A08;
        int iA003 = A00(this, c133216Nw2.A00 + c133216Nw2.A03, this.A00 - 1);
        while (true) {
            int i2 = this.A00;
            if (i2 > iA003) {
                return iA04;
            }
            this.A00 = i2 + 1;
            A02(i2);
        }
    }
}
