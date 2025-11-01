package p000X;

import android.util.Pair;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.util.CodecSpecificDataUtil;
import androidx.media3.common.util.Util;
import com.facebook.common.dextricks.Constants;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.google.common.base.Function;
import com.google.common.base.Joiner;
import com.google.common.collect.ImmutableList;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class Ok1 {
    public static final byte[] A00 = AbstractC50863Ofy.A1W("OpusHead");

    public static Pair A00(C6OJ c6oj, int i, int i2) throws C152217Ae {
        int i3;
        int i4;
        int i5 = c6oj.A01;
        while (i5 - i < i2) {
            int iA0C = AbstractC50865Og0.A0C(c6oj, i5);
            A04(C18O.A1T(iA0C), "childAtomSize must be positive");
            if (c6oj.A06() == 1936289382) {
                int i6 = i5 + 8;
                boolean z = false;
                C133256Oa c133256Oa = null;
                String strA0Q = null;
                Integer numValueOf = null;
                int i7 = -1;
                int i8 = 0;
                while (i6 - i5 < iA0C) {
                    int iA0C2 = AbstractC50865Og0.A0C(c6oj, i6);
                    int iA06 = c6oj.A06();
                    if (iA06 == 1718775137) {
                        numValueOf = Integer.valueOf(c6oj.A06());
                    } else if (iA06 == 1935894637) {
                        c6oj.A0Y(4);
                        strA0Q = c6oj.A0Q(StandardCharsets.UTF_8, 4);
                    } else if (iA06 == 1935894633) {
                        i7 = i6;
                        i8 = iA0C2;
                    }
                    i6 += iA0C2;
                }
                if ("cenc".equals(strA0Q) || "cbc1".equals(strA0Q) || "cens".equals(strA0Q) || "cbcs".equals(strA0Q)) {
                    A04(AnonymousClass001.A1S(numValueOf), "frma atom is mandatory");
                    A04(AbstractC93754aD.A1U(i7, -1), "schi atom is mandatory");
                    int i9 = i7 + 8;
                    while (true) {
                        byte[] bArr = null;
                        if (i9 - i7 >= i8) {
                            break;
                        }
                        int iA0C3 = AbstractC50865Og0.A0C(c6oj, i9);
                        if (c6oj.A06() == 1952804451) {
                            int iA062 = (c6oj.A06() >> 24) & 255;
                            c6oj.A0Y(1);
                            if (iA062 == 0) {
                                c6oj.A0Y(1);
                                i3 = 0;
                                i4 = 0;
                            } else {
                                int iA0B = c6oj.A0B();
                                i3 = (iA0B & 240) >> 4;
                                i4 = iA0B & 15;
                            }
                            boolean zA1P = AnonymousClass001.A1P(c6oj.A0B(), 1);
                            int iA0B2 = c6oj.A0B();
                            byte[] bArr2 = new byte[16];
                            c6oj.A0a(bArr2, 0, 16);
                            if (zA1P && iA0B2 == 0) {
                                int iA0B3 = c6oj.A0B();
                                bArr = new byte[iA0B3];
                                c6oj.A0a(bArr, 0, iA0B3);
                            }
                            c133256Oa = new C133256Oa(strA0Q, bArr2, bArr, iA0B2, i3, i4, zA1P);
                            z = true;
                        } else {
                            i9 += iA0C3;
                        }
                    }
                    A04(z, "tenc atom is mandatory");
                    Pair pairCreate = Pair.create(numValueOf, c133256Oa);
                    if (pairCreate != null) {
                        return pairCreate;
                    }
                }
            }
            i5 += iA0C;
        }
        return null;
    }

    public static C54200QyE A01(C6OJ c6oj) {
        long jA0K;
        long jA0K2;
        if (AbstractC50866Og1.A07(c6oj) == 0) {
            jA0K = c6oj.A0L();
            jA0K2 = c6oj.A0L();
        } else {
            jA0K = c6oj.A0K();
            jA0K2 = c6oj.A0K();
        }
        long jA0L = c6oj.A0L();
        C54200QyE c54200QyE = new C54200QyE();
        c54200QyE.A00 = jA0K;
        c54200QyE.A01 = jA0K2;
        c54200QyE.A02 = jA0L;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c54200QyE;
    }

    public static C52575Ppi A02(C6OJ c6oj, int i) {
        long j;
        C52575Ppi c52575Ppi;
        c6oj.A0X(i + 8 + 4);
        c6oj.A0Y(1);
        while ((c6oj.A0B() & 128) == 128) {
        }
        int iA0B = AbstractC50863Ofy.A0B(c6oj, 2);
        if ((iA0B & 128) != 0) {
            c6oj.A0Y(2);
        }
        if ((iA0B & 64) != 0) {
            c6oj.A0Y(c6oj.A0B());
        }
        if ((iA0B & 32) != 0) {
            c6oj.A0Y(2);
        }
        c6oj.A0Y(1);
        while ((c6oj.A0B() & 128) == 128) {
        }
        String strA01 = AbstractC116985ea.A01(c6oj.A0B());
        if ("audio/mpeg".equals(strA01) || "audio/vnd.dts".equals(strA01) || "audio/vnd.dts.hd".equals(strA01)) {
            j = -1;
            c52575Ppi = new C52575Ppi();
            c52575Ppi.A02 = strA01;
            c52575Ppi.A03 = null;
            c52575Ppi.A00 = -1L;
        } else {
            c6oj.A0Y(4);
            long jA0L = c6oj.A0L();
            long jA0L2 = c6oj.A0L();
            int iA0B2 = AbstractC50863Ofy.A0B(c6oj, 1);
            int i2 = iA0B2 & StringTreeSet.OFFSET_BASE_ENCODING;
            while ((iA0B2 & 128) == 128) {
                iA0B2 = c6oj.A0B();
                i2 = (i2 << 7) | (iA0B2 & StringTreeSet.OFFSET_BASE_ENCODING);
            }
            byte[] bArrA1Z = AbstractC50866Og1.A1Z(c6oj, i2);
            if (jA0L2 <= 0) {
                jA0L2 = -1;
            }
            j = jA0L > 0 ? jA0L : -1L;
            c52575Ppi = new C52575Ppi();
            c52575Ppi.A02 = strA01;
            c52575Ppi.A03 = bArrA1Z;
            c52575Ppi.A00 = jA0L2;
        }
        c52575Ppi.A01 = j;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c52575Ppi;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1492:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:1562:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:1565:0x02bd A[ADDED_TO_REGION, LOOP:13: B:1565:0x02bd->B:1637:0x0449, LOOP_START, PHI: r6 r7 r14 r21 r24 r34
      0x02bd: PHI (r6v49 int) = (r6v48 int), (r6v50 int) binds: [B:1564:0x02bb, B:1637:0x0449] A[DONT_GENERATE, DONT_INLINE]
      0x02bd: PHI (r7v26 int) = (r7v25 int), (r7v27 int) binds: [B:1564:0x02bb, B:1637:0x0449] A[DONT_GENERATE, DONT_INLINE]
      0x02bd: PHI (r14v8 int) = (r14v6 int), (r14v11 int) binds: [B:1564:0x02bb, B:1637:0x0449] A[DONT_GENERATE, DONT_INLINE]
      0x02bd: PHI (r21v20 long) = (r21v19 long), (r21v23 long) binds: [B:1564:0x02bb, B:1637:0x0449] A[DONT_GENERATE, DONT_INLINE]
      0x02bd: PHI (r24v10 int) = (r24v9 int), (r24v11 int) binds: [B:1564:0x02bb, B:1637:0x0449] A[DONT_GENERATE, DONT_INLINE]
      0x02bd: PHI (r34v3 int) = (r34v2 int), (r34v4 int) binds: [B:1564:0x02bb, B:1637:0x0449] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:1571:0x02eb A[ADDED_TO_REGION, LOOP:14: B:1571:0x02eb->B:1629:0x0424, LOOP_START, PHI: r29
      0x02eb: PHI (r29v8 int) = (r29v7 int), (r29v9 int) binds: [B:1570:0x02e9, B:1629:0x0424] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:1576:0x02f6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:1581:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:1583:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:1619:0x03f8  */
    /* JADX WARN: Removed duplicated region for block: B:1628:0x0420  */
    /* JADX WARN: Removed duplicated region for block: B:1630:0x042b  */
    /* JADX WARN: Removed duplicated region for block: B:1736:0x068e  */
    /* JADX WARN: Removed duplicated region for block: B:1739:0x06ab  */
    /* JADX WARN: Removed duplicated region for block: B:1742:0x06bb  */
    /* JADX WARN: Removed duplicated region for block: B:1745:0x06eb  */
    /* JADX WARN: Removed duplicated region for block: B:1748:0x06f8  */
    /* JADX WARN: Removed duplicated region for block: B:1758:0x073a  */
    /* JADX WARN: Removed duplicated region for block: B:1765:0x0752  */
    /* JADX WARN: Removed duplicated region for block: B:2109:0x0ddb  */
    /* JADX WARN: Removed duplicated region for block: B:2118:0x0e19  */
    /* JADX WARN: Removed duplicated region for block: B:2131:0x0e59  */
    /* JADX WARN: Removed duplicated region for block: B:2136:0x0e6c  */
    /* JADX WARN: Removed duplicated region for block: B:2142:0x0e83  */
    /* JADX WARN: Removed duplicated region for block: B:2174:0x0ecf  */
    /* JADX WARN: Removed duplicated region for block: B:2254:0x109a  */
    /* JADX WARN: Removed duplicated region for block: B:2315:0x11a9  */
    /* JADX WARN: Removed duplicated region for block: B:2371:0x1258  */
    /* JADX WARN: Removed duplicated region for block: B:2406:0x1356  */
    /* JADX WARN: Removed duplicated region for block: B:2422:0x13ee  */
    /* JADX WARN: Removed duplicated region for block: B:2427:0x1427  */
    /* JADX WARN: Removed duplicated region for block: B:2442:0x149a  */
    /* JADX WARN: Removed duplicated region for block: B:2483:0x15bd  */
    /* JADX WARN: Removed duplicated region for block: B:2524:0x16bb  */
    /* JADX WARN: Removed duplicated region for block: B:2527:0x16de  */
    /* JADX WARN: Removed duplicated region for block: B:2572:0x1778  */
    /* JADX WARN: Removed duplicated region for block: B:2590:0x17ae  */
    /* JADX WARN: Removed duplicated region for block: B:2633:0x1894  */
    /* JADX WARN: Removed duplicated region for block: B:2662:0x197a  */
    /* JADX WARN: Removed duplicated region for block: B:2677:0x19cc  */
    /* JADX WARN: Removed duplicated region for block: B:2711:0x1a4a  */
    /* JADX WARN: Removed duplicated region for block: B:2716:0x1a5e  */
    /* JADX WARN: Removed duplicated region for block: B:2717:0x1a62  */
    /* JADX WARN: Removed duplicated region for block: B:2759:0x0eaa A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:2766:0x1b27 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:2797:0x02e5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:2813:0x0702 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:2816:0x19c8 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:2832:0x08aa A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList A03(DrmInitData drmInitData, C51421Ot3 c51421Ot3, C6OX c6ox, Function function, long j, boolean z) {
        int i;
        long j2;
        int i2;
        C6OJ c6oj;
        int i3;
        int i4;
        long jA0D;
        char[] cArr;
        int i5;
        char c;
        String str;
        C51420Ot2 c51420Ot2A01;
        long[] jArr;
        long[] jArr2;
        C133296Of c133296Of;
        C51420Ot2 c51420Ot2A012;
        String str2;
        long j3;
        boolean z2;
        int iA06;
        int i6;
        int iA03;
        String strA0V;
        int iA0G;
        int iA0G2;
        int iA0C;
        int iA0C2;
        int i7;
        String str3;
        long j4;
        int i8;
        int iA05;
        int i9;
        String strA0V2;
        int i10;
        boolean zA0C;
        int iA032;
        int iA033;
        int iA01;
        int iA034;
        boolean zA1P;
        int i11;
        int iA035;
        int i12;
        byte[] bArr;
        int i13;
        C54313R0h c54313R0h;
        boolean z3;
        int iA0A;
        int iA0E;
        int iAoz;
        long[] jArrCopyOf;
        int[] iArrCopyOf;
        long[] jArrCopyOf2;
        int[] iArrCopyOf2;
        int iMax;
        int i14;
        long jA0M;
        long j5;
        int i15;
        long j6;
        boolean z4;
        long[] jArr3;
        int[] iArr;
        int[] iArr2;
        C133316Oh c133316Oh;
        int length;
        C52518Pol c52518Pol = null;
        long jA0L = 0;
        long jA0L2 = 0;
        long jA0L3 = 0;
        long jA0L4 = 0;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        int i16 = 0;
        while (true) {
            List list = c51421Ot3.A01;
            int i17 = i16;
            if (i17 >= list.size()) {
                return arrayListA0t;
            }
            C51421Ot3 c51421Ot32 = (C51421Ot3) list.get(i17);
            if (((QMJ) c51421Ot32).A00 == 1953653099) {
                C51420Ot2 c51420Ot2A013 = c51421Ot3.A01(1836476516);
                AbstractC116205dI.A01(c51420Ot2A013);
                C51421Ot3 c51421Ot3A00 = c51421Ot32.A00(1835297121);
                AbstractC116205dI.A01(c51421Ot3A00);
                C51420Ot2 c51420Ot2A014 = c51421Ot3A00.A01(1751411826);
                AbstractC116205dI.A01(c51420Ot2A014);
                int iA0C3 = AbstractC50865Og0.A0C(c51420Ot2A014.A00, 16);
                if (iA0C3 == 1936684398) {
                    i = 1;
                } else if (iA0C3 == 1986618469) {
                    i = 2;
                } else if (iA0C3 == 1952807028 || iA0C3 == 1935832172 || iA0C3 == 1937072756 || iA0C3 == 1668047728 || iA0C3 == 1937072752) {
                    i = 3;
                } else {
                    i = -1;
                    if (iA0C3 == 1835365473) {
                        i = 5;
                    }
                }
                if (i == -1) {
                    c133296Of = null;
                } else {
                    C51420Ot2 c51420Ot2A015 = c51421Ot32.A01(1953196132);
                    AbstractC116205dI.A01(c51420Ot2A015);
                    C6OJ c6oj2 = c51420Ot2A015.A00;
                    int iA07 = AbstractC50866Og1.A07(c6oj2);
                    int iA0B = AbstractC50865Og0.A0B(c6oj2, iA07 == 0 ? 8 : 16);
                    c6oj2.A0Y(4);
                    int i18 = c6oj2.A01;
                    int i19 = iA07 == 0 ? 4 : 8;
                    int i20 = 0;
                    while (true) {
                        j2 = -9223372036854775807L;
                        if (i20 >= i19) {
                            c6oj2.A0Y(i19);
                        } else if (c6oj2.A02[i18 + i20] != -1) {
                            long jA0H = AbstractC50866Og1.A0H(c6oj2, iA07);
                            if (jA0H != 0) {
                                j2 = jA0H;
                            }
                        } else {
                            i20++;
                        }
                    }
                    int iA0A2 = AbstractC50863Ofy.A0A(c6oj2, 10);
                    int iA0B2 = AbstractC50865Og0.A0B(c6oj2, 4);
                    int iA062 = c6oj2.A06();
                    int iA0B3 = AbstractC50865Og0.A0B(c6oj2, 4);
                    int iA063 = c6oj2.A06();
                    if (iA0B2 == 0) {
                        if (iA062 == 65536) {
                            if (iA0B3 == -65536 || iA0B3 == 65536) {
                                i2 = 90;
                                if (iA063 != 0) {
                                }
                                c6oj2.A0Y(16);
                                short sA0T = c6oj2.A0T();
                                c6oj2.A0Y(2);
                                short sA0T2 = c6oj2.A0T();
                                if (j != -9223372036854775807L) {
                                    j2 = j;
                                }
                                long j7 = A01(c51420Ot2A013.A00).A02;
                                long jA0D2 = j2 != -9223372036854775807L ? Util.A0D(j2, j7) : -9223372036854775807L;
                                C51421Ot3 c51421Ot3A002 = c51421Ot3A00.A00(1835626086);
                                AbstractC116205dI.A01(c51421Ot3A002);
                                C51421Ot3 c51421Ot3A003 = c51421Ot3A002.A00(1937007212);
                                AbstractC116205dI.A01(c51421Ot3A003);
                                C51420Ot2 c51420Ot2A016 = c51421Ot3A00.A01(1835296868);
                                AbstractC116205dI.A01(c51420Ot2A016);
                                c6oj = c51420Ot2A016.A00;
                                int iA072 = AbstractC50866Og1.A07(c6oj);
                                c6oj.A0Y(iA072 == 0 ? 8 : 16);
                                long jA0L5 = c6oj.A0L();
                                i3 = c6oj.A01;
                                int i21 = iA072 == 0 ? 4 : 8;
                                i4 = 0;
                                while (true) {
                                    if (c6oj.A02[i3 + i4] != -1) {
                                        long jA0H2 = AbstractC50866Og1.A0H(c6oj, iA072);
                                        jA0D = jA0H2 != 0 ? Util.A0D(jA0H2, jA0L5) : -9223372036854775807L;
                                    } else {
                                        i4++;
                                        if (i4 >= i21) {
                                            c6oj.A0Y(i21);
                                        }
                                    }
                                }
                                int iA0G3 = c6oj.A0G();
                                i5 = 0;
                                cArr = new char[]{(char) (((iA0G3 >> 10) & 31) + 96), (char) (((iA0G3 >> 5) & 31) + 96), (char) ((iA0G3 & 31) + 96)};
                                do {
                                    c = cArr[i5];
                                    if (c < 'a' || c > 'z') {
                                        str = null;
                                        c51420Ot2A01 = c51421Ot3A003.A01(1937011556);
                                        if (c51420Ot2A01 != null) {
                                            throw AbstractC50864Ofz.A0Y("Malformed sample table (stbl) missing sample description (stsd)", null);
                                        }
                                        C6OJ c6oj3 = c51420Ot2A01.A00;
                                        int iA0C4 = AbstractC50865Og0.A0C(c6oj3, 12);
                                        C132756Mc c132756McA0O = null;
                                        int i22 = 0;
                                        C133256Oa[] c133256OaArr = new C133256Oa[iA0C4];
                                        int i23 = 0;
                                        for (int i24 = 0; i24 < iA0C4; i24++) {
                                            int i25 = c6oj3.A01;
                                            int iA064 = c6oj3.A06();
                                            A04(C18O.A1T(iA064), "childAtomSize must be positive");
                                            int iA065 = c6oj3.A06();
                                            if (iA065 == 1635148593 || iA065 == 1635148595 || iA065 == 1701733238 || iA065 == 1831958048 || iA065 == 1836070006 || iA065 == 1752589105 || iA065 == 1751479857 || iA065 == 1932670515 || iA065 == 1211250227 || iA065 == 1748121139 || iA065 == 1987063864 || iA065 == 1987063865 || iA065 == 1635135537 || iA065 == 1685479798 || iA065 == 1685479729 || iA065 == 1685481573 || iA065 == 1685481521 || iA065 == 1634760241) {
                                                DrmInitData drmInitDataA00 = drmInitData;
                                                int iA0A3 = 8;
                                                c6oj3.A0X(i25 + 8 + 8);
                                                int iA0A4 = AbstractC50863Ofy.A0A(c6oj3, 16);
                                                int iA0G4 = c6oj3.A0G();
                                                c6oj3.A0Y(50);
                                                int i26 = c6oj3.A01;
                                                if (iA065 == 1701733238) {
                                                    Pair pairA00 = A00(c6oj3, i25, iA064);
                                                    if (pairA00 != null) {
                                                        iA065 = AbstractC50864Ofz.A07(pairA00);
                                                        drmInitDataA00 = drmInitData == null ? null : drmInitData.A00(((C133256Oa) pairA00.second).A02);
                                                        c133256OaArr[i24] = pairA00.second;
                                                    }
                                                    c6oj3.A0X(i26);
                                                }
                                                if (iA065 == 1831958048) {
                                                    str2 = "video/mpeg";
                                                } else {
                                                    str2 = null;
                                                    if (iA065 == 1211250227) {
                                                        str2 = "video/3gpp";
                                                    }
                                                }
                                                List listBuild = null;
                                                float fA0A = 1.0f;
                                                ByteBuffer byteBufferA0W = null;
                                                String str4 = null;
                                                byte[] bArrCopyOfRange = null;
                                                int i27 = -1;
                                                int i28 = -1;
                                                int i29 = -1;
                                                int i30 = -1;
                                                int i31 = -1;
                                                int iA012 = -1;
                                                int i32 = -1;
                                                int iA02 = -1;
                                                boolean z5 = false;
                                                C52575Ppi c52575PpiA02 = null;
                                                C52631Pqd c52631Pqd = null;
                                                boolean z6 = false;
                                                int i33 = 8;
                                                while (i26 - i25 < iA064) {
                                                    c6oj3.A0X(i26);
                                                    int i34 = c6oj3.A01;
                                                    int iA066 = c6oj3.A06();
                                                    if (iA066 != 0) {
                                                        z2 = true;
                                                        if (iA066 <= 0) {
                                                        }
                                                        A04(z2, "childAtomSize must be positive");
                                                        iA06 = c6oj3.A06();
                                                        if (iA06 != 1635148611) {
                                                            A04(AnonymousClass001.A1T(str2), null);
                                                            c6oj3.A0X(i34 + 8);
                                                            C133266Ob c133266ObA00 = C133266Ob.A00(c6oj3);
                                                            listBuild = c133266ObA00.A09;
                                                            i22 = c133266ObA00.A07;
                                                            if (!z6) {
                                                                fA0A = c133266ObA00.A00;
                                                            }
                                                            str4 = c133266ObA00.A08;
                                                            i28 = c133266ObA00.A06;
                                                            iA012 = c133266ObA00.A04;
                                                            i32 = c133266ObA00.A03;
                                                            iA02 = c133266ObA00.A05;
                                                            iA0A3 = c133266ObA00.A02;
                                                            i33 = c133266ObA00.A01;
                                                            str2 = "video/avc";
                                                        } else if (iA06 == 1752589123) {
                                                            A04(AnonymousClass001.A1T(str2), null);
                                                            c6oj3.A0X(i34 + 8);
                                                            C53514QKz c53514QKzA00 = C53514QKz.A00(c6oj3, null, false);
                                                            listBuild = c53514QKzA00.A0E;
                                                            i22 = c53514QKzA00.A0A;
                                                            if (!z6) {
                                                                fA0A = c53514QKzA00.A00;
                                                            }
                                                            i28 = c53514QKzA00.A08;
                                                            i29 = c53514QKzA00.A09;
                                                            str4 = c53514QKzA00.A0D;
                                                            int i35 = c53514QKzA00.A0B;
                                                            if (i35 != -1) {
                                                                i27 = i35;
                                                            }
                                                            i30 = c53514QKzA00.A07;
                                                            i31 = c53514QKzA00.A06;
                                                            iA012 = c53514QKzA00.A04;
                                                            i32 = c53514QKzA00.A03;
                                                            iA02 = c53514QKzA00.A05;
                                                            iA0A3 = c53514QKzA00.A02;
                                                            i33 = c53514QKzA00.A01;
                                                            c52631Pqd = c53514QKzA00.A0C;
                                                            str2 = "video/hevc";
                                                        } else if (iA06 == 1818785347) {
                                                            A04("video/hevc".equals(str2), "lhvC must follow hvcC atom");
                                                            if (c52631Pqd != null) {
                                                                boolean z7 = c52631Pqd.A04.size() >= 2;
                                                                A04(z7, "must have at least two layers");
                                                                c6oj3.A0X(i34 + 8);
                                                                AbstractC116205dI.A01(c52631Pqd);
                                                                C53514QKz c53514QKzA002 = C53514QKz.A00(c6oj3, c52631Pqd, true);
                                                                A04(AnonymousClass001.A1P(i22, c53514QKzA002.A0A), "nalUnitLengthFieldLength must be same for both hvcC and lhvC atoms");
                                                                if (c53514QKzA002.A04 != -1) {
                                                                    A04(AnonymousClass001.A1P(iA012, c53514QKzA002.A04), "colorSpace must be the same for both views");
                                                                }
                                                                if (c53514QKzA002.A03 != -1) {
                                                                    A04(AnonymousClass001.A1P(i32, c53514QKzA002.A03), "colorRange must be the same for both views");
                                                                }
                                                                if (c53514QKzA002.A05 != -1) {
                                                                    A04(AnonymousClass001.A1P(iA02, c53514QKzA002.A05), "colorTransfer must be the same for both views");
                                                                }
                                                                A04(AnonymousClass001.A1P(iA0A3, c53514QKzA002.A02), "bitdepthLuma must be the same for both views");
                                                                A04(AnonymousClass001.A1P(i33, c53514QKzA002.A01), "bitdepthChroma must be the same for both views");
                                                                if (listBuild == null) {
                                                                    throw C152217Ae.A00("initializationData must be already set from hvcC atom");
                                                                }
                                                                ImmutableList.Builder builder = ImmutableList.builder();
                                                                builder.addAll(listBuild);
                                                                listBuild = C1C4.A02(builder, c53514QKzA002.A0E);
                                                                str4 = c53514QKzA002.A0D;
                                                                str2 = "video/mv-hevc";
                                                            }
                                                        } else if (iA06 == 1986361461) {
                                                            c6oj3.A0X(i34 + 8);
                                                            int i36 = c6oj3.A01;
                                                            boolean z8 = false;
                                                            while (i36 - i34 < iA066) {
                                                                int iA0C5 = AbstractC50865Og0.A0C(c6oj3, i36);
                                                                A04(C18O.A1T(iA0C5), "childAtomSize must be positive");
                                                                if (c6oj3.A06() == 1702454643) {
                                                                    c6oj3.A0X(i36 + 8);
                                                                    int i37 = c6oj3.A01;
                                                                    while (true) {
                                                                        if (i37 - i36 < iA0C5) {
                                                                            int iA0C6 = AbstractC50865Og0.A0C(c6oj3, i37);
                                                                            A04(C18O.A1T(iA0C6), "childAtomSize must be positive");
                                                                            if (c6oj3.A06() == 1937011305) {
                                                                                int iA0B4 = AbstractC50863Ofy.A0B(c6oj3, 4) & 15;
                                                                                boolean zA1P2 = AnonymousClass001.A1P(iA0B4 & 1, 1);
                                                                                boolean zA1P3 = AnonymousClass001.A1P(iA0B4 & 2, 2);
                                                                                boolean z9 = (iA0B4 & 8) == 8;
                                                                                c52518Pol = new C52518Pol();
                                                                                c52518Pol.A01 = zA1P2;
                                                                                c52518Pol.A02 = zA1P3;
                                                                                c52518Pol.A00 = z9;
                                                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                z8 = true;
                                                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                            } else {
                                                                                i37 += iA0C6;
                                                                            }
                                                                        } else {
                                                                            z8 = false;
                                                                        }
                                                                    }
                                                                }
                                                                i36 += iA0C5;
                                                            }
                                                            if (z8) {
                                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                if (c52631Pqd == null || c52631Pqd.A04.size() < 2) {
                                                                    if (i27 == -1) {
                                                                        i27 = 4;
                                                                        if (c52518Pol.A00) {
                                                                            i27 = 5;
                                                                        }
                                                                    }
                                                                } else if (c52518Pol.A01) {
                                                                    boolean z10 = c52518Pol.A02;
                                                                    A04(z10, "both eye views must be marked as available");
                                                                    A04(!c52518Pol.A00, "for MV-HEVC, eye_views_reversed must be set to false");
                                                                }
                                                            }
                                                        } else if (iA06 == 1685480259 || iA06 == 1685485123 || iA06 == 1685485379) {
                                                            byte[] bArrA1Z = AbstractC50866Og1.A1Z(c6oj3, iA066 - 8);
                                                            if (listBuild == null) {
                                                                throw C152217Ae.A00("initializationData must already be set from hvcC or avcC atom");
                                                            }
                                                            ImmutableList.Builder builder2 = ImmutableList.builder();
                                                            builder2.addAll(listBuild);
                                                            builder2.add((Object) bArrA1Z);
                                                            listBuild = builder2.build();
                                                            c6oj3.A0X(i34 + 8);
                                                            QE0 qe0A00 = QE0.A00(c6oj3);
                                                            if (qe0A00 != null) {
                                                                str4 = qe0A00.A00;
                                                                str2 = "video/dolby-vision";
                                                            }
                                                        } else if (iA06 == 1987076931) {
                                                            A04(AnonymousClass001.A1T(str2), null);
                                                            str2 = iA065 == 1987063864 ? "video/x-vnd.on2.vp8" : "video/x-vnd.on2.vp9";
                                                            byte bA09 = (byte) AbstractC50865Og0.A09(c6oj3, i34 + 12);
                                                            byte bA0B = (byte) c6oj3.A0B();
                                                            int iA0B5 = c6oj3.A0B();
                                                            i33 = iA0B5 >> 4;
                                                            byte b = (byte) ((iA0B5 >> 1) & 7);
                                                            if (AbstractC116625dy.A02(EnumC116615dx.A1K) && str2.equals("video/x-vnd.on2.vp9")) {
                                                                listBuild = CodecSpecificDataUtil.A01(bA09, bA0B, (byte) i33, b);
                                                            }
                                                            boolean zA1N = AnonymousClass001.A1N(iA0B5 & 1);
                                                            int iA0B6 = c6oj3.A0B();
                                                            int iA0B7 = c6oj3.A0B();
                                                            iA012 = C133286Oe.A01(iA0B6);
                                                            i32 = zA1N ? 1 : 2;
                                                            iA02 = C133286Oe.A02(iA0B7);
                                                            iA0A3 = i33;
                                                        } else if (iA06 == 1635135811) {
                                                            listBuild = ImmutableList.m411of((Object) AbstractC50866Og1.A1Z(c6oj3, iA066 - 8));
                                                            c6oj3.A0X(i34 + 8);
                                                            int iA013 = -1;
                                                            int i38 = -1;
                                                            int iA022 = -1;
                                                            int i39 = -1;
                                                            int i40 = -1;
                                                            C133336Oj c133336Oj = new C133336Oj(c6oj3.A02);
                                                            c133336Oj.A06(c6oj3.A01 * 8);
                                                            c133336Oj.A08(1);
                                                            int iA036 = c133336Oj.A03(3);
                                                            boolean zA1Z = AbstractC50865Og0.A1Z(c133336Oj, 6);
                                                            boolean zA0C2 = c133336Oj.A0C();
                                                            int i41 = 10;
                                                            if (iA036 != 2) {
                                                                if (iA036 <= 2) {
                                                                    i39 = 10;
                                                                    if (!zA1Z) {
                                                                    }
                                                                    if (!zA1Z) {
                                                                        i41 = 8;
                                                                    }
                                                                    i40 = i41;
                                                                }
                                                                c133336Oj.A07(13);
                                                                c133336Oj.A05();
                                                                iA03 = c133336Oj.A03(4);
                                                                if (iA03 != 1) {
                                                                }
                                                                AbstractC116545dq.A02(strA0V);
                                                                C133286Oe c133286Oe = new C133286Oe(null, iA013, i38, iA022, i39, i40);
                                                                iA0A3 = c133286Oe.A05;
                                                                i33 = c133286Oe.A01;
                                                                iA012 = c133286Oe.A03;
                                                                i32 = c133286Oe.A02;
                                                                iA02 = c133286Oe.A04;
                                                                str2 = "video/av01";
                                                            } else if (zA1Z) {
                                                                i39 = zA0C2 ? 12 : 10;
                                                                if (zA0C2) {
                                                                    i41 = 12;
                                                                }
                                                                i40 = i41;
                                                                c133336Oj.A07(13);
                                                                c133336Oj.A05();
                                                                iA03 = c133336Oj.A03(4);
                                                                if (iA03 != 1) {
                                                                    strA0V = AbstractC10760Rg.A0V("Unsupported obu_type: ", iA03);
                                                                } else if (c133336Oj.A0C()) {
                                                                    strA0V = "Unsupported obu_extension_flag";
                                                                } else {
                                                                    boolean zA0C3 = c133336Oj.A0C();
                                                                    c133336Oj.A05();
                                                                    if (!zA0C3 || c133336Oj.A03(8) <= 127) {
                                                                        int iA037 = c133336Oj.A03(3);
                                                                        c133336Oj.A05();
                                                                        if (c133336Oj.A0C()) {
                                                                            strA0V = "Unsupported reduced_still_picture_header";
                                                                        } else if (c133336Oj.A0C()) {
                                                                            strA0V = "Unsupported timing_info_present_flag";
                                                                        } else if (c133336Oj.A0C()) {
                                                                            strA0V = "Unsupported initial_display_delay_present_flag";
                                                                        } else {
                                                                            int iA038 = c133336Oj.A03(5);
                                                                            boolean z11 = false;
                                                                            for (int i42 = 0; i42 <= iA038; i42++) {
                                                                                if (AbstractC50865Og0.A08(c133336Oj, 12, 5) > 7) {
                                                                                    c133336Oj.A05();
                                                                                }
                                                                            }
                                                                            AbstractC50867Og2.A0r(c133336Oj);
                                                                            AbstractC50866Og1.A1C(c133336Oj, 7);
                                                                            boolean zA1Z2 = AbstractC50865Og0.A1Z(c133336Oj, 7);
                                                                            if (zA1Z2) {
                                                                                c133336Oj.A07(2);
                                                                            }
                                                                            if ((c133336Oj.A0C() || c133336Oj.A03(1) > 0) && !c133336Oj.A0C()) {
                                                                                c133336Oj.A07(1);
                                                                            }
                                                                            if (zA1Z2) {
                                                                                c133336Oj.A07(3);
                                                                            }
                                                                            boolean zA1Z3 = AbstractC50865Og0.A1Z(c133336Oj, 3);
                                                                            if (iA037 != 2) {
                                                                                if (iA037 != 1) {
                                                                                }
                                                                                if (c133336Oj.A0C()) {
                                                                                    int iA039 = c133336Oj.A03(8);
                                                                                    int iA0310 = c133336Oj.A03(8);
                                                                                    int iA0311 = (!z11 && iA039 == 1 && iA0310 == 13 && c133336Oj.A03(8) == 0) ? 1 : c133336Oj.A03(1);
                                                                                    iA013 = C133286Oe.A01(iA039);
                                                                                    i38 = iA0311 != 1 ? 2 : 1;
                                                                                    iA022 = C133286Oe.A02(iA0310);
                                                                                }
                                                                                C133286Oe c133286Oe2 = new C133286Oe(null, iA013, i38, iA022, i39, i40);
                                                                                iA0A3 = c133286Oe2.A05;
                                                                                i33 = c133286Oe2.A01;
                                                                                iA012 = c133286Oe2.A03;
                                                                                i32 = c133286Oe2.A02;
                                                                                iA02 = c133286Oe2.A04;
                                                                                str2 = "video/av01";
                                                                            } else if (zA1Z3) {
                                                                                c133336Oj.A05();
                                                                            }
                                                                            if (c133336Oj.A0C()) {
                                                                                z11 = true;
                                                                            }
                                                                            if (c133336Oj.A0C()) {
                                                                            }
                                                                            C133286Oe c133286Oe22 = new C133286Oe(null, iA013, i38, iA022, i39, i40);
                                                                            iA0A3 = c133286Oe22.A05;
                                                                            i33 = c133286Oe22.A01;
                                                                            iA012 = c133286Oe22.A03;
                                                                            i32 = c133286Oe22.A02;
                                                                            iA02 = c133286Oe22.A04;
                                                                            str2 = "video/av01";
                                                                        }
                                                                    } else {
                                                                        strA0V = "Excessive obu_size";
                                                                    }
                                                                }
                                                                AbstractC116545dq.A02(strA0V);
                                                                C133286Oe c133286Oe222 = new C133286Oe(null, iA013, i38, iA022, i39, i40);
                                                                iA0A3 = c133286Oe222.A05;
                                                                i33 = c133286Oe222.A01;
                                                                iA012 = c133286Oe222.A03;
                                                                i32 = c133286Oe222.A02;
                                                                iA02 = c133286Oe222.A04;
                                                                str2 = "video/av01";
                                                            }
                                                            i39 = 8;
                                                            if (!zA1Z) {
                                                            }
                                                            i40 = i41;
                                                            c133336Oj.A07(13);
                                                            c133336Oj.A05();
                                                            iA03 = c133336Oj.A03(4);
                                                            if (iA03 != 1) {
                                                            }
                                                            AbstractC116545dq.A02(strA0V);
                                                            C133286Oe c133286Oe2222 = new C133286Oe(null, iA013, i38, iA022, i39, i40);
                                                            iA0A3 = c133286Oe2222.A05;
                                                            i33 = c133286Oe2222.A01;
                                                            iA012 = c133286Oe2222.A03;
                                                            i32 = c133286Oe2222.A02;
                                                            iA02 = c133286Oe2222.A04;
                                                            str2 = "video/av01";
                                                        } else if (iA06 == 1668050025) {
                                                            byteBufferA0W = AbstractC50867Og2.A0W(byteBufferA0W);
                                                            byteBufferA0W.position(21);
                                                            byteBufferA0W.putShort(c6oj3.A0T());
                                                            byteBufferA0W.putShort(c6oj3.A0T());
                                                        } else if (iA06 == 1835295606) {
                                                            byteBufferA0W = AbstractC50867Og2.A0W(byteBufferA0W);
                                                            iA0A3 = AbstractC50867Og2.A0A(c6oj3, byteBufferA0W, iA0A3);
                                                        } else if (iA06 == 1681012275) {
                                                            A04(AnonymousClass001.A1T(str2), null);
                                                            str2 = "video/3gpp";
                                                        } else if (iA06 == 1702061171) {
                                                            A04(AnonymousClass001.A1T(str2), null);
                                                            c52575PpiA02 = A02(c6oj3, i34);
                                                            str2 = c52575PpiA02.A02;
                                                            byte[] bArr2 = c52575PpiA02.A03;
                                                            if (bArr2 != null) {
                                                                listBuild = ImmutableList.m411of((Object) bArr2);
                                                            }
                                                        } else if (iA06 == 1651798644) {
                                                            c6oj3.A0X(i34 + 8);
                                                            c6oj3.A0Y(4);
                                                            jA0L4 = c6oj3.A0L();
                                                            jA0L3 = c6oj3.A0L();
                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                            z5 = true;
                                                        } else if (iA06 == 1885434736) {
                                                            fA0A = AbstractC50865Og0.A0A(c6oj3, i34 + 8) / c6oj3.A0E();
                                                            z6 = true;
                                                        } else if (iA06 == 1937126244) {
                                                            int i43 = i34 + 8;
                                                            while (true) {
                                                                if (i43 - i34 < iA066) {
                                                                    int iA0C7 = AbstractC50865Og0.A0C(c6oj3, i43);
                                                                    if (c6oj3.A06() == 1886547818) {
                                                                        bArrCopyOfRange = Arrays.copyOfRange(c6oj3.A02, i43, iA0C7 + i43);
                                                                    } else {
                                                                        i43 += iA0C7;
                                                                    }
                                                                } else {
                                                                    bArrCopyOfRange = null;
                                                                }
                                                            }
                                                        } else if (iA06 == 1936995172) {
                                                            int iA0B8 = c6oj3.A0B();
                                                            c6oj3.A0Y(3);
                                                            if (iA0B8 != 0) {
                                                                i6 = i27;
                                                                i27 = i6;
                                                            } else {
                                                                int iA0B9 = c6oj3.A0B();
                                                                if (iA0B9 != 0) {
                                                                    i6 = 1;
                                                                    if (iA0B9 != 1) {
                                                                        i6 = 2;
                                                                        if (iA0B9 != 2) {
                                                                            i6 = 3;
                                                                            if (iA0B9 != 3) {
                                                                            }
                                                                        }
                                                                    }
                                                                } else {
                                                                    i6 = 0;
                                                                }
                                                                i27 = i6;
                                                            }
                                                        } else if (iA06 == 1634760259) {
                                                            byte[] bArrA1a = AbstractC50866Og1.A1a(c6oj3, iA066, i34);
                                                            listBuild = ImmutableList.m411of((Object) bArrA1a);
                                                            C6OJ c6ojA0P = AbstractC50865Og0.A0P(bArrA1a);
                                                            int iA014 = -1;
                                                            int iA00 = -1;
                                                            int iA023 = -1;
                                                            int iA0312 = -1;
                                                            C133336Oj c133336Oj2 = new C133336Oj(c6ojA0P.A02);
                                                            c133336Oj2.A06(c6ojA0P.A01 * 8);
                                                            c133336Oj2.A08(1);
                                                            int iA0313 = c133336Oj2.A03(8);
                                                            for (int i44 = 0; i44 < iA0313; i44++) {
                                                                c133336Oj2.A08(1);
                                                                int iA0314 = c133336Oj2.A03(8);
                                                                for (int i45 = 0; i45 < iA0314; i45++) {
                                                                    boolean zA1Z4 = AbstractC50865Og0.A1Z(c133336Oj2, 6);
                                                                    c133336Oj2.A05();
                                                                    c133336Oj2.A08(11);
                                                                    c133336Oj2.A07(4);
                                                                    iA0312 = c133336Oj2.A03(4) + 8;
                                                                    c133336Oj2.A08(1);
                                                                    if (zA1Z4) {
                                                                        int iA0315 = c133336Oj2.A03(8);
                                                                        int iA0316 = c133336Oj2.A03(8);
                                                                        c133336Oj2.A08(1);
                                                                        boolean zA0C4 = c133336Oj2.A0C();
                                                                        iA014 = C133286Oe.A01(iA0315);
                                                                        iA00 = AbstractC165627oS.A00(zA0C4 ? 1 : 0);
                                                                        iA023 = C133286Oe.A02(iA0316);
                                                                    }
                                                                }
                                                            }
                                                            C133286Oe c133286Oe3 = new C133286Oe(null, iA014, iA00, iA023, iA0312, iA0312);
                                                            iA0A3 = c133286Oe3.A05;
                                                            i33 = c133286Oe3.A01;
                                                            iA012 = c133286Oe3.A03;
                                                            i32 = c133286Oe3.A02;
                                                            iA02 = c133286Oe3.A04;
                                                            str2 = "video/apv";
                                                        } else if (iA06 == 1668246642 && iA012 == -1 && iA02 == -1) {
                                                            int iA067 = c6oj3.A06();
                                                            if (iA067 == 1852009592 || iA067 == 1852009571) {
                                                                int iA0G5 = c6oj3.A0G();
                                                                int iA0G6 = c6oj3.A0G();
                                                                c6oj3.A0Y(2);
                                                                if (iA066 == 19) {
                                                                    boolean z12 = (c6oj3.A0B() & 128) != 0;
                                                                    iA012 = C133286Oe.A01(iA0G5);
                                                                    i32 = z12 ? 1 : 2;
                                                                    iA02 = C133286Oe.A02(iA0G6);
                                                                }
                                                            } else {
                                                                AbstractC116545dq.A04("BoxParsers", AbstractC10760Rg.A0Z("Unsupported color type: ", QMJ.A00(iA067)));
                                                            }
                                                        }
                                                        i26 += iA066;
                                                    } else if (c6oj3.A01 - i25 == iA064) {
                                                        if (str2 == null) {
                                                            C133136No c133136NoA0K = AbstractC50866Og1.A0K(str2, iA0B);
                                                            c133136NoA0K.A0U = str4;
                                                            c133136NoA0K.A0O = iA0A4;
                                                            c133136NoA0K.A0B = iA0G4;
                                                            c133136NoA0K.A08 = i30;
                                                            c133136NoA0K.A07 = i31;
                                                            c133136NoA0K.A01 = fA0A;
                                                            c133136NoA0K.A0I = i2;
                                                            c133136NoA0K.A0d = bArrCopyOfRange;
                                                            c133136NoA0K.A0L = i27;
                                                            c133136NoA0K.A0a = listBuild;
                                                            c133136NoA0K.A0D = i28;
                                                            c133136NoA0K.A0E = i29;
                                                            c133136NoA0K.A00(drmInitDataA00);
                                                            c133136NoA0K.A0Y = str;
                                                            C51123OkT c51123OkT = new C51123OkT();
                                                            c51123OkT.A02 = iA012;
                                                            c51123OkT.A01 = i32;
                                                            c51123OkT.A03 = iA02;
                                                            c51123OkT.A05 = byteBufferA0W != null ? byteBufferA0W.array() : null;
                                                            c51123OkT.A04 = iA0A3;
                                                            c51123OkT.A00 = i33;
                                                            c133136NoA0K.A0Q = c51123OkT.A00();
                                                            if (z5) {
                                                                c133136NoA0K.A03 = C1TD.A01(jA0L3);
                                                                j3 = jA0L4;
                                                            } else {
                                                                if (c52575PpiA02 != null) {
                                                                    c133136NoA0K.A03 = C1TD.A01(c52575PpiA02.A00);
                                                                    j3 = c52575PpiA02.A01;
                                                                }
                                                                c132756McA0O = AbstractC50863Ofy.A0O(c133136NoA0K);
                                                            }
                                                            c133136NoA0K.A0G = C1TD.A01(j3);
                                                            c132756McA0O = AbstractC50863Ofy.A0O(c133136NoA0K);
                                                        }
                                                    }
                                                    z2 = false;
                                                    A04(z2, "childAtomSize must be positive");
                                                    iA06 = c6oj3.A06();
                                                    if (iA06 != 1635148611) {
                                                    }
                                                    i26 += iA066;
                                                }
                                                if (str2 == null) {
                                                }
                                            } else if (iA065 == 1836069985 || iA065 == 1701733217 || iA065 == 1633889587 || iA065 == 1700998451 || iA065 == 1633889588 || iA065 == 1835823201 || iA065 == 1685353315 || iA065 == 1685353317 || iA065 == 1685353320 || iA065 == 1685353324 || iA065 == 1685353336 || iA065 == 1935764850 || iA065 == 1935767394 || iA065 == 1819304813 || iA065 == 1936684916 || iA065 == 1953984371 || iA065 == 778924082 || iA065 == 778924083 || iA065 == 1835557169 || iA065 == 1835560241 || iA065 == 1634492771 || iA065 == 1634492791 || iA065 == 1970037111 || iA065 == 1332770163 || iA065 == 1716281667 || iA065 == 1767992678 || iA065 == 1768973165 || iA065 == 1718641517) {
                                                DrmInitData drmInitDataA002 = drmInitData;
                                                c6oj3.A0X(i25 + 8 + 8);
                                                if (z) {
                                                    iA0G = c6oj3.A0G();
                                                    c6oj3.A0Y(6);
                                                } else {
                                                    c6oj3.A0Y(8);
                                                    iA0G = 0;
                                                }
                                                if (iA0G == 0 || iA0G == 1) {
                                                    iA0G2 = c6oj3.A0G();
                                                    c6oj3.A0Y(6);
                                                    iA0C = c6oj3.A0C();
                                                    iA0C2 = AbstractC50865Og0.A0C(c6oj3, c6oj3.A01 - 4);
                                                    if (iA0G == 1) {
                                                        c6oj3.A0Y(16);
                                                    }
                                                    i7 = -1;
                                                } else if (iA0G == 2) {
                                                    c6oj3.A0Y(16);
                                                    iA0C = (int) Math.round(Double.longBitsToDouble(c6oj3.A0K()));
                                                    iA0G2 = c6oj3.A0E();
                                                    c6oj3.A0Y(4);
                                                    int iA0E2 = c6oj3.A0E();
                                                    int iA0E3 = c6oj3.A0E();
                                                    boolean zA1N2 = AnonymousClass001.A1N(iA0E3 & 1);
                                                    boolean zA1N3 = AnonymousClass001.A1N(iA0E3 & 2);
                                                    if (zA1N2) {
                                                        i7 = 4;
                                                        if (iA0E2 != 32) {
                                                        }
                                                        c6oj3.A0Y(8);
                                                        iA0C2 = 0;
                                                    } else {
                                                        if (iA0E2 == 8) {
                                                            i7 = 3;
                                                        } else if (iA0E2 == 16) {
                                                            i7 = 2;
                                                            if (zA1N3) {
                                                                i7 = 268435456;
                                                            }
                                                        } else if (iA0E2 == 24) {
                                                            i7 = 21;
                                                            if (zA1N3) {
                                                                i7 = 1342177280;
                                                            }
                                                        } else if (iA0E2 == 32) {
                                                            i7 = 22;
                                                            if (zA1N3) {
                                                                i7 = 1610612736;
                                                            }
                                                        } else {
                                                            i7 = -1;
                                                        }
                                                        c6oj3.A0Y(8);
                                                        iA0C2 = 0;
                                                    }
                                                } else {
                                                    continue;
                                                }
                                                if (iA065 == 1767992678) {
                                                    iA0G2 = -1;
                                                    iA0C = -1;
                                                } else if (iA065 == 1935764850) {
                                                    iA0G2 = 1;
                                                    iA0C = 8000;
                                                } else if (iA065 == 1935767394) {
                                                    iA0G2 = 1;
                                                    iA0C = 16000;
                                                }
                                                int i46 = c6oj3.A01;
                                                if (iA065 == 1701733217) {
                                                    Pair pairA002 = A00(c6oj3, i25, iA064);
                                                    if (pairA002 != null) {
                                                        iA065 = AbstractC50864Ofz.A07(pairA002);
                                                        drmInitDataA002 = drmInitData == null ? null : drmInitData.A00(((C133256Oa) pairA002.second).A02);
                                                        c133256OaArr[i24] = pairA002.second;
                                                    }
                                                    c6oj3.A0X(i46);
                                                }
                                                if (iA065 == 1633889587) {
                                                    str3 = "audio/ac3";
                                                } else if (iA065 == 1700998451) {
                                                    str3 = "audio/eac3";
                                                } else if (iA065 == 1633889588) {
                                                    str3 = "audio/ac4";
                                                } else if (iA065 == 1685353315) {
                                                    str3 = "audio/vnd.dts";
                                                } else if (iA065 == 1685353320 || iA065 == 1685353324) {
                                                    str3 = "audio/vnd.dts.hd";
                                                } else if (iA065 == 1685353317) {
                                                    str3 = "audio/vnd.dts.hd;profile=lbr";
                                                } else if (iA065 == 1685353336) {
                                                    str3 = "audio/vnd.dts.uhd;profile=p2";
                                                } else if (iA065 == 1935764850) {
                                                    str3 = "audio/3gpp";
                                                } else if (iA065 == 1935767394) {
                                                    str3 = "audio/amr-wb";
                                                } else if (iA065 == 1936684916) {
                                                    str3 = "audio/raw";
                                                    i7 = 2;
                                                } else if (iA065 == 1953984371) {
                                                    str3 = "audio/raw";
                                                    i7 = 268435456;
                                                } else if (iA065 == 1819304813) {
                                                    str3 = "audio/raw";
                                                    if (i7 == -1) {
                                                    }
                                                } else {
                                                    str3 = (iA065 == 778924082 || iA065 == 778924083) ? "audio/mpeg" : iA065 == 1835557169 ? "audio/mha1" : iA065 == 1835560241 ? "audio/mhm1" : iA065 == 1634492771 ? "audio/alac" : iA065 == 1634492791 ? "audio/g711-alaw" : iA065 == 1970037111 ? "audio/g711-mlaw" : iA065 == 1332770163 ? "audio/opus" : iA065 == 1716281667 ? "audio/flac" : iA065 == 1835823201 ? "audio/true-hd" : iA065 == 1767992678 ? "audio/iamf" : null;
                                                }
                                                String str5 = null;
                                                List listM411of = null;
                                                C52575Ppi c52575PpiA022 = null;
                                                boolean z13 = false;
                                                while (i46 - i25 < iA064) {
                                                    int iA0C8 = AbstractC50865Og0.A0C(c6oj3, i46);
                                                    A04(C18O.A1T(iA0C8), "childAtomSize must be positive");
                                                    int iA068 = c6oj3.A06();
                                                    if (iA068 == 1835557187) {
                                                        c6oj3.A0X(i46 + 8);
                                                        int iA0B10 = AbstractC50863Ofy.A0B(c6oj3, 1);
                                                        c6oj3.A0Y(1);
                                                        if (AbstractC57752iI.A00(str3, "audio/mhm1")) {
                                                            i12 = 0;
                                                            str5 = String.format("mhm1.%02X", Integer.valueOf(iA0B10));
                                                        } else {
                                                            i12 = 0;
                                                            str5 = String.format("mha1.%02X", AnonymousClass001.A1Z(iA0B10));
                                                        }
                                                        int iA0G7 = c6oj3.A0G();
                                                        byte[] bArr3 = new byte[iA0G7];
                                                        c6oj3.A0a(bArr3, i12, iA0G7);
                                                        listM411of = listM411of == null ? ImmutableList.m411of((Object) bArr3) : ImmutableList.m412of((Object) bArr3, listM411of.get(i12));
                                                    } else if (iA068 == 1835557200) {
                                                        int iA09 = AbstractC50865Og0.A09(c6oj3, i46 + 8);
                                                        if (iA09 > 0) {
                                                            byte[] bArr4 = new byte[iA09];
                                                            c6oj3.A0a(bArr4, 0, iA09);
                                                            listM411of = listM411of == null ? ImmutableList.m411of((Object) bArr4) : ImmutableList.m412of(listM411of.get(0), (Object) bArr4);
                                                        }
                                                    } else {
                                                        if (iA068 == 1702061171) {
                                                            i8 = i46;
                                                        } else if (z && iA068 == 2002876005) {
                                                            i8 = c6oj3.A01;
                                                            A04(C18O.A1U(i8, i46), null);
                                                            while (i8 - i46 < iA0C8) {
                                                                int iA0C9 = AbstractC50865Og0.A0C(c6oj3, i8);
                                                                A04(C18O.A1T(iA0C9), "childAtomSize must be positive");
                                                                if (c6oj3.A06() != 1702061171) {
                                                                    i8 += iA0C9;
                                                                }
                                                            }
                                                        } else if (iA068 == 1651798644) {
                                                            c6oj3.A0X(i46 + 8);
                                                            c6oj3.A0Y(4);
                                                            jA0L2 = c6oj3.A0L();
                                                            jA0L = c6oj3.A0L();
                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                            z13 = true;
                                                        } else if (iA068 == 1684103987) {
                                                            c6oj3.A0X(i46 + 8);
                                                            String string = Integer.toString(iA0B);
                                                            C133336Oj c133336OjA0L = AbstractC50866Og1.A0L(c6oj3);
                                                            int i47 = QDG.A03[c133336OjA0L.A03(2)];
                                                            c133336OjA0L.A07(8);
                                                            int i48 = QDG.A02[c133336OjA0L.A03(3)];
                                                            if (c133336OjA0L.A03(1) != 0) {
                                                                i48++;
                                                            }
                                                            int i49 = QDG.A00[c133336OjA0L.A03(5)] * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                                                            C133136No c133136NoA0O = AbstractC50867Og2.A0O(c133336OjA0L, c6oj3, string);
                                                            c133136NoA0O.A02("audio/ac3");
                                                            AbstractC50866Og1.A1A(drmInitDataA002, c133136NoA0O, str, i48, i47);
                                                            c133136NoA0O.A03 = i49;
                                                            c133136NoA0O.A0G = i49;
                                                            c132756McA0O = AbstractC50863Ofy.A0O(c133136NoA0O);
                                                        } else if (iA068 == 1684366131) {
                                                            c6oj3.A0X(i46 + 8);
                                                            String string2 = Integer.toString(iA0B);
                                                            C133336Oj c133336OjA0L2 = AbstractC50866Og1.A0L(c6oj3);
                                                            int iA0317 = c133336OjA0L2.A03(13) * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                                                            int i50 = QDG.A03[AbstractC50865Og0.A08(c133336OjA0L2, 3, 2)];
                                                            c133336OjA0L2.A07(10);
                                                            int i51 = QDG.A02[c133336OjA0L2.A03(3)];
                                                            if (c133336OjA0L2.A03(1) != 0) {
                                                                i51++;
                                                            }
                                                            int iA08 = AbstractC50865Og0.A08(c133336OjA0L2, 3, 4);
                                                            c133336OjA0L2.A07(1);
                                                            if (iA08 > 0) {
                                                                if (AbstractC50865Og0.A08(c133336OjA0L2, 6, 1) != 0) {
                                                                    i51 += 2;
                                                                }
                                                                c133336OjA0L2.A07(1);
                                                            }
                                                            String str6 = (c133336OjA0L2.A01() <= 7 || AbstractC50865Og0.A08(c133336OjA0L2, 7, 1) == 0) ? "audio/eac3" : "audio/eac3-joc";
                                                            C133136No c133136NoA0O2 = AbstractC50867Og2.A0O(c133336OjA0L2, c6oj3, string2);
                                                            c133136NoA0O2.A02(str6);
                                                            AbstractC50866Og1.A1A(drmInitDataA002, c133136NoA0O2, str, i51, i50);
                                                            c133136NoA0O2.A0G = iA0317;
                                                            c132756McA0O = AbstractC50863Ofy.A0O(c133136NoA0O2);
                                                        } else if (iA068 == 1684103988) {
                                                            c6oj3.A0X(i46 + 8);
                                                            String string3 = Integer.toString(iA0B);
                                                            C133336Oj c133336OjA0L3 = AbstractC50866Og1.A0L(c6oj3);
                                                            int iA015 = c133336OjA0L3.A01();
                                                            int iA0318 = c133336OjA0L3.A03(3);
                                                            if (iA0318 <= 1) {
                                                                int iA0319 = c133336OjA0L3.A03(7);
                                                                int i52 = c133336OjA0L3.A0C() ? 48000 : 44100;
                                                                c133336OjA0L3.A07(4);
                                                                int iA0320 = c133336OjA0L3.A03(9);
                                                                if (iA0319 > 1) {
                                                                    if (iA0318 == 0) {
                                                                        strA0V2 = AbstractC10760Rg.A0V("Invalid AC-4 DSI version: ", 0);
                                                                    } else if (c133336OjA0L3.A0C() && AbstractC50865Og0.A1Z(c133336OjA0L3, 16)) {
                                                                        c133336OjA0L3.A07(128);
                                                                    }
                                                                }
                                                                if (iA0318 == 1) {
                                                                    if (c133336OjA0L3.A01() < 66) {
                                                                        strA0V2 = "Invalid AC-4 DSI bitrate.";
                                                                    } else {
                                                                        c133336OjA0L3.A07(66);
                                                                        c133336OjA0L3.A04();
                                                                    }
                                                                }
                                                                QKS qks = new QKS();
                                                                for (int i53 = 0; i53 < iA0320; i53++) {
                                                                    if (iA0318 == 0) {
                                                                        zA0C = c133336OjA0L3.A0C();
                                                                        iA032 = c133336OjA0L3.A03(5);
                                                                        iA033 = c133336OjA0L3.A03(5);
                                                                        iA01 = 0;
                                                                        iA034 = 0;
                                                                        zA1P = false;
                                                                    } else {
                                                                        iA033 = c133336OjA0L3.A03(8);
                                                                        iA034 = c133336OjA0L3.A03(8);
                                                                        if (iA034 == 255) {
                                                                            iA034 += c133336OjA0L3.A03(16);
                                                                        }
                                                                        if (iA033 > 2) {
                                                                            c133336OjA0L3.A07(iA034 * 8);
                                                                        } else {
                                                                            iA01 = (iA015 - c133336OjA0L3.A01()) / 8;
                                                                            iA032 = c133336OjA0L3.A03(5);
                                                                            zA1P = AnonymousClass001.A1P(iA032, 31);
                                                                            zA0C = false;
                                                                        }
                                                                    }
                                                                    qks.A04 = iA033;
                                                                    if (zA0C || zA1P || iA032 != 6) {
                                                                        int i54 = 3;
                                                                        qks.A01 = c133336OjA0L3.A03(3);
                                                                        AbstractC50866Og1.A1C(c133336OjA0L3, 5);
                                                                        c133336OjA0L3.A07(2);
                                                                        if (iA0318 == 1 && (iA033 == 1 || iA033 == 2)) {
                                                                            c133336OjA0L3.A07(2);
                                                                        }
                                                                        c133336OjA0L3.A07(5);
                                                                        c133336OjA0L3.A07(10);
                                                                        if (iA0318 == 1) {
                                                                            if (iA033 > 0) {
                                                                                qks.A06 = c133336OjA0L3.A0C();
                                                                            }
                                                                            if (qks.A06) {
                                                                                if ((iA033 == 1 || iA033 == 2) && (iA035 = c133336OjA0L3.A03(5)) >= 0 && iA035 <= 15) {
                                                                                    qks.A00 = iA035;
                                                                                    if (iA035 >= 11 && iA035 <= 14) {
                                                                                        qks.A05 = c133336OjA0L3.A0C();
                                                                                        qks.A03 = c133336OjA0L3.A03(2);
                                                                                    }
                                                                                }
                                                                                c133336OjA0L3.A07(24);
                                                                            }
                                                                            if (iA033 == 1 || iA033 == 2) {
                                                                                if (c133336OjA0L3.A0C()) {
                                                                                    AbstractC50866Og1.A1C(c133336OjA0L3, 2);
                                                                                }
                                                                                if (c133336OjA0L3.A0C()) {
                                                                                    c133336OjA0L3.A05();
                                                                                    int iA0321 = c133336OjA0L3.A03(8);
                                                                                    for (int i55 = 0; i55 < iA0321; i55++) {
                                                                                        c133336OjA0L3.A07(8);
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        if (zA0C || zA1P) {
                                                                            if (iA033 != 0) {
                                                                                AbstractC54025QmU.A03(c133336OjA0L3, qks);
                                                                            } else {
                                                                                AbstractC54025QmU.A02(c133336OjA0L3, qks);
                                                                            }
                                                                            c133336OjA0L3.A05();
                                                                            if (c133336OjA0L3.A0C()) {
                                                                            }
                                                                            if (iA033 > 0) {
                                                                                if (c133336OjA0L3.A0C()) {
                                                                                    if (c133336OjA0L3.A01() < 66) {
                                                                                        strA0V2 = "Can't parse bitrate DSI.";
                                                                                    } else {
                                                                                        c133336OjA0L3.A07(66);
                                                                                    }
                                                                                }
                                                                                if (c133336OjA0L3.A0C()) {
                                                                                    c133336OjA0L3.A04();
                                                                                    c133336OjA0L3.A08(c133336OjA0L3.A03(16));
                                                                                    int iA0322 = c133336OjA0L3.A03(5);
                                                                                    for (int i56 = 0; i56 < iA0322; i56++) {
                                                                                        c133336OjA0L3.A07(3);
                                                                                        c133336OjA0L3.A07(8);
                                                                                    }
                                                                                }
                                                                            }
                                                                            c133336OjA0L3.A04();
                                                                            if (iA0318 == 1) {
                                                                                int iA016 = ((iA015 - c133336OjA0L3.A01()) / 8) - iA01;
                                                                                if (iA034 >= iA016) {
                                                                                    c133336OjA0L3.A08(iA034 - iA016);
                                                                                } else {
                                                                                    strA0V2 = "pres_bytes is smaller than presentation bytes read.";
                                                                                }
                                                                            }
                                                                            if (qks.A06 || qks.A00 != -1) {
                                                                                if (qks.A06) {
                                                                                    int i57 = qks.A02;
                                                                                    if (i57 > 0) {
                                                                                        i10 = i57 + 1;
                                                                                        if (qks.A01 == 4 && i10 == 17) {
                                                                                            i10 = 21;
                                                                                        }
                                                                                    } else {
                                                                                        int i58 = qks.A01;
                                                                                        if (i58 == 0) {
                                                                                            i10 = 2;
                                                                                            String str7 = String.format(Locale.US, "ac-4.%02d.%02d.%02d", AbstractC44815L6u.A1Z(Integer.valueOf(iA0319), qks.A04, qks.A01));
                                                                                            C133136No c133136NoA0M = AbstractC50863Ofy.A0M();
                                                                                            c133136NoA0M.A0W = string3;
                                                                                            c133136NoA0M.A02("audio/ac4");
                                                                                            AbstractC50866Og1.A1A(drmInitDataA002, c133136NoA0M, str, i10, i52);
                                                                                            c133136NoA0M.A0U = str7;
                                                                                            c132756McA0O = AbstractC50863Ofy.A0O(c133136NoA0M);
                                                                                        } else {
                                                                                            if (i58 == 1) {
                                                                                                i10 = 6;
                                                                                            } else if (i58 == 2) {
                                                                                                i10 = 8;
                                                                                            } else if (i58 == 3) {
                                                                                                i10 = 10;
                                                                                            } else if (i58 != 4) {
                                                                                                AbstractC116545dq.A04("Ac4Util", AbstractC10760Rg.A0i("AC-4 level ", " has not been defined.", i58));
                                                                                                i10 = 2;
                                                                                            } else {
                                                                                                i10 = 12;
                                                                                            }
                                                                                            String str72 = String.format(Locale.US, "ac-4.%02d.%02d.%02d", AbstractC44815L6u.A1Z(Integer.valueOf(iA0319), qks.A04, qks.A01));
                                                                                            C133136No c133136NoA0M2 = AbstractC50863Ofy.A0M();
                                                                                            c133136NoA0M2.A0W = string3;
                                                                                            c133136NoA0M2.A02("audio/ac4");
                                                                                            AbstractC50866Og1.A1A(drmInitDataA002, c133136NoA0M2, str, i10, i52);
                                                                                            c133136NoA0M2.A0U = str72;
                                                                                            c132756McA0O = AbstractC50863Ofy.A0O(c133136NoA0M2);
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    int i59 = qks.A00;
                                                                                    boolean z14 = qks.A05;
                                                                                    int i60 = qks.A03;
                                                                                    switch (i59) {
                                                                                        case 0:
                                                                                            i10 = 1;
                                                                                            break;
                                                                                        case 1:
                                                                                            i10 = 2;
                                                                                            break;
                                                                                        case 2:
                                                                                            i10 = 3;
                                                                                            break;
                                                                                        case 3:
                                                                                            i10 = 5;
                                                                                            break;
                                                                                        case 4:
                                                                                            i10 = 6;
                                                                                            break;
                                                                                        case 5:
                                                                                        case 7:
                                                                                        case 9:
                                                                                            i10 = 7;
                                                                                            break;
                                                                                        case 6:
                                                                                        case 8:
                                                                                        case 10:
                                                                                            i10 = 8;
                                                                                            break;
                                                                                        case 11:
                                                                                            i10 = 11;
                                                                                            break;
                                                                                        case 12:
                                                                                            i10 = 12;
                                                                                            break;
                                                                                        case 13:
                                                                                            i10 = 13;
                                                                                            break;
                                                                                        case 14:
                                                                                            i10 = 14;
                                                                                            break;
                                                                                        case 15:
                                                                                            i10 = 24;
                                                                                            break;
                                                                                        default:
                                                                                            i10 = -1;
                                                                                            break;
                                                                                    }
                                                                                    if (i59 == 11 || i59 == 12 || i59 == 13 || i59 == 14) {
                                                                                        if (!z14) {
                                                                                            i10 -= 2;
                                                                                        }
                                                                                        if (i60 == 0) {
                                                                                            i10 -= 4;
                                                                                        } else if (i60 == 1) {
                                                                                            i10 -= 2;
                                                                                        }
                                                                                    }
                                                                                }
                                                                                if (i10 <= 0) {
                                                                                    strA0V2 = "Cannot determine channel count of presentation.";
                                                                                }
                                                                                String str722 = String.format(Locale.US, "ac-4.%02d.%02d.%02d", AbstractC44815L6u.A1Z(Integer.valueOf(iA0319), qks.A04, qks.A01));
                                                                                C133136No c133136NoA0M22 = AbstractC50863Ofy.A0M();
                                                                                c133136NoA0M22.A0W = string3;
                                                                                c133136NoA0M22.A02("audio/ac4");
                                                                                AbstractC50866Og1.A1A(drmInitDataA002, c133136NoA0M22, str, i10, i52);
                                                                                c133136NoA0M22.A0U = str722;
                                                                                c132756McA0O = AbstractC50863Ofy.A0O(c133136NoA0M22);
                                                                            } else {
                                                                                strA0V2 = AbstractC10760Rg.A0V("Can't determine channel mode of presentation ", i53);
                                                                            }
                                                                        } else {
                                                                            c133336OjA0L3.A05();
                                                                            if (iA032 == 0 || iA032 == 1 || iA032 == 2) {
                                                                                i11 = 0;
                                                                                if (iA033 == 0) {
                                                                                    i54 = 2;
                                                                                    do {
                                                                                        AbstractC54025QmU.A02(c133336OjA0L3, qks);
                                                                                        i11++;
                                                                                    } while (i11 < i54);
                                                                                    c133336OjA0L3.A05();
                                                                                    if (c133336OjA0L3.A0C()) {
                                                                                    }
                                                                                    if (iA033 > 0) {
                                                                                    }
                                                                                    c133336OjA0L3.A04();
                                                                                    if (iA0318 == 1) {
                                                                                    }
                                                                                    if (qks.A06) {
                                                                                    }
                                                                                    if (qks.A06) {
                                                                                    }
                                                                                    if (i10 <= 0) {
                                                                                    }
                                                                                    String str7222 = String.format(Locale.US, "ac-4.%02d.%02d.%02d", AbstractC44815L6u.A1Z(Integer.valueOf(iA0319), qks.A04, qks.A01));
                                                                                    C133136No c133136NoA0M222 = AbstractC50863Ofy.A0M();
                                                                                    c133136NoA0M222.A0W = string3;
                                                                                    c133136NoA0M222.A02("audio/ac4");
                                                                                    AbstractC50866Og1.A1A(drmInitDataA002, c133136NoA0M222, str, i10, i52);
                                                                                    c133136NoA0M222.A0U = str7222;
                                                                                    c132756McA0O = AbstractC50863Ofy.A0O(c133136NoA0M222);
                                                                                } else {
                                                                                    do {
                                                                                        AbstractC54025QmU.A03(c133336OjA0L3, qks);
                                                                                        i11++;
                                                                                    } while (i11 < 2);
                                                                                    c133336OjA0L3.A05();
                                                                                    if (c133336OjA0L3.A0C()) {
                                                                                    }
                                                                                    if (iA033 > 0) {
                                                                                    }
                                                                                    c133336OjA0L3.A04();
                                                                                    if (iA0318 == 1) {
                                                                                    }
                                                                                    if (qks.A06) {
                                                                                    }
                                                                                    if (qks.A06) {
                                                                                    }
                                                                                    if (i10 <= 0) {
                                                                                    }
                                                                                    String str72222 = String.format(Locale.US, "ac-4.%02d.%02d.%02d", AbstractC44815L6u.A1Z(Integer.valueOf(iA0319), qks.A04, qks.A01));
                                                                                    C133136No c133136NoA0M2222 = AbstractC50863Ofy.A0M();
                                                                                    c133136NoA0M2222.A0W = string3;
                                                                                    c133136NoA0M2222.A02("audio/ac4");
                                                                                    AbstractC50866Og1.A1A(drmInitDataA002, c133136NoA0M2222, str, i10, i52);
                                                                                    c133136NoA0M2222.A0U = str72222;
                                                                                    c132756McA0O = AbstractC50863Ofy.A0O(c133136NoA0M2222);
                                                                                }
                                                                            } else {
                                                                                if (iA032 == 3 || iA032 == 4) {
                                                                                    i11 = 0;
                                                                                    if (iA033 == 0) {
                                                                                        do {
                                                                                            AbstractC54025QmU.A02(c133336OjA0L3, qks);
                                                                                            i11++;
                                                                                        } while (i11 < i54);
                                                                                    } else {
                                                                                        do {
                                                                                            AbstractC54025QmU.A03(c133336OjA0L3, qks);
                                                                                            i11++;
                                                                                        } while (i11 < 3);
                                                                                    }
                                                                                } else if (iA032 != 5) {
                                                                                    int iA0323 = c133336OjA0L3.A03(7);
                                                                                    for (int i61 = 0; i61 < iA0323; i61++) {
                                                                                        c133336OjA0L3.A07(8);
                                                                                    }
                                                                                } else if (iA033 != 0) {
                                                                                    int iA0324 = c133336OjA0L3.A03(3);
                                                                                    for (int i62 = 0; i62 < iA0324 + 2; i62++) {
                                                                                        AbstractC54025QmU.A03(c133336OjA0L3, qks);
                                                                                    }
                                                                                }
                                                                                c133336OjA0L3.A05();
                                                                                if (c133336OjA0L3.A0C()) {
                                                                                }
                                                                                if (iA033 > 0) {
                                                                                }
                                                                                c133336OjA0L3.A04();
                                                                                if (iA0318 == 1) {
                                                                                }
                                                                                if (qks.A06) {
                                                                                }
                                                                                if (qks.A06) {
                                                                                }
                                                                                if (i10 <= 0) {
                                                                                }
                                                                                String str722222 = String.format(Locale.US, "ac-4.%02d.%02d.%02d", AbstractC44815L6u.A1Z(Integer.valueOf(iA0319), qks.A04, qks.A01));
                                                                                C133136No c133136NoA0M22222 = AbstractC50863Ofy.A0M();
                                                                                c133136NoA0M22222.A0W = string3;
                                                                                c133136NoA0M22222.A02("audio/ac4");
                                                                                AbstractC50866Og1.A1A(drmInitDataA002, c133136NoA0M22222, str, i10, i52);
                                                                                c133136NoA0M22222.A0U = str722222;
                                                                                c132756McA0O = AbstractC50863Ofy.A0O(c133136NoA0M22222);
                                                                            }
                                                                        }
                                                                    }
                                                                    int iA0325 = c133336OjA0L3.A03(7);
                                                                    for (int i63 = 0; i63 < iA0325; i63++) {
                                                                        c133336OjA0L3.A07(15);
                                                                    }
                                                                    if (iA033 > 0) {
                                                                    }
                                                                    c133336OjA0L3.A04();
                                                                    if (iA0318 == 1) {
                                                                    }
                                                                    if (qks.A06) {
                                                                    }
                                                                    if (qks.A06) {
                                                                    }
                                                                    if (i10 <= 0) {
                                                                    }
                                                                    String str7222222 = String.format(Locale.US, "ac-4.%02d.%02d.%02d", AbstractC44815L6u.A1Z(Integer.valueOf(iA0319), qks.A04, qks.A01));
                                                                    C133136No c133136NoA0M222222 = AbstractC50863Ofy.A0M();
                                                                    c133136NoA0M222222.A0W = string3;
                                                                    c133136NoA0M222222.A02("audio/ac4");
                                                                    AbstractC50866Og1.A1A(drmInitDataA002, c133136NoA0M222222, str, i10, i52);
                                                                    c133136NoA0M222222.A0U = str7222222;
                                                                    c132756McA0O = AbstractC50863Ofy.A0O(c133136NoA0M222222);
                                                                }
                                                                if (qks.A06) {
                                                                }
                                                                if (i10 <= 0) {
                                                                }
                                                                String str72222222 = String.format(Locale.US, "ac-4.%02d.%02d.%02d", AbstractC44815L6u.A1Z(Integer.valueOf(iA0319), qks.A04, qks.A01));
                                                                C133136No c133136NoA0M2222222 = AbstractC50863Ofy.A0M();
                                                                c133136NoA0M2222222.A0W = string3;
                                                                c133136NoA0M2222222.A02("audio/ac4");
                                                                AbstractC50866Og1.A1A(drmInitDataA002, c133136NoA0M2222222, str, i10, i52);
                                                                c133136NoA0M2222222.A0U = str72222222;
                                                                c132756McA0O = AbstractC50863Ofy.A0O(c133136NoA0M2222222);
                                                            } else {
                                                                strA0V2 = AbstractC10760Rg.A0V("Unsupported AC-4 DSI version: ", iA0318);
                                                            }
                                                        } else if (iA068 == 1684892784) {
                                                            if (iA0C2 <= 0) {
                                                                throw AbstractC50864Ofz.A0Y(AbstractC10760Rg.A0V("Invalid sample rate for Dolby TrueHD MLP stream: ", iA0C2), null);
                                                            }
                                                            iA0C = iA0C2;
                                                            iA0G2 = 2;
                                                        } else if (iA068 == 1684305011 || iA068 == 1969517683) {
                                                            C133136No c133136NoA0K2 = AbstractC50866Og1.A0K(str3, iA0B);
                                                            AbstractC50866Og1.A1A(drmInitDataA002, c133136NoA0K2, str, iA0G2, iA0C);
                                                            c132756McA0O = AbstractC50863Ofy.A0O(c133136NoA0K2);
                                                        } else if (iA068 == 1682927731) {
                                                            int i64 = iA0C8 - 8;
                                                            byte[] bArr5 = A00;
                                                            int length2 = bArr5.length;
                                                            byte[] bArrCopyOf = Arrays.copyOf(bArr5, length2 + i64);
                                                            c6oj3.A0X(i46 + 8);
                                                            c6oj3.A0a(bArrCopyOf, length2, i64);
                                                            listM411of = QSa.A01(bArrCopyOf);
                                                        } else if (iA068 == 1684425825) {
                                                            int i65 = iA0C8 - 12;
                                                            byte[] bArrA1B = AbstractC50867Og2.A1B(c6oj3, i65, i46);
                                                            c6oj3.A0a(bArrA1B, 4, i65);
                                                            listM411of = ImmutableList.m411of((Object) bArrA1B);
                                                        } else if (iA068 == 1634492771) {
                                                            byte[] bArrA1a2 = AbstractC50866Og1.A1a(c6oj3, iA0C8, i46);
                                                            C6OJ c6ojA0P2 = AbstractC50865Og0.A0P(bArrA1a2);
                                                            Pair pairCreate = Pair.create(Integer.valueOf(AbstractC50865Og0.A0A(c6ojA0P2, 20)), Integer.valueOf(AbstractC50865Og0.A09(c6ojA0P2, 9)));
                                                            iA0C = AbstractC50864Ofz.A07(pairCreate);
                                                            iA0G2 = AbstractC50864Ofz.A06(pairCreate);
                                                            listM411of = ImmutableList.m411of((Object) bArrA1a2);
                                                        } else if (iA068 == 1767990114) {
                                                            c6oj3.A0X(i46 + 8 + 1);
                                                            byte[] bArrA1Z2 = AbstractC50866Og1.A1Z(c6oj3, c6oj3.A0F());
                                                            C6OJ c6ojA0P3 = AbstractC50865Og0.A0P(bArrA1Z2);
                                                            while ((c6ojA0P3.A0B() & 128) != 0) {
                                                            }
                                                            int iA0B11 = AbstractC50863Ofy.A0B(c6ojA0P3, 4);
                                                            int iA0B12 = c6ojA0P3.A0B();
                                                            c6ojA0P3.A0Y(1);
                                                            while ((c6ojA0P3.A0B() & 128) != 0) {
                                                            }
                                                            while ((c6ojA0P3.A0B() & 128) != 0) {
                                                            }
                                                            String strA0Q = c6ojA0P3.A0Q(StandardCharsets.UTF_8, 4);
                                                            if (strA0Q.equals("mp4a")) {
                                                                while ((c6ojA0P3.A0B() & 128) != 0) {
                                                                }
                                                                c6ojA0P3.A0Y(2);
                                                                C133336Oj c133336OjA0L4 = AbstractC50866Og1.A0L(c6ojA0P3);
                                                                int iA0326 = c133336OjA0L4.A03(5);
                                                                if (iA0326 == 31) {
                                                                    iA0326 = c133336OjA0L4.A03(6) + 32;
                                                                }
                                                                strA0Q = AbstractC10760Rg.A0h(strA0Q, ".40.", iA0326);
                                                            }
                                                            str5 = String.format(Locale.US, "iamf.%03X.%03X.%s", Integer.valueOf(iA0B11), Integer.valueOf(iA0B12), strA0Q);
                                                            listM411of = ImmutableList.m411of((Object) bArrA1Z2);
                                                        } else if (iA068 == 1885564227) {
                                                            ByteOrder byteOrder = (AbstractC50865Og0.A09(c6oj3, i46 + 12) & 1) != 0 ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN;
                                                            int iA0B13 = c6oj3.A0B();
                                                            if (iA065 == 1768973165) {
                                                                iA05 = Util.A05(byteOrder, iA0B13);
                                                                i9 = -1;
                                                            } else if (iA065 == 1718641517 && iA0B13 == 32) {
                                                                iA05 = 4;
                                                                if (!byteOrder.equals(ByteOrder.LITTLE_ENDIAN)) {
                                                                }
                                                                i9 = -1;
                                                            } else {
                                                                iA05 = i7;
                                                                i9 = -1;
                                                            }
                                                            i7 = iA05;
                                                            if (iA05 != i9) {
                                                                str3 = "audio/raw";
                                                            }
                                                        }
                                                        if (i8 != -1) {
                                                            c52575PpiA022 = A02(c6oj3, i8);
                                                            str3 = c52575PpiA022.A02;
                                                            byte[] bArr6 = c52575PpiA022.A03;
                                                            if (bArr6 != null) {
                                                                if ("audio/vorbis".equals(str3)) {
                                                                    C6OJ c6ojA0P4 = AbstractC50865Og0.A0P(bArr6);
                                                                    c6ojA0P4.A0Y(1);
                                                                    int i66 = 0;
                                                                    while (c6ojA0P4.A05() > 0 && (c6ojA0P4.A02[c6ojA0P4.A01] & 255) == 255) {
                                                                        i66 += 255;
                                                                        c6ojA0P4.A0Y(1);
                                                                    }
                                                                    int iA0B14 = i66 + c6ojA0P4.A0B();
                                                                    int i67 = 0;
                                                                    while (c6ojA0P4.A05() > 0 && (c6ojA0P4.A02[c6ojA0P4.A01] & 255) == 255) {
                                                                        i67 += 255;
                                                                        c6ojA0P4.A0Y(1);
                                                                    }
                                                                    int iA0B15 = i67 + c6ojA0P4.A0B();
                                                                    byte[] bArr7 = new byte[iA0B14];
                                                                    int i68 = c6ojA0P4.A01;
                                                                    System.arraycopy(bArr6, i68, bArr7, 0, iA0B14);
                                                                    int i69 = i68 + iA0B14 + iA0B15;
                                                                    int length3 = bArr6.length - i69;
                                                                    byte[] bArr8 = new byte[length3];
                                                                    System.arraycopy(bArr6, i69, bArr8, 0, length3);
                                                                    listM411of = ImmutableList.m412of((Object) bArr7, (Object) bArr8);
                                                                } else {
                                                                    if ("audio/mp4a-latm".equals(str3)) {
                                                                        C133346Ok c133346OkA01 = AbstractC133326Oi.A01(bArr6);
                                                                        iA0C = c133346OkA01.A01;
                                                                        iA0G2 = c133346OkA01.A00;
                                                                        str5 = c133346OkA01.A02;
                                                                    }
                                                                    listM411of = ImmutableList.m411of((Object) bArr6);
                                                                }
                                                            }
                                                        }
                                                    }
                                                    i46 += iA0C8;
                                                }
                                                if (c132756McA0O == null && str3 != null) {
                                                    C133136No c133136NoA0K3 = AbstractC50866Og1.A0K(str3, iA0B);
                                                    c133136NoA0K3.A0U = str5;
                                                    c133136NoA0K3.A04 = iA0G2;
                                                    c133136NoA0K3.A0J = iA0C;
                                                    c133136NoA0K3.A0F = i7;
                                                    c133136NoA0K3.A0a = listM411of;
                                                    c133136NoA0K3.A00(drmInitDataA002);
                                                    c133136NoA0K3.A0Y = str;
                                                    if (c52575PpiA022 != null) {
                                                        c133136NoA0K3.A03 = C1TD.A01(c52575PpiA022.A00);
                                                        j4 = c52575PpiA022.A01;
                                                    } else {
                                                        if (z13) {
                                                            c133136NoA0K3.A03 = C1TD.A01(jA0L);
                                                            j4 = jA0L2;
                                                        }
                                                        c132756McA0O = AbstractC50863Ofy.A0O(c133136NoA0K3);
                                                    }
                                                    c133136NoA0K3.A0G = C1TD.A01(j4);
                                                    c132756McA0O = AbstractC50863Ofy.A0O(c133136NoA0K3);
                                                }
                                            } else if (iA065 == 1414810956 || iA065 == 1954034535 || iA065 == 2004251764 || iA065 == 1937010800 || iA065 == 1664495672 || iA065 == 1836070003) {
                                                c6oj3.A0X(i25 + 8 + 8);
                                                String str8 = "application/ttml+xml";
                                                ImmutableList immutableListM411of = null;
                                                long j8 = Long.MAX_VALUE;
                                                if (iA065 == 1414810956) {
                                                    C133136No c133136NoA0K4 = AbstractC50866Og1.A0K(str8, iA0B);
                                                    c133136NoA0K4.A0Y = str;
                                                    c133136NoA0K4.A0P = j8;
                                                    c133136NoA0K4.A0a = immutableListM411of;
                                                    c132756McA0O = AbstractC50863Ofy.A0O(c133136NoA0K4);
                                                } else {
                                                    if (iA065 == 1954034535) {
                                                        immutableListM411of = ImmutableList.m411of((Object) AbstractC50866Og1.A1Z(c6oj3, (iA064 - 8) - 8));
                                                        str8 = "application/x-quicktime-tx3g";
                                                    } else if (iA065 == 2004251764) {
                                                        str8 = "application/x-mp4-vtt";
                                                    } else if (iA065 == 1937010800) {
                                                        j8 = 0;
                                                    } else if (iA065 == 1664495672) {
                                                        i23 = 1;
                                                        str8 = "application/x-mp4-cea-608";
                                                    } else {
                                                        if (iA065 != 1836070003) {
                                                            throw AbstractC50863Ofy.A0g();
                                                        }
                                                        int i70 = c6oj3.A01;
                                                        if (AbstractC50865Og0.A0B(c6oj3, 4) == 1702061171 && (bArr = A02(c6oj3, i70).A03) != null && bArr.length == 64) {
                                                            ArrayList arrayListA0u = AnonymousClass001.A0u(16);
                                                            int i71 = 0;
                                                            do {
                                                                int i72 = (bArr[i71] << 24) | ((bArr[i71 + 1] & 255) << 16) | ((bArr[i71 + 2] & 255) << 8) | (bArr[i71 + 3] & 255);
                                                                int i73 = (i72 >> 16) & 255;
                                                                int i74 = ((i72 >> 8) & 255) - 128;
                                                                int i75 = (i72 & 255) - 128;
                                                                arrayListA0u.add(String.format("%06x", AnonymousClass001.A1Z(AbstractC50864Ofz.A04(i73 + ((i75 * 17790) / HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS), 255, 0) | (AbstractC50864Ofz.A04(((i74 * 14075) / HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS) + i73, 255, 0) << 16) | (AbstractC50864Ofz.A04((i73 - ((i75 * 3455) / HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS)) - ((i74 * 7169) / HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS), 255, 0) << 8))));
                                                                i71 += 4;
                                                            } while (i71 < 61);
                                                            StringBuilder sbA0k = AnonymousClass001.A0k();
                                                            sbA0k.append("size: ");
                                                            sbA0k.append((int) sA0T);
                                                            sbA0k.append("x");
                                                            sbA0k.append((int) sA0T2);
                                                            sbA0k.append("\npalette: ");
                                                            sbA0k.append(new Joiner(", ").join(arrayListA0u));
                                                            immutableListM411of = ImmutableList.m411of((Object) AbstractC50863Ofy.A1W(AnonymousClass001.A0e("\n", sbA0k)));
                                                            str8 = "application/vobsub";
                                                        }
                                                    }
                                                    C133136No c133136NoA0K42 = AbstractC50866Og1.A0K(str8, iA0B);
                                                    c133136NoA0K42.A0Y = str;
                                                    c133136NoA0K42.A0P = j8;
                                                    c133136NoA0K42.A0a = immutableListM411of;
                                                    c132756McA0O = AbstractC50863Ofy.A0O(c133136NoA0K42);
                                                }
                                            } else if (iA065 == 1835365492) {
                                                c6oj3.A0X(i25 + 8 + 8);
                                                C6OJ.A04(c6oj3);
                                                String strA04 = C6OJ.A04(c6oj3);
                                                if (strA04 != null) {
                                                    c132756McA0O = AbstractC50863Ofy.A0O(AbstractC50866Og1.A0K(strA04, iA0B));
                                                }
                                            } else if (iA065 == 1667329389) {
                                                C133136No c133136NoA0M3 = AbstractC50863Ofy.A0M();
                                                c133136NoA0M3.A0W = Integer.toString(iA0B);
                                                c132756McA0O = AbstractC50863Ofy.A0P(c133136NoA0M3, "application/x-camera-motion");
                                            }
                                            c6oj3.A0X(i25 + iA064);
                                        }
                                        C51421Ot3 c51421Ot3A004 = c51421Ot32.A00(1701082227);
                                        if (c51421Ot3A004 == null || (c51420Ot2A012 = c51421Ot3A004.A01(1701606260)) == null) {
                                            jArr = null;
                                            jArr2 = null;
                                            if (c132756McA0O != null) {
                                                c133296Of = null;
                                            } else {
                                                if (iA0A2 != 0) {
                                                    Qy6 qy6 = new Qy6();
                                                    qy6.A00 = iA0A2;
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    C133136No c133136NoA0N = AbstractC50863Ofy.A0N(c132756McA0O);
                                                    C6OY c6oy = c132756McA0O.A0U;
                                                    InterfaceC164057lV[] interfaceC164057lVArr = {qy6};
                                                    c133136NoA0N.A0S = c6oy != null ? c6oy.A00(interfaceC164057lVArr) : new C6OY(interfaceC164057lVArr);
                                                    c132756McA0O = AbstractC50863Ofy.A0O(c133136NoA0N);
                                                }
                                                c133296Of = new C133296Of();
                                                c133296Of.A00 = iA0B;
                                                c133296Of.A03 = i;
                                                c133296Of.A07 = jA0L5;
                                                c133296Of.A06 = j7;
                                                c133296Of.A04 = jA0D2;
                                                c133296Of.A05 = jA0D;
                                                c133296Of.A08 = c132756McA0O;
                                                c133296Of.A02 = i23;
                                                c133296Of.A0B = c133256OaArr;
                                                c133296Of.A01 = i22;
                                                c133296Of.A09 = jArr;
                                                c133296Of.A0A = jArr2;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            }
                                        } else {
                                            C6OJ c6oj4 = c51420Ot2A012.A00;
                                            int iA073 = AbstractC50866Og1.A07(c6oj4);
                                            int iA0E4 = c6oj4.A0E();
                                            long[] jArr4 = new long[iA0E4];
                                            long[] jArr5 = new long[iA0E4];
                                            for (int i76 = 0; i76 < iA0E4; i76++) {
                                                jArr4[i76] = iA073 == 1 ? c6oj4.A0M() : c6oj4.A0L();
                                                jArr5[i76] = iA073 == 1 ? c6oj4.A0K() : c6oj4.A06();
                                                if (c6oj4.A0T() != 1) {
                                                    throw AnonymousClass001.A0L("Unsupported media rate.");
                                                }
                                                c6oj4.A0Y(2);
                                            }
                                            Pair pairCreate2 = Pair.create(jArr4, jArr5);
                                            if (pairCreate2 != null) {
                                                jArr = (long[]) pairCreate2.first;
                                                jArr2 = (long[]) pairCreate2.second;
                                            }
                                            if (c132756McA0O != null) {
                                            }
                                        }
                                    } else {
                                        i5++;
                                    }
                                } while (i5 < 3);
                                str = new String(cArr);
                                c51420Ot2A01 = c51421Ot3A003.A01(1937011556);
                                if (c51420Ot2A01 != null) {
                                }
                            }
                            i2 = 0;
                            c6oj2.A0Y(16);
                            short sA0T3 = c6oj2.A0T();
                            c6oj2.A0Y(2);
                            short sA0T22 = c6oj2.A0T();
                            if (j != -9223372036854775807L) {
                            }
                            long j72 = A01(c51420Ot2A013.A00).A02;
                            if (j2 != -9223372036854775807L) {
                            }
                            C51421Ot3 c51421Ot3A0022 = c51421Ot3A00.A00(1835626086);
                            AbstractC116205dI.A01(c51421Ot3A0022);
                            C51421Ot3 c51421Ot3A0032 = c51421Ot3A0022.A00(1937007212);
                            AbstractC116205dI.A01(c51421Ot3A0032);
                            C51420Ot2 c51420Ot2A0162 = c51421Ot3A00.A01(1835296868);
                            AbstractC116205dI.A01(c51420Ot2A0162);
                            c6oj = c51420Ot2A0162.A00;
                            int iA0722 = AbstractC50866Og1.A07(c6oj);
                            c6oj.A0Y(iA0722 == 0 ? 8 : 16);
                            long jA0L52 = c6oj.A0L();
                            i3 = c6oj.A01;
                            if (iA0722 == 0) {
                            }
                            i4 = 0;
                            while (true) {
                                if (c6oj.A02[i3 + i4] != -1) {
                                }
                            }
                            int iA0G32 = c6oj.A0G();
                            i5 = 0;
                            cArr = new char[]{(char) (((iA0G32 >> 10) & 31) + 96), (char) (((iA0G32 >> 5) & 31) + 96), (char) ((iA0G32 & 31) + 96)};
                            do {
                                c = cArr[i5];
                                if (c < 'a') {
                                }
                                str = null;
                                c51420Ot2A01 = c51421Ot3A0032.A01(1937011556);
                                if (c51420Ot2A01 != null) {
                                }
                            } while (i5 < 3);
                            str = new String(cArr);
                            c51420Ot2A01 = c51421Ot3A0032.A01(1937011556);
                            if (c51420Ot2A01 != null) {
                            }
                        } else {
                            if (iA062 == -65536 && (iA0B3 == 65536 || iA0B3 == -65536)) {
                                i2 = 270;
                                if (iA063 != 0) {
                                }
                                c6oj2.A0Y(16);
                                short sA0T32 = c6oj2.A0T();
                                c6oj2.A0Y(2);
                                short sA0T222 = c6oj2.A0T();
                                if (j != -9223372036854775807L) {
                                }
                                long j722 = A01(c51420Ot2A013.A00).A02;
                                if (j2 != -9223372036854775807L) {
                                }
                                C51421Ot3 c51421Ot3A00222 = c51421Ot3A00.A00(1835626086);
                                AbstractC116205dI.A01(c51421Ot3A00222);
                                C51421Ot3 c51421Ot3A00322 = c51421Ot3A00222.A00(1937007212);
                                AbstractC116205dI.A01(c51421Ot3A00322);
                                C51420Ot2 c51420Ot2A01622 = c51421Ot3A00.A01(1835296868);
                                AbstractC116205dI.A01(c51420Ot2A01622);
                                c6oj = c51420Ot2A01622.A00;
                                int iA07222 = AbstractC50866Og1.A07(c6oj);
                                c6oj.A0Y(iA07222 == 0 ? 8 : 16);
                                long jA0L522 = c6oj.A0L();
                                i3 = c6oj.A01;
                                if (iA07222 == 0) {
                                }
                                i4 = 0;
                                while (true) {
                                    if (c6oj.A02[i3 + i4] != -1) {
                                    }
                                }
                                int iA0G322 = c6oj.A0G();
                                i5 = 0;
                                cArr = new char[]{(char) (((iA0G322 >> 10) & 31) + 96), (char) (((iA0G322 >> 5) & 31) + 96), (char) ((iA0G322 & 31) + 96)};
                                do {
                                    c = cArr[i5];
                                    if (c < 'a') {
                                    }
                                    str = null;
                                    c51420Ot2A01 = c51421Ot3A00322.A01(1937011556);
                                    if (c51420Ot2A01 != null) {
                                    }
                                } while (i5 < 3);
                                str = new String(cArr);
                                c51420Ot2A01 = c51421Ot3A00322.A01(1937011556);
                                if (c51420Ot2A01 != null) {
                                }
                            }
                            i2 = 0;
                            c6oj2.A0Y(16);
                            short sA0T322 = c6oj2.A0T();
                            c6oj2.A0Y(2);
                            short sA0T2222 = c6oj2.A0T();
                            if (j != -9223372036854775807L) {
                            }
                            long j7222 = A01(c51420Ot2A013.A00).A02;
                            if (j2 != -9223372036854775807L) {
                            }
                            C51421Ot3 c51421Ot3A002222 = c51421Ot3A00.A00(1835626086);
                            AbstractC116205dI.A01(c51421Ot3A002222);
                            C51421Ot3 c51421Ot3A003222 = c51421Ot3A002222.A00(1937007212);
                            AbstractC116205dI.A01(c51421Ot3A003222);
                            C51420Ot2 c51420Ot2A016222 = c51421Ot3A00.A01(1835296868);
                            AbstractC116205dI.A01(c51420Ot2A016222);
                            c6oj = c51420Ot2A016222.A00;
                            int iA072222 = AbstractC50866Og1.A07(c6oj);
                            c6oj.A0Y(iA072222 == 0 ? 8 : 16);
                            long jA0L5222 = c6oj.A0L();
                            i3 = c6oj.A01;
                            if (iA072222 == 0) {
                            }
                            i4 = 0;
                            while (true) {
                                if (c6oj.A02[i3 + i4] != -1) {
                                }
                            }
                            int iA0G3222 = c6oj.A0G();
                            i5 = 0;
                            cArr = new char[]{(char) (((iA0G3222 >> 10) & 31) + 96), (char) (((iA0G3222 >> 5) & 31) + 96), (char) ((iA0G3222 & 31) + 96)};
                            do {
                                c = cArr[i5];
                                if (c < 'a') {
                                }
                                str = null;
                                c51420Ot2A01 = c51421Ot3A003222.A01(1937011556);
                                if (c51420Ot2A01 != null) {
                                }
                            } while (i5 < 3);
                            str = new String(cArr);
                            c51420Ot2A01 = c51421Ot3A003222.A01(1937011556);
                            if (c51420Ot2A01 != null) {
                            }
                        }
                    } else if ((iA0B2 == -65536 || iA0B2 == 65536) && iA062 == 0 && iA0B3 == 0) {
                        i2 = 180;
                        if (iA063 != -65536) {
                            i2 = 0;
                        }
                        c6oj2.A0Y(16);
                        short sA0T3222 = c6oj2.A0T();
                        c6oj2.A0Y(2);
                        short sA0T22222 = c6oj2.A0T();
                        if (j != -9223372036854775807L) {
                        }
                        long j72222 = A01(c51420Ot2A013.A00).A02;
                        if (j2 != -9223372036854775807L) {
                        }
                        C51421Ot3 c51421Ot3A0022222 = c51421Ot3A00.A00(1835626086);
                        AbstractC116205dI.A01(c51421Ot3A0022222);
                        C51421Ot3 c51421Ot3A0032222 = c51421Ot3A0022222.A00(1937007212);
                        AbstractC116205dI.A01(c51421Ot3A0032222);
                        C51420Ot2 c51420Ot2A0162222 = c51421Ot3A00.A01(1835296868);
                        AbstractC116205dI.A01(c51420Ot2A0162222);
                        c6oj = c51420Ot2A0162222.A00;
                        int iA0722222 = AbstractC50866Og1.A07(c6oj);
                        c6oj.A0Y(iA0722222 == 0 ? 8 : 16);
                        long jA0L52222 = c6oj.A0L();
                        i3 = c6oj.A01;
                        if (iA0722222 == 0) {
                        }
                        i4 = 0;
                        while (true) {
                            if (c6oj.A02[i3 + i4] != -1) {
                            }
                        }
                        int iA0G32222 = c6oj.A0G();
                        i5 = 0;
                        cArr = new char[]{(char) (((iA0G32222 >> 10) & 31) + 96), (char) (((iA0G32222 >> 5) & 31) + 96), (char) ((iA0G32222 & 31) + 96)};
                        do {
                            c = cArr[i5];
                            if (c < 'a') {
                            }
                            str = null;
                            c51420Ot2A01 = c51421Ot3A0032222.A01(1937011556);
                            if (c51420Ot2A01 != null) {
                            }
                        } while (i5 < 3);
                        str = new String(cArr);
                        c51420Ot2A01 = c51421Ot3A0032222.A01(1937011556);
                        if (c51420Ot2A01 != null) {
                        }
                    }
                }
                C133296Of c133296OfA00 = (C133296Of) function.apply(c133296Of);
                if (c133296OfA00 != null) {
                    C51421Ot3 c51421Ot3A005 = c51421Ot32.A00(1835297121);
                    AbstractC116205dI.A01(c51421Ot3A005);
                    C51421Ot3 c51421Ot3A006 = c51421Ot3A005.A00(1835626086);
                    AbstractC116205dI.A01(c51421Ot3A006);
                    C51421Ot3 c51421Ot3A007 = c51421Ot3A006.A00(1937007212);
                    AbstractC116205dI.A01(c51421Ot3A007);
                    C51420Ot2 c51420Ot2A017 = c51421Ot3A007.A01(1937011578);
                    if (c51420Ot2A017 != null) {
                        C132756Mc c132756Mc = c133296OfA00.A08;
                        C54312R0g c54312R0g = new C54312R0g();
                        C6OJ c6oj5 = c51420Ot2A017.A00;
                        c54312R0g.A02 = c6oj5;
                        i13 = 12;
                        int iA0A5 = AbstractC50865Og0.A0A(c6oj5, 12);
                        if ("audio/raw".equals(c132756Mc.A0b)) {
                            int iA017 = Util.A01(c132756Mc.A0H) * c132756Mc.A06;
                            if (iA0A5 == 0 || iA0A5 % iA017 != 0) {
                                AbstractC116545dq.A04("BoxParsers", AbstractC10760Rg.A0C(iA017, iA0A5, "Audio sample size mismatch. stsd sample size: ", ", stsz sample size: "));
                                iA0A5 = iA017;
                                if (iA0A5 == 0) {
                                    iA0A5 = -1;
                                }
                            }
                            c54312R0g.A00 = iA0A5;
                            c54312R0g.A01 = c6oj5.A0E();
                            c54313R0h = c54312R0g;
                        } else {
                            if (iA0A5 == 0) {
                            }
                            c54312R0g.A00 = iA0A5;
                            c54312R0g.A01 = c6oj5.A0E();
                            c54313R0h = c54312R0g;
                        }
                    } else {
                        C51420Ot2 c51420Ot2A018 = c51421Ot3A007.A01(1937013298);
                        if (c51420Ot2A018 == null) {
                            throw AbstractC50864Ofz.A0Y("Track has no sample table size information", null);
                        }
                        C54313R0h c54313R0h2 = new C54313R0h();
                        C6OJ c6oj6 = c51420Ot2A018.A00;
                        c54313R0h2.A02 = c6oj6;
                        i13 = 12;
                        c54313R0h2.A00 = AbstractC50865Og0.A0A(c6oj6, 12) & 255;
                        c54313R0h2.A01 = c6oj6.A0E();
                        c54313R0h = c54313R0h2;
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    int iBBY = c54313R0h.BBY();
                    if (iBBY == 0) {
                        c133316Oh = new C133316Oh(c133296OfA00, new int[0], new int[0], new long[0], new long[0], 0, 0L);
                    } else {
                        if (c133296OfA00.A03 == 2) {
                            long j9 = c133296OfA00.A05;
                            if (j9 > 0) {
                                float f = iBBY / (j9 / 1000000.0f);
                                C133136No c133136NoA0N2 = AbstractC50863Ofy.A0N(c133296OfA00.A08);
                                c133136NoA0N2.A00 = f;
                                c133296OfA00 = c133296OfA00.A00(AbstractC50863Ofy.A0O(c133136NoA0N2));
                            }
                        }
                        C51420Ot2 c51420Ot2A019 = c51421Ot3A007.A01(1937007471);
                        if (c51420Ot2A019 == null) {
                            c51420Ot2A019 = c51421Ot3A007.A01(1668232756);
                            AbstractC116205dI.A01(c51420Ot2A019);
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        C6OJ c6oj7 = c51420Ot2A019.A00;
                        C51420Ot2 c51420Ot2A0110 = c51421Ot3A007.A01(1937011555);
                        AbstractC116205dI.A01(c51420Ot2A0110);
                        C6OJ c6oj8 = c51420Ot2A0110.A00;
                        C51420Ot2 c51420Ot2A0111 = c51421Ot3A007.A01(1937011827);
                        AbstractC116205dI.A01(c51420Ot2A0111);
                        C6OJ c6oj9 = c51420Ot2A0111.A00;
                        C51420Ot2 c51420Ot2A0112 = c51421Ot3A007.A01(1937011571);
                        C6OJ c6oj10 = c51420Ot2A0112 != null ? c51420Ot2A0112.A00 : null;
                        C51420Ot2 c51420Ot2A0113 = c51421Ot3A007.A01(1668576371);
                        C6OJ c6oj11 = c51420Ot2A0113 != null ? c51420Ot2A0113.A00 : null;
                        int iA0E5 = 0;
                        int iA0E6 = 0;
                        int iA0A6 = AbstractC50865Og0.A0A(c6oj7, i13);
                        int iA0A7 = AbstractC50865Og0.A0A(c6oj8, i13);
                        A04(AbstractC93754aD.A1T(c6oj8.A06(), 1), "first_chunk must be 1");
                        int i77 = -1;
                        int iA0A8 = AbstractC50865Og0.A0A(c6oj9, i13) - 1;
                        int iA0E7 = c6oj9.A0E();
                        int iA0E8 = c6oj9.A0E();
                        int iA0A9 = c6oj11 != null ? AbstractC50865Og0.A0A(c6oj11, i13) : 0;
                        if (c6oj10 != null) {
                            iA0A = AbstractC50865Og0.A0A(c6oj10, i13);
                            if (iA0A > 0) {
                                iA0E = c6oj10.A0E() - 1;
                                iAoz = c54313R0h.Aoz();
                                C132756Mc c132756Mc2 = c133296OfA00.A08;
                                String str9 = c132756Mc2.A0b;
                                if (iAoz == -1 && (("audio/raw".equals(str9) || "audio/g711-mlaw".equals(str9) || "audio/g711-alaw".equals(str9)) && iA0A8 == 0 && iA0A9 == 0 && iA0A == 0)) {
                                    long[] jArr6 = new long[iA0A6];
                                    int[] iArr3 = new int[iA0A6];
                                    while (true) {
                                        i77++;
                                        if (i77 == iA0A6) {
                                            long j10 = iA0E8;
                                            int i78 = Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED / iAoz;
                                            int i79 = 0;
                                            for (int i80 = 0; i80 < iA0A6; i80++) {
                                                i79 += ((iArr3[i80] + i78) - 1) / i78;
                                            }
                                            jArrCopyOf = new long[i79];
                                            iArrCopyOf = new int[i79];
                                            jArrCopyOf2 = new long[i79];
                                            iArrCopyOf2 = new int[i79];
                                            int i81 = 0;
                                            int i82 = 0;
                                            int i83 = 0;
                                            iMax = 0;
                                            for (int i84 = 0; i84 < iA0A6; i84++) {
                                                int i85 = iArr3[i84];
                                                long j11 = jArr6[i84];
                                                while (i85 > 0) {
                                                    int iMin = Math.min(i78, i85);
                                                    jArrCopyOf[i83] = j11;
                                                    int i86 = iAoz * iMin;
                                                    iArrCopyOf[i83] = i86;
                                                    i82 += i86;
                                                    iMax = Math.max(iMax, i86);
                                                    jArrCopyOf2[i83] = i81 * j10;
                                                    iArrCopyOf2[i83] = 1;
                                                    j11 += iArrCopyOf[i83];
                                                    i81 += iMin;
                                                    i85 -= iMin;
                                                    i83++;
                                                }
                                            }
                                            j6 = j10 * i81;
                                            j5 = i82;
                                        } else {
                                            long jA0M2 = z3 ? c6oj7.A0M() : c6oj7.A0L();
                                            if (i77 == iA0E5) {
                                                iA0E6 = c6oj8.A0E();
                                                c6oj8.A0Y(4);
                                                iA0A7--;
                                                iA0E5 = iA0A7 > 0 ? c6oj8.A0E() - 1 : -1;
                                            }
                                            jArr6[i77] = jA0M2;
                                            iArr3[i77] = iA0E6;
                                        }
                                    }
                                } else {
                                    jArrCopyOf = new long[iBBY];
                                    iArrCopyOf = new int[iBBY];
                                    jArrCopyOf2 = new long[iBBY];
                                    iArrCopyOf2 = new int[iBBY];
                                    iMax = 0;
                                    i14 = 0;
                                    int iA069 = 0;
                                    int iA0E9 = 0;
                                    long j12 = 0;
                                    jA0M = 0;
                                    j5 = 0;
                                    i15 = 0;
                                    while (true) {
                                        if (i15 >= iBBY) {
                                            while (i14 == 0) {
                                                i77++;
                                                if (i77 == iA0A6) {
                                                    AbstractC116545dq.A04("BoxParsers", "Unexpected end of chunk data");
                                                    jArrCopyOf = Arrays.copyOf(jArrCopyOf, i15);
                                                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, i15);
                                                    jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i15);
                                                    iArrCopyOf2 = Arrays.copyOf(iArrCopyOf2, i15);
                                                    iBBY = i15;
                                                    i14 = 0;
                                                } else {
                                                    jA0M = z3 ? c6oj7.A0M() : c6oj7.A0L();
                                                    if (i77 == iA0E5) {
                                                        iA0E6 = c6oj8.A0E();
                                                        c6oj8.A0Y(4);
                                                        iA0A7--;
                                                        iA0E5 = iA0A7 > 0 ? c6oj8.A0E() - 1 : -1;
                                                    }
                                                    i14 = iA0E6;
                                                }
                                            }
                                            if (c6oj11 != null) {
                                                while (iA0E9 == 0 && iA0A9 > 0) {
                                                    iA0E9 = c6oj11.A0E();
                                                    iA069 = c6oj11.A06();
                                                    iA0A9--;
                                                }
                                                iA0E9--;
                                            }
                                            jArrCopyOf[i15] = jA0M;
                                            int iCkz = c54313R0h.Ckz();
                                            iArrCopyOf[i15] = iCkz;
                                            j5 += iCkz;
                                            if (iCkz > iMax) {
                                                iMax = iCkz;
                                            }
                                            jArrCopyOf2[i15] = iA069 + j12;
                                            iArrCopyOf2[i15] = AnonymousClass001.A1T(c6oj10) ? 1 : 0;
                                            if (i15 == iA0E) {
                                                iArrCopyOf2[i15] = 1;
                                                iA0A--;
                                                if (iA0A > 0) {
                                                    AbstractC116205dI.A01(c6oj10);
                                                    iA0E = c6oj10.A0E() - 1;
                                                }
                                            }
                                            j12 += iA0E8;
                                            iA0E7--;
                                            if (iA0E7 == 0 && iA0A8 > 0) {
                                                iA0E7 = c6oj9.A0E();
                                                iA0E8 = c6oj9.A06();
                                                iA0A8--;
                                            }
                                            jA0M += iArrCopyOf[i15];
                                            i14--;
                                            i15++;
                                        }
                                    }
                                    j6 = j12 + iA069;
                                    if (c6oj11 == null) {
                                        while (iA0A9 > 0) {
                                            if (c6oj11.A0E() != 0) {
                                                z4 = false;
                                                if (iA0A != 0 || iA0E7 != 0 || i14 != 0 || iA0A8 != 0 || iA0E9 != 0 || !z4) {
                                                    StringBuilder sbA0k2 = AnonymousClass001.A0k();
                                                    sbA0k2.append("Inconsistent stbl box for track ");
                                                    sbA0k2.append(c133296OfA00.A00);
                                                    AbstractC50867Og2.A14(sbA0k2, iA0A, iA0E7, i14, iA0A8);
                                                    sbA0k2.append(iA0E9);
                                                    AbstractC116545dq.A04("BoxParsers", AnonymousClass001.A0e(z4 ? ", ctts invalid" : "", sbA0k2));
                                                }
                                            } else {
                                                c6oj11.A06();
                                                iA0A9--;
                                            }
                                        }
                                        z4 = true;
                                        if (iA0A != 0) {
                                            StringBuilder sbA0k22 = AnonymousClass001.A0k();
                                            sbA0k22.append("Inconsistent stbl box for track ");
                                            sbA0k22.append(c133296OfA00.A00);
                                            AbstractC50867Og2.A14(sbA0k22, iA0A, iA0E7, i14, iA0A8);
                                            sbA0k22.append(iA0E9);
                                            AbstractC116545dq.A04("BoxParsers", AnonymousClass001.A0e(z4 ? ", ctts invalid" : "", sbA0k22));
                                        }
                                    } else {
                                        z4 = true;
                                        if (iA0A != 0) {
                                        }
                                    }
                                }
                                long j13 = c133296OfA00.A05;
                                if (j13 > 0) {
                                    long jA0F = Util.A0F(RoundingMode.HALF_DOWN, j5 * 8, 1000000L, j13);
                                    if (jA0F > 0 && jA0F < 2147483647L) {
                                        C133136No c133136NoA0N3 = AbstractC50863Ofy.A0N(c132756Mc2);
                                        c133136NoA0N3.A03 = (int) jA0F;
                                        c133296OfA00 = c133296OfA00.A00(AbstractC50863Ofy.A0O(c133136NoA0N3));
                                    }
                                }
                                long j14 = c133296OfA00.A07;
                                long jA0D3 = Util.A0D(j6, j14);
                                long[] jArr7 = c133296OfA00.A09;
                                if (jArr7 == null) {
                                    Util.A0P(jArrCopyOf2, j14);
                                } else {
                                    int length4 = jArr7.length;
                                    if (length4 == 1 && c133296OfA00.A03 == 1 && (length = jArrCopyOf2.length) >= 2) {
                                        long[] jArr8 = c133296OfA00.A0A;
                                        AbstractC116205dI.A01(jArr8);
                                        long j15 = jArr8[0];
                                        long j16 = jArr7[0];
                                        long j17 = c133296OfA00.A06;
                                        RoundingMode roundingMode = RoundingMode.DOWN;
                                        long jA0F2 = Util.A0F(roundingMode, j16, j14, j17) + j15;
                                        int i87 = length - 1;
                                        int iA04 = AbstractC50864Ofz.A04(4, i87, 0);
                                        int iA042 = AbstractC50864Ofz.A04(length - 4, i87, 0);
                                        long j18 = jArrCopyOf2[0];
                                        if (j18 <= j15 && j15 < jArrCopyOf2[iA04] && jArrCopyOf2[iA042] < jA0F2 && jA0F2 <= j6) {
                                            long j19 = c133296OfA00.A08.A0L;
                                            long jA0F3 = Util.A0F(roundingMode, j15 - j18, j19, j14);
                                            long jA0F4 = Util.A0F(roundingMode, j6 - jA0F2, j19, j14);
                                            if ((jA0F3 != 0 || jA0F4 != 0) && jA0F3 <= 2147483647L && jA0F4 <= 2147483647L) {
                                                c6ox.A00 = (int) jA0F3;
                                                c6ox.A01 = (int) jA0F4;
                                                Util.A0P(jArrCopyOf2, j14);
                                                jA0D3 = Util.A0D(jArr7[0], j17);
                                            }
                                        }
                                    } else {
                                        if (length4 == 1) {
                                            if (jArr7[0] == 0) {
                                                long[] jArr9 = c133296OfA00.A0A;
                                                AbstractC116205dI.A01(jArr9);
                                                long j20 = jArr9[0];
                                                for (int i88 = 0; i88 < jArrCopyOf2.length; i88++) {
                                                    jArrCopyOf2[i88] = Util.A0D(jArrCopyOf2[i88] - j20, j14);
                                                }
                                                jA0D3 = Util.A0D(j6 - j20, j14);
                                            }
                                        }
                                        int i89 = c133296OfA00.A03;
                                        boolean zA1P4 = AnonymousClass001.A1P(i89, 1);
                                        int[] iArr4 = new int[length4];
                                        int[] iArr5 = new int[length4];
                                        long[] jArr10 = c133296OfA00.A0A;
                                        AbstractC116205dI.A01(jArr10);
                                        boolean zA1U = false;
                                        int i90 = 0;
                                        int i91 = 0;
                                        for (int i92 = 0; i92 < length4; i92++) {
                                            long j21 = jArr10[i92];
                                            if (j21 != -1) {
                                                long jA0F5 = Util.A0F(RoundingMode.DOWN, jArr7[i92], j14, c133296OfA00.A06);
                                                iArr4[i92] = Util.A07(jArrCopyOf2, j21, true);
                                                long j22 = j21 + jA0F5;
                                                iArr5[i92] = Util.A06(jArrCopyOf2, j22, zA1P4);
                                                int i93 = iArr4[i92];
                                                while (true) {
                                                    int i94 = iArr4[i92];
                                                    if (i94 < 0) {
                                                        iArr4[i92] = i93;
                                                        while (true) {
                                                            int i95 = iArr4[i92];
                                                            if (i95 < iArr5[i92] && (iArrCopyOf2[i95] & 1) == 0) {
                                                                iArr4[i92] = i95 + 1;
                                                            }
                                                        }
                                                    } else if ((iArrCopyOf2[i94] & 1) == 0) {
                                                        iArr4[i92] = i94 - 1;
                                                    }
                                                }
                                                if (i89 == 2 && iArr4[i92] != iArr5[i92]) {
                                                    while (true) {
                                                        int i96 = iArr5[i92];
                                                        if (i96 < jArrCopyOf2.length - 1 && jArrCopyOf2[i96 + 1] <= j22) {
                                                            iArr5[i92] = i96 + 1;
                                                        }
                                                    }
                                                }
                                                int i97 = iArr5[i92];
                                                int i98 = iArr4[i92];
                                                i90 += i97 - i98;
                                                zA1U |= AbstractC93754aD.A1U(i91, i98);
                                                i91 = i97;
                                            }
                                        }
                                        boolean zA1U2 = zA1U | AbstractC93754aD.A1U(i90, iBBY);
                                        if (zA1U2) {
                                            jArr3 = new long[i90];
                                            iArr = new int[i90];
                                            iMax = 0;
                                            iArr2 = new int[i90];
                                        } else {
                                            jArr3 = jArrCopyOf;
                                            iArr = iArrCopyOf;
                                            iArr2 = iArrCopyOf2;
                                        }
                                        long[] jArr11 = new long[i90];
                                        int i99 = 0;
                                        long j23 = 0;
                                        boolean z15 = false;
                                        for (int i100 = 0; i100 < length4; i100++) {
                                            long j24 = jArr10[i100];
                                            int i101 = iArr4[i100];
                                            int i102 = iArr5[i100];
                                            if (zA1U2) {
                                                int i103 = i102 - i101;
                                                System.arraycopy(jArrCopyOf, i101, jArr3, i99, i103);
                                                System.arraycopy(iArrCopyOf, i101, iArr, i99, i103);
                                                System.arraycopy(iArrCopyOf2, i101, iArr2, i99, i103);
                                            }
                                            while (i101 < i102) {
                                                long jA0D4 = Util.A0D(j23, c133296OfA00.A06);
                                                long jA0D5 = Util.A0D(jArrCopyOf2[i101] - j24, j14);
                                                if (jA0D5 < 0) {
                                                    z15 = true;
                                                }
                                                jArr11[i99] = jA0D4 + jA0D5;
                                                if (zA1U2 && iArr[i99] > iMax) {
                                                    iMax = iArrCopyOf[i101];
                                                }
                                                i99++;
                                                i101++;
                                            }
                                            j23 += jArr7[i100];
                                        }
                                        long jA0D6 = Util.A0D(j23, c133296OfA00.A06);
                                        if (z15) {
                                            C133136No c133136NoA0N4 = AbstractC50863Ofy.A0N(c133296OfA00.A08);
                                            c133136NoA0N4.A0c = true;
                                            c133296OfA00 = c133296OfA00.A00(AbstractC50863Ofy.A0O(c133136NoA0N4));
                                        }
                                        c133316Oh = new C133316Oh(c133296OfA00, iArr, iArr2, jArr3, jArr11, iMax, jA0D6);
                                    }
                                }
                                c133316Oh = new C133316Oh(c133296OfA00, iArrCopyOf, iArrCopyOf2, jArrCopyOf, jArrCopyOf2, iMax, jA0D3);
                            } else {
                                c6oj10 = null;
                            }
                        } else {
                            iA0A = 0;
                        }
                        iA0E = -1;
                        iAoz = c54313R0h.Aoz();
                        C132756Mc c132756Mc22 = c133296OfA00.A08;
                        String str92 = c132756Mc22.A0b;
                        if (iAoz == -1) {
                            jArrCopyOf = new long[iBBY];
                            iArrCopyOf = new int[iBBY];
                            jArrCopyOf2 = new long[iBBY];
                            iArrCopyOf2 = new int[iBBY];
                            iMax = 0;
                            i14 = 0;
                            int iA0692 = 0;
                            int iA0E92 = 0;
                            long j122 = 0;
                            jA0M = 0;
                            j5 = 0;
                            i15 = 0;
                            while (true) {
                                if (i15 >= iBBY) {
                                }
                                jA0M += iArrCopyOf[i15];
                                i14--;
                                i15++;
                            }
                            j6 = j122 + iA0692;
                            if (c6oj11 == null) {
                            }
                        }
                    }
                    arrayListA0t.add(c133316Oh);
                } else {
                    continue;
                }
            }
            i16++;
        }
        throw C152217Ae.A01(strA0V2);
    }

    public static void A04(boolean z, String str) throws C152217Ae {
        if (!z) {
            throw C152217Ae.A00(str);
        }
    }
}
