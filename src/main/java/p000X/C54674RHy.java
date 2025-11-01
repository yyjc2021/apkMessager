package p000X;

import com.facebook.common.dextricks.Constants;
import com.facebook.common.dextricks.OdexSchemeArtXdex;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.RHy, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54674RHy implements InterfaceC55963RtL {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public long A04;
    public C6OY A05;
    public InterfaceC56085Rva A06;
    public Qj0 A07;
    public InterfaceC56102Rvs A08;
    public Pc3 A09;
    public final C6OJ A0A;
    public final C53416QGh A0B;
    public final byte[] A0C;

    public C54674RHy(int i) {
        this.A0C = new byte[42];
        this.A0A = new C6OJ(new byte[Constants.LOAD_RESULT_PGO], 0);
        this.A0B = new C53416QGh();
        this.A03 = 0;
    }

    @Override // p000X.InterfaceC55963RtL
    public /* synthetic */ List BEZ() {
        return ImmutableList.m410of();
    }

    @Override // p000X.InterfaceC55963RtL
    public void BTS(InterfaceC56085Rva interfaceC56085Rva) {
        this.A06 = interfaceC56085Rva;
        this.A08 = interfaceC56085Rva.DFQ(0, 1);
        interfaceC56085Rva.ARX();
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x024f A[PHI: r1 r10
      0x024f: PHI (r1v10 X.6OY) = (r1v8 X.6OY), (r1v11 X.6OY) binds: [B:103:0x024c, B:97:0x01ed] A[DONT_GENERATE, DONT_INLINE]
      0x024f: PHI (r10v2 X.6OY) = (r10v0 X.6OY), (r10v4 X.6OY) binds: [B:103:0x024c, B:97:0x01ed] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0359  */
    @Override // p000X.InterfaceC55963RtL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int Ckh(InterfaceC56108Rw8 interfaceC56108Rw8, C53417QGi c53417QGi) throws C152217Ae {
        int i;
        String str;
        boolean zA0C;
        C6OY c6oy;
        C6OY c6oy2;
        long j;
        long j2;
        InterfaceC55891Rrs ris;
        boolean z;
        boolean zA01;
        C53416QGh c53416QGh;
        long j3;
        int i2 = this.A03;
        if (i2 == 0) {
            i = 1;
            interfaceC56108Rw8.Cs1();
            long jB55 = interfaceC56108Rw8.B55();
            C6OY c6oy3 = null;
            C6OY c6oyA00 = new QMn().A00(interfaceC56108Rw8, null);
            if (c6oyA00 != null && c6oyA00.A01.length != 0) {
                c6oy3 = c6oyA00;
            }
            interfaceC56108Rw8.DB5((int) (interfaceC56108Rw8.B55() - jB55));
            this.A05 = c6oy3;
        } else if (i2 == 1) {
            interfaceC56108Rw8.Cgq(this.A0C, 0, 42);
            interfaceC56108Rw8.Cs1();
            i = 2;
        } else if (i2 != 2) {
            if (i2 == 3) {
                Qj0 qj0 = this.A07;
                do {
                    interfaceC56108Rw8.Cs1();
                    i = 4;
                    C133336Oj c133336Oj = new C133336Oj(new byte[4]);
                    interfaceC56108Rw8.Cgq(c133336Oj.A03, 0, 4);
                    zA0C = c133336Oj.A0C();
                    int iA03 = c133336Oj.A03(7);
                    int iA032 = c133336Oj.A03(24) + 4;
                    if (iA03 == 0) {
                        byte[] bArr = new byte[38];
                        interfaceC56108Rw8.readFully(bArr, 0, 38);
                        qj0 = new Qj0(bArr, 4);
                    } else {
                        if (qj0 == null) {
                            throw AbstractC50863Ofy.A0f();
                        }
                        if (iA03 == 3) {
                            qj0 = qj0.A04(AbstractC53282QAj.A00(InterfaceC56108Rw8.A00(interfaceC56108Rw8, iA032)));
                        } else if (iA03 == 4) {
                            C6OJ c6ojA00 = InterfaceC56108Rw8.A00(interfaceC56108Rw8, iA032);
                            c6ojA00.A0Y(4);
                            c6oy = AbstractC53808Qbi.A00(Arrays.asList(AbstractC53808Qbi.A01(c6ojA00, false, false).A00));
                            c6oy2 = qj0.A0A;
                            if (c6oy2 != null) {
                                c6oy = c6oy == null ? c6oy2 : c6oy2.A00(c6oy.A01);
                            }
                            int i3 = qj0.A05;
                            int i4 = qj0.A03;
                            int i5 = qj0.A06;
                            int i6 = qj0.A04;
                            int i7 = qj0.A07;
                            int i8 = qj0.A02;
                            int i9 = qj0.A00;
                            long j4 = qj0.A09;
                            C52502PoU c52502PoU = qj0.A0B;
                            qj0 = new Qj0();
                            qj0.A05 = i3;
                            qj0.A03 = i4;
                            qj0.A06 = i5;
                            qj0.A04 = i6;
                            qj0.A07 = i7;
                            qj0.A08 = Qj0.A01(i7);
                            qj0.A02 = i8;
                            qj0.A00 = i9;
                            qj0.A01 = Qj0.A00(i9);
                            qj0.A09 = j4;
                            qj0.A0B = c52502PoU;
                            qj0.A0A = c6oy;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        } else if (iA03 == 6) {
                            C6OJ c6ojA002 = InterfaceC56108Rw8.A00(interfaceC56108Rw8, iA032);
                            c6ojA002.A0Y(4);
                            c6oy = new C6OY(ImmutableList.m411of((Object) C54210QyO.A00(c6ojA002)));
                            c6oy2 = qj0.A0A;
                            if (c6oy2 != null) {
                            }
                            int i32 = qj0.A05;
                            int i42 = qj0.A03;
                            int i52 = qj0.A06;
                            int i62 = qj0.A04;
                            int i72 = qj0.A07;
                            int i82 = qj0.A02;
                            int i92 = qj0.A00;
                            long j42 = qj0.A09;
                            C52502PoU c52502PoU2 = qj0.A0B;
                            qj0 = new Qj0();
                            qj0.A05 = i32;
                            qj0.A03 = i42;
                            qj0.A06 = i52;
                            qj0.A04 = i62;
                            qj0.A07 = i72;
                            qj0.A08 = Qj0.A01(i72);
                            qj0.A02 = i82;
                            qj0.A00 = i92;
                            qj0.A01 = Qj0.A00(i92);
                            qj0.A09 = j42;
                            qj0.A0B = c52502PoU2;
                            qj0.A0A = c6oy;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        } else {
                            interfaceC56108Rw8.DB5(iA032);
                        }
                    }
                    this.A07 = qj0;
                } while (!zA0C);
                AbstractC116205dI.A01(qj0);
                Qj0 qj02 = this.A07;
                this.A02 = Math.max(qj02.A06, 6);
                C132756Mc c132756McA03 = qj02.A03(this.A05, this.A0C);
                InterfaceC56102Rvs interfaceC56102Rvs = this.A08;
                C133136No c133136NoA0N = AbstractC50863Ofy.A0N(c132756McA03);
                c133136NoA0N.A01("audio/flac");
                InterfaceC56102Rvs.A00(c133136NoA0N, interfaceC56102Rvs);
            } else {
                if (i2 != 4) {
                    AbstractC116205dI.A01(this.A08);
                    AbstractC116205dI.A01(this.A07);
                    Pc3 pc3 = this.A09;
                    if (pc3 != null && pc3.A00 != null) {
                        return pc3.A00(interfaceC56108Rw8, c53417QGi);
                    }
                    if (this.A04 == -1) {
                        Qj0 qj03 = this.A07;
                        interfaceC56108Rw8.Cs1();
                        interfaceC56108Rw8.A81(1);
                        byte[] bArr2 = new byte[1];
                        interfaceC56108Rw8.Cgq(bArr2, 0, 1);
                        boolean z2 = (bArr2[0] & 1) == 1;
                        interfaceC56108Rw8.A81(2);
                        int i10 = z2 ? 7 : 6;
                        C6OJ c6ojA0R = AbstractC50863Ofy.A0R(i10);
                        byte[] bArr3 = c6ojA0R.A02;
                        int i11 = 0;
                        do {
                            int iCgo = interfaceC56108Rw8.Cgo(bArr3, i11, i10 - i11);
                            if (iCgo == -1) {
                                break;
                            }
                            i11 += iCgo;
                        } while (i11 < i10);
                        c6ojA0R.A0W(i11);
                        interfaceC56108Rw8.Cs1();
                        try {
                            long jA0N = c6ojA0R.A0N();
                            if (!z2) {
                                jA0N *= qj03.A03;
                            }
                            this.A04 = jA0N;
                        } catch (NumberFormatException unused) {
                            throw C152217Ae.A00(null);
                        }
                    } else {
                        C6OJ c6oj = this.A0A;
                        int i12 = c6oj.A00;
                        if (i12 < 32768) {
                            int i13 = interfaceC56108Rw8.read(c6oj.A02, i12, Constants.LOAD_RESULT_PGO - i12);
                            if (i13 == -1) {
                                z = true;
                                if (c6oj.A05() == 0) {
                                    InterfaceC56102Rvs.A01(this.A08, this.A00, (this.A04 * 1000000) / this.A07.A07);
                                    return -1;
                                }
                            } else {
                                z = false;
                                c6oj.A0W(i12 + i13);
                            }
                        } else {
                            z = false;
                        }
                        int i14 = c6oj.A01;
                        int i15 = this.A00;
                        int i16 = this.A02;
                        if (i15 < i16) {
                            c6oj.A0Y(Math.min(i16 - i15, c6oj.A05()));
                        }
                        AbstractC116205dI.A01(this.A07);
                        int i17 = c6oj.A01;
                        while (true) {
                            int i18 = c6oj.A00;
                            if (i17 <= i18 - 16) {
                                c6oj.A0X(i17);
                                Qj0 qj04 = this.A07;
                                int i19 = this.A01;
                                c53416QGh = this.A0B;
                                if (AbstractC53620QTl.A01(c6oj, c53416QGh, qj04, i19)) {
                                    c6oj.A0X(i17);
                                    break;
                                }
                                i17++;
                            } else {
                                if (z) {
                                    while (i17 <= i18 - this.A02) {
                                        c6oj.A0X(i17);
                                        try {
                                            zA01 = AbstractC53620QTl.A01(c6oj, this.A0B, this.A07, this.A01);
                                        } catch (IndexOutOfBoundsException unused2) {
                                            zA01 = false;
                                        }
                                        int i20 = c6oj.A01;
                                        i18 = c6oj.A00;
                                        if (i20 > i18 || !zA01) {
                                            i17++;
                                        } else {
                                            c6oj.A0X(i17);
                                            c53416QGh = this.A0B;
                                        }
                                    }
                                    c6oj.A0X(i18);
                                } else {
                                    c6oj.A0X(i17);
                                }
                                j3 = -1;
                            }
                        }
                        j3 = c53416QGh.A00;
                        int i21 = c6oj.A01 - i14;
                        c6oj.A0X(i14);
                        this.A08.CtJ(c6oj, i21);
                        int i22 = this.A00 + i21;
                        this.A00 = i22;
                        if (j3 != -1) {
                            InterfaceC56102Rvs.A01(this.A08, i22, (this.A04 * 1000000) / this.A07.A07);
                            this.A00 = 0;
                            this.A04 = j3;
                        }
                        byte[] bArr4 = c6oj.A02;
                        int length = bArr4.length - c6oj.A00;
                        int iA05 = c6oj.A05();
                        if (iA05 < 16 && length < 16) {
                            System.arraycopy(bArr4, c6oj.A01, bArr4, 0, iA05);
                            c6oj.A0X(0);
                            c6oj.A0W(iA05);
                            return 0;
                        }
                    }
                    return 0;
                }
                interfaceC56108Rw8.Cs1();
                C6OJ c6ojA0R2 = AbstractC50863Ofy.A0R(2);
                InterfaceC56108Rw8.A01(c6ojA0R2, interfaceC56108Rw8, 2);
                int iA0G = c6ojA0R2.A0G();
                if ((iA0G >> 2) != 16382) {
                    interfaceC56108Rw8.Cs1();
                    str = "First frame does not start with sync code.";
                    throw C152217Ae.A00(str);
                }
                interfaceC56108Rw8.Cs1();
                this.A01 = iA0G;
                InterfaceC56085Rva interfaceC56085Rva = this.A06;
                long jB6d = interfaceC56108Rw8.B6d();
                long length2 = interfaceC56108Rw8.getLength();
                AbstractC116205dI.A01(this.A07);
                final Qj0 qj05 = this.A07;
                C52502PoU c52502PoU3 = qj05.A0B;
                if (c52502PoU3 != null && c52502PoU3.A01.length > 0) {
                    RIK rik = new RIK();
                    rik.A01 = qj05;
                    rik.A00 = jB6d;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    ris = rik;
                } else if (length2 != -1) {
                    long j5 = qj05.A09;
                    if (j5 > 0) {
                        int i23 = this.A01;
                        InterfaceC55769Rp4 interfaceC55769Rp4 = new InterfaceC55769Rp4() { // from class: X.RHc
                            @Override // p000X.InterfaceC55769Rp4
                            public final long DEw(long j6) {
                                return AbstractC50866Og1.A0G((j6 * r2.A07) / 1000000, qj05.A09 - 1);
                            }
                        };
                        C54655RHf c54655RHf = new C54655RHf();
                        c54655RHf.A02 = qj05;
                        c54655RHf.A00 = i23;
                        c54655RHf.A01 = new C53416QGh();
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        long jA02 = qj05.A02();
                        int i24 = qj05.A04;
                        if (i24 > 0) {
                            j = (i24 + qj05.A06) / 2;
                            j2 = 1;
                        } else {
                            int i25 = qj05.A05;
                            j = ((((i25 != qj05.A03 || i25 <= 0) ? OdexSchemeArtXdex.STATE_PGO_NEEDED : i25) * qj05.A02) * qj05.A00) / 8;
                            j2 = 64;
                        }
                        Pc3 pc32 = new Pc3(interfaceC55769Rp4, c54655RHf, Math.max(6, qj05.A06), jA02, j5, jB6d, length2, j + j2);
                        this.A09 = pc32;
                        ris = pc32.A01;
                    } else {
                        ris = new RIS(qj05.A02());
                    }
                }
                interfaceC56085Rva.CuW(ris);
                i = 5;
            }
        } else {
            if (InterfaceC56108Rw8.A00(interfaceC56108Rw8, 4).A0L() != 1716281667) {
                str = "Failed to read FLAC stream marker.";
                throw C152217Ae.A00(str);
            }
            i = 3;
        }
        this.A03 = i;
        return 0;
    }

    @Override // p000X.InterfaceC55963RtL
    public void CuT(long j, long j2) {
        if (j == 0) {
            this.A03 = 0;
        } else {
            Pc3 pc3 = this.A09;
            if (pc3 != null) {
                pc3.A01(j2);
            }
        }
        this.A04 = j2 != 0 ? -1L : 0L;
        this.A00 = 0;
        this.A0A.A0V(0);
    }

    @Override // p000X.InterfaceC55963RtL
    public boolean DBG(InterfaceC56108Rw8 interfaceC56108Rw8) {
        new QMn().A00(interfaceC56108Rw8, AbstractC54060QnO.A00);
        C6OJ c6ojA0R = AbstractC50863Ofy.A0R(4);
        interfaceC56108Rw8.Cgq(c6ojA0R.A02, 0, 4);
        return c6ojA0R.A0L() == 1716281667;
    }

    @Override // p000X.InterfaceC55963RtL
    public void release() {
    }

    public C54674RHy() {
        this(0);
    }
}
