package p000X;

import android.util.Pair;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.util.CodecSpecificDataUtil;
import androidx.media3.common.util.Util;
import com.facebook.common.dextricks.Constants;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.google.common.base.Function;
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

/* renamed from: X.QmX, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC54027QmX {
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
                QK3 qk3 = null;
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
                            qk3 = new QK3(strA0Q, bArr2, bArr, iA0B2, i3, i4, zA1P);
                            z = true;
                        } else {
                            i9 += iA0C3;
                        }
                    }
                    A04(z, "tenc atom is mandatory");
                    Pair pairCreate = Pair.create(numValueOf, qk3);
                    if (pairCreate != null) {
                        return pairCreate;
                    }
                }
            }
            i5 += iA0C;
        }
        return null;
    }

    public static C54202QyG A01(C6OJ c6oj) {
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
        C54202QyG c54202QyG = new C54202QyG();
        c54202QyG.A00 = jA0K;
        c54202QyG.A01 = jA0K2;
        c54202QyG.A02 = jA0L;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c54202QyG;
    }

    public static C52621PqS A02(C6OJ c6oj, int i) {
        long j;
        C52621PqS c52621PqS;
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
            c52621PqS = new C52621PqS();
            c52621PqS.A02 = strA01;
            c52621PqS.A03 = null;
            c52621PqS.A00 = -1L;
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
            c52621PqS = new C52621PqS();
            c52621PqS.A02 = strA01;
            c52621PqS.A03 = bArrA1Z;
            c52621PqS.A00 = jA0L2;
        }
        c52621PqS.A01 = j;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c52621PqS;
    }

    /* JADX WARN: Code restructure failed: missing block: B:537:0x0bc2, code lost:
    
        throw p000X.C152217Ae.A01(r0);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1010:0x1538  */
    /* JADX WARN: Removed duplicated region for block: B:1013:0x155b  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02eb A[ADDED_TO_REGION, LOOP:14: B:104:0x02eb->B:162:0x0424, LOOP_START, PHI: r29
      0x02eb: PHI (r29v8 int) = (r29v7 int), (r29v9 int) binds: [B:103:0x02e9, B:162:0x0424] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:1058:0x15f5  */
    /* JADX WARN: Removed duplicated region for block: B:1076:0x162b  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02f6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:1119:0x1711  */
    /* JADX WARN: Removed duplicated region for block: B:1148:0x17f7  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:1163:0x1849  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:1197:0x18c7  */
    /* JADX WARN: Removed duplicated region for block: B:1202:0x18db  */
    /* JADX WARN: Removed duplicated region for block: B:1203:0x18df  */
    /* JADX WARN: Removed duplicated region for block: B:1242:0x199f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1250:0x0de0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1281:0x02e5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1297:0x06ee A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1299:0x1845 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1313:0x0893 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x03f8  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0420  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x042b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x068c  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0697  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x06a7  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x06d7  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x06e4  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0728  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0740  */
    /* JADX WARN: Removed duplicated region for block: B:631:0x0d0e  */
    /* JADX WARN: Removed duplicated region for block: B:640:0x0d4c  */
    /* JADX WARN: Removed duplicated region for block: B:653:0x0d8f  */
    /* JADX WARN: Removed duplicated region for block: B:658:0x0da2  */
    /* JADX WARN: Removed duplicated region for block: B:664:0x0db9  */
    /* JADX WARN: Removed duplicated region for block: B:696:0x0e05  */
    /* JADX WARN: Removed duplicated region for block: B:742:0x0f23  */
    /* JADX WARN: Removed duplicated region for block: B:803:0x1035  */
    /* JADX WARN: Removed duplicated region for block: B:859:0x10e1  */
    /* JADX WARN: Removed duplicated region for block: B:894:0x11db  */
    /* JADX WARN: Removed duplicated region for block: B:910:0x1273  */
    /* JADX WARN: Removed duplicated region for block: B:915:0x12ac  */
    /* JADX WARN: Removed duplicated region for block: B:930:0x131f  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:971:0x1442  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02bd A[ADDED_TO_REGION, LOOP:13: B:98:0x02bd->B:170:0x0449, LOOP_START, PHI: r6 r7 r14 r21 r24 r34
      0x02bd: PHI (r6v43 int) = (r6v42 int), (r6v44 int) binds: [B:97:0x02bb, B:170:0x0449] A[DONT_GENERATE, DONT_INLINE]
      0x02bd: PHI (r7v30 int) = (r7v29 int), (r7v31 int) binds: [B:97:0x02bb, B:170:0x0449] A[DONT_GENERATE, DONT_INLINE]
      0x02bd: PHI (r14v8 int) = (r14v6 int), (r14v11 int) binds: [B:97:0x02bb, B:170:0x0449] A[DONT_GENERATE, DONT_INLINE]
      0x02bd: PHI (r21v20 long) = (r21v19 long), (r21v23 long) binds: [B:97:0x02bb, B:170:0x0449] A[DONT_GENERATE, DONT_INLINE]
      0x02bd: PHI (r24v7 int) = (r24v6 int), (r24v8 int) binds: [B:97:0x02bb, B:170:0x0449] A[DONT_GENERATE, DONT_INLINE]
      0x02bd: PHI (r34v3 int) = (r34v2 int), (r34v4 int) binds: [B:97:0x02bb, B:170:0x0449] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList A03(DrmInitData drmInitData, Function function, Pbf pbf, QYW qyw, long j, boolean z) {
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
        Pbe pbeA01;
        long[] jArr;
        long[] jArr2;
        C52798PtY c52798PtY;
        Pbe pbeA012;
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
        int iA0F;
        byte[] bArrA1B;
        int i10;
        String strA0V2;
        int i11;
        boolean zA0C;
        int iA032;
        int iA033;
        int iA01;
        int iA034;
        boolean zA1P;
        int iA035;
        int i12;
        int i13;
        C54686RIk c54686RIk;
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
        QOX qox;
        int length;
        C52566PpZ c52566PpZ = null;
        long jA0L = 0;
        long jA0L2 = 0;
        long jA0L3 = 0;
        long jA0L4 = 0;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        int i16 = 0;
        while (true) {
            List list = pbf.A01;
            int i17 = i16;
            if (i17 >= list.size()) {
                return arrayListA0t;
            }
            Pbf pbf2 = (Pbf) list.get(i17);
            if (((QMm) pbf2).A00 == 1953653099) {
                Pbe pbeA013 = pbf.A01(1836476516);
                AbstractC116205dI.A01(pbeA013);
                Pbf pbfA00 = pbf2.A00(1835297121);
                AbstractC116205dI.A01(pbfA00);
                Pbe pbeA014 = pbfA00.A01(1751411826);
                AbstractC116205dI.A01(pbeA014);
                int iA0C3 = AbstractC50865Og0.A0C(pbeA014.A00, 16);
                if (iA0C3 == 1936684398) {
                    i = 1;
                } else if (iA0C3 == 1986618469) {
                    i = 2;
                } else if (iA0C3 == 1952807028 || iA0C3 == 1935832172 || iA0C3 == 1937072756 || iA0C3 == 1668047728) {
                    i = 3;
                } else {
                    i = -1;
                    if (iA0C3 == 1835365473) {
                        i = 5;
                    }
                }
                if (i == -1) {
                    c52798PtY = null;
                } else {
                    Pbe pbeA015 = pbf2.A01(1953196132);
                    AbstractC116205dI.A01(pbeA015);
                    C6OJ c6oj2 = pbeA015.A00;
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
                                if (j != -9223372036854775807L) {
                                    j2 = j;
                                }
                                long j7 = A01(pbeA013.A00).A02;
                                long jA0D2 = j2 != -9223372036854775807L ? Util.A0D(j2, j7) : -9223372036854775807L;
                                Pbf pbfA002 = pbfA00.A00(1835626086);
                                AbstractC116205dI.A01(pbfA002);
                                Pbf pbfA003 = pbfA002.A00(1937007212);
                                AbstractC116205dI.A01(pbfA003);
                                Pbe pbeA016 = pbfA00.A01(1835296868);
                                AbstractC116205dI.A01(pbeA016);
                                c6oj = pbeA016.A00;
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
                                        pbeA01 = pbfA003.A01(1937011556);
                                        if (pbeA01 != null) {
                                            throw AbstractC50864Ofz.A0Y("Malformed sample table (stbl) missing sample description (stsd)", null);
                                        }
                                        C6OJ c6oj3 = pbeA01.A00;
                                        int iA0C4 = AbstractC50865Og0.A0C(c6oj3, 12);
                                        C132756Mc c132756McA0O = null;
                                        int i22 = 0;
                                        QK3[] qk3Arr = new QK3[iA0C4];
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
                                                        drmInitDataA00 = drmInitData == null ? null : drmInitData.A00(((QK3) pairA00.second).A02);
                                                        qk3Arr[i24] = pairA00.second;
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
                                                C52621PqS c52621PqSA02 = null;
                                                C52661Pr9 c52661Pr9 = null;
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
                                                            C53510QKv c53510QKvA00 = C53510QKv.A00(c6oj3);
                                                            listBuild = c53510QKvA00.A0B;
                                                            i22 = c53510QKvA00.A08;
                                                            if (!z6) {
                                                                fA0A = c53510QKvA00.A00;
                                                            }
                                                            str4 = c53510QKvA00.A0A;
                                                            i28 = c53510QKvA00.A07;
                                                            iA012 = c53510QKvA00.A04;
                                                            i32 = c53510QKvA00.A03;
                                                            iA02 = c53510QKvA00.A05;
                                                            iA0A3 = c53510QKvA00.A02;
                                                            i33 = c53510QKvA00.A01;
                                                            str2 = "video/avc";
                                                        } else if (iA06 == 1752589123) {
                                                            A04(AnonymousClass001.A1T(str2), null);
                                                            c6oj3.A0X(i34 + 8);
                                                            QL2 ql2A00 = QL2.A00(c6oj3, null, false);
                                                            listBuild = ql2A00.A0E;
                                                            i22 = ql2A00.A0A;
                                                            if (!z6) {
                                                                fA0A = ql2A00.A00;
                                                            }
                                                            i28 = ql2A00.A08;
                                                            i29 = ql2A00.A09;
                                                            str4 = ql2A00.A0D;
                                                            int i35 = ql2A00.A0B;
                                                            if (i35 != -1) {
                                                                i27 = i35;
                                                            }
                                                            i30 = ql2A00.A07;
                                                            i31 = ql2A00.A06;
                                                            iA012 = ql2A00.A04;
                                                            i32 = ql2A00.A03;
                                                            iA02 = ql2A00.A05;
                                                            iA0A3 = ql2A00.A02;
                                                            i33 = ql2A00.A01;
                                                            c52661Pr9 = ql2A00.A0C;
                                                            str2 = "video/hevc";
                                                        } else if (iA06 == 1818785347) {
                                                            A04("video/hevc".equals(str2), "lhvC must follow hvcC atom");
                                                            if (c52661Pr9 != null) {
                                                                boolean z7 = c52661Pr9.A00.size() >= 2;
                                                                A04(z7, "must have at least two layers");
                                                                c6oj3.A0X(i34 + 8);
                                                                AbstractC116205dI.A01(c52661Pr9);
                                                                QL2 ql2A002 = QL2.A00(c6oj3, c52661Pr9, true);
                                                                A04(AnonymousClass001.A1P(i22, ql2A002.A0A), "nalUnitLengthFieldLength must be same for both hvcC and lhvC atoms");
                                                                if (ql2A002.A04 != -1) {
                                                                    A04(AnonymousClass001.A1P(iA012, ql2A002.A04), "colorSpace must be the same for both views");
                                                                }
                                                                if (ql2A002.A03 != -1) {
                                                                    A04(AnonymousClass001.A1P(i32, ql2A002.A03), "colorRange must be the same for both views");
                                                                }
                                                                if (ql2A002.A05 != -1) {
                                                                    A04(AnonymousClass001.A1P(iA02, ql2A002.A05), "colorTransfer must be the same for both views");
                                                                }
                                                                A04(AnonymousClass001.A1P(iA0A3, ql2A002.A02), "bitdepthLuma must be the same for both views");
                                                                A04(AnonymousClass001.A1P(i33, ql2A002.A01), "bitdepthChroma must be the same for both views");
                                                                if (listBuild == null) {
                                                                    throw C152217Ae.A00("initializationData must be already set from hvcC atom");
                                                                }
                                                                ImmutableList.Builder builder = ImmutableList.builder();
                                                                builder.addAll(listBuild);
                                                                listBuild = C1C4.A02(builder, ql2A002.A0E);
                                                                str4 = ql2A002.A0D;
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
                                                                                c52566PpZ = new C52566PpZ();
                                                                                c52566PpZ.A01 = zA1P2;
                                                                                c52566PpZ.A02 = zA1P3;
                                                                                c52566PpZ.A00 = z9;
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
                                                                if (c52661Pr9 == null || c52661Pr9.A00.size() < 2) {
                                                                    if (i27 == -1) {
                                                                        i27 = 4;
                                                                        if (c52566PpZ.A00) {
                                                                            i27 = 5;
                                                                        }
                                                                    }
                                                                } else if (c52566PpZ.A01) {
                                                                    boolean z10 = c52566PpZ.A02;
                                                                    A04(z10, "both eye views must be marked as available");
                                                                    A04(!c52566PpZ.A00, "for MV-HEVC, eye_views_reversed must be set to false");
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
                                                            QI6 qi6A00 = QI6.A00(c6oj3);
                                                            if (qi6A00 != null) {
                                                                str4 = qi6A00.A01;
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
                                                            if (str2.equals("video/x-vnd.on2.vp9")) {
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
                                                            c52621PqSA02 = A02(c6oj3, i34);
                                                            str2 = c52621PqSA02.A02;
                                                            byte[] bArr = c52621PqSA02.A03;
                                                            if (bArr != null) {
                                                                listBuild = ImmutableList.m411of((Object) bArr);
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
                                                                AbstractC116545dq.A04("BoxParsers", AbstractC10760Rg.A0Z("Unsupported color type: ", QMm.A00(iA067)));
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
                                                                if (c52621PqSA02 != null) {
                                                                    c133136NoA0K.A03 = C1TD.A01(c52621PqSA02.A00);
                                                                    j3 = c52621PqSA02.A01;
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
                                                        drmInitDataA002 = drmInitData == null ? null : drmInitData.A00(((QK3) pairA002.second).A02);
                                                        qk3Arr[i24] = pairA002.second;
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
                                                C52621PqS c52621PqSA022 = null;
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
                                                        byte[] bArr2 = new byte[iA0G7];
                                                        c6oj3.A0a(bArr2, i12, iA0G7);
                                                        listM411of = listM411of == null ? ImmutableList.m411of((Object) bArr2) : ImmutableList.m412of((Object) bArr2, listM411of.get(i12));
                                                    } else if (iA068 == 1835557200) {
                                                        int iA09 = AbstractC50865Og0.A09(c6oj3, i46 + 8);
                                                        if (iA09 > 0) {
                                                            byte[] bArr3 = new byte[iA09];
                                                            c6oj3.A0a(bArr3, 0, iA09);
                                                            listM411of = listM411of == null ? ImmutableList.m411of((Object) bArr3) : ImmutableList.m412of(listM411of.get(0), (Object) bArr3);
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
                                                            int i47 = QVV.A03[c133336OjA0L.A03(2)];
                                                            c133336OjA0L.A07(8);
                                                            int i48 = QVV.A02[c133336OjA0L.A03(3)];
                                                            if (c133336OjA0L.A03(1) != 0) {
                                                                i48++;
                                                            }
                                                            int i49 = QVV.A00[c133336OjA0L.A03(5)] * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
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
                                                            int i50 = QVV.A03[AbstractC50865Og0.A08(c133336OjA0L2, 3, 2)];
                                                            c133336OjA0L2.A07(10);
                                                            int i51 = QVV.A02[c133336OjA0L2.A03(3)];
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
                                                                QKc qKc = new QKc();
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
                                                                    qKc.A04 = iA033;
                                                                    if (zA0C || zA1P || iA032 != 6) {
                                                                        qKc.A01 = c133336OjA0L3.A03(3);
                                                                        AbstractC50866Og1.A1C(c133336OjA0L3, 5);
                                                                        c133336OjA0L3.A07(2);
                                                                        if (iA0318 == 1 && (iA033 == 1 || iA033 == 2)) {
                                                                            c133336OjA0L3.A07(2);
                                                                        }
                                                                        c133336OjA0L3.A07(5);
                                                                        c133336OjA0L3.A07(10);
                                                                        if (iA0318 == 1) {
                                                                            if (iA033 > 0) {
                                                                                qKc.A06 = c133336OjA0L3.A0C();
                                                                            }
                                                                            if (qKc.A06) {
                                                                                if ((iA033 == 1 || iA033 == 2) && (iA035 = c133336OjA0L3.A03(5)) >= 0 && iA035 <= 15) {
                                                                                    qKc.A00 = iA035;
                                                                                    if (iA035 >= 11 && iA035 <= 14) {
                                                                                        qKc.A05 = c133336OjA0L3.A0C();
                                                                                        qKc.A03 = c133336OjA0L3.A03(2);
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
                                                                                    for (int i54 = 0; i54 < iA0321; i54++) {
                                                                                        c133336OjA0L3.A07(8);
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        if (zA0C || zA1P) {
                                                                            if (iA033 != 0) {
                                                                                AbstractC53964Qk0.A02(c133336OjA0L3, qKc);
                                                                            } else {
                                                                                AbstractC53964Qk0.A01(c133336OjA0L3, qKc);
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
                                                                                    for (int i55 = 0; i55 < iA0322; i55++) {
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
                                                                            if (qKc.A06 || qKc.A00 != -1) {
                                                                                if (qKc.A06) {
                                                                                    i11 = qKc.A02 + 1;
                                                                                    if (qKc.A01 == 4 && i11 == 17) {
                                                                                        i11 = 21;
                                                                                    }
                                                                                    String str7 = String.format(Locale.US, "ac-4.%02d.%02d.%02d", AbstractC44815L6u.A1Z(Integer.valueOf(iA0319), qKc.A04, qKc.A01));
                                                                                    C133136No c133136NoA0M = AbstractC50863Ofy.A0M();
                                                                                    c133136NoA0M.A0W = string3;
                                                                                    c133136NoA0M.A02("audio/ac4");
                                                                                    AbstractC50866Og1.A1A(drmInitDataA002, c133136NoA0M, str, i11, i52);
                                                                                    c133136NoA0M.A0U = str7;
                                                                                    c132756McA0O = AbstractC50863Ofy.A0O(c133136NoA0M);
                                                                                } else {
                                                                                    int i56 = qKc.A00;
                                                                                    boolean z14 = qKc.A05;
                                                                                    int i57 = qKc.A03;
                                                                                    switch (i56) {
                                                                                        case 0:
                                                                                            i11 = 1;
                                                                                            break;
                                                                                        case 1:
                                                                                            i11 = 2;
                                                                                            break;
                                                                                        case 2:
                                                                                            i11 = 3;
                                                                                            break;
                                                                                        case 3:
                                                                                            i11 = 5;
                                                                                            break;
                                                                                        case 4:
                                                                                            i11 = 6;
                                                                                            break;
                                                                                        case 5:
                                                                                        case 7:
                                                                                        case 9:
                                                                                            i11 = 7;
                                                                                            break;
                                                                                        case 6:
                                                                                        case 8:
                                                                                        case 10:
                                                                                            i11 = 8;
                                                                                            break;
                                                                                        case 11:
                                                                                            i11 = 11;
                                                                                            break;
                                                                                        case 12:
                                                                                            i11 = 12;
                                                                                            break;
                                                                                        case 13:
                                                                                            i11 = 13;
                                                                                            break;
                                                                                        case 14:
                                                                                            i11 = 14;
                                                                                            break;
                                                                                        case 15:
                                                                                            i11 = 24;
                                                                                            break;
                                                                                        default:
                                                                                            i11 = -1;
                                                                                            break;
                                                                                    }
                                                                                    if (i56 == 11 || i56 == 12 || i56 == 13 || i56 == 14) {
                                                                                        if (!z14) {
                                                                                            i11 -= 2;
                                                                                        }
                                                                                        if (i57 == 0) {
                                                                                            i11 -= 4;
                                                                                        } else if (i57 == 1) {
                                                                                            i11 -= 2;
                                                                                        }
                                                                                    }
                                                                                }
                                                                                if (i11 <= 0) {
                                                                                    strA0V2 = "Can't determine channel count of presentation.";
                                                                                }
                                                                                String str72 = String.format(Locale.US, "ac-4.%02d.%02d.%02d", AbstractC44815L6u.A1Z(Integer.valueOf(iA0319), qKc.A04, qKc.A01));
                                                                                C133136No c133136NoA0M2 = AbstractC50863Ofy.A0M();
                                                                                c133136NoA0M2.A0W = string3;
                                                                                c133136NoA0M2.A02("audio/ac4");
                                                                                AbstractC50866Og1.A1A(drmInitDataA002, c133136NoA0M2, str, i11, i52);
                                                                                c133136NoA0M2.A0U = str72;
                                                                                c132756McA0O = AbstractC50863Ofy.A0O(c133136NoA0M2);
                                                                            } else {
                                                                                strA0V2 = AbstractC10760Rg.A0V("Can't determine channel mode of presentation ", i53);
                                                                            }
                                                                        } else {
                                                                            c133336OjA0L3.A05();
                                                                            if (iA032 == 0 || iA032 == 1 || iA032 == 2) {
                                                                                int i58 = 0;
                                                                                if (iA033 == 0) {
                                                                                    do {
                                                                                        AbstractC53964Qk0.A01(c133336OjA0L3, qKc);
                                                                                        i58++;
                                                                                    } while (i58 < 2);
                                                                                } else {
                                                                                    do {
                                                                                        AbstractC53964Qk0.A02(c133336OjA0L3, qKc);
                                                                                        i58++;
                                                                                    } while (i58 < 2);
                                                                                }
                                                                            } else if (iA032 == 3 || iA032 == 4) {
                                                                                int i59 = 0;
                                                                                if (iA033 == 0) {
                                                                                    do {
                                                                                        AbstractC53964Qk0.A01(c133336OjA0L3, qKc);
                                                                                        i59++;
                                                                                    } while (i59 < 3);
                                                                                } else {
                                                                                    do {
                                                                                        AbstractC53964Qk0.A02(c133336OjA0L3, qKc);
                                                                                        i59++;
                                                                                    } while (i59 < 3);
                                                                                }
                                                                            } else if (iA032 != 5) {
                                                                                int iA0323 = c133336OjA0L3.A03(7);
                                                                                for (int i60 = 0; i60 < iA0323; i60++) {
                                                                                    c133336OjA0L3.A07(8);
                                                                                }
                                                                            } else if (iA033 != 0) {
                                                                                int iA0324 = c133336OjA0L3.A03(3);
                                                                                for (int i61 = 0; i61 < iA0324 + 2; i61++) {
                                                                                    AbstractC53964Qk0.A02(c133336OjA0L3, qKc);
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
                                                                            if (qKc.A06) {
                                                                            }
                                                                            if (qKc.A06) {
                                                                            }
                                                                            if (i11 <= 0) {
                                                                            }
                                                                            String str722 = String.format(Locale.US, "ac-4.%02d.%02d.%02d", AbstractC44815L6u.A1Z(Integer.valueOf(iA0319), qKc.A04, qKc.A01));
                                                                            C133136No c133136NoA0M22 = AbstractC50863Ofy.A0M();
                                                                            c133136NoA0M22.A0W = string3;
                                                                            c133136NoA0M22.A02("audio/ac4");
                                                                            AbstractC50866Og1.A1A(drmInitDataA002, c133136NoA0M22, str, i11, i52);
                                                                            c133136NoA0M22.A0U = str722;
                                                                            c132756McA0O = AbstractC50863Ofy.A0O(c133136NoA0M22);
                                                                        }
                                                                    }
                                                                    int iA0325 = c133336OjA0L3.A03(7);
                                                                    for (int i62 = 0; i62 < iA0325; i62++) {
                                                                        c133336OjA0L3.A07(15);
                                                                    }
                                                                    if (iA033 > 0) {
                                                                    }
                                                                    c133336OjA0L3.A04();
                                                                    if (iA0318 == 1) {
                                                                    }
                                                                    if (qKc.A06) {
                                                                    }
                                                                    if (qKc.A06) {
                                                                    }
                                                                    if (i11 <= 0) {
                                                                    }
                                                                    String str7222 = String.format(Locale.US, "ac-4.%02d.%02d.%02d", AbstractC44815L6u.A1Z(Integer.valueOf(iA0319), qKc.A04, qKc.A01));
                                                                    C133136No c133136NoA0M222 = AbstractC50863Ofy.A0M();
                                                                    c133136NoA0M222.A0W = string3;
                                                                    c133136NoA0M222.A02("audio/ac4");
                                                                    AbstractC50866Og1.A1A(drmInitDataA002, c133136NoA0M222, str, i11, i52);
                                                                    c133136NoA0M222.A0U = str7222;
                                                                    c132756McA0O = AbstractC50863Ofy.A0O(c133136NoA0M222);
                                                                }
                                                                if (qKc.A06) {
                                                                }
                                                                if (i11 <= 0) {
                                                                }
                                                                String str72222 = String.format(Locale.US, "ac-4.%02d.%02d.%02d", AbstractC44815L6u.A1Z(Integer.valueOf(iA0319), qKc.A04, qKc.A01));
                                                                C133136No c133136NoA0M2222 = AbstractC50863Ofy.A0M();
                                                                c133136NoA0M2222.A0W = string3;
                                                                c133136NoA0M2222.A02("audio/ac4");
                                                                AbstractC50866Og1.A1A(drmInitDataA002, c133136NoA0M2222, str, i11, i52);
                                                                c133136NoA0M2222.A0U = str72222;
                                                                c132756McA0O = AbstractC50863Ofy.A0O(c133136NoA0M2222);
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
                                                            int i63 = iA0C8 - 8;
                                                            byte[] bArr4 = A00;
                                                            int length2 = bArr4.length;
                                                            byte[] bArrCopyOf = Arrays.copyOf(bArr4, length2 + i63);
                                                            c6oj3.A0X(i46 + 8);
                                                            c6oj3.A0a(bArrCopyOf, length2, i63);
                                                            listM411of = AbstractC53283QAk.A00(bArrCopyOf);
                                                        } else {
                                                            if (iA068 == 1684425825) {
                                                                iA0F = iA0C8 - 12;
                                                                bArrA1B = AbstractC50867Og2.A1B(c6oj3, iA0F, i46);
                                                                i10 = 4;
                                                            } else if (iA068 == 1634492771) {
                                                                byte[] bArrA1a2 = AbstractC50866Og1.A1a(c6oj3, iA0C8, i46);
                                                                C6OJ c6ojA0P2 = AbstractC50865Og0.A0P(bArrA1a2);
                                                                Pair pairCreate = Pair.create(Integer.valueOf(AbstractC50865Og0.A0A(c6ojA0P2, 20)), Integer.valueOf(AbstractC50865Og0.A09(c6ojA0P2, 9)));
                                                                iA0C = AbstractC50864Ofz.A07(pairCreate);
                                                                iA0G2 = AbstractC50864Ofz.A06(pairCreate);
                                                                listM411of = ImmutableList.m411of((Object) bArrA1a2);
                                                            } else if (iA068 == 1767990114) {
                                                                c6oj3.A0X(i46 + 8 + 1);
                                                                iA0F = c6oj3.A0F();
                                                                bArrA1B = new byte[iA0F];
                                                                i10 = 0;
                                                            } else if (iA068 == 1885564227) {
                                                                ByteOrder byteOrder = (AbstractC50865Og0.A09(c6oj3, i46 + 12) & 1) != 0 ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN;
                                                                int iA0B11 = c6oj3.A0B();
                                                                if (iA065 == 1768973165) {
                                                                    iA05 = Util.A05(byteOrder, iA0B11);
                                                                    i9 = -1;
                                                                } else if (iA065 == 1718641517 && iA0B11 == 32) {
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
                                                            c6oj3.A0a(bArrA1B, i10, iA0F);
                                                            listM411of = ImmutableList.m411of((Object) bArrA1B);
                                                        }
                                                        if (i8 != -1) {
                                                            c52621PqSA022 = A02(c6oj3, i8);
                                                            str3 = c52621PqSA022.A02;
                                                            byte[] bArr5 = c52621PqSA022.A03;
                                                            if (bArr5 != null) {
                                                                if ("audio/vorbis".equals(str3)) {
                                                                    C6OJ c6ojA0P3 = AbstractC50865Og0.A0P(bArr5);
                                                                    c6ojA0P3.A0Y(1);
                                                                    int i64 = 0;
                                                                    while (c6ojA0P3.A05() > 0 && (c6ojA0P3.A02[c6ojA0P3.A01] & 255) == 255) {
                                                                        i64 += 255;
                                                                        c6ojA0P3.A0Y(1);
                                                                    }
                                                                    int iA0B12 = i64 + c6ojA0P3.A0B();
                                                                    int i65 = 0;
                                                                    while (c6ojA0P3.A05() > 0 && (c6ojA0P3.A02[c6ojA0P3.A01] & 255) == 255) {
                                                                        i65 += 255;
                                                                        c6ojA0P3.A0Y(1);
                                                                    }
                                                                    int iA0B13 = i65 + c6ojA0P3.A0B();
                                                                    byte[] bArr6 = new byte[iA0B12];
                                                                    int i66 = c6ojA0P3.A01;
                                                                    System.arraycopy(bArr5, i66, bArr6, 0, iA0B12);
                                                                    int i67 = i66 + iA0B12 + iA0B13;
                                                                    int length3 = bArr5.length - i67;
                                                                    byte[] bArr7 = new byte[length3];
                                                                    System.arraycopy(bArr5, i67, bArr7, 0, length3);
                                                                    listM411of = ImmutableList.m412of((Object) bArr6, (Object) bArr7);
                                                                } else {
                                                                    if ("audio/mp4a-latm".equals(str3)) {
                                                                        C52564PpX c52564PpXA01 = AbstractC53838Qh3.A01(new C133336Oj(bArr5), false);
                                                                        iA0C = c52564PpXA01.A01;
                                                                        iA0G2 = c52564PpXA01.A00;
                                                                        str5 = c52564PpXA01.A02;
                                                                    }
                                                                    listM411of = ImmutableList.m411of((Object) bArr5);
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
                                                    if (c52621PqSA022 != null) {
                                                        c133136NoA0K3.A03 = C1TD.A01(c52621PqSA022.A00);
                                                        j4 = c52621PqSA022.A01;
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
                                            } else if (iA065 == 1414810956 || iA065 == 1954034535 || iA065 == 2004251764 || iA065 == 1937010800 || iA065 == 1664495672) {
                                                c6oj3.A0X(i25 + 8 + 8);
                                                String str8 = "application/ttml+xml";
                                                ImmutableList immutableListM411of = null;
                                                long j8 = Long.MAX_VALUE;
                                                if (iA065 != 1414810956) {
                                                    if (iA065 == 1954034535) {
                                                        immutableListM411of = ImmutableList.m411of((Object) AbstractC50866Og1.A1Z(c6oj3, (iA064 - 8) - 8));
                                                        str8 = "application/x-quicktime-tx3g";
                                                    } else if (iA065 == 2004251764) {
                                                        str8 = "application/x-mp4-vtt";
                                                    } else if (iA065 == 1937010800) {
                                                        j8 = 0;
                                                    } else {
                                                        if (iA065 != 1664495672) {
                                                            throw AbstractC50863Ofy.A0g();
                                                        }
                                                        i23 = 1;
                                                        str8 = "application/x-mp4-cea-608";
                                                    }
                                                }
                                                C133136No c133136NoA0K4 = AbstractC50866Og1.A0K(str8, iA0B);
                                                c133136NoA0K4.A0Y = str;
                                                c133136NoA0K4.A0P = j8;
                                                c133136NoA0K4.A0a = immutableListM411of;
                                                c132756McA0O = AbstractC50863Ofy.A0O(c133136NoA0K4);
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
                                        Pbf pbfA004 = pbf2.A00(1701082227);
                                        if (pbfA004 == null || (pbeA012 = pbfA004.A01(1701606260)) == null) {
                                            jArr = null;
                                            jArr2 = null;
                                            if (c132756McA0O != null) {
                                                c52798PtY = null;
                                            } else {
                                                if (iA0A2 != 0) {
                                                    C54195Qy7 c54195Qy7 = new C54195Qy7();
                                                    c54195Qy7.A00 = iA0A2;
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    C133136No c133136NoA0N = AbstractC50863Ofy.A0N(c132756McA0O);
                                                    C6OY c6oy = c132756McA0O.A0U;
                                                    InterfaceC164057lV[] interfaceC164057lVArr = {c54195Qy7};
                                                    c133136NoA0N.A0S = c6oy != null ? c6oy.A00(interfaceC164057lVArr) : new C6OY(interfaceC164057lVArr);
                                                    c132756McA0O = AbstractC50863Ofy.A0O(c133136NoA0N);
                                                }
                                                c52798PtY = new C52798PtY();
                                                c52798PtY.A00 = iA0B;
                                                c52798PtY.A03 = i;
                                                c52798PtY.A07 = jA0L5;
                                                c52798PtY.A06 = j7;
                                                c52798PtY.A04 = jA0D2;
                                                c52798PtY.A05 = jA0D;
                                                c52798PtY.A08 = c132756McA0O;
                                                c52798PtY.A02 = i23;
                                                c52798PtY.A0B = qk3Arr;
                                                c52798PtY.A01 = i22;
                                                c52798PtY.A09 = jArr;
                                                c52798PtY.A0A = jArr2;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            }
                                        } else {
                                            C6OJ c6oj4 = pbeA012.A00;
                                            int iA073 = AbstractC50866Og1.A07(c6oj4);
                                            int iA0E4 = c6oj4.A0E();
                                            long[] jArr4 = new long[iA0E4];
                                            long[] jArr5 = new long[iA0E4];
                                            for (int i68 = 0; i68 < iA0E4; i68++) {
                                                jArr4[i68] = iA073 == 1 ? c6oj4.A0M() : c6oj4.A0L();
                                                jArr5[i68] = iA073 == 1 ? c6oj4.A0K() : c6oj4.A06();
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
                                pbeA01 = pbfA003.A01(1937011556);
                                if (pbeA01 != null) {
                                }
                            }
                            i2 = 0;
                            if (j != -9223372036854775807L) {
                            }
                            long j72 = A01(pbeA013.A00).A02;
                            if (j2 != -9223372036854775807L) {
                            }
                            Pbf pbfA0022 = pbfA00.A00(1835626086);
                            AbstractC116205dI.A01(pbfA0022);
                            Pbf pbfA0032 = pbfA0022.A00(1937007212);
                            AbstractC116205dI.A01(pbfA0032);
                            Pbe pbeA0162 = pbfA00.A01(1835296868);
                            AbstractC116205dI.A01(pbeA0162);
                            c6oj = pbeA0162.A00;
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
                                pbeA01 = pbfA0032.A01(1937011556);
                                if (pbeA01 != null) {
                                }
                            } while (i5 < 3);
                            str = new String(cArr);
                            pbeA01 = pbfA0032.A01(1937011556);
                            if (pbeA01 != null) {
                            }
                        } else {
                            if (iA062 == -65536 && (iA0B3 == 65536 || iA0B3 == -65536)) {
                                i2 = 270;
                                if (iA063 != 0) {
                                }
                                if (j != -9223372036854775807L) {
                                }
                                long j722 = A01(pbeA013.A00).A02;
                                if (j2 != -9223372036854775807L) {
                                }
                                Pbf pbfA00222 = pbfA00.A00(1835626086);
                                AbstractC116205dI.A01(pbfA00222);
                                Pbf pbfA00322 = pbfA00222.A00(1937007212);
                                AbstractC116205dI.A01(pbfA00322);
                                Pbe pbeA01622 = pbfA00.A01(1835296868);
                                AbstractC116205dI.A01(pbeA01622);
                                c6oj = pbeA01622.A00;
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
                                    pbeA01 = pbfA00322.A01(1937011556);
                                    if (pbeA01 != null) {
                                    }
                                } while (i5 < 3);
                                str = new String(cArr);
                                pbeA01 = pbfA00322.A01(1937011556);
                                if (pbeA01 != null) {
                                }
                            }
                            i2 = 0;
                            if (j != -9223372036854775807L) {
                            }
                            long j7222 = A01(pbeA013.A00).A02;
                            if (j2 != -9223372036854775807L) {
                            }
                            Pbf pbfA002222 = pbfA00.A00(1835626086);
                            AbstractC116205dI.A01(pbfA002222);
                            Pbf pbfA003222 = pbfA002222.A00(1937007212);
                            AbstractC116205dI.A01(pbfA003222);
                            Pbe pbeA016222 = pbfA00.A01(1835296868);
                            AbstractC116205dI.A01(pbeA016222);
                            c6oj = pbeA016222.A00;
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
                                pbeA01 = pbfA003222.A01(1937011556);
                                if (pbeA01 != null) {
                                }
                            } while (i5 < 3);
                            str = new String(cArr);
                            pbeA01 = pbfA003222.A01(1937011556);
                            if (pbeA01 != null) {
                            }
                        }
                    } else if ((iA0B2 == -65536 || iA0B2 == 65536) && iA062 == 0 && iA0B3 == 0) {
                        i2 = 180;
                        if (iA063 != -65536) {
                            i2 = 0;
                        }
                        if (j != -9223372036854775807L) {
                        }
                        long j72222 = A01(pbeA013.A00).A02;
                        if (j2 != -9223372036854775807L) {
                        }
                        Pbf pbfA0022222 = pbfA00.A00(1835626086);
                        AbstractC116205dI.A01(pbfA0022222);
                        Pbf pbfA0032222 = pbfA0022222.A00(1937007212);
                        AbstractC116205dI.A01(pbfA0032222);
                        Pbe pbeA0162222 = pbfA00.A01(1835296868);
                        AbstractC116205dI.A01(pbeA0162222);
                        c6oj = pbeA0162222.A00;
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
                            pbeA01 = pbfA0032222.A01(1937011556);
                            if (pbeA01 != null) {
                            }
                        } while (i5 < 3);
                        str = new String(cArr);
                        pbeA01 = pbfA0032222.A01(1937011556);
                        if (pbeA01 != null) {
                        }
                    }
                }
                C52798PtY c52798PtYA00 = (C52798PtY) function.apply(c52798PtY);
                if (c52798PtYA00 != null) {
                    Pbf pbfA005 = pbf2.A00(1835297121);
                    AbstractC116205dI.A01(pbfA005);
                    Pbf pbfA006 = pbfA005.A00(1835626086);
                    AbstractC116205dI.A01(pbfA006);
                    Pbf pbfA007 = pbfA006.A00(1937007212);
                    AbstractC116205dI.A01(pbfA007);
                    Pbe pbeA017 = pbfA007.A01(1937011578);
                    if (pbeA017 != null) {
                        C132756Mc c132756Mc = c52798PtYA00.A08;
                        C54685RIj c54685RIj = new C54685RIj();
                        C6OJ c6oj5 = pbeA017.A00;
                        c54685RIj.A02 = c6oj5;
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
                            c54685RIj.A00 = iA0A5;
                            c54685RIj.A01 = c6oj5.A0E();
                            c54686RIk = c54685RIj;
                        } else {
                            if (iA0A5 == 0) {
                            }
                            c54685RIj.A00 = iA0A5;
                            c54685RIj.A01 = c6oj5.A0E();
                            c54686RIk = c54685RIj;
                        }
                    } else {
                        Pbe pbeA018 = pbfA007.A01(1937013298);
                        if (pbeA018 == null) {
                            throw AbstractC50864Ofz.A0Y("Track has no sample table size information", null);
                        }
                        C54686RIk c54686RIk2 = new C54686RIk();
                        C6OJ c6oj6 = pbeA018.A00;
                        c54686RIk2.A02 = c6oj6;
                        i13 = 12;
                        c54686RIk2.A00 = AbstractC50865Og0.A0A(c6oj6, 12) & 255;
                        c54686RIk2.A01 = c6oj6.A0E();
                        c54686RIk = c54686RIk2;
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    int iBBY = c54686RIk.BBY();
                    if (iBBY == 0) {
                        qox = new QOX(c52798PtYA00, new int[0], new int[0], new long[0], new long[0], 0, 0L);
                    } else {
                        if (c52798PtYA00.A03 == 2) {
                            long j9 = c52798PtYA00.A05;
                            if (j9 > 0) {
                                float f = iBBY / (j9 / 1000000.0f);
                                C133136No c133136NoA0N2 = AbstractC50863Ofy.A0N(c52798PtYA00.A08);
                                c133136NoA0N2.A00 = f;
                                c52798PtYA00 = c52798PtYA00.A00(AbstractC50863Ofy.A0O(c133136NoA0N2));
                            }
                        }
                        Pbe pbeA019 = pbfA007.A01(1937007471);
                        if (pbeA019 == null) {
                            pbeA019 = pbfA007.A01(1668232756);
                            AbstractC116205dI.A01(pbeA019);
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        C6OJ c6oj7 = pbeA019.A00;
                        Pbe pbeA0110 = pbfA007.A01(1937011555);
                        AbstractC116205dI.A01(pbeA0110);
                        C6OJ c6oj8 = pbeA0110.A00;
                        Pbe pbeA0111 = pbfA007.A01(1937011827);
                        AbstractC116205dI.A01(pbeA0111);
                        C6OJ c6oj9 = pbeA0111.A00;
                        Pbe pbeA0112 = pbfA007.A01(1937011571);
                        C6OJ c6oj10 = pbeA0112 != null ? pbeA0112.A00 : null;
                        Pbe pbeA0113 = pbfA007.A01(1668576371);
                        C6OJ c6oj11 = pbeA0113 != null ? pbeA0113.A00 : null;
                        int iA0E5 = 0;
                        int iA0E6 = 0;
                        int iA0A6 = AbstractC50865Og0.A0A(c6oj7, i13);
                        int iA0A7 = AbstractC50865Og0.A0A(c6oj8, i13);
                        A04(AbstractC93754aD.A1T(c6oj8.A06(), 1), "first_chunk must be 1");
                        int i69 = -1;
                        int iA0A8 = AbstractC50865Og0.A0A(c6oj9, i13) - 1;
                        int iA0E7 = c6oj9.A0E();
                        int iA0E8 = c6oj9.A0E();
                        int iA0A9 = c6oj11 != null ? AbstractC50865Og0.A0A(c6oj11, i13) : 0;
                        if (c6oj10 != null) {
                            iA0A = AbstractC50865Og0.A0A(c6oj10, i13);
                            if (iA0A > 0) {
                                iA0E = c6oj10.A0E() - 1;
                                iAoz = c54686RIk.Aoz();
                                C132756Mc c132756Mc2 = c52798PtYA00.A08;
                                String str9 = c132756Mc2.A0b;
                                if (iAoz == -1 && (("audio/raw".equals(str9) || "audio/g711-mlaw".equals(str9) || "audio/g711-alaw".equals(str9)) && iA0A8 == 0 && iA0A9 == 0 && iA0A == 0)) {
                                    long[] jArr6 = new long[iA0A6];
                                    int[] iArr3 = new int[iA0A6];
                                    while (true) {
                                        i69++;
                                        if (i69 == iA0A6) {
                                            long j10 = iA0E8;
                                            int i70 = Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED / iAoz;
                                            int i71 = 0;
                                            for (int i72 = 0; i72 < iA0A6; i72++) {
                                                i71 += ((iArr3[i72] + i70) - 1) / i70;
                                            }
                                            jArrCopyOf = new long[i71];
                                            iArrCopyOf = new int[i71];
                                            jArrCopyOf2 = new long[i71];
                                            iArrCopyOf2 = new int[i71];
                                            int i73 = 0;
                                            int i74 = 0;
                                            int i75 = 0;
                                            iMax = 0;
                                            for (int i76 = 0; i76 < iA0A6; i76++) {
                                                int i77 = iArr3[i76];
                                                long j11 = jArr6[i76];
                                                while (i77 > 0) {
                                                    int iMin = Math.min(i70, i77);
                                                    jArrCopyOf[i75] = j11;
                                                    int i78 = iAoz * iMin;
                                                    iArrCopyOf[i75] = i78;
                                                    i74 += i78;
                                                    iMax = Math.max(iMax, i78);
                                                    jArrCopyOf2[i75] = i73 * j10;
                                                    iArrCopyOf2[i75] = 1;
                                                    j11 += iArrCopyOf[i75];
                                                    i73 += iMin;
                                                    i77 -= iMin;
                                                    i75++;
                                                }
                                            }
                                            j6 = j10 * i73;
                                            j5 = i74;
                                        } else {
                                            long jA0M2 = z3 ? c6oj7.A0M() : c6oj7.A0L();
                                            if (i69 == iA0E5) {
                                                iA0E6 = c6oj8.A0E();
                                                c6oj8.A0Y(4);
                                                iA0A7--;
                                                iA0E5 = iA0A7 > 0 ? c6oj8.A0E() - 1 : -1;
                                            }
                                            jArr6[i69] = jA0M2;
                                            iArr3[i69] = iA0E6;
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
                                                i69++;
                                                if (i69 == iA0A6) {
                                                    AbstractC116545dq.A04("BoxParsers", "Unexpected end of chunk data");
                                                    jArrCopyOf = Arrays.copyOf(jArrCopyOf, i15);
                                                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, i15);
                                                    jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i15);
                                                    iArrCopyOf2 = Arrays.copyOf(iArrCopyOf2, i15);
                                                    iBBY = i15;
                                                    i14 = 0;
                                                } else {
                                                    jA0M = z3 ? c6oj7.A0M() : c6oj7.A0L();
                                                    if (i69 == iA0E5) {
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
                                            int iCkz = c54686RIk.Ckz();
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
                                                    StringBuilder sbA0k = AnonymousClass001.A0k();
                                                    sbA0k.append("Inconsistent stbl box for track ");
                                                    sbA0k.append(c52798PtYA00.A00);
                                                    AbstractC50867Og2.A14(sbA0k, iA0A, iA0E7, i14, iA0A8);
                                                    sbA0k.append(iA0E9);
                                                    AbstractC116545dq.A04("BoxParsers", AnonymousClass001.A0e(z4 ? ", ctts invalid" : "", sbA0k));
                                                }
                                            } else {
                                                c6oj11.A06();
                                                iA0A9--;
                                            }
                                        }
                                        z4 = true;
                                        if (iA0A != 0) {
                                            StringBuilder sbA0k2 = AnonymousClass001.A0k();
                                            sbA0k2.append("Inconsistent stbl box for track ");
                                            sbA0k2.append(c52798PtYA00.A00);
                                            AbstractC50867Og2.A14(sbA0k2, iA0A, iA0E7, i14, iA0A8);
                                            sbA0k2.append(iA0E9);
                                            AbstractC116545dq.A04("BoxParsers", AnonymousClass001.A0e(z4 ? ", ctts invalid" : "", sbA0k2));
                                        }
                                    } else {
                                        z4 = true;
                                        if (iA0A != 0) {
                                        }
                                    }
                                }
                                long j13 = c52798PtYA00.A05;
                                if (j13 > 0) {
                                    long jA0F = Util.A0F(RoundingMode.HALF_DOWN, j5 * 8, 1000000L, j13);
                                    if (jA0F > 0 && jA0F < 2147483647L) {
                                        C133136No c133136NoA0N3 = AbstractC50863Ofy.A0N(c132756Mc2);
                                        c133136NoA0N3.A03 = (int) jA0F;
                                        c52798PtYA00 = c52798PtYA00.A00(AbstractC50863Ofy.A0O(c133136NoA0N3));
                                    }
                                }
                                long j14 = c52798PtYA00.A07;
                                long jA0D3 = Util.A0D(j6, j14);
                                long[] jArr7 = c52798PtYA00.A09;
                                if (jArr7 == null) {
                                    Util.A0P(jArrCopyOf2, j14);
                                } else {
                                    int length4 = jArr7.length;
                                    if (length4 == 1 && c52798PtYA00.A03 == 1 && (length = jArrCopyOf2.length) >= 2) {
                                        long[] jArr8 = c52798PtYA00.A0A;
                                        AbstractC116205dI.A01(jArr8);
                                        long j15 = jArr8[0];
                                        long j16 = jArr7[0];
                                        long j17 = c52798PtYA00.A06;
                                        RoundingMode roundingMode = RoundingMode.DOWN;
                                        long jA0F2 = Util.A0F(roundingMode, j16, j14, j17) + j15;
                                        int i79 = length - 1;
                                        int iA04 = AbstractC50864Ofz.A04(4, i79, 0);
                                        int iA042 = AbstractC50864Ofz.A04(length - 4, i79, 0);
                                        long j18 = jArrCopyOf2[0];
                                        if (j18 <= j15 && j15 < jArrCopyOf2[iA04] && jArrCopyOf2[iA042] < jA0F2 && jA0F2 <= j6) {
                                            long j19 = c52798PtYA00.A08.A0L;
                                            long jA0F3 = Util.A0F(roundingMode, j15 - j18, j19, j14);
                                            long jA0F4 = Util.A0F(roundingMode, j6 - jA0F2, j19, j14);
                                            if ((jA0F3 != 0 || jA0F4 != 0) && jA0F3 <= 2147483647L && jA0F4 <= 2147483647L) {
                                                qyw.A00 = (int) jA0F3;
                                                qyw.A01 = (int) jA0F4;
                                                Util.A0P(jArrCopyOf2, j14);
                                                jA0D3 = Util.A0D(jArr7[0], j17);
                                            }
                                        }
                                    } else {
                                        if (length4 == 1) {
                                            if (jArr7[0] == 0) {
                                                long[] jArr9 = c52798PtYA00.A0A;
                                                AbstractC116205dI.A01(jArr9);
                                                long j20 = jArr9[0];
                                                for (int i80 = 0; i80 < jArrCopyOf2.length; i80++) {
                                                    jArrCopyOf2[i80] = Util.A0D(jArrCopyOf2[i80] - j20, j14);
                                                }
                                                jA0D3 = Util.A0D(j6 - j20, j14);
                                            }
                                        }
                                        int i81 = c52798PtYA00.A03;
                                        boolean zA1P4 = AnonymousClass001.A1P(i81, 1);
                                        int[] iArr4 = new int[length4];
                                        int[] iArr5 = new int[length4];
                                        long[] jArr10 = c52798PtYA00.A0A;
                                        AbstractC116205dI.A01(jArr10);
                                        boolean zA1U = false;
                                        int i82 = 0;
                                        int i83 = 0;
                                        for (int i84 = 0; i84 < length4; i84++) {
                                            long j21 = jArr10[i84];
                                            if (j21 != -1) {
                                                long jA0F5 = Util.A0F(RoundingMode.DOWN, jArr7[i84], j14, c52798PtYA00.A06);
                                                iArr4[i84] = Util.A07(jArrCopyOf2, j21, true);
                                                long j22 = j21 + jA0F5;
                                                iArr5[i84] = Util.A06(jArrCopyOf2, j22, zA1P4);
                                                int i85 = iArr4[i84];
                                                while (true) {
                                                    int i86 = iArr4[i84];
                                                    if (i86 < 0) {
                                                        iArr4[i84] = i85;
                                                        while (true) {
                                                            int i87 = iArr4[i84];
                                                            if (i87 < iArr5[i84] && (iArrCopyOf2[i87] & 1) == 0) {
                                                                iArr4[i84] = i87 + 1;
                                                            }
                                                        }
                                                    } else if ((iArrCopyOf2[i86] & 1) == 0) {
                                                        iArr4[i84] = i86 - 1;
                                                    }
                                                }
                                                if (i81 == 2 && iArr4[i84] != iArr5[i84]) {
                                                    while (true) {
                                                        int i88 = iArr5[i84];
                                                        if (i88 < jArrCopyOf2.length - 1 && jArrCopyOf2[i88 + 1] <= j22) {
                                                            iArr5[i84] = i88 + 1;
                                                        }
                                                    }
                                                }
                                                int i89 = iArr5[i84];
                                                int i90 = iArr4[i84];
                                                i82 += i89 - i90;
                                                zA1U |= AbstractC93754aD.A1U(i83, i90);
                                                i83 = i89;
                                            }
                                        }
                                        boolean zA1U2 = zA1U | AbstractC93754aD.A1U(i82, iBBY);
                                        if (zA1U2) {
                                            jArr3 = new long[i82];
                                            iArr = new int[i82];
                                            iMax = 0;
                                            iArr2 = new int[i82];
                                        } else {
                                            jArr3 = jArrCopyOf;
                                            iArr = iArrCopyOf;
                                            iArr2 = iArrCopyOf2;
                                        }
                                        long[] jArr11 = new long[i82];
                                        int i91 = 0;
                                        long j23 = 0;
                                        boolean z15 = false;
                                        for (int i92 = 0; i92 < length4; i92++) {
                                            long j24 = jArr10[i92];
                                            int i93 = iArr4[i92];
                                            int i94 = iArr5[i92];
                                            if (zA1U2) {
                                                int i95 = i94 - i93;
                                                System.arraycopy(jArrCopyOf, i93, jArr3, i91, i95);
                                                System.arraycopy(iArrCopyOf, i93, iArr, i91, i95);
                                                System.arraycopy(iArrCopyOf2, i93, iArr2, i91, i95);
                                            }
                                            while (i93 < i94) {
                                                long jA0D4 = Util.A0D(j23, c52798PtYA00.A06);
                                                long jA0D5 = Util.A0D(jArrCopyOf2[i93] - j24, j14);
                                                if (jA0D5 < 0) {
                                                    z15 = true;
                                                }
                                                jArr11[i91] = jA0D4 + jA0D5;
                                                if (zA1U2 && iArr[i91] > iMax) {
                                                    iMax = iArrCopyOf[i93];
                                                }
                                                i91++;
                                                i93++;
                                            }
                                            j23 += jArr7[i92];
                                        }
                                        long jA0D6 = Util.A0D(j23, c52798PtYA00.A06);
                                        if (z15) {
                                            C133136No c133136NoA0N4 = AbstractC50863Ofy.A0N(c52798PtYA00.A08);
                                            c133136NoA0N4.A0c = true;
                                            c52798PtYA00 = c52798PtYA00.A00(AbstractC50863Ofy.A0O(c133136NoA0N4));
                                        }
                                        qox = new QOX(c52798PtYA00, iArr, iArr2, jArr3, jArr11, iMax, jA0D6);
                                    }
                                }
                                qox = new QOX(c52798PtYA00, iArrCopyOf, iArrCopyOf2, jArrCopyOf, jArrCopyOf2, iMax, jA0D3);
                            } else {
                                c6oj10 = null;
                            }
                        } else {
                            iA0A = 0;
                        }
                        iA0E = -1;
                        iAoz = c54686RIk.Aoz();
                        C132756Mc c132756Mc22 = c52798PtYA00.A08;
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
                    arrayListA0t.add(qox);
                } else {
                    continue;
                }
            }
            i16++;
        }
    }

    public static void A04(boolean z, String str) throws C152217Ae {
        if (!z) {
            throw C152217Ae.A00(str);
        }
    }
}
