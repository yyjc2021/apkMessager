package p000X;

import androidx.media3.common.util.Util;
import com.facebook.forker.Process;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.math.RoundingMode;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes10.dex */
public final class RJ9 implements InterfaceC55947Rt1 {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public long A08;
    public long A09;
    public C132756Mc A0A;
    public C6OJ A0B;
    public InterfaceC56102Rvs A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public AtomicInteger A0G;

    public static void A00(RJ9 rj9, String str, int i, int i2) {
        if (i2 == -2147483647 || i == -1) {
            return;
        }
        C132756Mc c132756Mc = rj9.A0A;
        if (c132756Mc != null && i == c132756Mc.A06 && i2 == c132756Mc.A0L && AbstractC57752iI.A00(str, c132756Mc.A0b)) {
            return;
        }
        C132756Mc c132756Mc2 = rj9.A0A;
        C133136No c133136NoA0M = c132756Mc2 == null ? AbstractC50863Ofy.A0M() : AbstractC50863Ofy.A0N(c132756Mc2);
        c133136NoA0M.A0W = rj9.A0E;
        c133136NoA0M.A01(rj9.A0D);
        c133136NoA0M.A02(str);
        c133136NoA0M.A04 = i;
        c133136NoA0M.A0J = i2;
        c133136NoA0M.A0Y = rj9.A0F;
        c133136NoA0M.A0H = rj9.A03;
        C132756Mc c132756McA0O = AbstractC50863Ofy.A0O(c133136NoA0M);
        rj9.A0A = c132756McA0O;
        rj9.A0C.AVT(c132756McA0O);
    }

    private boolean A01(C6OJ c6oj, byte[] bArr, int i) {
        int iA05 = c6oj.A05();
        int i2 = this.A00;
        int iA07 = AbstractC50863Ofy.A07(i, i2, iA05);
        c6oj.A0a(bArr, i2, iA07);
        int i3 = this.A00 + iA07;
        this.A00 = i3;
        return i3 == i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:427:0x0478, code lost:
    
        throw p000X.C152217Ae.A01("Multiple audio presentations or assets not supported");
     */
    /* JADX WARN: Removed duplicated region for block: B:368:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x0409  */
    @Override // p000X.InterfaceC55947Rt1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void AHt(C6OJ c6oj) throws C152217Ae {
        int i;
        int i2;
        byte b;
        int i3;
        byte b2;
        byte b3;
        int i4;
        int i5;
        byte b4;
        int i6;
        int i7;
        char c;
        C6OJ c6oj2;
        long jA0D;
        int iA03;
        int iA00;
        InterfaceC56102Rvs interfaceC56102Rvs;
        int i8;
        int iA032;
        int i9;
        StringBuilder sbA0k;
        String str;
        int i10;
        int iA033;
        int iA07;
        int i11;
        long jA0D2;
        int i12;
        AbstractC116205dI.A02(this.A0C);
        while (true) {
            int iA05 = c6oj.A05();
            if (iA05 <= 0) {
                return;
            }
            switch (this.A05) {
                case 0:
                    while (true) {
                        if (c6oj.A05() > 0) {
                            int i13 = this.A06 << 8;
                            this.A06 = i13;
                            int iA0B = i13 | c6oj.A0B();
                            this.A06 = iA0B;
                            if (iA0B == 2147385345 || iA0B == -25230976 || iA0B == 536864768 || iA0B == -14745368) {
                                i2 = 1;
                            } else if (iA0B == 1683496997 || iA0B == 622876772) {
                                i2 = 2;
                            } else if (iA0B == 1078008818 || iA0B == -233094848) {
                                i2 = 3;
                            } else if (iA0B != 1908687592) {
                                i2 = 0;
                                if (iA0B == -398277519) {
                                    i2 = 4;
                                }
                            }
                            this.A02 = i2;
                            if (i2 != 0) {
                                byte[] bArr = this.A0B.A02;
                                AbstractC50863Ofy.A1C(iA0B >> 24, bArr, 0);
                                AbstractC50863Ofy.A1C(iA0B >> 16, bArr, 1);
                                i = 2;
                                bArr[2] = (byte) ((iA0B >> 8) & 255);
                                AbstractC50863Ofy.A1C(iA0B, bArr, 3);
                                this.A00 = 4;
                                this.A06 = 0;
                                if (i2 == 3 || i2 == 4) {
                                    this.A05 = 4;
                                } else if (i2 == 1) {
                                    this.A05 = 1;
                                }
                            }
                        }
                    }
                    this.A05 = i;
                    break;
                case 1:
                    C6OJ c6oj3 = this.A0B;
                    if (A01(c6oj, c6oj3.A02, 18)) {
                        byte[] bArr2 = this.A0B.A02;
                        if (this.A0A == null) {
                            String str2 = this.A0E;
                            String str3 = this.A0F;
                            int i14 = this.A03;
                            String str4 = this.A0D;
                            C133336Oj c133336OjA01 = AbstractC53850QhH.A01(bArr2);
                            int i15 = AbstractC53850QhH.A00[AbstractC50865Og0.A08(c133336OjA01, 60, 6)];
                            int i16 = AbstractC53850QhH.A02[c133336OjA01.A03(4)];
                            int iA034 = c133336OjA01.A03(5);
                            int i17 = iA034 >= 29 ? -1 : (AbstractC53850QhH.A03[iA034] * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE) / 2;
                            int i18 = i15 + (C18O.A1T(AbstractC50865Og0.A08(c133336OjA01, 10, 2)) ? 1 : 0);
                            C133136No c133136NoA0M = AbstractC50863Ofy.A0M();
                            c133136NoA0M.A0W = str2;
                            c133136NoA0M.A01(str4);
                            c133136NoA0M.A02("audio/vnd.dts");
                            c133136NoA0M.A03 = i17;
                            AbstractC50866Og1.A1A(null, c133136NoA0M, str3, i18, i16);
                            c133136NoA0M.A0H = i14;
                            C132756Mc c132756McA0O = AbstractC50863Ofy.A0O(c133136NoA0M);
                            this.A0A = c132756McA0O;
                            this.A0C.AVT(c132756McA0O);
                        }
                        byte b5 = bArr2[0];
                        if (b5 != -2) {
                            if (b5 == -1) {
                                b = bArr2[7];
                                b3 = bArr2[6];
                                i7 = ((b & 3) << 12) | ((b3 & 255) << 4);
                                c = '\t';
                            } else if (b5 != 31) {
                                int i19 = (bArr2[5] & 3) << 12;
                                b3 = bArr2[6];
                                i3 = i19 | ((b3 & 255) << 4);
                                b2 = bArr2[7];
                                b = b2;
                            } else {
                                b3 = bArr2[6];
                                b = bArr2[7];
                                i7 = ((b3 & 3) << 12) | ((b & 255) << 4);
                                c = '\b';
                            }
                            i4 = (((((bArr2[c] & 60) >> 2) | i7) + 1) * 16) / 14;
                            this.A04 = i4;
                            if (b5 == -2) {
                                if (b5 == -1) {
                                    i5 = (bArr2[4] & 7) << 4;
                                } else if (b5 != 31) {
                                    i5 = (bArr2[4] & 1) << 6;
                                    b4 = bArr2[5];
                                } else {
                                    i5 = (bArr2[5] & 7) << 4;
                                    b = b3;
                                }
                                i6 = b & 60;
                                this.A08 = C1TD.A00(Util.A0F(RoundingMode.DOWN, (((i6 >> 2) | i5) + 1) * 32, 1000000L, this.A0A.A0L));
                                c6oj3.A0X(0);
                                this.A0C.CtJ(c6oj3, 18);
                                this.A05 = 6;
                            } else {
                                i5 = (bArr2[5] & 1) << 6;
                                b4 = bArr2[4];
                            }
                            i6 = b4 & 252;
                            this.A08 = C1TD.A00(Util.A0F(RoundingMode.DOWN, (((i6 >> 2) | i5) + 1) * 32, 1000000L, this.A0A.A0L));
                            c6oj3.A0X(0);
                            this.A0C.CtJ(c6oj3, 18);
                            this.A05 = 6;
                        } else {
                            int i20 = (bArr2[4] & 3) << 12;
                            b = bArr2[7];
                            i3 = i20 | ((b & 255) << 4);
                            b2 = bArr2[6];
                            b3 = b2;
                        }
                        i4 = (((b2 & 240) >> 4) | i3) + 1;
                        this.A04 = i4;
                        if (b5 == -2) {
                        }
                        i6 = b4 & 252;
                        this.A08 = C1TD.A00(Util.A0F(RoundingMode.DOWN, (((i6 >> 2) | i5) + 1) * 32, 1000000L, this.A0A.A0L));
                        c6oj3.A0X(0);
                        this.A0C.CtJ(c6oj3, 18);
                        this.A05 = 6;
                    }
                case 2:
                    C6OJ c6oj4 = this.A0B;
                    if (A01(c6oj, c6oj4.A02, 7)) {
                        C133336Oj c133336OjA012 = AbstractC53850QhH.A01(c6oj4.A02);
                        this.A01 = AbstractC50865Og0.A07(c133336OjA012, AbstractC50865Og0.A1Z(c133336OjA012, 42) ? 12 : 8);
                        this.A05 = 3;
                    }
                case 3:
                    c6oj2 = this.A0B;
                    if (A01(c6oj, c6oj2.A02, this.A01)) {
                        C133336Oj c133336OjA013 = AbstractC53850QhH.A01(this.A0B.A02);
                        c133336OjA013.A07(40);
                        int iA035 = c133336OjA013.A03(2);
                        int i21 = 20;
                        int i22 = 12;
                        if (!c133336OjA013.A0C()) {
                            i21 = 16;
                            i22 = 8;
                        }
                        int iA08 = AbstractC50865Og0.A08(c133336OjA013, i22, i21) + 1;
                        boolean zA0C = c133336OjA013.A0C();
                        int i23 = 0;
                        if (zA0C) {
                            iA033 = c133336OjA013.A03(2);
                            int iA072 = AbstractC50865Og0.A07(c133336OjA013, 3) * 512;
                            if (c133336OjA013.A0C()) {
                                c133336OjA013.A07(36);
                            }
                            int iA073 = AbstractC50865Og0.A07(c133336OjA013, 3);
                            int iA074 = AbstractC50865Og0.A07(c133336OjA013, 3);
                            if (iA073 != 1 || iA074 != 1) {
                                break;
                            } else {
                                int i24 = iA035 + 1;
                                int iA036 = c133336OjA013.A03(i24);
                                for (int i25 = 0; i25 < i24; i25++) {
                                    if (((iA036 >> i25) & 1) == 1) {
                                        c133336OjA013.A07(8);
                                    }
                                }
                                if (c133336OjA013.A0C()) {
                                    c133336OjA013.A07(2);
                                    int iA075 = AbstractC50865Og0.A07(c133336OjA013, 2) << 2;
                                    int iA076 = AbstractC50865Og0.A07(c133336OjA013, 2);
                                    while (i23 < iA076) {
                                        c133336OjA013.A07(iA075);
                                        i23++;
                                    }
                                }
                                i23 = iA072;
                            }
                        } else {
                            iA033 = -1;
                        }
                        c133336OjA013.A07(i21);
                        c133336OjA013.A07(12);
                        if (zA0C) {
                            AbstractC50866Og1.A1C(c133336OjA013, 4);
                            if (c133336OjA013.A0C()) {
                                c133336OjA013.A07(24);
                            }
                            if (c133336OjA013.A0C()) {
                                c133336OjA013.A08(AbstractC50865Og0.A07(c133336OjA013, 10));
                            }
                            c133336OjA013.A07(5);
                            i11 = AbstractC53850QhH.A01[c133336OjA013.A03(4)];
                            iA07 = AbstractC50865Og0.A07(c133336OjA013, 8);
                            if (iA033 == 0) {
                                i12 = 32000;
                            } else if (iA033 == 1) {
                                i12 = 44100;
                            } else {
                                if (iA033 != 2) {
                                    throw C152217Ae.A00(AbstractC10760Rg.A0V("Unsupported reference clock code in DTS HD header: ", iA033));
                                }
                                i12 = 48000;
                            }
                            jA0D2 = Util.A0D(i23, i12);
                        } else {
                            iA07 = -1;
                            i11 = Process.WAIT_RESULT_STOPPED;
                            jA0D2 = -9223372036854775807L;
                        }
                        A00(this, "audio/vnd.dts.hd;profile=lbr", iA07, i11);
                        this.A04 = iA08;
                        if (jA0D2 == -9223372036854775807L) {
                            jA0D2 = 0;
                        }
                        this.A08 = jA0D2;
                        c6oj2.A0X(0);
                        interfaceC56102Rvs = this.A0C;
                        i8 = this.A01;
                        interfaceC56102Rvs.CtJ(c6oj2, i8);
                        this.A05 = 6;
                    } else {
                        continue;
                    }
                    break;
                case 4:
                    C6OJ c6oj5 = this.A0B;
                    if (A01(c6oj, c6oj5.A02, 6)) {
                        C133336Oj c133336OjA014 = AbstractC53850QhH.A01(c6oj5.A02);
                        c133336OjA014.A07(32);
                        int iA002 = AbstractC53850QhH.A00(c133336OjA014, AbstractC53850QhH.A07) + 1;
                        this.A07 = iA002;
                        int i26 = this.A00;
                        if (i26 > iA002) {
                            int i27 = i26 - iA002;
                            this.A00 = i26 - i27;
                            c6oj.A0X(c6oj.A01 - i27);
                        }
                        i = 5;
                        this.A05 = i;
                    }
                case 5:
                    c6oj2 = this.A0B;
                    if (A01(c6oj, c6oj2.A02, this.A07)) {
                        byte[] bArr3 = this.A0B.A02;
                        AtomicInteger atomicInteger = this.A0G;
                        C133336Oj c133336OjA015 = AbstractC53850QhH.A01(bArr3);
                        boolean zA1P = AnonymousClass001.A1P(c133336OjA015.A03(32), 1078008818);
                        int iA003 = AbstractC53850QhH.A00(c133336OjA015, AbstractC53850QhH.A06) + 1;
                        if (!zA1P) {
                            jA0D = -9223372036854775807L;
                            iA03 = Process.WAIT_RESULT_STOPPED;
                            iA00 = 0;
                        } else {
                            if (!c133336OjA015.A0C()) {
                                throw C152217Ae.A01("Only supports full channel mask-based audio presentation");
                            }
                            int i28 = iA003 - 2;
                            int i29 = ((bArr3[i28] << 8) & 65535) | (bArr3[iA003 - 1] & 255);
                            int i30 = 65535;
                            for (int i31 = 0; i31 < i28; i31++) {
                                int i32 = bArr3[i31] & 255;
                                int[] iArr = Util.A08;
                                int i33 = (iArr[((i32 >> 4) ^ ((i30 >> 12) & 255)) & 255] ^ ((i30 << 4) & 65535)) & 65535;
                                i30 = (iArr[((i32 & 15) ^ ((i33 >> 12) & 255)) & 255] ^ ((i33 << 4) & 65535)) & 65535;
                            }
                            if (i29 != i30) {
                                throw C152217Ae.A00("CRC check failed");
                            }
                            iA032 = c133336OjA015.A03(2);
                            if (iA032 == 0) {
                                i9 = 512;
                            } else if (iA032 == 1) {
                                i9 = 480;
                            } else if (iA032 != 2) {
                                sbA0k = AnonymousClass001.A0k();
                                str = "Unsupported base duration index in DTS UHD header: ";
                                break;
                            } else {
                                i9 = 384;
                            }
                            int iA077 = i9 * AbstractC50865Og0.A07(c133336OjA015, 3);
                            iA032 = c133336OjA015.A03(2);
                            if (iA032 == 0) {
                                i10 = 32000;
                            } else if (iA032 == 1) {
                                i10 = 44100;
                            } else if (iA032 != 2) {
                                sbA0k = AnonymousClass001.A0k();
                                str = "Unsupported clock rate index in DTS UHD header: ";
                                break;
                            } else {
                                i10 = 48000;
                            }
                            if (c133336OjA015.A0C()) {
                                c133336OjA015.A07(36);
                            }
                            iA03 = (1 << c133336OjA015.A03(2)) * i10;
                            jA0D = Util.A0D(iA077, i10);
                            iA00 = AbstractC53850QhH.A00(c133336OjA015, AbstractC53850QhH.A08);
                            atomicInteger.set(AbstractC53850QhH.A00(c133336OjA015, AbstractC53850QhH.A04));
                        }
                        int iA004 = iA003 + iA00 + (atomicInteger.get() != 0 ? AbstractC53850QhH.A00(c133336OjA015, AbstractC53850QhH.A05) : 0);
                        if (this.A02 == 3) {
                            A00(this, "audio/vnd.dts.uhd;profile=p2", 2, iA03);
                        }
                        this.A04 = iA004;
                        if (jA0D == -9223372036854775807L) {
                            jA0D = 0;
                        }
                        this.A08 = jA0D;
                        c6oj2.A0X(0);
                        interfaceC56102Rvs = this.A0C;
                        i8 = this.A07;
                        interfaceC56102Rvs.CtJ(c6oj2, i8);
                        this.A05 = 6;
                    } else {
                        continue;
                    }
                default:
                    int iA078 = AbstractC50863Ofy.A07(this.A04, this.A00, iA05);
                    this.A0C.CtJ(c6oj, iA078);
                    int i34 = this.A00 + iA078;
                    this.A00 = i34;
                    int i35 = this.A04;
                    if (i34 == i35) {
                        long j = this.A09;
                        AbstractC116205dI.A06(AnonymousClass001.A1N((j > (-9223372036854775807L) ? 1 : (j == (-9223372036854775807L) ? 0 : -1))));
                        this.A0C.CtU(null, this.A02 == 4 ? 0 : 1, i35, 0, j);
                        this.A09 += this.A08;
                        this.A05 = 0;
                    }
            }
        }
        sbA0k.append(str);
        sbA0k.append(iA032);
        throw C152217Ae.A00(sbA0k.toString());
    }

    @Override // p000X.InterfaceC55947Rt1
    public void AM5(InterfaceC56085Rva interfaceC56085Rva, C53979QkH c53979QkH) {
        this.A0E = C53979QkH.A01(c53979QkH);
        this.A0C = C53979QkH.A00(interfaceC56085Rva, c53979QkH);
    }

    @Override // p000X.InterfaceC55947Rt1
    public void CgN(boolean z) {
    }

    @Override // p000X.InterfaceC55947Rt1
    public void CgO(long j, int i) {
        this.A09 = j;
    }

    @Override // p000X.InterfaceC55947Rt1
    public void CuS() {
        this.A05 = 0;
        this.A00 = 0;
        this.A06 = 0;
        this.A09 = -9223372036854775807L;
        this.A0G.set(0);
    }
}
