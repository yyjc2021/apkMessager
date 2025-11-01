package p000X;

import androidx.media3.common.util.Util;
import com.google.common.collect.ImmutableList;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.RHz, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54675RHz implements InterfaceC55963RtL {
    public long A00;
    public long A01;
    public long A02;
    public long A03;
    public InterfaceC56085Rva A04;
    public C54679RId A05;
    public C52800Pta A06;
    public boolean A07;
    public C52800Pta[] A08;
    public int A09;
    public int A0A;
    public int A0B;
    public final C6OJ A0C;
    public final QJD A0D;
    public final InterfaceC56086Rvb A0E;
    public final boolean A0F;

    public C54675RHz(InterfaceC56086Rvb interfaceC56086Rvb, int i) {
        this.A0E = interfaceC56086Rvb;
        this.A0F = (i & 1) == 0;
        this.A0C = AbstractC50863Ofy.A0R(12);
        this.A0D = new QJD();
        this.A04 = new RID();
        this.A08 = new C52800Pta[0];
        this.A02 = -1L;
        this.A01 = -1L;
        this.A09 = -1;
        this.A00 = -9223372036854775807L;
    }

    @Override // p000X.InterfaceC55963RtL
    public /* synthetic */ List BEZ() {
        return ImmutableList.m410of();
    }

    @Override // p000X.InterfaceC55963RtL
    public void BTS(InterfaceC56085Rva interfaceC56085Rva) {
        this.A0B = 0;
        if (this.A0F) {
            interfaceC56085Rva = new RIE(interfaceC56085Rva, this.A0E);
        }
        this.A04 = interfaceC56085Rva;
        this.A03 = -1L;
    }

    @Override // p000X.InterfaceC55963RtL
    public int Ckh(InterfaceC56108Rw8 interfaceC56108Rw8, C53417QGi c53417QGi) throws C152217Ae {
        boolean z;
        long jB6d;
        int i;
        int iA07;
        StringBuilder sbA0k;
        String str;
        String strA0V;
        String str2;
        long jB6d2;
        long j;
        C52800Pta c52800Pta;
        long j2 = this.A03;
        if (j2 != -1) {
            long jB6d3 = interfaceC56108Rw8.B6d();
            if (j2 < jB6d3 || j2 > 262144 + jB6d3) {
                c53417QGi.A00 = j2;
                z = true;
            } else {
                interfaceC56108Rw8.DB5((int) (j2 - jB6d3));
                z = false;
            }
        } else {
            z = false;
        }
        this.A03 = -1L;
        if (z) {
            return 1;
        }
        int i2 = 6;
        switch (this.A0B) {
            case 0:
                if (!DBG(interfaceC56108Rw8)) {
                    strA0V = "AVI Header List not found";
                    throw new C152217Ae(strA0V, null, 1, true);
                }
                interfaceC56108Rw8.DB5(12);
                this.A0B = 1;
                return 0;
            case 1:
                C6OJ c6oj = this.A0C;
                interfaceC56108Rw8.readFully(c6oj.A02, 0, 12);
                c6oj.A0X(0);
                QJD qjd = this.A0D;
                iA07 = c6oj.A07();
                qjd.A00 = iA07;
                int iA072 = c6oj.A07();
                qjd.A02 = iA072;
                qjd.A01 = 0;
                if (iA07 != 1414744396) {
                    sbA0k = AnonymousClass001.A0k();
                    str = "LIST expected, found: ";
                    sbA0k.append(str);
                    strA0V = AbstractC93734aB.A1A(sbA0k, iA07);
                    throw new C152217Ae(strA0V, null, 1, true);
                }
                int iA073 = c6oj.A07();
                qjd.A01 = iA073;
                if (iA073 != 1819436136) {
                    strA0V = AbstractC10760Rg.A0V("hdrl expected, found: ", iA073);
                    throw new C152217Ae(strA0V, null, 1, true);
                }
                this.A09 = iA072;
                i2 = 2;
                this.A0B = i2;
                return 0;
            case 2:
                C54681RIf c54681RIfA00 = C54681RIf.A00(InterfaceC56108Rw8.A00(interfaceC56108Rw8, this.A09 - 4), 1819436136);
                iA07 = c54681RIfA00.A00;
                if (iA07 != 1819436136) {
                    sbA0k = AnonymousClass001.A0k();
                    str = "Unexpected header list type ";
                    sbA0k.append(str);
                    strA0V = AbstractC93734aB.A1A(sbA0k, iA07);
                    throw new C152217Ae(strA0V, null, 1, true);
                }
                C54679RId c54679RId = (C54679RId) c54681RIfA00.A01(C54679RId.class);
                if (c54679RId == null) {
                    strA0V = "AviHeader not found";
                    throw new C152217Ae(strA0V, null, 1, true);
                }
                this.A05 = c54679RId;
                this.A00 = c54679RId.A02 * c54679RId.A01;
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                C4GG it = c54681RIfA00.A01.iterator();
                int i3 = 0;
                while (it.hasNext()) {
                    InterfaceC55771Rp6 interfaceC55771Rp6 = (InterfaceC55771Rp6) it.next();
                    if (interfaceC55771Rp6.getType() == 1819440243) {
                        C54681RIf c54681RIf = (C54681RIf) interfaceC55771Rp6;
                        int i4 = i3 + 1;
                        C54680RIe c54680RIe = (C54680RIe) c54681RIf.A01(C54680RIe.class);
                        C54677RIb c54677RIb = (C54677RIb) c54681RIf.A01(C54677RIb.class);
                        if (c54680RIe == null) {
                            str2 = "Missing Stream Header";
                        } else if (c54677RIb == null) {
                            str2 = "Missing Stream Format";
                        } else {
                            long j3 = c54680RIe.A01;
                            RoundingMode roundingMode = RoundingMode.DOWN;
                            long jA0F = Util.A0F(roundingMode, c54680RIe.A00, c54680RIe.A03 * 1000000, j3);
                            C132756Mc c132756Mc = c54677RIb.A00;
                            C133136No c133136NoA0N = AbstractC50863Ofy.A0N(c132756Mc);
                            c133136NoA0N.A0W = Integer.toString(i3);
                            int i5 = c54680RIe.A05;
                            if (i5 != 0) {
                                c133136NoA0N.A0C = i5;
                            }
                            C54678RIc c54678RIc = (C54678RIc) c54681RIf.A01(C54678RIc.class);
                            if (c54678RIc != null) {
                                c133136NoA0N.A0X = c54678RIc.A00;
                            }
                            int iA00 = AbstractC116985ea.A00(c132756Mc.A0b);
                            if (iA00 == 1 || iA00 == 2) {
                                InterfaceC56102Rvs interfaceC56102RvsDFQ = this.A04.DFQ(i3, iA00);
                                InterfaceC56102Rvs.A00(c133136NoA0N, interfaceC56102RvsDFQ);
                                this.A00 = Math.max(this.A00, jA0F);
                                C52800Pta c52800Pta2 = new C52800Pta();
                                c52800Pta2.A0B = c54680RIe;
                                int iA002 = c54680RIe.A00();
                                boolean z2 = true;
                                if (iA002 != 1 && iA002 != 2) {
                                    z2 = false;
                                }
                                AbstractC116205dI.A05(z2);
                                int i6 = (((i3 % 10) + 48) << 8) | ((i3 / 10) + 48);
                                c52800Pta2.A03 = i6 | (iA002 == 2 ? 1667497984 : 1651965952);
                                c52800Pta2.A08 = Util.A0F(roundingMode, c54680RIe.A00, c54680RIe.A03 * 1000000, c54680RIe.A01);
                                c52800Pta2.A0A = interfaceC56102RvsDFQ;
                                c52800Pta2.A00 = iA002 == 2 ? i6 | 1650720768 : -1;
                                c52800Pta2.A09 = -1L;
                                c52800Pta2.A0D = new long[512];
                                c52800Pta2.A0C = new int[512];
                                c52800Pta2.A02 = c54680RIe.A00;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0t.add(c52800Pta2);
                            }
                            i3 = i4;
                        }
                        AbstractC116545dq.A04("AviExtractor", str2);
                        i3 = i4;
                    }
                }
                this.A08 = (C52800Pta[]) arrayListA0t.toArray(new C52800Pta[0]);
                this.A04.ARX();
                i2 = 3;
                this.A0B = i2;
                return 0;
            case 3:
                jB6d = this.A02;
                if (jB6d == -1 || interfaceC56108Rw8.B6d() == jB6d) {
                    C6OJ c6oj2 = this.A0C;
                    InterfaceC56108Rw8.A01(c6oj2, interfaceC56108Rw8, 12);
                    interfaceC56108Rw8.Cs1();
                    c6oj2.A0X(0);
                    QJD qjd2 = this.A0D;
                    int iA074 = c6oj2.A07();
                    qjd2.A00 = iA074;
                    int iA075 = c6oj2.A07();
                    qjd2.A02 = iA075;
                    qjd2.A01 = 0;
                    int iA076 = c6oj2.A07();
                    if (iA074 == 1179011410) {
                        interfaceC56108Rw8.DB5(12);
                        return 0;
                    }
                    if (iA074 == 1414744396 && iA076 == 1769369453) {
                        long jB6d4 = interfaceC56108Rw8.B6d();
                        this.A02 = jB6d4;
                        this.A01 = jB6d4 + iA075 + 8;
                        if (!this.A07) {
                            C54679RId c54679RId2 = this.A05;
                            AbstractC116205dI.A01(c54679RId2);
                            if ((c54679RId2.A00 & 16) == 16) {
                                this.A0B = 4;
                                jB6d = this.A01;
                            } else {
                                this.A04.CuW(new RIS(this.A00));
                                this.A07 = true;
                            }
                        }
                        this.A03 = interfaceC56108Rw8.B6d() + 12;
                        this.A0B = i2;
                        return 0;
                    }
                    jB6d = interfaceC56108Rw8.B6d() + iA075 + 8;
                }
                this.A03 = jB6d;
                return 0;
            case 4:
                C6OJ c6oj3 = this.A0C;
                interfaceC56108Rw8.readFully(c6oj3.A02, 0, 8);
                c6oj3.A0X(0);
                int iA077 = c6oj3.A07();
                int iA078 = c6oj3.A07();
                if (iA077 == 829973609) {
                    this.A0B = 5;
                    this.A0A = iA078;
                    return 0;
                }
                jB6d = interfaceC56108Rw8.B6d() + iA078;
                this.A03 = jB6d;
                return 0;
            case 5:
                C6OJ c6ojA00 = InterfaceC56108Rw8.A00(interfaceC56108Rw8, this.A0A);
                if (c6ojA00.A05() >= 16) {
                    int i7 = c6ojA00.A01;
                    c6ojA00.A0Y(8);
                    long jA07 = c6ojA00.A07();
                    long j4 = this.A02;
                    j = jA07 <= j4 ? 8 + j4 : 0L;
                    c6ojA00.A0X(i7);
                }
                while (true) {
                    if (c6ojA00.A05() < 16) {
                        C52800Pta[] c52800PtaArr = this.A08;
                        int length = c52800PtaArr.length;
                        while (i < length) {
                            C52800Pta c52800Pta3 = c52800PtaArr[i];
                            c52800Pta3.A0D = Arrays.copyOf(c52800Pta3.A0D, c52800Pta3.A07);
                            c52800Pta3.A0C = Arrays.copyOf(c52800Pta3.A0C, c52800Pta3.A07);
                            if ((c52800Pta3.A03 & 1651965952) == 1651965952 && c52800Pta3.A0B.A02 != 0 && (i = c52800Pta3.A07) > 0) {
                                c52800Pta3.A02 = i;
                            }
                            i++;
                        }
                        this.A07 = true;
                        int length2 = this.A08.length;
                        InterfaceC56085Rva interfaceC56085Rva = this.A04;
                        long j5 = this.A00;
                        interfaceC56085Rva.CuW(length2 == 0 ? new RIS(j5) : new RIO(this, j5));
                        this.A0B = 6;
                        jB6d = this.A02;
                        this.A03 = jB6d;
                        return 0;
                    }
                    int iA079 = c6ojA00.A07();
                    int iA0710 = c6ojA00.A07();
                    long jA072 = c6ojA00.A07() + j;
                    c6ojA00.A0Y(4);
                    for (C52800Pta c52800Pta4 : this.A08) {
                        if (c52800Pta4.A03 == iA079 || c52800Pta4.A00 == iA079) {
                            i = (iA0710 & 16) == 16 ? 1 : 0;
                            if (c52800Pta4.A09 == -1) {
                                c52800Pta4.A09 = jA072;
                            }
                            if (i != 0) {
                                int i8 = c52800Pta4.A07;
                                int[] iArrCopyOf = c52800Pta4.A0C;
                                if (i8 == iArrCopyOf.length) {
                                    long[] jArr = c52800Pta4.A0D;
                                    c52800Pta4.A0D = Arrays.copyOf(jArr, (jArr.length * 3) / 2);
                                    int[] iArr = c52800Pta4.A0C;
                                    iArrCopyOf = Arrays.copyOf(iArr, (iArr.length * 3) / 2);
                                    c52800Pta4.A0C = iArrCopyOf;
                                }
                                long[] jArr2 = c52800Pta4.A0D;
                                int i9 = c52800Pta4.A07;
                                jArr2[i9] = jA072;
                                iArrCopyOf[i9] = c52800Pta4.A06;
                                c52800Pta4.A07 = i9 + 1;
                            }
                            c52800Pta4.A06++;
                        }
                    }
                }
                break;
            default:
                long jB6d5 = interfaceC56108Rw8.B6d();
                if (jB6d5 >= this.A01) {
                    return -1;
                }
                C52800Pta c52800Pta5 = this.A06;
                if (c52800Pta5 != null) {
                    int i10 = c52800Pta5.A01;
                    InterfaceC56102Rvs interfaceC56102Rvs = c52800Pta5.A0A;
                    int iCtI = i10 - interfaceC56102Rvs.CtI(interfaceC56108Rw8, i10, false);
                    c52800Pta5.A01 = iCtI;
                    if (iCtI == 0) {
                        if (c52800Pta5.A05 > 0) {
                            int i11 = c52800Pta5.A04;
                            interfaceC56102Rvs.CtU(null, C18O.A1S(Arrays.binarySearch(c52800Pta5.A0C, i11)) ? 1 : 0, c52800Pta5.A05, 0, (c52800Pta5.A08 * i11) / c52800Pta5.A02);
                        }
                        c52800Pta5.A04++;
                        c52800Pta = null;
                    }
                    return 0;
                }
                if ((jB6d5 & 1) == 1) {
                    interfaceC56108Rw8.DB5(1);
                }
                C6OJ c6oj4 = this.A0C;
                interfaceC56108Rw8.Cgq(c6oj4.A02, 0, 12);
                c6oj4.A0X(0);
                int iA0711 = c6oj4.A07();
                if (iA0711 == 1414744396) {
                    c6oj4.A0X(8);
                    interfaceC56108Rw8.DB5(c6oj4.A07() != 1769369453 ? 8 : 12);
                    interfaceC56108Rw8.Cs1();
                    return 0;
                }
                int iA0712 = c6oj4.A07();
                if (iA0711 == 1263424842) {
                    jB6d2 = interfaceC56108Rw8.B6d() + iA0712;
                    j = 8;
                } else {
                    interfaceC56108Rw8.DB5(8);
                    interfaceC56108Rw8.Cs1();
                    C52800Pta[] c52800PtaArr2 = this.A08;
                    int length3 = c52800PtaArr2.length;
                    for (int i12 = 0; i12 < length3; i12++) {
                        c52800Pta = c52800PtaArr2[i12];
                        if (c52800Pta.A03 == iA0711 || c52800Pta.A00 == iA0711) {
                            c52800Pta.A05 = iA0712;
                            c52800Pta.A01 = iA0712;
                        }
                    }
                    jB6d2 = interfaceC56108Rw8.B6d();
                    j = iA0712;
                }
                jB6d = jB6d2 + j;
                this.A03 = jB6d;
                return 0;
                this.A06 = c52800Pta;
                return 0;
        }
    }

    @Override // p000X.InterfaceC55963RtL
    public void CuT(long j, long j2) {
        this.A03 = -1L;
        this.A06 = null;
        int i = 0;
        for (C52800Pta c52800Pta : this.A08) {
            if (c52800Pta.A07 == 0) {
                c52800Pta.A04 = 0;
            } else {
                c52800Pta.A04 = c52800Pta.A0C[Util.A07(c52800Pta.A0D, j, true)];
            }
        }
        if (j != 0) {
            i = 6;
        } else if (this.A08.length != 0) {
            i = 3;
        }
        this.A0B = i;
    }

    @Override // p000X.InterfaceC55963RtL
    public boolean DBG(InterfaceC56108Rw8 interfaceC56108Rw8) {
        C6OJ c6oj = this.A0C;
        interfaceC56108Rw8.Cgq(c6oj.A02, 0, 12);
        c6oj.A0X(0);
        if (c6oj.A07() != 1179011410) {
            return false;
        }
        c6oj.A0Y(4);
        return c6oj.A07() == 541677121;
    }

    @Override // p000X.InterfaceC55963RtL
    public void release() {
    }

    @Deprecated
    public C54675RHz() {
        this(InterfaceC56086Rvb.A00, 1);
    }
}
