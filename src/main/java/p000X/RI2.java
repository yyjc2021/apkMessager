package p000X;

import com.google.common.collect.ImmutableList;
import java.io.EOFException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RI2 implements InterfaceC55963RtL {
    public static final int[] A0G = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    public static final int[] A0H = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
    public static final byte[] A0I;
    public static final byte[] A0J;
    public int A00;
    public int A01;
    public int A03;
    public long A04;
    public long A05;
    public long A06;
    public InterfaceC56085Rva A07;
    public InterfaceC55891Rrs A08;
    public InterfaceC56102Rvs A09;
    public InterfaceC56102Rvs A0A;
    public InterfaceC56102Rvs A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public byte[] A0F = new byte[1];
    public int A02 = -1;

    static {
        Charset charset = StandardCharsets.UTF_8;
        A0I = "#!AMR\n".getBytes(charset);
        A0J = "#!AMR-WB\n".getBytes(charset);
    }

    public RI2() {
        RIY riy = new RIY();
        this.A0B = riy;
        this.A09 = riy;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    private boolean A00(InterfaceC56108Rw8 interfaceC56108Rw8) {
        byte[] bArr = A0I;
        interfaceC56108Rw8.Cs1();
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        interfaceC56108Rw8.Cgq(bArr2, 0, length);
        if (Arrays.equals(bArr2, bArr)) {
            this.A0E = false;
        } else {
            bArr = A0J;
            interfaceC56108Rw8.Cs1();
            int length2 = bArr.length;
            byte[] bArr3 = new byte[length2];
            interfaceC56108Rw8.Cgq(bArr3, 0, length2);
            if (!Arrays.equals(bArr3, bArr)) {
                return false;
            }
            this.A0E = true;
        }
        interfaceC56108Rw8.DB5(bArr.length);
        return true;
    }

    @Override // p000X.InterfaceC55963RtL
    public /* synthetic */ List BEZ() {
        return ImmutableList.m410of();
    }

    @Override // p000X.InterfaceC55963RtL
    public void BTS(InterfaceC56085Rva interfaceC56085Rva) {
        this.A07 = interfaceC56085Rva;
        InterfaceC56102Rvs interfaceC56102RvsDFQ = interfaceC56085Rva.DFQ(0, 1);
        this.A0A = interfaceC56102RvsDFQ;
        this.A09 = interfaceC56102RvsDFQ;
        interfaceC56085Rva.ARX();
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x013c  */
    @Override // p000X.InterfaceC55963RtL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int Ckh(InterfaceC56108Rw8 interfaceC56108Rw8, C53417QGi c53417QGi) throws C152217Ae {
        int i;
        StringBuilder sbA0k;
        int[] iArr;
        int i2;
        int i3;
        InterfaceC55891Rrs interfaceC55891Rrs;
        int iCtI;
        String str;
        int i4;
        int[] iArr2;
        char c;
        AbstractC116205dI.A02(this.A0A);
        if (interfaceC56108Rw8.B6d() == 0 && !A00(interfaceC56108Rw8)) {
            throw C152217Ae.A00("Could not find AMR header.");
        }
        if (!this.A0C) {
            this.A0C = true;
            String str2 = "audio/amr-wb";
            if (this.A0E) {
                str = "audio/amr-wb";
                i4 = 16000;
                iArr2 = A0H;
                c = '\b';
            } else {
                str = "audio/amr";
                str2 = "audio/3gpp";
                i4 = 8000;
                iArr2 = A0G;
                c = 7;
            }
            int i5 = iArr2[c];
            InterfaceC56102Rvs interfaceC56102Rvs = this.A0A;
            C133136No c133136NoA0M = AbstractC50863Ofy.A0M();
            c133136NoA0M.A01(str);
            c133136NoA0M.A02(str2);
            c133136NoA0M.A0C = i5;
            c133136NoA0M.A04 = 1;
            c133136NoA0M.A0J = i4;
            InterfaceC56102Rvs.A00(c133136NoA0M, interfaceC56102Rvs);
        }
        if (this.A00 == 0) {
            try {
                interfaceC56108Rw8.Cs1();
                byte[] bArr = this.A0F;
                interfaceC56108Rw8.Cgq(bArr, 0, 1);
                int i6 = bArr[0];
                if ((i6 & 131) <= 0) {
                    i6 = (i6 >> 3) & 15;
                    if (i6 >= 0 && i6 <= 15) {
                        if (this.A0E) {
                            if (i6 >= 10) {
                                if (i6 > 13) {
                                }
                            }
                            iArr = A0H;
                            i2 = iArr[i6];
                            this.A01 = i2;
                            this.A00 = i2;
                            i3 = this.A02;
                            if (i3 == -1) {
                                i3 = i2;
                                this.A02 = i2;
                            }
                            if (i3 == i2) {
                                this.A03++;
                            }
                            interfaceC55891Rrs = this.A08;
                            if (interfaceC55891Rrs instanceof RIP) {
                                RIP rip = (RIP) interfaceC55891Rrs;
                                long j = this.A06 + this.A04 + 20000;
                                long jB6d = interfaceC56108Rw8.B6d() + i2;
                                C53588QQb c53588QQb = rip.A02;
                                int i7 = c53588QQb.A00;
                                if (i7 == 0 || j - c53588QQb.A00(i7 - 1) >= 100000) {
                                    C53588QQb c53588QQb2 = rip.A02;
                                    if (c53588QQb2.A00 == 0 && j > 0) {
                                        rip.A01.A01(0L);
                                        c53588QQb2.A01(0L);
                                    }
                                    rip.A01.A01(jB6d);
                                    c53588QQb2.A01(j);
                                }
                                if (this.A0D && Math.abs(this.A05 - j) < 20000) {
                                    this.A0D = false;
                                    this.A09 = this.A0A;
                                }
                            }
                            iCtI = this.A09.CtI(interfaceC56108Rw8, this.A00, true);
                            if (iCtI == -1) {
                                i = -1;
                            } else {
                                int i8 = this.A00 - iCtI;
                                this.A00 = i8;
                                if (i8 <= 0) {
                                    this.A09.CtU(null, 1, this.A01, 0, this.A06 + this.A04);
                                    this.A04 += 20000;
                                }
                                i = 0;
                            }
                        } else if (i6 < 12 || i6 > 14) {
                            iArr = A0G;
                            i2 = iArr[i6];
                            this.A01 = i2;
                            this.A00 = i2;
                            i3 = this.A02;
                            if (i3 == -1) {
                            }
                            if (i3 == i2) {
                            }
                            interfaceC55891Rrs = this.A08;
                            if (interfaceC55891Rrs instanceof RIP) {
                            }
                            iCtI = this.A09.CtI(interfaceC56108Rw8, this.A00, true);
                            if (iCtI == -1) {
                            }
                        }
                    }
                    sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("Illegal AMR ");
                    sbA0k.append(this.A0E ? "WB" : "NB");
                    sbA0k.append(" frame type ");
                } else {
                    sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("Invalid padding bits for frame header ");
                }
                sbA0k.append(i6);
                throw C152217Ae.A00(sbA0k.toString());
            } catch (EOFException unused) {
                i = -1;
            }
        } else {
            iCtI = this.A09.CtI(interfaceC56108Rw8, this.A00, true);
            if (iCtI == -1) {
            }
        }
        if (this.A08 == null) {
            RIS ris = new RIS(-9223372036854775807L);
            this.A08 = ris;
            this.A07.CuW(ris);
        }
        if (i == -1) {
            InterfaceC55891Rrs interfaceC55891Rrs2 = this.A08;
            if (interfaceC55891Rrs2 instanceof RIP) {
                ((RIP) interfaceC55891Rrs2).A00 = this.A06 + this.A04;
                this.A07.CuW(interfaceC55891Rrs2);
            }
        }
        return i;
    }

    @Override // p000X.InterfaceC55963RtL
    public void CuT(long j, long j2) {
        long jA00;
        this.A04 = 0L;
        this.A01 = 0;
        this.A00 = 0;
        this.A05 = j2;
        InterfaceC55891Rrs interfaceC55891Rrs = this.A08;
        if (!(interfaceC55891Rrs instanceof RIP)) {
            if (j == 0 || !(interfaceC55891Rrs instanceof RIM)) {
                this.A06 = 0L;
                return;
            } else {
                this.A06 = ((RIM) interfaceC55891Rrs).A00(j);
                return;
            }
        }
        RIP rip = (RIP) interfaceC55891Rrs;
        C53588QQb c53588QQb = rip.A02;
        if (c53588QQb.A00 == 0) {
            jA00 = -9223372036854775807L;
        } else {
            C53588QQb c53588QQb2 = rip.A01;
            int i = c53588QQb2.A00 - 1;
            int i2 = 0;
            int i3 = 0;
            while (i3 <= i) {
                int i4 = (i3 + i) >>> 1;
                if (c53588QQb2.A00(i4) < j) {
                    i3 = i4 + 1;
                } else {
                    i = i4 - 1;
                }
            }
            int i5 = i + 1;
            if (i5 < c53588QQb2.A00 && c53588QQb2.A00(i5) == j) {
                i2 = i5;
            } else if (i != -1) {
                i2 = i;
            }
            jA00 = c53588QQb.A00(i2);
        }
        this.A06 = jA00;
        if (Math.abs(this.A05 - jA00) >= 20000) {
            this.A0D = true;
            this.A09 = this.A0B;
        }
    }

    @Override // p000X.InterfaceC55963RtL
    public boolean DBG(InterfaceC56108Rw8 interfaceC56108Rw8) {
        return A00(interfaceC56108Rw8);
    }

    @Override // p000X.InterfaceC55963RtL
    public void release() {
    }
}
