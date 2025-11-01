package p000X;

import androidx.media3.common.util.Util;
import com.facebook.common.dextricks.Constants;
import com.google.common.collect.ImmutableList;
import java.io.EOFException;
import java.math.RoundingMode;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RI3 implements InterfaceC55963RtL {
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;
    public C6OY A06;
    public InterfaceC56085Rva A07;
    public InterfaceC56102Rvs A08;
    public InterfaceC56102Rvs A09;
    public InterfaceC56199Ry0 A0A;
    public boolean A0B;
    public final C6OJ A0C;
    public final QYW A0D;
    public final QMn A0E;
    public final QOT A0F;
    public final InterfaceC56102Rvs A0G;

    public RI3(int i) {
        this.A0C = AbstractC50863Ofy.A0R(10);
        this.A0F = new QOT();
        this.A0D = new QYW();
        this.A02 = -9223372036854775807L;
        this.A0E = new QMn();
        RIY riy = new RIY();
        this.A0G = riy;
        this.A08 = riy;
        this.A03 = -1L;
    }

    public static long A00(int i, long j, int i2) {
        return Util.A0F(RoundingMode.DOWN, (j * i) - 1, 1000000L, i2);
    }

    private void A01() {
        InterfaceC56199Ry0 interfaceC56199Ry0 = this.A0A;
        if ((interfaceC56199Ry0 instanceof Pc6) && interfaceC56199Ry0.Bb5()) {
            long j = this.A03;
            if (j == -1 || j == interfaceC56199Ry0.AiW()) {
                return;
            }
            Pc6 pc6 = (Pc6) interfaceC56199Ry0;
            this.A0A = new Pc6(pc6.A00, pc6.A01, j, pc6.A02, pc6.A03);
            InterfaceC56085Rva interfaceC56085Rva = this.A07;
            AbstractC116205dI.A01(interfaceC56085Rva);
            interfaceC56085Rva.CuW(this.A0A);
            AbstractC116205dI.A01(this.A09);
        }
    }

    private boolean A02(InterfaceC56108Rw8 interfaceC56108Rw8) {
        InterfaceC56199Ry0 interfaceC56199Ry0 = this.A0A;
        boolean z = true;
        if (interfaceC56199Ry0 != null) {
            long jAiW = interfaceC56199Ry0.AiW();
            if (jAiW != -1 && interfaceC56108Rw8.B55() > jAiW - 4) {
                return true;
            }
        }
        try {
            z = !interfaceC56108Rw8.Cgr(this.A0C.A02, 0, 4, true);
            return z;
        } catch (EOFException unused) {
            return z;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:89:0x0073, code lost:
    
        if (r16 == false) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0075, code lost:
    
        r15.DB5(r4 + r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0079, code lost:
    
        r14.A01 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x007b, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x007c, code lost:
    
        r15.Cs1();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A03(InterfaceC56108Rw8 interfaceC56108Rw8, boolean z) throws NumberFormatException, EOFException {
        int i;
        int iB55;
        int iA00;
        int i2 = z ? Constants.LOAD_RESULT_PGO : 131072;
        interfaceC56108Rw8.Cs1();
        if (interfaceC56108Rw8.B6d() == 0) {
            C6OY c6oyA00 = this.A0E.A00(interfaceC56108Rw8, null);
            this.A06 = c6oyA00;
            if (c6oyA00 != null) {
                this.A0D.A00(c6oyA00);
            }
            iB55 = (int) interfaceC56108Rw8.B55();
            if (!z) {
                interfaceC56108Rw8.DB5(iB55);
            }
            i = 0;
        } else {
            i = 0;
            iB55 = 0;
        }
        int i3 = 0;
        int i4 = 0;
        while (true) {
            if (!A02(interfaceC56108Rw8)) {
                int iA0C = AbstractC50865Og0.A0C(this.A0C, 0);
                if ((i == 0 || ((-128000) & iA0C) == (i & (-128000))) && (iA00 = QVY.A00(iA0C)) != -1) {
                    i3++;
                    if (i3 != 1) {
                        if (i3 == 4) {
                            break;
                        }
                    } else {
                        this.A0F.A00(iA0C);
                        i = iA0C;
                    }
                    interfaceC56108Rw8.A81(iA00 - 4);
                } else {
                    int i5 = i4 + 1;
                    if (i4 == i2) {
                        if (z) {
                            return false;
                        }
                        A01();
                        throw AbstractC50863Ofy.A0c();
                    }
                    if (z) {
                        interfaceC56108Rw8.Cs1();
                        interfaceC56108Rw8.A81(iB55 + i5);
                    } else {
                        interfaceC56108Rw8.DB5(1);
                    }
                    i4 = i5;
                    i = 0;
                    i3 = 0;
                }
            } else if (i3 <= 0) {
                A01();
                throw AbstractC50863Ofy.A0c();
            }
        }
    }

    @Override // p000X.InterfaceC55963RtL
    public /* synthetic */ List BEZ() {
        return ImmutableList.m410of();
    }

    @Override // p000X.InterfaceC55963RtL
    public void BTS(InterfaceC56085Rva interfaceC56085Rva) {
        this.A07 = interfaceC56085Rva;
        InterfaceC56102Rvs interfaceC56102RvsDFQ = interfaceC56085Rva.DFQ(0, 1);
        this.A09 = interfaceC56102RvsDFQ;
        this.A08 = interfaceC56102RvsDFQ;
        this.A07.ARX();
    }

    /* JADX WARN: Removed duplicated region for block: B:351:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x03ca  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x03f3  */
    @Override // p000X.InterfaceC55963RtL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int Ckh(InterfaceC56108Rw8 interfaceC56108Rw8, C53417QGi c53417QGi) throws NumberFormatException {
        int iCtI;
        int iA0B;
        InterfaceC56199Ry0 pc6;
        C54684RIi c54684RIi;
        int iAam;
        long jA0B;
        int iA0C;
        long[] jArr;
        int i;
        int i2;
        AbstractC116205dI.A02(this.A09);
        if (this.A01 == 0) {
            try {
                A03(interfaceC56108Rw8, false);
            } catch (EOFException unused) {
                return -1;
            }
        }
        if (this.A0A == null) {
            QOT qot = this.A0F;
            int i3 = qot.A02;
            C6OJ c6ojA0R = AbstractC50863Ofy.A0R(i3);
            interfaceC56108Rw8.Cgq(c6ojA0R.A02, 0, i3);
            int i4 = qot.A05 & 1;
            int i5 = 21;
            int i6 = qot.A01;
            if (i4 != 0) {
                if (i6 != 1) {
                    i5 = 36;
                }
            } else if (i6 == 1) {
                i5 = 13;
            }
            if (c6ojA0R.A00 < i5 + 4 || !((iA0C = AbstractC50865Og0.A0C(c6ojA0R, i5)) == 1483304551 || iA0C == 1231971951)) {
                if (c6ojA0R.A00 >= 40 && AbstractC50865Og0.A0C(c6ojA0R, 36) == 1447187017) {
                    long length = interfaceC56108Rw8.getLength();
                    long jB6d = interfaceC56108Rw8.B6d();
                    long jA0B2 = AbstractC50865Og0.A0B(c6ojA0R, 6) + jB6d + qot.A02;
                    int iA06 = c6ojA0R.A06();
                    C54682RIg c54682RIg = null;
                    c54682RIg = null;
                    if (iA06 > 0) {
                        long jA00 = A00(qot.A04, iA06, qot.A03);
                        int iA0G = c6ojA0R.A0G();
                        int iA0G2 = c6ojA0R.A0G();
                        int iA0G3 = c6ojA0R.A0G();
                        c6ojA0R.A0Y(2);
                        long j = jB6d + qot.A02;
                        long[] jArr2 = new long[iA0G];
                        long[] jArr3 = new long[iA0G];
                        int i7 = 0;
                        while (true) {
                            if (i7 < iA0G) {
                                jArr2[i7] = (i7 * jA00) / iA0G;
                                jArr3[i7] = j;
                                if (iA0G3 == 1) {
                                    iA0B = c6ojA0R.A0B();
                                } else if (iA0G3 == 2) {
                                    iA0B = c6ojA0R.A0G();
                                } else if (iA0G3 == 3) {
                                    iA0B = c6ojA0R.A0D();
                                } else {
                                    if (iA0G3 != 4) {
                                        break;
                                    }
                                    iA0B = c6ojA0R.A0E();
                                }
                                j += iA0B * iA0G2;
                                i7++;
                            } else {
                                if (length != -1 && length != jA0B2) {
                                    AbstractC116545dq.A04("VbriSeeker", AbstractC10760Rg.A0j("VBRI data size mismatch: ", ", ", length, jA0B2));
                                }
                                if (jA0B2 != j) {
                                    AbstractC116545dq.A04("VbriSeeker", AbstractC10760Rg.A0w("VBRI bytes and ToC mismatch (using max): ", ", ", "\nSeeking will be inaccurate.", jA0B2, j));
                                    jA0B2 = Math.max(jA0B2, j);
                                }
                                int i8 = qot.A00;
                                c54682RIg = new C54682RIg();
                                c54682RIg.A04 = jArr2;
                                c54682RIg.A03 = jArr3;
                                c54682RIg.A02 = jA00;
                                c54682RIg.A01 = jA0B2;
                                c54682RIg.A00 = i8;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            }
                        }
                    }
                    interfaceC56108Rw8.DB5(qot.A02);
                    pc6 = c54682RIg;
                }
                interfaceC56108Rw8.Cs1();
                pc6 = null;
            } else {
                if (iA0C == 1231971951 || iA0C == 1483304551) {
                    int iA062 = c6ojA0R.A06();
                    int iA0E = (iA062 & 1) != 0 ? c6ojA0R.A0E() : -1;
                    long jA0L = (iA062 & 2) != 0 ? c6ojA0R.A0L() : -1L;
                    if ((iA062 & 4) == 4) {
                        jArr = new long[100];
                        int i9 = 0;
                        do {
                            jArr[i9] = c6ojA0R.A0B();
                            i9++;
                        } while (i9 < 100);
                    } else {
                        jArr = null;
                    }
                    if ((iA062 & 8) != 0) {
                        c6ojA0R.A0Y(4);
                    }
                    if (c6ojA0R.A05() >= 24) {
                        c6ojA0R.A0Y(21);
                        int iA0D = c6ojA0R.A0D();
                        i = (16773120 & iA0D) >> 12;
                        i2 = iA0D & 4095;
                    } else {
                        i = -1;
                        i2 = -1;
                    }
                    long j2 = iA0E;
                    int i10 = qot.A02;
                    int i11 = qot.A03;
                    int i12 = qot.A00;
                    int i13 = qot.A04;
                    QYW qyw = this.A0D;
                    if ((qyw.A00 == -1 || qyw.A01 == -1) && i != -1 && i2 != -1) {
                        qyw.A00 = i;
                        qyw.A01 = i2;
                    }
                    long jB6d2 = interfaceC56108Rw8.B6d();
                    long length2 = interfaceC56108Rw8.getLength();
                    if (length2 != -1 && jA0L != -1) {
                        long j3 = jA0L + jB6d2;
                        if (length2 != j3) {
                            AbstractC116545dq.A02(AbstractC10760Rg.A0w("Data size mismatch between stream (", ") and Xing frame (", "), using Xing value.", length2, j3));
                        }
                    }
                    interfaceC56108Rw8.DB5(qot.A02);
                    if (iA0C != 1483304551) {
                        long jA002 = (j2 == -1 || j2 == 0) ? -9223372036854775807L : A00(i13, j2, i11);
                        pc6 = null;
                        pc6 = null;
                        if (jA002 != -9223372036854775807L) {
                            if (jA0L != -1) {
                                length2 = jB6d2 + jA0L;
                            } else if (length2 != -1) {
                                jA0L = length2 - jB6d2;
                            }
                            long j4 = jA0L - i10;
                            RoundingMode roundingMode = RoundingMode.HALF_UP;
                            pc6 = new Pc6(C1TD.A00(Util.A0F(roundingMode, j4, 8000000L, jA002)), C1TD.A00(C6OZ.A03(roundingMode, j4, j2)), length2, jB6d2 + i10, false);
                        }
                    } else if (j2 != -1 && j2 != 0) {
                        long jA003 = A00(i13, j2, i11);
                        if (jA003 != -9223372036854775807L) {
                            C54683RIh c54683RIh = new C54683RIh();
                            c54683RIh.A04 = jB6d2;
                            c54683RIh.A01 = i10;
                            c54683RIh.A05 = jA003;
                            c54683RIh.A00 = i12;
                            c54683RIh.A03 = jA0L;
                            c54683RIh.A06 = jArr;
                            c54683RIh.A02 = jA0L != -1 ? jB6d2 + jA0L : -1L;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            pc6 = c54683RIh;
                        }
                    }
                } else {
                    interfaceC56108Rw8.Cs1();
                }
                pc6 = null;
            }
            C6OY c6oy = this.A06;
            long jB6d3 = interfaceC56108Rw8.B6d();
            if (c6oy != null) {
                InterfaceC164057lV[] interfaceC164057lVArr = c6oy.A01;
                int length3 = interfaceC164057lVArr.length;
                for (InterfaceC164057lV interfaceC164057lV : interfaceC164057lVArr) {
                    if (interfaceC164057lV instanceof PcF) {
                        PcF pcF = (PcF) interfaceC164057lV;
                        int i14 = 0;
                        while (true) {
                            if (i14 >= length3) {
                                jA0B = -9223372036854775807L;
                                break;
                            }
                            InterfaceC164057lV interfaceC164057lV2 = interfaceC164057lVArr[i14];
                            if (interfaceC164057lV2 instanceof PcN) {
                                PcN pcN = (PcN) interfaceC164057lV2;
                                if (((AbstractC54207QyL) pcN).A00.equals("TLEN")) {
                                    jA0B = Util.A0B(Long.parseLong(C18N.A0w(pcN.A00, 0)));
                                    break;
                                }
                            }
                            i14++;
                        }
                        int length4 = pcF.A03.length;
                        int i15 = length4 + 1;
                        long[] jArr4 = new long[i15];
                        long[] jArr5 = new long[i15];
                        jArr4[0] = jB6d3;
                        long j5 = 0;
                        jArr5[0] = 0;
                        for (int i16 = 1; i16 <= length4; i16++) {
                            int i17 = i16 - 1;
                            jB6d3 += pcF.A00 + r13[i17];
                            j5 += pcF.A01 + pcF.A04[i17];
                            jArr4[i16] = jB6d3;
                            jArr5[i16] = j5;
                        }
                        C54684RIi c54684RIi2 = new C54684RIi();
                        c54684RIi2.A01 = jArr4;
                        c54684RIi2.A02 = jArr5;
                        if (jA0B == -9223372036854775807L) {
                            jA0B = Util.A0B(jArr5[i15 - 1]);
                        }
                        c54684RIi2.A00 = jA0B;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c54684RIi = c54684RIi2;
                        InterfaceC56199Ry0 pc9 = pc6;
                        InterfaceC56199Ry0 pc62 = c54684RIi;
                        if (this.A0B) {
                            pc9 = new Pc9();
                        } else if (c54684RIi != null) {
                            pc9 = pc62;
                        } else if (pc6 == null) {
                            C6OJ c6oj = this.A0C;
                            interfaceC56108Rw8.Cgq(c6oj.A02, 0, 4);
                            qot.A00(AbstractC50865Og0.A0C(c6oj, 0));
                            pc62 = new Pc6(qot.A00, qot.A02, interfaceC56108Rw8.getLength(), interfaceC56108Rw8.B6d(), false);
                            pc9 = pc62;
                        }
                        this.A0A = pc9;
                        this.A07.CuW(pc9);
                        C133136No c133136NoA0M = AbstractC50863Ofy.A0M();
                        c133136NoA0M.A01("audio/mpeg");
                        c133136NoA0M.A02(qot.A06);
                        c133136NoA0M.A0C = 4096;
                        c133136NoA0M.A04 = qot.A01;
                        c133136NoA0M.A0J = qot.A03;
                        QYW qyw2 = this.A0D;
                        c133136NoA0M.A09 = qyw2.A00;
                        c133136NoA0M.A0A = qyw2.A01;
                        c133136NoA0M.A0S = this.A06;
                        iAam = this.A0A.Aam();
                        if (iAam != -2147483647) {
                            c133136NoA0M.A03 = iAam;
                        }
                        InterfaceC56102Rvs.A00(c133136NoA0M, this.A08);
                        this.A04 = interfaceC56108Rw8.B6d();
                    }
                }
                c54684RIi = null;
                InterfaceC56199Ry0 pc92 = pc6;
                InterfaceC56199Ry0 pc622 = c54684RIi;
                if (this.A0B) {
                }
                this.A0A = pc92;
                this.A07.CuW(pc92);
                C133136No c133136NoA0M2 = AbstractC50863Ofy.A0M();
                c133136NoA0M2.A01("audio/mpeg");
                c133136NoA0M2.A02(qot.A06);
                c133136NoA0M2.A0C = 4096;
                c133136NoA0M2.A04 = qot.A01;
                c133136NoA0M2.A0J = qot.A03;
                QYW qyw22 = this.A0D;
                c133136NoA0M2.A09 = qyw22.A00;
                c133136NoA0M2.A0A = qyw22.A01;
                c133136NoA0M2.A0S = this.A06;
                iAam = this.A0A.Aam();
                if (iAam != -2147483647) {
                }
                InterfaceC56102Rvs.A00(c133136NoA0M2, this.A08);
                this.A04 = interfaceC56108Rw8.B6d();
            } else {
                c54684RIi = null;
                InterfaceC56199Ry0 pc922 = pc6;
                InterfaceC56199Ry0 pc6222 = c54684RIi;
                if (this.A0B) {
                }
                this.A0A = pc922;
                this.A07.CuW(pc922);
                C133136No c133136NoA0M22 = AbstractC50863Ofy.A0M();
                c133136NoA0M22.A01("audio/mpeg");
                c133136NoA0M22.A02(qot.A06);
                c133136NoA0M22.A0C = 4096;
                c133136NoA0M22.A04 = qot.A01;
                c133136NoA0M22.A0J = qot.A03;
                QYW qyw222 = this.A0D;
                c133136NoA0M22.A09 = qyw222.A00;
                c133136NoA0M22.A0A = qyw222.A01;
                c133136NoA0M22.A0S = this.A06;
                iAam = this.A0A.Aam();
                if (iAam != -2147483647) {
                }
                InterfaceC56102Rvs.A00(c133136NoA0M22, this.A08);
                this.A04 = interfaceC56108Rw8.B6d();
            }
        } else {
            long j6 = this.A04;
            if (j6 != 0) {
                long jB6d4 = interfaceC56108Rw8.B6d();
                if (jB6d4 < j6) {
                    interfaceC56108Rw8.DB5((int) (j6 - jB6d4));
                }
            }
        }
        int i18 = this.A00;
        if (i18 == 0) {
            interfaceC56108Rw8.Cs1();
            if (!A02(interfaceC56108Rw8)) {
                int iA0C2 = AbstractC50865Og0.A0C(this.A0C, 0);
                if (((-128000) & iA0C2) != (this.A01 & (-128000)) || QVY.A00(iA0C2) == -1) {
                    interfaceC56108Rw8.DB5(1);
                    this.A01 = 0;
                    return 0;
                }
                QOT qot2 = this.A0F;
                qot2.A00(iA0C2);
                if (this.A02 == -9223372036854775807L) {
                    this.A02 = this.A0A.BJk(interfaceC56108Rw8.B6d());
                }
                i18 = qot2.A02;
                this.A00 = i18;
                this.A03 = interfaceC56108Rw8.B6d() + i18;
                iCtI = this.A08.CtI(interfaceC56108Rw8, i18, true);
                if (iCtI != -1) {
                    int i19 = this.A00 - iCtI;
                    this.A00 = i19;
                    if (i19 <= 0) {
                        InterfaceC56102Rvs interfaceC56102Rvs = this.A08;
                        long j7 = this.A05;
                        interfaceC56102Rvs.CtU(null, 1, this.A0F.A02, 0, this.A02 + ((j7 * 1000000) / r4.A03));
                        this.A05 += r4.A04;
                        this.A00 = 0;
                    }
                    return 0;
                }
            }
        } else {
            iCtI = this.A08.CtI(interfaceC56108Rw8, i18, true);
            if (iCtI != -1) {
            }
        }
        return -1;
    }

    @Override // p000X.InterfaceC55963RtL
    public void CuT(long j, long j2) {
        this.A01 = 0;
        this.A02 = -9223372036854775807L;
        this.A05 = 0L;
        this.A00 = 0;
    }

    @Override // p000X.InterfaceC55963RtL
    public boolean DBG(InterfaceC56108Rw8 interfaceC56108Rw8) {
        return A03(interfaceC56108Rw8, true);
    }

    @Override // p000X.InterfaceC55963RtL
    public void release() {
    }

    public RI3() {
        this(0);
    }
}
