package p000X;

import android.net.Uri;
import android.util.Base64;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes7.dex */
public final class GRO {
    public final C273418w A00 = AbstractC93734aB.A0X();
    public final List A01 = AbstractC16250gj.A1H("s.shopee.sg", "shopee.sg", "s.shopee.com.my", "shopee.com.my", "s.shopee.co.th", "shopee.co.th", "s.shopee.tw", "shopee.tw", "s.shopee.co.id", "shopee.co.id", "s.shopee.vn", "shopee.vn", "s.shopee.ph", "shopee.ph", "s.shopee.com.br", "shopee.com.br");
    public final List A02 = AbstractC16250gj.A1H("shopeesg", "shopeemy", "shopeeth", "shopeetw", "shopeeid", "shopeevn", "shopeeph", "shopeebr");

    public static final void A00(Uri uri, GRO gro, FOM fom, String str, byte[] bArr) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(gro.A00), "brand_funded_event");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A5q(fom, "event");
            String host = uri.getHost();
            if (host == null) {
                host = null;
            }
            c62112rgA0A.A6Z("event_data", AbstractC165637oT.A0z("signature_length", String.valueOf(str != null ? Integer.valueOf(str.length()) : null), C18N.A17(ConstantsKt.DEVICE_ID_HOST, host), C18N.A17("key_length", String.valueOf(bArr != null ? Integer.valueOf(bArr.length) : null))));
            c62112rgA0A.Beo();
        }
    }

    public static boolean A01(String str, String str2, int i, int i2, boolean z) {
        return C0R4.A01(str.charAt(i), str2.charAt(i2 + i), z);
    }

    /* JADX WARN: Removed duplicated region for block: B:278:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x01b6 A[PHI: r3
      0x01b6: PHI (r3v8 int) = (r3v7 int), (r3v12 int) binds: [B:277:0x019b, B:285:0x01b4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:289:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x01ba A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final byte[] A02(String str) {
        long jA03;
        byte[] bArr;
        int length;
        String str2;
        String str3;
        int length2;
        int i;
        int i2;
        byte[] bArrDecode = Base64.decode(str, 0);
        int length3 = bArrDecode.length;
        if (length3 <= 1) {
            return bArrDecode;
        }
        if (length3 == 32) {
            byte[] bArrA0K = AbstractC061004r.A0K(new C066307b(0, 15), bArrDecode);
            byte[] bArrA0K2 = AbstractC061004r.A0K(new C066307b(16, 31), bArrDecode);
            int length4 = bArrA0K.length;
            byte[] bArr2 = new byte[length4];
            for (int i3 = 0; i3 < length4; i3++) {
                bArr2[i3] = (byte) (bArrA0K[i3] ^ bArrA0K2[i3]);
            }
            return C14O.A0R(bArr2, bArrA0K2);
        }
        C18670md c18670md = C18670md.A03;
        C24750yX.A0G(c18670md, 1);
        int length5 = str.length();
        AbstractC18550mR.A02(0, length5, length5);
        if (0 == length5) {
            return new byte[0];
        }
        C18770mn c18770mn = c18670md.A00;
        if (c18770mn.A07) {
            if (c18770mn.A08) {
                String str4 = c18770mn.A03;
                int length6 = str4.length();
                if (length6 > 1) {
                    throw AbstractC93744aC.A0V();
                }
                int i4 = 2;
                if (length6 == 0) {
                    if ((length5 & 1) == 0) {
                        int i5 = length5 >> 1;
                        bArr = new byte[i5];
                        int i6 = 0;
                        for (int i7 = 0; i7 < i5; i7++) {
                            bArr[i7] = AbstractC18850mx.A00(str, i6);
                            i6 += 2;
                        }
                    }
                    return bArr;
                }
                if (length5 % 3 == 2) {
                    int i8 = (length5 / 3) + 1;
                    bArr = new byte[i8];
                    char cCharAt = str4.charAt(0);
                    bArr[0] = AbstractC18850mx.A00(str, 0);
                    for (int i9 = 1; i9 < i8; i9++) {
                        if (str.charAt(i4) != cCharAt) {
                            boolean z = c18770mn.A06;
                            int length7 = str4.length();
                            if (length7 != 0) {
                                for (int i10 = 0; i10 < length7; i10++) {
                                    if (!A01(str4, str, i10, i4, z)) {
                                        AbstractC18850mx.A06(i4, str, length5, str4, "byte separator");
                                        throw C0RU.createAndThrow();
                                    }
                                }
                            } else {
                                continue;
                            }
                        }
                        bArr[i9] = AbstractC18850mx.A00(str, i4 + 1);
                        i4 += 3;
                    }
                    return bArr;
                }
            } else {
                int i11 = 0;
                String str5 = c18770mn.A02;
                String str6 = c18770mn.A04;
                String str7 = c18770mn.A03;
                int length8 = str7.length();
                int length9 = str5.length();
                long j = length8;
                long length10 = length9 + 2 + str6.length() + j;
                long j2 = length5;
                int i12 = (int) ((j + j2) / length10);
                if ((i12 * length10) - j == j2) {
                    boolean z2 = c18770mn.A06;
                    bArr = new byte[i12];
                    if (length9 != 0) {
                        for (int i13 = 0; i13 < length9; i13++) {
                            if (!C0R4.A01(str5.charAt(i13), str.charAt(i13), z2)) {
                                AbstractC18850mx.A06(0, str, length5, str5, "byte prefix");
                                break;
                            }
                        }
                        i11 = length9;
                    }
                    String strA0k = AbstractC10760Rg.A0k(str6, str7, str5);
                    int i14 = i12 - 1;
                    int i15 = 0;
                    loop4: while (true) {
                        byte bA00 = AbstractC18850mx.A00(str, i11);
                        if (i15 < i14) {
                            bArr[i15] = bA00;
                            i11 += 2;
                            int length11 = strA0k.length();
                            if (length11 != 0) {
                                for (int i16 = 0; i16 < length11; i16++) {
                                    if (!A01(strA0k, str, i16, i11, z2)) {
                                        AbstractC18850mx.A06(i11, str, length5, strA0k, "byte suffix + byte separator + byte prefix");
                                        break loop4;
                                    }
                                }
                                i11 += length11;
                            }
                            i15++;
                        } else {
                            bArr[i14] = bA00;
                            int i17 = i11 + 2;
                            int length12 = str6.length();
                            if (length12 != 0) {
                                for (int i18 = 0; i18 < length12; i18++) {
                                    if (!A01(str6, str, i18, i17, z2)) {
                                        AbstractC18850mx.A06(i17, str, length5, str6, "byte suffix");
                                    }
                                }
                            }
                        }
                    }
                    throw C0RU.createAndThrow();
                }
            }
        }
        int i19 = c18770mn.A01;
        int i20 = c18770mn.A00;
        String str8 = c18770mn.A02;
        String str9 = c18770mn.A04;
        String str10 = c18770mn.A03;
        String str11 = c18770mn.A05;
        boolean z3 = c18770mn.A06;
        int length13 = str11.length();
        int length14 = str10.length();
        int length15 = str8.length();
        int length16 = str9.length();
        if (length5 <= 0) {
            throw AbstractC93744aC.A0V();
        }
        long j3 = length15 + 2 + length16;
        long jA032 = AbstractC18850mx.A03(j3, i20, length14);
        if (i19 <= i20) {
            jA03 = AbstractC18850mx.A03(j3, i19, length14);
        } else {
            jA03 = AbstractC18850mx.A03(jA032, i19 / i20, length13);
            int i21 = i19 % i20;
            if (i21 != 0) {
                jA03 = jA03 + length13 + AbstractC18850mx.A03(j3, i21, length14);
            }
        }
        long j4 = length5;
        long j5 = 0;
        if (j4 > 0 && jA03 > 0) {
            j5 = (j4 + 1) / (jA03 + 1);
        }
        long j6 = j4 - ((jA03 + 1) * j5);
        long j7 = 0;
        if (j6 > 0 && jA032 > 0) {
            long j8 = length13;
            j7 = (j6 + j8) / (jA032 + j8);
        }
        long j9 = j6 - ((jA032 + length13) * j7);
        long j10 = 0;
        if (j9 > 0 && j3 > 0) {
            long j11 = length14;
            j10 = (j9 + j11) / (j3 + j11);
        }
        int i22 = (int) ((j5 * i19) + (j7 * i20) + j10 + (C18O.A1T(((j9 - ((j3 + ((long) length14)) * j10)) > 0L ? 1 : ((j9 - ((j3 + ((long) length14)) * j10)) == 0L ? 0 : -1))) ? 1L : 0L));
        bArr = new byte[i22];
        int i23 = 0;
        int i24 = 0;
        int i25 = 0;
        int i26 = 0;
        loop7: do {
            if (i25 != i19) {
                if (i26 != i20) {
                    if (i26 == 0 || (length = str10.length()) == 0) {
                        i25++;
                        i26++;
                        length2 = str8.length();
                        if (length2 != 0) {
                            for (int i27 = 0; i27 < length2; i27++) {
                                str2 = str8;
                                if (!A01(str2, str, i27, i23, z3)) {
                                    str3 = "byte prefix";
                                    break loop7;
                                }
                            }
                            i23 += length15;
                            if (length5 - 2 >= i23) {
                                AbstractC18850mx.A05(i23, length5, str, 2, "exactly");
                            } else {
                                i = i24 + 1;
                                bArr[i24] = AbstractC18850mx.A00(str, i23);
                                i23 += 2;
                                int length17 = str9.length();
                                if (length17 != 0) {
                                    for (int i28 = 0; i28 < length17; i28++) {
                                        str2 = str9;
                                        if (!A01(str2, str, i28, i23, z3)) {
                                            str3 = "byte suffix";
                                        }
                                    }
                                    i23 += length16;
                                }
                                i24 = i;
                            }
                        } else if (length5 - 2 >= i23) {
                        }
                    } else {
                        for (int i29 = 0; i29 < length; i29++) {
                            str2 = str10;
                            if (!A01(str2, str, i29, i23, z3)) {
                                str3 = "byte separator";
                                break loop7;
                            }
                        }
                        i23 += length14;
                        i25++;
                        i26++;
                        length2 = str8.length();
                        if (length2 != 0) {
                        }
                    }
                    throw C0RU.createAndThrow();
                }
                int length18 = str11.length();
                if (length18 != 0) {
                    for (int i30 = 0; i30 < length18; i30++) {
                        str2 = str11;
                        if (!A01(str2, str, i30, i23, z3)) {
                            str3 = "group separator";
                            break loop7;
                        }
                    }
                    i23 += length13;
                }
                AbstractC18850mx.A06(i23, str, length5, str2, str3);
                throw C0RU.createAndThrow();
            }
            if (str.charAt(i23) == '\r') {
                int i31 = i23 + 1;
                if (i31 < length5) {
                    char cCharAt2 = str.charAt(i31);
                    i2 = i23 + 2;
                    if (cCharAt2 != '\n') {
                    }
                    i23 = i2;
                    i25 = 0;
                }
                throw C0RU.createAndThrow();
            }
            if (str.charAt(i23) != '\n') {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Expected a new line at index ");
                sbA0k.append(i23);
                sbA0k.append(", but was ");
                throw new NumberFormatException(AnonymousClass001.A0g(sbA0k, str.charAt(i23)));
            }
            i2 = i23 + 1;
            i23 = i2;
            i25 = 0;
            i26 = 0;
            i25++;
            i26++;
            length2 = str8.length();
            if (length2 != 0) {
            }
            throw C0RU.createAndThrow();
        } while (i23 < length5);
        if (i != i22) {
            byte[] bArrCopyOf = Arrays.copyOf(bArr, i);
            C24750yX.A0C(bArrCopyOf);
            return bArrCopyOf;
        }
        return bArr;
    }
}
