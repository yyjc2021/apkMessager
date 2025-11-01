package androidx.media3.extractor.ogg;

import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import p000X.AbstractC116205dI;
import p000X.AbstractC50863Ofy;
import p000X.AbstractC50867Og2;
import p000X.AbstractC53792QbO;
import p000X.AnonymousClass001;
import p000X.C132756Mc;
import p000X.C152217Ae;
import p000X.C51488Ou9;
import p000X.C51489OuA;
import p000X.C51490OuB;
import p000X.C52634Pqg;
import p000X.C52676PrU;
import p000X.C53549QNo;
import p000X.C54315R0j;
import p000X.C54316R0k;
import p000X.C6O0;
import p000X.C6OG;
import p000X.C6OJ;
import p000X.C7B7;
import p000X.InterfaceC164077lX;
import p000X.InterfaceC164687mb;
import p000X.InterfaceC55854Rr6;
import p000X.InterfaceC55965RtN;
import p000X.InterfaceC56107Rw7;
import p000X.QQ2;
import p000X.QQF;
import p000X.QSa;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class OggExtractor implements InterfaceC164687mb {
    public C7B7 A00;
    public QQF A01;
    public boolean A02;

    private boolean A00(InterfaceC56107Rw7 interfaceC56107Rw7) {
        QQF c51490OuB;
        QQ2 qq2 = new QQ2();
        if (qq2.A01(interfaceC56107Rw7, true) && (qq2.A03 & 2) == 2) {
            int iMin = Math.min(qq2.A00, 8);
            C6OJ c6ojA0R = AbstractC50863Ofy.A0R(iMin);
            interfaceC56107Rw7.Cgq(c6ojA0R.A02, 0, iMin);
            c6ojA0R.A0X(0);
            if (c6ojA0R.A05() >= 5 && c6ojA0R.A0B() == 127 && c6ojA0R.A0L() == 1179402563) {
                c51490OuB = new C51488Ou9();
            } else {
                c6ojA0R.A0X(0);
                if (AbstractC53792QbO.A02(c6ojA0R, 1, true)) {
                    c51490OuB = new C51489OuA();
                } else {
                    c6ojA0R.A0X(0);
                    if (C51490OuB.A00(c6ojA0R, C51490OuB.A02)) {
                        c51490OuB = new C51490OuB();
                    }
                }
            }
            this.A01 = c51490OuB;
            return true;
        }
        return false;
    }

    @Override // p000X.InterfaceC164687mb
    public /* synthetic */ InterfaceC164687mb BLo() {
        return this;
    }

    @Override // p000X.InterfaceC164687mb
    public void BTG(C7B7 c7b7) {
        this.A00 = c7b7;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01bd  */
    @Override // p000X.InterfaceC164687mb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int Ckf(InterfaceC56107Rw7 interfaceC56107Rw7, C6O0 c6o0) throws C152217Ae, EOFException, InterruptedIOException {
        int i;
        int i2;
        int iA0G;
        int i3;
        long jA00;
        AbstractC116205dI.A02(this.A00);
        if (this.A01 == null) {
            if (!A00(interfaceC56107Rw7)) {
                throw C152217Ae.A00("Failed to determine bitstream type");
            }
            ((C6OG) interfaceC56107Rw7).A01 = 0;
        }
        if (!this.A02) {
            InterfaceC55965RtN interfaceC55965RtNDFP = this.A00.DFP(0, 1);
            this.A00.ARX();
            QQF qqf = this.A01;
            qqf.A06 = this.A00;
            qqf.A07 = interfaceC55965RtNDFP;
            qqf.A02(true);
            this.A02 = true;
        }
        QQF qqf2 = this.A01;
        AbstractC116205dI.A02(qqf2.A07);
        int i4 = qqf2.A01;
        if (i4 == 0) {
            while (true) {
                C53549QNo c53549QNo = qqf2.A0C;
                if (!c53549QNo.A00(interfaceC56107Rw7)) {
                    break;
                }
                C6OG c6og = (C6OG) interfaceC56107Rw7;
                long j = c6og.A02;
                long j2 = qqf2.A04;
                qqf2.A03 = j - j2;
                if (!qqf2.A01(c53549QNo.A02, qqf2.A09, j2)) {
                    C132756Mc c132756Mc = qqf2.A09.A00;
                    qqf2.A00 = c132756Mc.A0L;
                    if (!qqf2.A0A) {
                        qqf2.A07.AVT(c132756Mc);
                        qqf2.A0A = true;
                    }
                    InterfaceC55854Rr6 c54316R0k = qqf2.A09.A01;
                    if (c54316R0k == null) {
                        long j3 = c6og.A04;
                        if (j3 == -1) {
                            c54316R0k = new C54316R0k();
                            qqf2.A08 = c54316R0k;
                        } else {
                            QQ2 qq2 = qqf2.A0C.A03;
                            boolean zA1N = AnonymousClass001.A1N(qq2.A03 & 4);
                            long j4 = qqf2.A04;
                            long j5 = qq2.A01 + qq2.A00;
                            long j6 = qq2.A04;
                            C54315R0j c54315R0j = new C54315R0j();
                            if (j4 >= 0) {
                                boolean z = j3 > j4;
                                AbstractC116205dI.A05(z);
                                c54315R0j.A0A = qqf2;
                                c54315R0j.A04 = j4;
                                c54315R0j.A03 = j3;
                                if (j5 == j3 - j4 || zA1N) {
                                    c54315R0j.A08 = j6;
                                    c54315R0j.A00 = 4;
                                } else {
                                    c54315R0j.A00 = 0;
                                }
                                c54315R0j.A09 = new QQ2();
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                qqf2.A08 = c54315R0j;
                            }
                        }
                    } else {
                        qqf2.A08 = c54316R0k;
                    }
                    qqf2.A01 = 2;
                    C6OJ c6oj = qqf2.A0C.A02;
                    byte[] bArr = c6oj.A02;
                    if (bArr.length == 65025) {
                        return 0;
                    }
                    c6oj.A0Z(Arrays.copyOf(bArr, Math.max(65025, c6oj.A00)), c6oj.A00);
                    return 0;
                }
                qqf2.A04 = c6og.A02;
            }
        } else {
            if (i4 == 1) {
                ((C6OG) interfaceC56107Rw7).DB6((int) qqf2.A04, false);
                qqf2.A01 = 2;
                return 0;
            }
            if (i4 != 2) {
                return -1;
            }
            long jCkj = qqf2.A08.Ckj(interfaceC56107Rw7);
            if (jCkj >= 0) {
                c6o0.A00 = jCkj;
                return 1;
            }
            if (jCkj < -1) {
                long j7 = -(jCkj + 2);
                if (qqf2 instanceof C51489OuA) {
                    C51489OuA c51489OuA = (C51489OuA) qqf2;
                    ((QQF) c51489OuA).A02 = j7;
                    c51489OuA.A04 = AnonymousClass001.A1N((j7 > 0L ? 1 : (j7 == 0L ? 0 : -1)));
                    C52676PrU c52676PrU = c51489OuA.A02;
                    c51489OuA.A00 = c52676PrU != null ? c52676PrU.A02 : 0;
                } else {
                    qqf2.A02 = j7;
                }
            }
            if (!qqf2.A0B) {
                InterfaceC164077lX interfaceC164077lXALk = qqf2.A08.ALk();
                AbstractC116205dI.A02(interfaceC164077lXALk);
                qqf2.A06.CuU(interfaceC164077lXALk);
                qqf2.A07.AQB(interfaceC164077lXALk.Aks());
                qqf2.A0B = true;
            }
            if (qqf2.A03 > 0 || qqf2.A0C.A00(interfaceC56107Rw7)) {
                qqf2.A03 = 0L;
                C6OJ c6oj2 = qqf2.A0C.A02;
                if (qqf2 instanceof C51489OuA) {
                    C51489OuA c51489OuA2 = (C51489OuA) qqf2;
                    byte[] bArr2 = c6oj2.A02;
                    byte b = bArr2[0];
                    if ((b & 1) != 1) {
                        C52634Pqg c52634Pqg = c51489OuA2.A03;
                        AbstractC116205dI.A02(c52634Pqg);
                        boolean z2 = c52634Pqg.A04[(b >> 1) & (255 >>> (8 - c52634Pqg.A00))].A00;
                        C52676PrU c52676PrU2 = c52634Pqg.A02;
                        int i5 = !z2 ? c52676PrU2.A02 : c52676PrU2.A03;
                        jA00 = c51489OuA2.A04 ? (c51489OuA2.A00 + i5) / 4 : 0;
                        int length = bArr2.length;
                        int i6 = c6oj2.A00 + 4;
                        if (length < i6) {
                            byte[] bArrCopyOf = Arrays.copyOf(bArr2, i6);
                            c6oj2.A0Z(bArrCopyOf, bArrCopyOf.length);
                        } else {
                            c6oj2.A0W(i6);
                        }
                        AbstractC50867Og2.A0t(c6oj2, jA00);
                        c51489OuA2.A04 = true;
                        c51489OuA2.A00 = i5;
                        if (jA00 >= 0) {
                            long j8 = qqf2.A02;
                            if (j8 + jA00 >= qqf2.A05) {
                                qqf2.A07.CtJ(c6oj2, c6oj2.A00);
                                qqf2.A07.CtS(null, 1, c6oj2.A00, 0, (j8 * 1000000) / qqf2.A00);
                                qqf2.A05 = -1L;
                            }
                        }
                    }
                    jA00 = -1;
                } else {
                    boolean z3 = qqf2 instanceof C51490OuB;
                    byte[] bArr3 = c6oj2.A02;
                    if (z3) {
                        jA00 = (qqf2.A00 * QSa.A00(bArr3[0], bArr3.length > 1 ? bArr3[1] : (byte) 0)) / 1000000;
                    } else {
                        if (bArr3[0] == -1) {
                            int i7 = (bArr3[2] & 255) >> 4;
                            if (i7 == 6 || i7 == 7) {
                                c6oj2.A0Y(4);
                                c6oj2.A0N();
                            }
                            switch (i7) {
                                case 1:
                                    i3 = 192;
                                    break;
                                case 2:
                                case 3:
                                case 4:
                                case 5:
                                    i = i7 - 2;
                                    i2 = 576;
                                    i3 = i2 << i;
                                    break;
                                case 6:
                                    iA0G = c6oj2.A0B();
                                    i3 = iA0G + 1;
                                    break;
                                case 7:
                                    iA0G = c6oj2.A0G();
                                    i3 = iA0G + 1;
                                    break;
                                case 8:
                                case 9:
                                case 10:
                                case 11:
                                case 12:
                                case 13:
                                case 14:
                                case 15:
                                    i = i7 - 8;
                                    i2 = 256;
                                    i3 = i2 << i;
                                    break;
                                default:
                                    i3 = -1;
                                    break;
                            }
                            c6oj2.A0X(0);
                            jA00 = i3;
                        }
                        jA00 = -1;
                    }
                    if (jA00 >= 0) {
                    }
                }
                qqf2.A02 += jA00;
                return 0;
            }
        }
        qqf2.A01 = 3;
        return -1;
    }

    @Override // p000X.InterfaceC164687mb
    public void CuT(long j, long j2) {
        QQF qqf = this.A01;
        if (qqf != null) {
            C53549QNo c53549QNo = qqf.A0C;
            QQ2 qq2 = c53549QNo.A03;
            qq2.A03 = 0;
            qq2.A04 = 0L;
            qq2.A02 = 0;
            qq2.A01 = 0;
            qq2.A00 = 0;
            c53549QNo.A02.A0V(0);
            c53549QNo.A00 = -1;
            c53549QNo.A01 = false;
            if (j == 0) {
                qqf.A02(!qqf.A0B);
            } else if (qqf.A01 != 0) {
                long j3 = (qqf.A00 * j2) / 1000000;
                qqf.A05 = j3;
                qqf.A08.DCk(j3);
                qqf.A01 = 2;
            }
        }
    }

    @Override // p000X.InterfaceC164687mb
    public boolean DBE(InterfaceC56107Rw7 interfaceC56107Rw7) {
        try {
            return A00(interfaceC56107Rw7);
        } catch (C152217Ae unused) {
            return false;
        }
    }

    @Override // p000X.InterfaceC164687mb
    public void release() {
    }
}
