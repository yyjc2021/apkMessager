package p000X;

import com.google.common.collect.ImmutableList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RI0 implements InterfaceC55963RtL {
    public int A00;
    public int A02;
    public int A03;
    public long A04;
    public long A05;
    public InterfaceC56085Rva A06;
    public PcB A07;
    public PcA A08;
    public boolean A09;
    public boolean A0A;
    public final C6OJ A0E = AbstractC50863Ofy.A0R(4);
    public final C6OJ A0B = AbstractC50863Ofy.A0R(9);
    public final C6OJ A0C = AbstractC50863Ofy.A0R(11);
    public final C6OJ A0F = AbstractC50863Ofy.A0Q();
    public final PcC A0D = new PcC();
    public int A01 = 1;

    private C6OJ A00(InterfaceC56108Rw8 interfaceC56108Rw8) {
        int i = this.A02;
        C6OJ c6oj = this.A0F;
        int length = c6oj.A02.length;
        if (i > length) {
            c6oj.A0Z(new byte[Math.max(length * 2, i)], 0);
        } else {
            c6oj.A0X(0);
        }
        c6oj.A0W(this.A02);
        interfaceC56108Rw8.readFully(c6oj.A02, 0, this.A02);
        return c6oj;
    }

    @Override // p000X.InterfaceC55963RtL
    public /* synthetic */ List BEZ() {
        return ImmutableList.m410of();
    }

    @Override // p000X.InterfaceC55963RtL
    public void BTS(InterfaceC56085Rva interfaceC56085Rva) {
        this.A06 = interfaceC56085Rva;
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0081 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0005 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0086  */
    @Override // p000X.InterfaceC55963RtL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int Ckh(InterfaceC56108Rw8 interfaceC56108Rw8, C53417QGi c53417QGi) throws C51416Osx {
        int i;
        boolean zA1N;
        AbstractC52746Psg abstractC52746Psg;
        boolean z;
        C6OJ c6ojA00;
        String str;
        C133136No c133136NoA0M;
        AbstractC116205dI.A02(this.A06);
        while (true) {
            int i2 = this.A01;
            if (i2 == 1) {
                C6OJ c6oj = this.A0B;
                if (!interfaceC56108Rw8.Ckv(c6oj.A02, 0, 9, true)) {
                    return -1;
                }
                c6oj.A0X(0);
                int iA0B = AbstractC50863Ofy.A0B(c6oj, 4);
                boolean zA1N2 = AnonymousClass001.A1N(iA0B & 4);
                boolean z2 = (iA0B & 1) != 0;
                if (zA1N2 && this.A07 == null) {
                    InterfaceC56102Rvs interfaceC56102RvsDFQ = this.A06.DFQ(8, 1);
                    PcB pcB = new PcB();
                    ((AbstractC52746Psg) pcB).A00 = interfaceC56102RvsDFQ;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    this.A07 = pcB;
                }
                i = 2;
                if (z2 && this.A08 == null) {
                    InterfaceC56102Rvs interfaceC56102RvsDFQ2 = this.A06.DFQ(9, 2);
                    PcA pcA = new PcA();
                    ((AbstractC52746Psg) pcA).A00 = interfaceC56102RvsDFQ2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    pcA.A03 = AbstractC50865Og0.A0P(AbstractC54069Qnd.A01);
                    pcA.A02 = AbstractC50863Ofy.A0R(4);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    this.A08 = pcA;
                }
                this.A06.ARX();
                this.A00 = (c6oj.A06() - 9) + 4;
            } else if (i2 == 2) {
                interfaceC56108Rw8.DB5(this.A00);
                this.A00 = 0;
                i = 3;
            } else if (i2 != 3) {
                long j = this.A09 ? this.A04 + this.A05 : this.A0D.A00 == -9223372036854775807L ? 0L : this.A05;
                int i3 = this.A03;
                if (i3 == 8) {
                    if (this.A07 != null) {
                        if (!this.A0A) {
                            this.A06.CuW(new RIS(-9223372036854775807L));
                            this.A0A = true;
                        }
                        abstractC52746Psg = this.A07;
                        c6ojA00 = A00(interfaceC56108Rw8);
                        if (!(abstractC52746Psg instanceof PcA)) {
                            PcA pcA2 = (PcA) abstractC52746Psg;
                            int iA0B2 = c6ojA00.A0B();
                            int i4 = (iA0B2 >> 4) & 15;
                            int i5 = iA0B2 & 15;
                            if (i5 != 7) {
                                throw new C51416Osx(AbstractC10760Rg.A0V("Video format not supported: ", i5), null, 1, false);
                            }
                            pcA2.A00 = i4;
                            if (!AbstractC93754aD.A1U(i4, 5)) {
                                zA1N = false;
                                z = true;
                                if (!this.A09 && zA1N) {
                                    this.A09 = true;
                                    this.A04 = this.A0D.A00 != -9223372036854775807L ? -this.A05 : 0L;
                                }
                                this.A00 = 4;
                                this.A01 = 2;
                                if (!z) {
                                    return 0;
                                }
                            }
                        } else if (!(abstractC52746Psg instanceof PcC)) {
                            PcB pcB2 = (PcB) abstractC52746Psg;
                            if (pcB2.A02) {
                                c6ojA00.A0Y(1);
                            } else {
                                int iA0B3 = c6ojA00.A0B();
                                int i6 = (iA0B3 >> 4) & 15;
                                pcB2.A00 = i6;
                                if (i6 == 2) {
                                    int i7 = PcB.A03[(iA0B3 >> 2) & 3];
                                    c133136NoA0M = AbstractC50863Ofy.A0M();
                                    c133136NoA0M.A01("video/x-flv");
                                    c133136NoA0M.A02("audio/mpeg");
                                    c133136NoA0M.A04 = 1;
                                    c133136NoA0M.A0J = i7;
                                } else {
                                    if (i6 == 7) {
                                        str = "audio/g711-alaw";
                                    } else if (i6 == 8) {
                                        str = "audio/g711-mlaw";
                                    } else {
                                        if (i6 != 10) {
                                            throw new C51416Osx(AbstractC10760Rg.A0V("Audio format not supported: ", i6), null, 1, false);
                                        }
                                        pcB2.A02 = true;
                                    }
                                    c133136NoA0M = AbstractC50863Ofy.A0M();
                                    c133136NoA0M.A01("video/x-flv");
                                    c133136NoA0M.A02(str);
                                    c133136NoA0M.A04 = 1;
                                    c133136NoA0M.A0J = 8000;
                                }
                                ((AbstractC52746Psg) pcB2).A00.AVT(AbstractC50863Ofy.A0O(c133136NoA0M));
                                pcB2.A01 = true;
                                pcB2.A02 = true;
                            }
                        }
                        zA1N = true;
                        if (!abstractC52746Psg.A03(c6ojA00, j)) {
                        }
                        z = true;
                        if (!this.A09) {
                            this.A09 = true;
                            this.A04 = this.A0D.A00 != -9223372036854775807L ? -this.A05 : 0L;
                        }
                        this.A00 = 4;
                        this.A01 = 2;
                        if (!z) {
                        }
                    }
                    interfaceC56108Rw8.DB5(this.A02);
                    zA1N = false;
                    z = false;
                    if (!this.A09) {
                    }
                    this.A00 = 4;
                    this.A01 = 2;
                    if (!z) {
                    }
                } else {
                    if (i3 == 9) {
                        if (this.A08 != null) {
                            if (!this.A0A) {
                                this.A06.CuW(new RIS(-9223372036854775807L));
                                this.A0A = true;
                            }
                            abstractC52746Psg = this.A08;
                            c6ojA00 = A00(interfaceC56108Rw8);
                            if (!(abstractC52746Psg instanceof PcA)) {
                            }
                            zA1N = true;
                            if (!abstractC52746Psg.A03(c6ojA00, j)) {
                            }
                            z = true;
                            if (!this.A09) {
                            }
                            this.A00 = 4;
                            this.A01 = 2;
                            if (!z) {
                            }
                        }
                    } else if (i3 == 18 && !this.A0A) {
                        PcC pcC = this.A0D;
                        zA1N = AnonymousClass001.A1N(pcC.A03(A00(interfaceC56108Rw8), j) ? 1 : 0);
                        long j2 = pcC.A00;
                        if (j2 != -9223372036854775807L) {
                            this.A06.CuW(new RIP(pcC.A01, pcC.A02, j2));
                            this.A0A = true;
                        }
                        z = true;
                        if (!this.A09) {
                        }
                        this.A00 = 4;
                        this.A01 = 2;
                        if (!z) {
                        }
                    }
                    interfaceC56108Rw8.DB5(this.A02);
                    zA1N = false;
                    z = false;
                    if (!this.A09) {
                    }
                    this.A00 = 4;
                    this.A01 = 2;
                    if (!z) {
                    }
                }
            } else {
                C6OJ c6oj2 = this.A0C;
                if (!interfaceC56108Rw8.Ckv(c6oj2.A02, 0, 11, true)) {
                    return -1;
                }
                this.A03 = AbstractC50865Og0.A09(c6oj2, 0);
                this.A02 = c6oj2.A0D();
                long jA0D = c6oj2.A0D();
                this.A05 = jA0D;
                this.A05 = ((c6oj2.A0B() << 24) | jA0D) * 1000;
                c6oj2.A0Y(3);
                i = 4;
            }
            this.A01 = i;
        }
    }

    @Override // p000X.InterfaceC55963RtL
    public void CuT(long j, long j2) {
        if (j == 0) {
            this.A01 = 1;
            this.A09 = false;
        } else {
            this.A01 = 3;
        }
        this.A00 = 0;
    }

    @Override // p000X.InterfaceC55963RtL
    public boolean DBG(InterfaceC56108Rw8 interfaceC56108Rw8) {
        C6OJ c6oj = this.A0E;
        interfaceC56108Rw8.Cgq(c6oj.A02, 0, 3);
        c6oj.A0X(0);
        if (c6oj.A0D() != 4607062) {
            return false;
        }
        interfaceC56108Rw8.Cgq(c6oj.A02, 0, 2);
        c6oj.A0X(0);
        if ((c6oj.A0G() & 250) != 0) {
            return false;
        }
        interfaceC56108Rw8.Cgq(c6oj.A02, 0, 4);
        int iA0C = AbstractC50865Og0.A0C(c6oj, 0);
        interfaceC56108Rw8.Cs1();
        interfaceC56108Rw8.A81(iA0C);
        InterfaceC56108Rw8.A01(c6oj, interfaceC56108Rw8, 4);
        return AbstractC50865Og0.A0C(c6oj, 0) == 0;
    }

    @Override // p000X.InterfaceC55963RtL
    public void release() {
    }
}
