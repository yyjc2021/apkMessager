package p000X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Arrays;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class PcP extends QQG {
    public int A00;
    public C52413Pmu A01;
    public C52686Pre A02;
    public PrB A03;
    public boolean A04;

    @Override // p000X.QQG
    public boolean A01(C6OJ c6oj, QIA qia, long j) throws C152217Ae {
        String strA0V;
        StringBuilder sbA0k;
        if (this.A03 != null) {
            AbstractC116205dI.A01(qia.A00);
            return false;
        }
        C52686Pre c52686Pre = this.A02;
        PrB prB = null;
        if (c52686Pre == null) {
            AbstractC53808Qbi.A02(c6oj, 1, false);
            c6oj.A08();
            int iA0B = c6oj.A0B();
            int iA08 = c6oj.A08();
            int iA07 = c6oj.A07();
            if (iA07 <= 0) {
                iA07 = -1;
            }
            int iA072 = c6oj.A07();
            if (iA072 <= 0) {
                iA072 = -1;
            }
            c6oj.A07();
            int iA0B2 = c6oj.A0B();
            int iPow = (int) Math.pow(2.0d, iA0B2 & 15);
            int iPow2 = (int) Math.pow(2.0d, (iA0B2 & 240) >> 4);
            c6oj.A0B();
            byte[] bArrCopyOf = Arrays.copyOf(c6oj.A02, c6oj.A00);
            C52686Pre c52686Pre2 = new C52686Pre();
            c52686Pre2.A04 = iA0B;
            c52686Pre2.A05 = iA08;
            c52686Pre2.A00 = iA07;
            c52686Pre2.A01 = iA072;
            c52686Pre2.A02 = iPow;
            c52686Pre2.A03 = iPow2;
            c52686Pre2.A06 = bArrCopyOf;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A02 = c52686Pre2;
        } else {
            C52413Pmu c52413Pmu = this.A01;
            if (c52413Pmu != null) {
                int i = c6oj.A00;
                byte[] bArr = new byte[i];
                System.arraycopy(c6oj.A02, 0, bArr, 0, i);
                int i2 = c52686Pre.A04;
                int i3 = 0;
                AbstractC53808Qbi.A02(c6oj, 5, false);
                int iA0B3 = c6oj.A0B() + 1;
                byte[] bArr2 = c6oj.A02;
                C52868Puo c52868Puo = new C52868Puo();
                c52868Puo.A03 = bArr2;
                c52868Puo.A01 = bArr2.length;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c52868Puo.A01(c6oj.A01 * 8);
                for (int i4 = 0; i4 < iA0B3; i4++) {
                    if (c52868Puo.A00(24) == 5653314) {
                        int iA00 = c52868Puo.A00(16);
                        int iA002 = c52868Puo.A00(24);
                        int iA003 = 0;
                        if (c52868Puo.A02()) {
                            c52868Puo.A01(5);
                            while (iA003 < iA002) {
                                int i5 = 0;
                                for (int i6 = iA002 - iA003; i6 > 0; i6 >>>= 1) {
                                    i5++;
                                }
                                iA003 += c52868Puo.A00(i5);
                            }
                        } else {
                            boolean zA02 = c52868Puo.A02();
                            while (iA003 < iA002) {
                                if (!zA02 || c52868Puo.A02()) {
                                    c52868Puo.A01(5);
                                }
                                iA003++;
                            }
                        }
                        int iA004 = c52868Puo.A00(4);
                        if (iA004 <= 2) {
                            if (iA004 == 1 || iA004 == 2) {
                                c52868Puo.A01(32);
                                c52868Puo.A01(32);
                                int iA005 = c52868Puo.A00(4) + 1;
                                c52868Puo.A01(1);
                                c52868Puo.A01((int) ((iA004 == 1 ? iA00 != 0 ? (long) Math.floor(Math.pow(iA002, 1.0d / iA00)) : 0L : iA00 * iA002) * iA005));
                            }
                        } else {
                            sbA0k = AnonymousClass001.A0k();
                            sbA0k.append("lookup type greater than 2 not decodable: ");
                            sbA0k.append(iA004);
                        }
                    } else {
                        sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("expected code book to start with [0x56, 0x43, 0x42] at ");
                        sbA0k.append((c52868Puo.A02 * 8) + c52868Puo.A00);
                    }
                    strA0V = sbA0k.toString();
                    break;
                }
                int iA006 = c52868Puo.A00(6) + 1;
                while (true) {
                    if (i3 >= iA006) {
                        int iA007 = c52868Puo.A00(6) + 1;
                        int i7 = 0;
                        while (true) {
                            if (i7 < iA007) {
                                int iA008 = c52868Puo.A00(16);
                                if (iA008 == 0) {
                                    c52868Puo.A01(8);
                                    c52868Puo.A01(16);
                                    c52868Puo.A01(16);
                                    c52868Puo.A01(6);
                                    c52868Puo.A01(8);
                                    int iA009 = c52868Puo.A00(4) + 1;
                                    for (int i8 = 0; i8 < iA009; i8++) {
                                        c52868Puo.A01(8);
                                    }
                                } else {
                                    if (iA008 != 1) {
                                        strA0V = AbstractC10760Rg.A0V("floor type greater than 1 not decodable: ", iA008);
                                        break;
                                    }
                                    int iA0010 = c52868Puo.A00(5);
                                    int[] iArr = new int[iA0010];
                                    int i9 = -1;
                                    for (int i10 = 0; i10 < iA0010; i10++) {
                                        int iA0011 = c52868Puo.A00(4);
                                        iArr[i10] = iA0011;
                                        if (iA0011 > i9) {
                                            i9 = iA0011;
                                        }
                                    }
                                    int i11 = i9 + 1;
                                    int[] iArr2 = new int[i11];
                                    for (int i12 = 0; i12 < i11; i12++) {
                                        iArr2[i12] = c52868Puo.A00(3) + 1;
                                        int iA0012 = c52868Puo.A00(2);
                                        if (iA0012 > 0) {
                                            c52868Puo.A01(8);
                                        }
                                        for (int i13 = 0; i13 < (1 << iA0012); i13++) {
                                            c52868Puo.A01(8);
                                        }
                                    }
                                    c52868Puo.A01(2);
                                    int iA0013 = c52868Puo.A00(4);
                                    int i14 = 0;
                                    int i15 = 0;
                                    for (int i16 = 0; i16 < iA0010; i16++) {
                                        i14 += iArr2[iArr[i16]];
                                        while (i15 < i14) {
                                            c52868Puo.A01(iA0013);
                                            i15++;
                                        }
                                    }
                                }
                                i7++;
                            } else {
                                int iA0014 = c52868Puo.A00(6) + 1;
                                int i17 = 0;
                                while (true) {
                                    if (i17 >= iA0014) {
                                        int iA0015 = c52868Puo.A00(6) + 1;
                                        int i18 = 0;
                                        while (true) {
                                            if (i18 >= iA0015) {
                                                int iA0016 = c52868Puo.A00(6) + 1;
                                                C52414Pmv[] c52414PmvArr = new C52414Pmv[iA0016];
                                                for (int i19 = 0; i19 < iA0016; i19++) {
                                                    boolean zA022 = c52868Puo.A02();
                                                    c52868Puo.A00(16);
                                                    c52868Puo.A00(16);
                                                    c52868Puo.A00(8);
                                                    C52414Pmv c52414Pmv = new C52414Pmv();
                                                    c52414Pmv.A00 = zA022;
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    c52414PmvArr[i19] = c52414Pmv;
                                                }
                                                if (c52868Puo.A02()) {
                                                    int i20 = 0;
                                                    for (int i21 = iA0016 - 1; i21 > 0; i21 >>>= 1) {
                                                        i20++;
                                                    }
                                                    prB = new PrB();
                                                    prB.A02 = c52686Pre;
                                                    prB.A01 = c52413Pmu;
                                                    prB.A03 = bArr;
                                                    prB.A04 = c52414PmvArr;
                                                    prB.A00 = i20;
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                } else {
                                                    strA0V = "framing bit after modes not set as expected";
                                                }
                                            } else {
                                                int iA0017 = c52868Puo.A00(16);
                                                if (iA0017 == 0) {
                                                    int iA0018 = c52868Puo.A02() ? c52868Puo.A00(4) + 1 : 1;
                                                    if (c52868Puo.A02()) {
                                                        int iA0019 = c52868Puo.A00(8) + 1;
                                                        for (int i22 = 0; i22 < iA0019; i22++) {
                                                            int i23 = 0;
                                                            for (int i24 = i2 - 1; i24 > 0; i24 >>>= 1) {
                                                                i23++;
                                                            }
                                                            c52868Puo.A01(i23);
                                                            c52868Puo.A01(i23);
                                                        }
                                                    }
                                                    if (c52868Puo.A00(2) != 0) {
                                                        strA0V = "to reserved bits must be zero after mapping coupling steps";
                                                        break;
                                                    }
                                                    if (iA0018 > 1) {
                                                        for (int i25 = 0; i25 < i2; i25++) {
                                                            c52868Puo.A01(4);
                                                        }
                                                    }
                                                    for (int i26 = 0; i26 < iA0018; i26++) {
                                                        c52868Puo.A01(8);
                                                        c52868Puo.A01(8);
                                                        c52868Puo.A01(8);
                                                    }
                                                } else {
                                                    AbstractC116545dq.A03("VorbisUtil", AbstractC10760Rg.A0V("mapping type other than 0 not supported: ", iA0017));
                                                }
                                                i18++;
                                            }
                                        }
                                    } else {
                                        if (c52868Puo.A00(16) > 2) {
                                            strA0V = "residueType greater than 2 is not decodable";
                                            break;
                                        }
                                        c52868Puo.A01(24);
                                        c52868Puo.A01(24);
                                        c52868Puo.A01(24);
                                        int iA0020 = c52868Puo.A00(6) + 1;
                                        c52868Puo.A01(8);
                                        int[] iArr3 = new int[iA0020];
                                        for (int i27 = 0; i27 < iA0020; i27++) {
                                            iArr3[i27] = ((c52868Puo.A02() ? c52868Puo.A00(5) : 0) * 8) + c52868Puo.A00(3);
                                        }
                                        for (int i28 = 0; i28 < iA0020; i28++) {
                                            int i29 = 0;
                                            do {
                                                if ((iArr3[i28] & (1 << i29)) != 0) {
                                                    c52868Puo.A01(8);
                                                }
                                                i29++;
                                            } while (i29 < 8);
                                        }
                                        i17++;
                                    }
                                }
                            }
                        }
                    } else {
                        if (c52868Puo.A00(16) != 0) {
                            strA0V = "placeholder of time domain transforms not zeroed out";
                            break;
                        }
                        i3++;
                    }
                }
                throw AbstractC50864Ofz.A0Y(strA0V, null);
            }
            this.A01 = AbstractC53808Qbi.A01(c6oj, true, true);
        }
        this.A03 = prB;
        if (prB != null) {
            C52686Pre c52686Pre3 = prB.A02;
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            arrayListA0t.add(c52686Pre3.A06);
            arrayListA0t.add(prB.A03);
            C6OY c6oyA00 = AbstractC53808Qbi.A00(ImmutableList.copyOf(prB.A01.A00));
            C133136No c133136NoA0M = AbstractC50863Ofy.A0M();
            c133136NoA0M.A01("audio/ogg");
            c133136NoA0M.A02("audio/vorbis");
            c133136NoA0M.A03 = c52686Pre3.A01;
            c133136NoA0M.A0G = c52686Pre3.A00;
            c133136NoA0M.A04 = c52686Pre3.A04;
            c133136NoA0M.A0J = c52686Pre3.A05;
            c133136NoA0M.A0a = arrayListA0t;
            c133136NoA0M.A0S = c6oyA00;
            qia.A00 = AbstractC50863Ofy.A0O(c133136NoA0M);
        }
        return true;
    }

    @Override // p000X.QQG
    public void A02(boolean z) {
        super.A02(z);
        if (z) {
            this.A03 = null;
            this.A02 = null;
            this.A01 = null;
        }
        this.A00 = 0;
        this.A04 = false;
    }
}
