package p000X;

import com.facebook.tigon.tigonhuc.HucClient;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.RHw, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54672RHw implements InterfaceC55963RtL {
    public InterfaceC56085Rva A00;
    public QQG A01;
    public boolean A02;

    private boolean A00(InterfaceC56108Rw8 interfaceC56108Rw8) {
        QQG pcQ;
        QQ5 qq5 = new QQ5();
        if (qq5.A01(interfaceC56108Rw8, true) && (qq5.A03 & 2) == 2) {
            int iMin = Math.min(qq5.A00, 8);
            C6OJ c6ojA0R = AbstractC50863Ofy.A0R(iMin);
            InterfaceC56108Rw8.A01(c6ojA0R, interfaceC56108Rw8, iMin);
            c6ojA0R.A0X(0);
            if (c6ojA0R.A05() >= 5 && c6ojA0R.A0B() == 127 && c6ojA0R.A0L() == 1179402563) {
                pcQ = new PcO();
            } else {
                c6ojA0R.A0X(0);
                if (AbstractC53808Qbi.A02(c6ojA0R, 1, true)) {
                    pcQ = new PcP();
                } else {
                    c6ojA0R.A0X(0);
                    if (PcQ.A00(c6ojA0R, PcQ.A02)) {
                        pcQ = new PcQ();
                    }
                }
            }
            this.A01 = pcQ;
            return true;
        }
        return false;
    }

    @Override // p000X.InterfaceC55963RtL
    public /* synthetic */ List BEZ() {
        return ImmutableList.m410of();
    }

    @Override // p000X.InterfaceC55963RtL
    public void BTS(InterfaceC56085Rva interfaceC56085Rva) {
        this.A00 = interfaceC56085Rva;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0227 A[PHI: r1
      0x0227: PHI (r1v13 int) = (r1v12 int), (r1v14 int) binds: [B:100:0x020a, B:106:0x0225] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01b2  */
    @Override // p000X.InterfaceC55963RtL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int Ckh(InterfaceC56108Rw8 interfaceC56108Rw8, C53417QGi c53417QGi) throws C152217Ae {
        long j;
        int i;
        AbstractC116205dI.A02(this.A00);
        if (this.A01 == null) {
            if (!A00(interfaceC56108Rw8)) {
                throw C152217Ae.A00("Failed to determine bitstream type");
            }
            interfaceC56108Rw8.Cs1();
        }
        if (!this.A02) {
            InterfaceC56102Rvs interfaceC56102RvsDFQ = this.A00.DFQ(0, 1);
            this.A00.ARX();
            QQG qqg = this.A01;
            qqg.A06 = this.A00;
            qqg.A07 = interfaceC56102RvsDFQ;
            qqg.A02(true);
            this.A02 = true;
        }
        QQG qqg2 = this.A01;
        AbstractC116205dI.A02(qqg2.A07);
        int i2 = qqg2.A01;
        if (i2 == 0) {
            while (true) {
                QO4 qo4 = qqg2.A0C;
                if (!qo4.A00(interfaceC56108Rw8)) {
                    break;
                }
                long jB6d = interfaceC56108Rw8.B6d();
                long j2 = qqg2.A04;
                qqg2.A03 = jB6d - j2;
                if (!qqg2.A01(qo4.A02, qqg2.A09, j2)) {
                    C132756Mc c132756Mc = qqg2.A09.A00;
                    qqg2.A00 = c132756Mc.A0L;
                    if (!qqg2.A0A) {
                        qqg2.A07.AVT(c132756Mc);
                        qqg2.A0A = true;
                    }
                    InterfaceC55893Rru c54689RIn = qqg2.A09.A01;
                    if (c54689RIn == null) {
                        long length = interfaceC56108Rw8.getLength();
                        if (length == -1) {
                            c54689RIn = new C54689RIn();
                            qqg2.A08 = c54689RIn;
                        } else {
                            QQ5 qq5 = qqg2.A0C.A03;
                            boolean zA1N = AnonymousClass001.A1N(qq5.A03 & 4);
                            long j3 = qqg2.A04;
                            long j4 = qq5.A01 + qq5.A00;
                            long j5 = qq5.A04;
                            C54688RIm c54688RIm = new C54688RIm();
                            if (j3 >= 0) {
                                boolean z = length > j3;
                                AbstractC116205dI.A05(z);
                                c54688RIm.A0A = qqg2;
                                c54688RIm.A04 = j3;
                                c54688RIm.A03 = length;
                                if (j4 == length - j3 || zA1N) {
                                    c54688RIm.A08 = j5;
                                    c54688RIm.A00 = 4;
                                } else {
                                    c54688RIm.A00 = 0;
                                }
                                c54688RIm.A09 = new QQ5();
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                qqg2.A08 = c54688RIm;
                            }
                        }
                    } else {
                        qqg2.A08 = c54689RIn;
                    }
                    qqg2.A01 = 2;
                    C6OJ c6oj = qqg2.A0C.A02;
                    byte[] bArr = c6oj.A02;
                    if (bArr.length == 65025) {
                        return 0;
                    }
                    c6oj.A0Z(Arrays.copyOf(bArr, Math.max(65025, c6oj.A00)), c6oj.A00);
                    return 0;
                }
                qqg2.A04 = interfaceC56108Rw8.B6d();
            }
        } else {
            if (i2 == 1) {
                interfaceC56108Rw8.DB5((int) qqg2.A04);
                qqg2.A01 = 2;
                return 0;
            }
            if (i2 != 2) {
                return -1;
            }
            long jCkl = qqg2.A08.Ckl(interfaceC56108Rw8);
            if (jCkl >= 0) {
                c53417QGi.A00 = jCkl;
                return 1;
            }
            if (jCkl < -1) {
                long j6 = -(jCkl + 2);
                if (qqg2 instanceof PcP) {
                    PcP pcP = (PcP) qqg2;
                    ((QQG) pcP).A02 = j6;
                    pcP.A04 = AnonymousClass001.A1N((j6 > 0L ? 1 : (j6 == 0L ? 0 : -1)));
                    C52686Pre c52686Pre = pcP.A02;
                    pcP.A00 = c52686Pre != null ? c52686Pre.A02 : 0;
                } else {
                    qqg2.A02 = j6;
                }
            }
            if (!qqg2.A0B) {
                InterfaceC55891Rrs interfaceC55891RrsALm = qqg2.A08.ALm();
                AbstractC116205dI.A02(interfaceC55891RrsALm);
                qqg2.A06.CuW(interfaceC55891RrsALm);
                qqg2.A0B = true;
            }
            if (qqg2.A03 > 0 || qqg2.A0C.A00(interfaceC56108Rw8)) {
                qqg2.A03 = 0L;
                C6OJ c6oj2 = qqg2.A0C.A02;
                if (qqg2 instanceof PcP) {
                    PcP pcP2 = (PcP) qqg2;
                    byte[] bArr2 = c6oj2.A02;
                    byte b = bArr2[0];
                    if ((b & 1) != 1) {
                        PrB prB = pcP2.A03;
                        AbstractC116205dI.A02(prB);
                        boolean z2 = prB.A04[(b >> 1) & (255 >>> (8 - prB.A00))].A00;
                        C52686Pre c52686Pre2 = prB.A02;
                        int i3 = !z2 ? c52686Pre2.A02 : c52686Pre2.A03;
                        j = pcP2.A04 ? (pcP2.A00 + i3) / 4 : 0;
                        int length2 = bArr2.length;
                        int i4 = c6oj2.A00 + 4;
                        if (length2 < i4) {
                            byte[] bArrCopyOf = Arrays.copyOf(bArr2, i4);
                            c6oj2.A0Z(bArrCopyOf, bArrCopyOf.length);
                        } else {
                            c6oj2.A0W(i4);
                        }
                        AbstractC50867Og2.A0t(c6oj2, j);
                        pcP2.A04 = true;
                        pcP2.A00 = i3;
                        if (j >= 0) {
                            long j7 = qqg2.A02;
                            if (j7 + j >= qqg2.A05) {
                                qqg2.A07.CtJ(c6oj2, c6oj2.A00);
                                qqg2.A07.CtU(null, 1, c6oj2.A00, 0, (j7 * 1000000) / qqg2.A00);
                                qqg2.A05 = -1L;
                            }
                        }
                    }
                    j = -1;
                } else {
                    boolean z3 = qqg2 instanceof PcQ;
                    byte[] bArr3 = c6oj2.A02;
                    if (z3) {
                        byte b2 = bArr3[0];
                        byte b3 = bArr3.length > 1 ? bArr3[1] : (byte) 0;
                        int i5 = b2 & 255;
                        int i6 = i5 & 3;
                        int i7 = 1;
                        if (i6 != 0) {
                            i7 = 2;
                            if (i6 != 1 && i6 != 2) {
                                i7 = b3 & 63;
                            }
                        }
                        int i8 = i5 >> 3;
                        int i9 = i8 & 3;
                        int i10 = 2500;
                        if (i8 < 16) {
                            i10 = HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS;
                            if (i8 >= 12) {
                                i = HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS << (i9 & 1);
                            } else {
                                i = 60000;
                                if (i9 != 3) {
                                    i = i10 << i9;
                                }
                            }
                            j = (qqg2.A00 * (i7 * i)) / 1000000;
                        }
                    } else {
                        if (bArr3[0] == -1) {
                            int i11 = (bArr3[2] & 255) >> 4;
                            if (i11 == 6 || i11 == 7) {
                                c6oj2.A0Y(4);
                                c6oj2.A0N();
                            }
                            int iA00 = AbstractC53620QTl.A00(c6oj2, i11);
                            c6oj2.A0X(0);
                            j = iA00;
                        }
                        j = -1;
                    }
                    if (j >= 0) {
                    }
                }
                qqg2.A02 += j;
                return 0;
            }
        }
        qqg2.A01 = 3;
        return -1;
    }

    @Override // p000X.InterfaceC55963RtL
    public void CuT(long j, long j2) {
        QQG qqg = this.A01;
        if (qqg != null) {
            QO4 qo4 = qqg.A0C;
            QQ5 qq5 = qo4.A03;
            qq5.A03 = 0;
            qq5.A04 = 0L;
            qq5.A02 = 0;
            qq5.A01 = 0;
            qq5.A00 = 0;
            qo4.A02.A0V(0);
            qo4.A00 = -1;
            qo4.A01 = false;
            if (j == 0) {
                qqg.A02(!qqg.A0B);
            } else if (qqg.A01 != 0) {
                long j3 = (qqg.A00 * j2) / 1000000;
                qqg.A05 = j3;
                qqg.A08.DCk(j3);
                qqg.A01 = 2;
            }
        }
    }

    @Override // p000X.InterfaceC55963RtL
    public boolean DBG(InterfaceC56108Rw8 interfaceC56108Rw8) {
        try {
            return A00(interfaceC56108Rw8);
        } catch (C152217Ae unused) {
            return false;
        }
    }

    @Override // p000X.InterfaceC55963RtL
    public void release() {
    }
}
