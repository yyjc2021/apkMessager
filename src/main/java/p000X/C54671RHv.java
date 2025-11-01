package p000X;

import android.util.SparseArray;
import androidx.media3.common.util.Util;
import com.facebook.common.dextricks.OdexSchemeArtXdex;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.google.common.collect.ImmutableList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.RHv, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54671RHv implements InterfaceC55963RtL {
    public InterfaceC56085Rva A00;
    public Pc4 A01;
    public boolean A02;
    public long A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public final QS1 A09 = new QS1(0);
    public final C6OJ A08 = AbstractC50863Ofy.A0R(4096);
    public final SparseArray A07 = AbstractC36435HSq.A0f();
    public final QXC A0A = new QXC();

    @Override // p000X.InterfaceC55963RtL
    public /* synthetic */ List BEZ() {
        return ImmutableList.m410of();
    }

    @Override // p000X.InterfaceC55963RtL
    public void BTS(InterfaceC56085Rva interfaceC56085Rva) {
        this.A00 = interfaceC56085Rva;
    }

    @Override // p000X.InterfaceC55963RtL
    public int Ckh(InterfaceC56108Rw8 interfaceC56108Rw8, C53417QGi c53417QGi) {
        int iA0C;
        int iA0G;
        InterfaceC55947Rt1 rja;
        InterfaceC55891Rrs ris;
        long j;
        long jA00;
        long jA002;
        InterfaceC56085Rva interfaceC56085Rva = this.A00;
        AbstractC116205dI.A02(interfaceC56085Rva);
        long length = interfaceC56108Rw8.getLength();
        if (length != -1) {
            QXC qxc = this.A0A;
            if (!qxc.A03) {
                if (!qxc.A05) {
                    int iA09 = AbstractC50863Ofy.A09(20000L, length);
                    j = length - iA09;
                    if (interfaceC56108Rw8.B6d() == j) {
                        C6OJ c6oj = qxc.A06;
                        c6oj.A0V(iA09);
                        interfaceC56108Rw8.Cs1();
                        interfaceC56108Rw8.Cgq(c6oj.A02, 0, iA09);
                        int i = c6oj.A01;
                        int i2 = c6oj.A00 - 4;
                        while (true) {
                            if (i2 < i) {
                                jA002 = -9223372036854775807L;
                                break;
                            }
                            if (AbstractC50867Og2.A0C(c6oj.A02, i2) == 442) {
                                c6oj.A0X(i2 + 4);
                                jA002 = QXC.A00(c6oj);
                                if (jA002 != -9223372036854775807L) {
                                    break;
                                }
                            }
                            i2--;
                        }
                        qxc.A02 = jA002;
                        qxc.A05 = true;
                        return 0;
                    }
                    c53417QGi.A00 = j;
                    return 1;
                }
                if (qxc.A02 == -9223372036854775807L) {
                    qxc.A06.A0Z(Util.A07, 0);
                    qxc.A03 = true;
                    interfaceC56108Rw8.Cs1();
                } else {
                    if (!qxc.A04) {
                        int iA092 = AbstractC50863Ofy.A09(20000L, length);
                        j = 0;
                        if (interfaceC56108Rw8.B6d() == 0) {
                            C6OJ c6oj2 = qxc.A06;
                            c6oj2.A0V(iA092);
                            interfaceC56108Rw8.Cs1();
                            InterfaceC56108Rw8.A01(c6oj2, interfaceC56108Rw8, iA092);
                            int i3 = c6oj2.A01;
                            int i4 = c6oj2.A00;
                            while (true) {
                                if (i3 >= i4 - 3) {
                                    jA00 = -9223372036854775807L;
                                    break;
                                }
                                if (AbstractC50867Og2.A0C(c6oj2.A02, i3) == 442) {
                                    c6oj2.A0X(i3 + 4);
                                    jA00 = QXC.A00(c6oj2);
                                    if (jA00 != -9223372036854775807L) {
                                        break;
                                    }
                                }
                                i3++;
                            }
                            qxc.A01 = jA00;
                            qxc.A04 = true;
                        }
                        c53417QGi.A00 = j;
                        return 1;
                    }
                    long j2 = qxc.A01;
                    if (j2 != -9223372036854775807L) {
                        QS1 qs1 = qxc.A07;
                        qxc.A00 = qs1.A04(qxc.A02) - qs1.A03(j2);
                    }
                    qxc.A06.A0Z(Util.A07, 0);
                    qxc.A03 = true;
                    interfaceC56108Rw8.Cs1();
                }
                return 0;
            }
        }
        if (!this.A02) {
            this.A02 = true;
            QXC qxc2 = this.A0A;
            long j3 = qxc2.A00;
            if (j3 != -9223372036854775807L) {
                QS1 qs12 = qxc2.A07;
                C54651RHb c54651RHb = new C54651RHb();
                C54653RHd c54653RHd = new C54653RHd();
                c54653RHd.A01 = qs12;
                c54653RHd.A00 = AbstractC50863Ofy.A0Q();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                Pc4 pc4 = new Pc4(c54651RHb, c54653RHd, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE, j3, j3 + 1, 0L, length, 188L);
                this.A01 = pc4;
                ris = pc4.A01;
            } else {
                ris = new RIS(j3);
            }
            interfaceC56085Rva.CuW(ris);
        }
        Pc4 pc42 = this.A01;
        if (pc42 != null && pc42.A00 != null) {
            return pc42.A00(interfaceC56108Rw8, c53417QGi);
        }
        interfaceC56108Rw8.Cs1();
        long jB55 = length != -1 ? length - interfaceC56108Rw8.B55() : -1L;
        if (jB55 != -1 && jB55 < 4) {
            return -1;
        }
        C6OJ c6oj3 = this.A08;
        if (!interfaceC56108Rw8.Cgr(c6oj3.A02, 0, 4, true) || (iA0C = AbstractC50865Og0.A0C(c6oj3, 0)) == 441) {
            return -1;
        }
        if (iA0C == 442) {
            interfaceC56108Rw8.Cgq(c6oj3.A02, 0, 10);
            iA0G = (AbstractC50865Og0.A09(c6oj3, 9) & 7) + 14;
        } else if (iA0C == 443) {
            InterfaceC56108Rw8.A01(c6oj3, interfaceC56108Rw8, 2);
            c6oj3.A0X(0);
            iA0G = c6oj3.A0G() + 6;
        } else {
            if (((iA0C & (-256)) >> 8) != 1) {
                interfaceC56108Rw8.DB5(1);
                return 0;
            }
            int i5 = iA0C & 255;
            SparseArray sparseArray = this.A07;
            C52674PrS c52674PrS = (C52674PrS) sparseArray.get(i5);
            if (!this.A04) {
                if (c52674PrS == null) {
                    if (i5 == 189) {
                        rja = new RJ5(null, 0, "video/mp2p");
                    } else if ((i5 & 224) == 192) {
                        rja = new RJ7(null, 0, "video/mp2p");
                    } else if ((i5 & 240) == 224) {
                        rja = new RJA(null, "video/mp2p");
                        this.A06 = true;
                        this.A03 = interfaceC56108Rw8.B6d();
                        rja.AM5(this.A00, new C53979QkH(Integer.MIN_VALUE, i5, 256));
                        QS1 qs13 = this.A09;
                        c52674PrS = new C52674PrS();
                        c52674PrS.A02 = rja;
                        c52674PrS.A01 = qs13;
                        c52674PrS.A00 = new C133336Oj(new byte[64]);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        sparseArray.put(i5, c52674PrS);
                    }
                    this.A05 = true;
                    this.A03 = interfaceC56108Rw8.B6d();
                    rja.AM5(this.A00, new C53979QkH(Integer.MIN_VALUE, i5, 256));
                    QS1 qs132 = this.A09;
                    c52674PrS = new C52674PrS();
                    c52674PrS.A02 = rja;
                    c52674PrS.A01 = qs132;
                    c52674PrS.A00 = new C133336Oj(new byte[64]);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    sparseArray.put(i5, c52674PrS);
                }
                if (interfaceC56108Rw8.B6d() > ((this.A05 && this.A06) ? this.A03 + OdexSchemeArtXdex.STATE_PGO_ATTEMPTED : 1048576L)) {
                    this.A04 = true;
                    this.A00.ARX();
                }
            }
            InterfaceC56108Rw8.A01(c6oj3, interfaceC56108Rw8, 2);
            c6oj3.A0X(0);
            iA0G = c6oj3.A0G() + 6;
            if (c52674PrS != null) {
                c6oj3.A0V(iA0G);
                interfaceC56108Rw8.readFully(c6oj3.A02, 0, iA0G);
                c6oj3.A0X(6);
                C133336Oj c133336Oj = c52674PrS.A00;
                c6oj3.A0a(c133336Oj.A03, 0, 3);
                c133336Oj.A06(0);
                C133336Oj c133336Oj2 = c52674PrS.A00;
                c52674PrS.A04 = AbstractC50865Og0.A1Z(c133336Oj2, 8);
                c52674PrS.A03 = c133336Oj2.A0C();
                c6oj3.A0a(c133336Oj.A03, 0, AbstractC50865Og0.A08(c133336Oj2, 6, 8));
                c133336Oj.A06(0);
                long jA03 = 0;
                if (c52674PrS.A04) {
                    C133336Oj c133336Oj3 = c52674PrS.A00;
                    c133336Oj3.A07(4);
                    c133336Oj3.A07(1);
                    long jA0G = AbstractC50867Og2.A0G(c133336Oj3, c133336Oj3.A03(3) << 30);
                    if (!c52674PrS.A05 && c52674PrS.A03) {
                        c133336Oj3.A07(1);
                        c52674PrS.A01.A03(AbstractC50867Og2.A0G(c133336Oj3, AbstractC50865Og0.A08(c133336Oj3, 4, 3) << 30));
                        c52674PrS.A05 = true;
                    }
                    jA03 = c52674PrS.A01.A03(jA0G);
                }
                InterfaceC55947Rt1 interfaceC55947Rt1 = c52674PrS.A02;
                interfaceC55947Rt1.CgO(jA03, 4);
                interfaceC55947Rt1.AHt(c6oj3);
                interfaceC55947Rt1.CgN(false);
                c6oj3.A0W(c6oj3.A02.length);
                return 0;
            }
        }
        interfaceC56108Rw8.DB5(iA0G);
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    @Override // p000X.InterfaceC55963RtL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CuT(long j, long j2) {
        QS1 qs1 = this.A09;
        int i = 0;
        if (qs1.A01() != -9223372036854775807L) {
            long jA00 = qs1.A00();
            if (jA00 != -9223372036854775807L && jA00 != 0 && jA00 != j2) {
                qs1.A05(j2);
            }
        }
        Pc4 pc4 = this.A01;
        if (pc4 != null) {
            pc4.A01(j2);
        }
        while (true) {
            SparseArray sparseArray = this.A07;
            if (i >= sparseArray.size()) {
                return;
            }
            C52674PrS c52674PrS = (C52674PrS) sparseArray.valueAt(i);
            c52674PrS.A05 = false;
            c52674PrS.A02.CuS();
            i++;
        }
    }

    @Override // p000X.InterfaceC55963RtL
    public boolean DBG(InterfaceC56108Rw8 interfaceC56108Rw8) {
        byte[] bArr = new byte[14];
        interfaceC56108Rw8.Cgq(bArr, 0, 14);
        if (442 == (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) && (bArr[4] & 196) == 68 && (bArr[6] & 4) == 4 && (bArr[8] & 4) == 4 && (bArr[9] & 1) == 1 && (bArr[12] & 3) == 3) {
            interfaceC56108Rw8.A81(bArr[13] & 7);
            interfaceC56108Rw8.Cgq(bArr, 0, 3);
            if (1 == (((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8) | (bArr[2] & 255))) {
                return true;
            }
        }
        return false;
    }

    @Override // p000X.InterfaceC55963RtL
    public void release() {
    }
}
