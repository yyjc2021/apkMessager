package p000X;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import androidx.media3.common.util.Util;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RI1 implements InterfaceC55963RtL {
    public int A00;
    public int A01;
    public int A02;
    public InterfaceC56085Rva A03;
    public Pc5 A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public final SparseArray A08;
    public final SparseBooleanArray A09;
    public final SparseBooleanArray A0A;
    public final C6OJ A0B;
    public final C53969Qk6 A0C;
    public final C52706Pry A0D;
    public final List A0E;
    public final int A0F;
    public final SparseIntArray A0G;
    public final InterfaceC56086Rvb A0H;

    public RI1(QS1 qs1, InterfaceC56086Rvb interfaceC56086Rvb, C53969Qk6 c53969Qk6, int i) {
        this.A0C = c53969Qk6;
        this.A0F = i;
        this.A0H = interfaceC56086Rvb;
        this.A0E = Collections.singletonList(qs1);
        this.A0B = new C6OJ(new byte[9400], 0);
        this.A09 = new SparseBooleanArray();
        this.A0A = new SparseBooleanArray();
        this.A08 = AbstractC36435HSq.A0f();
        this.A0G = new SparseIntArray();
        C52706Pry c52706Pry = new C52706Pry();
        c52706Pry.A00 = 112800;
        c52706Pry.A05 = new QS1(0L);
        c52706Pry.A02 = -9223372036854775807L;
        c52706Pry.A03 = -9223372036854775807L;
        c52706Pry.A01 = -9223372036854775807L;
        c52706Pry.A04 = AbstractC50863Ofy.A0Q();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0D = c52706Pry;
        this.A03 = InterfaceC56085Rva.A00;
        this.A01 = -1;
        this.A09.clear();
        SparseArray sparseArray = this.A08;
        sparseArray.clear();
        SparseArray sparseArrayA0f = AbstractC36435HSq.A0f();
        int size = sparseArrayA0f.size();
        for (int i2 = 0; i2 < size; i2++) {
            sparseArray.put(sparseArrayA0f.keyAt(i2), sparseArrayA0f.valueAt(i2));
        }
        sparseArray.put(0, new RJH(new RJF(this)));
    }

    @Override // p000X.InterfaceC55963RtL
    public /* synthetic */ List BEZ() {
        return ImmutableList.m410of();
    }

    @Override // p000X.InterfaceC55963RtL
    public void BTS(InterfaceC56085Rva interfaceC56085Rva) {
        if ((this.A0F & 1) == 0) {
            interfaceC56085Rva = new RIE(interfaceC56085Rva, this.A0H);
        }
        this.A03 = interfaceC56085Rva;
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x012f, code lost:
    
        if (r28.B6d() != 0) goto L61;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x019a  */
    /* JADX WARN: Type inference failed for: r10v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v4 */
    @Override // p000X.InterfaceC55963RtL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int Ckh(InterfaceC56108Rw8 interfaceC56108Rw8, C53417QGi c53417QGi) {
        C6OJ c6oj;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        InterfaceC55894Rrv interfaceC55894Rrv;
        long j;
        InterfaceC56085Rva interfaceC56085Rva;
        InterfaceC55891Rrs ris;
        long jA00;
        long jA002;
        long length = interfaceC56108Rw8.getLength();
        int i6 = 0;
        if (!this.A06) {
            c6oj = this.A0B;
            byte[] bArr = c6oj.A02;
            i = c6oj.A01;
            if (9400 - i < 188) {
                int iA05 = c6oj.A05();
                if (iA05 > 0) {
                    System.arraycopy(bArr, i, bArr, 0, iA05);
                }
                c6oj.A0Z(bArr, iA05);
            }
            while (c6oj.A05() < 188) {
                int i7 = c6oj.A00;
                int i8 = interfaceC56108Rw8.read(bArr, i7, 9400 - i7);
                if (i8 != -1) {
                    c6oj.A0W(i7 + i8);
                } else {
                    while (true) {
                        SparseArray sparseArray = this.A08;
                        if (i6 >= sparseArray.size()) {
                            return -1;
                        }
                        InterfaceC55894Rrv interfaceC55894Rrv2 = (InterfaceC55894Rrv) sparseArray.valueAt(i6);
                        if (interfaceC55894Rrv2 instanceof RJI) {
                            RJI rji = (RJI) interfaceC55894Rrv2;
                            if (rji.A03 == 3 && rji.A02 == -1) {
                                rji.AHu(AbstractC50863Ofy.A0Q(), 1);
                            }
                        }
                        i6++;
                    }
                }
            }
            int i9 = c6oj.A01;
            i2 = c6oj.A00;
            byte[] bArr2 = c6oj.A02;
            i3 = i9;
            while (i3 < i2 && bArr2[i3] != 71) {
                i3++;
            }
            c6oj.A0X(i3);
            i4 = i3 + 188;
            if (i4 <= i2) {
                this.A00 += i3 - i9;
            } else {
                this.A00 = 0;
            }
            i5 = c6oj.A00;
            if (i4 <= i5) {
                int iA06 = c6oj.A06();
                if ((8388608 & iA06) == 0) {
                    int iA1N = AnonymousClass001.A1N(4194304 & iA06);
                    int i10 = (2096896 & iA06) >> 8;
                    boolean zA1N = AnonymousClass001.A1N(iA06 & 32);
                    if ((iA06 & 16) != 0 && (interfaceC55894Rrv = (InterfaceC55894Rrv) this.A08.get(i10)) != null) {
                        int i11 = iA06 & 15;
                        SparseIntArray sparseIntArray = this.A0G;
                        int i12 = sparseIntArray.get(i10, i11 - 1);
                        sparseIntArray.put(i10, i11);
                        if (i12 != i11) {
                            if (i11 != ((i12 + 1) & 15)) {
                                interfaceC55894Rrv.CuS();
                            }
                            if (zA1N) {
                                int iA0B = c6oj.A0B();
                                iA1N = (iA1N == true ? 1 : 0) | AbstractC36437HSs.A02(c6oj.A0B() & 64);
                                c6oj.A0Y(iA0B - 1);
                            }
                            boolean z = this.A06;
                            if (z || !this.A0A.get(i10, false)) {
                                c6oj.A0W(i4);
                                interfaceC55894Rrv.AHu(c6oj, iA1N);
                                c6oj.A0W(i5);
                                if (!z) {
                                    if (this.A06 && length != -1) {
                                        this.A07 = true;
                                    }
                                }
                            }
                        }
                    }
                }
                c6oj.A0X(i4);
                return 0;
            }
        } else if (length != -1) {
            C52706Pry c52706Pry = this.A0D;
            if (!c52706Pry.A06) {
                int i13 = this.A01;
                if (i13 > 0) {
                    if (!c52706Pry.A08) {
                        int iA09 = AbstractC50863Ofy.A09(c52706Pry.A00, length);
                        j = length - iA09;
                        if (interfaceC56108Rw8.B6d() == j) {
                            C6OJ c6oj2 = c52706Pry.A04;
                            c6oj2.A0V(iA09);
                            interfaceC56108Rw8.Cs1();
                            InterfaceC56108Rw8.A01(c6oj2, interfaceC56108Rw8, iA09);
                            int i14 = c6oj2.A01;
                            int i15 = c6oj2.A00;
                            int i16 = i15 - 188;
                            while (true) {
                                if (i16 < i14) {
                                    jA002 = -9223372036854775807L;
                                    break;
                                }
                                byte[] bArr3 = c6oj2.A02;
                                int i17 = -4;
                                int i18 = 0;
                                while (true) {
                                    int i19 = (i17 * 188) + i16;
                                    if (i19 < i14 || i19 >= i15 || bArr3[i19] != 71) {
                                        i18 = 0;
                                    } else {
                                        i18++;
                                        if (i18 == 5) {
                                            jA002 = AbstractC53289QAq.A00(c6oj2, i16, i13);
                                            if (jA002 != -9223372036854775807L) {
                                                break;
                                            }
                                        }
                                    }
                                    i17++;
                                    if (i17 <= 4) {
                                    }
                                }
                                i16--;
                            }
                            c52706Pry.A03 = jA002;
                            c52706Pry.A08 = true;
                        }
                    } else if (c52706Pry.A03 != -9223372036854775807L) {
                        if (c52706Pry.A07) {
                            long j2 = c52706Pry.A02;
                            if (j2 != -9223372036854775807L) {
                                QS1 qs1 = c52706Pry.A05;
                                c52706Pry.A01 = qs1.A04(c52706Pry.A03) - qs1.A03(j2);
                            }
                        } else {
                            int iA092 = AbstractC50863Ofy.A09(c52706Pry.A00, length);
                            j = 0;
                            if (interfaceC56108Rw8.B6d() == 0) {
                                C6OJ c6oj3 = c52706Pry.A04;
                                c6oj3.A0V(iA092);
                                interfaceC56108Rw8.Cs1();
                                InterfaceC56108Rw8.A01(c6oj3, interfaceC56108Rw8, iA092);
                                int i20 = c6oj3.A01;
                                int i21 = c6oj3.A00;
                                while (true) {
                                    if (i20 >= i21) {
                                        jA00 = -9223372036854775807L;
                                        break;
                                    }
                                    if (c6oj3.A02[i20] == 71) {
                                        jA00 = AbstractC53289QAq.A00(c6oj3, i20, i13);
                                        if (jA00 != -9223372036854775807L) {
                                            break;
                                        }
                                    }
                                    i20++;
                                }
                                c52706Pry.A02 = jA00;
                                c52706Pry.A07 = true;
                                return 0;
                            }
                        }
                    }
                }
                c52706Pry.A04.A0Z(Util.A07, 0);
                c52706Pry.A06 = true;
                interfaceC56108Rw8.Cs1();
                return 0;
            }
            if (!this.A05) {
                this.A05 = true;
                C52706Pry c52706Pry2 = this.A0D;
                long j3 = c52706Pry2.A01;
                if (j3 != -9223372036854775807L) {
                    QS1 qs12 = c52706Pry2.A05;
                    int i22 = this.A01;
                    C54651RHb c54651RHb = new C54651RHb();
                    C54654RHe c54654RHe = new C54654RHe();
                    c54654RHe.A00 = i22;
                    c54654RHe.A03 = qs12;
                    c54654RHe.A01 = 112800;
                    c54654RHe.A02 = AbstractC50863Ofy.A0Q();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    Pc5 pc5 = new Pc5(c54651RHb, c54654RHe, 940, j3, j3 + 1, 0L, length, 188L);
                    this.A04 = pc5;
                    interfaceC56085Rva = this.A03;
                    ris = pc5.A01;
                } else {
                    interfaceC56085Rva = this.A03;
                    ris = new RIS(j3);
                }
                interfaceC56085Rva.CuW(ris);
            }
            if (this.A07) {
                this.A07 = false;
                j = 0;
                CuT(0L, 0L);
            }
            Pc5 pc52 = this.A04;
            if (pc52 != null && pc52.A00 != null) {
                return pc52.A00(interfaceC56108Rw8, c53417QGi);
            }
            c6oj = this.A0B;
            byte[] bArr4 = c6oj.A02;
            i = c6oj.A01;
            if (9400 - i < 188) {
            }
            while (c6oj.A05() < 188) {
            }
            int i92 = c6oj.A01;
            i2 = c6oj.A00;
            byte[] bArr22 = c6oj.A02;
            i3 = i92;
            while (i3 < i2) {
                i3++;
            }
            c6oj.A0X(i3);
            i4 = i3 + 188;
            if (i4 <= i2) {
            }
            i5 = c6oj.A00;
            if (i4 <= i5) {
            }
            c53417QGi.A00 = j;
            return 1;
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0031  */
    @Override // p000X.InterfaceC55963RtL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CuT(long j, long j2) {
        Pc5 pc5;
        List list = this.A0E;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            QS1 qs1 = (QS1) list.get(i);
            if (qs1.A01() != -9223372036854775807L) {
                long jA00 = qs1.A00();
                if (jA00 != -9223372036854775807L && jA00 != 0 && jA00 != j2) {
                    qs1.A05(j2);
                }
            }
        }
        if (j2 != 0 && (pc5 = this.A04) != null) {
            pc5.A01(j2);
        }
        this.A0B.A0V(0);
        this.A0G.clear();
        int i2 = 0;
        while (true) {
            SparseArray sparseArray = this.A08;
            if (i2 >= sparseArray.size()) {
                this.A00 = 0;
                return;
            } else {
                ((InterfaceC55894Rrv) sparseArray.valueAt(i2)).CuS();
                i2++;
            }
        }
    }

    @Override // p000X.InterfaceC55963RtL
    public boolean DBG(InterfaceC56108Rw8 interfaceC56108Rw8) {
        byte[] bArr = this.A0B.A02;
        interfaceC56108Rw8.Cgq(bArr, 0, 940);
        int i = 0;
        do {
            int i2 = 0;
            while (bArr[(i2 * 188) + i] == 71) {
                i2++;
                if (i2 >= 5) {
                    interfaceC56108Rw8.DB5(i);
                    return true;
                }
            }
            i++;
        } while (i < 188);
        return false;
    }

    @Override // p000X.InterfaceC55963RtL
    public void release() {
    }

    @Deprecated
    public RI1() {
        InterfaceC56086Rvb interfaceC56086Rvb = InterfaceC56086Rvb.A00;
        QS1 qs1 = new QS1(0L);
        ImmutableList immutableListM410of = ImmutableList.m410of();
        C53969Qk6 c53969Qk6 = new C53969Qk6();
        c53969Qk6.A00 = immutableListM410of;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this(qs1, interfaceC56086Rvb, c53969Qk6, 1);
    }
}
