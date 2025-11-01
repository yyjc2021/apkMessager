package androidx.media3.common.util;

import android.app.UiModeManager;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.tigon.tigonhuc.HucClient;
import com.google.common.base.Ascii;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import p000X.AbstractC10760Rg;
import p000X.AbstractC116205dI;
import p000X.AbstractC156477Vh;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C132756Mc;
import p000X.C133136No;
import p000X.C152217Ae;
import p000X.C6OJ;
import p000X.C6OZ;
import p000X.C7WM;

/* loaded from: classes4.dex */
public abstract class Util {

    @Deprecated
    public static final int A00;

    @Deprecated
    public static final String A01;
    public static final String A02;

    @Deprecated
    public static final String A03;

    @Deprecated
    public static final String A04;
    public static final Pattern A05;
    public static final Pattern A06;
    public static final byte[] A07;
    public static final int[] A08;
    public static final int[] A09;
    public static final int[] A0A;
    public static final long[] A0B;
    public static final Pattern A0C;
    public static final Pattern A0D;

    static {
        int i = Build.VERSION.SDK_INT;
        A00 = i;
        String str = Build.DEVICE;
        A01 = str;
        String str2 = Build.MANUFACTURER;
        A03 = str2;
        String str3 = Build.MODEL;
        A04 = str3;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(", ");
        sb.append(str3);
        sb.append(", ");
        sb.append(str2);
        sb.append(", ");
        sb.append(i);
        A02 = sb.toString();
        A07 = new byte[0];
        A0B = new long[0];
        A0D = Pattern.compile("(\\d\\d\\d\\d)\\-(\\d\\d)\\-(\\d\\d)[Tt](\\d\\d):(\\d\\d):(\\d\\d)([\\.,](\\d+))?([Zz]|((\\+|\\-)(\\d?\\d):?(\\d\\d)))?");
        A06 = Pattern.compile("^(-)?P(([0-9]*)Y)?(([0-9]*)M)?(([0-9]*)D)?(T(([0-9]*)H)?(([0-9]*)M)?(([0-9.]*)S)?)?$");
        A0C = Pattern.compile("%([A-Fa-f0-9]{2})");
        A05 = Pattern.compile("(?:.*\\.)?isml?(?:/(manifest(.*))?)?", 2);
        A09 = new int[]{0, 79764919, 159529838, 222504665, 319059676, 398814059, 445009330, 507990021, 638119352, 583659535, 797628118, 726387553, 890018660, 835552979, 1015980042, 944750013, 1276238704, 1221641927, 1167319070, 1095957929, 1595256236, 1540665371, 1452775106, 1381403509, 1780037320, 1859660671, 1671105958, 1733955601, 2031960084, 2111593891, 1889500026, 1952343757, -1742489888, -1662866601, -1851683442, -1788833735, -1960329156, -1880695413, -2103051438, -2040207643, -1104454824, -1159051537, -1213636554, -1284997759, -1389417084, -1444007885, -1532160278, -1603531939, -734892656, -789352409, -575645954, -646886583, -952755380, -1007220997, -827056094, -898286187, -231047128, -151282273, -71779514, -8804623, -515967244, -436212925, -390279782, -327299027, 881225847, 809987520, 1023691545, 969234094, 662832811, 591600412, 771767749, 717299826, 311336399, 374308984, 453813921, 533576470, 25881363, 88864420, 134795389, 214552010, 2023205639, 2086057648, 1897238633, 1976864222, 1804852699, 1867694188, 1645340341, 1724971778, 1587496639, 1516133128, 1461550545, 1406951526, 1302016099, 1230646740, 1142491917, 1087903418, -1398421865, -1469785312, -1524105735, -1578704818, -1079922613, -1151291908, -1239184603, -1293773166, -1968362705, -1905510760, -2094067647, -2014441994, -1716953613, -1654112188, -1876203875, -1796572374, -525066777, -462094256, -382327159, -302564546, -206542021, -143559028, -97365931, -17609246, -960696225, -1031934488, -817968335, -872425850, -709327229, -780559564, -600130067, -654598054, 1762451694, 1842216281, 1619975040, 1682949687, 2047383090, 2127137669, 1938468188, 2001449195, 1325665622, 1271206113, 1183200824, 1111960463, 1543535498, 1489069629, 1434599652, 1363369299, 622672798, 568075817, 748617968, 677256519, 907627842, 853037301, 1067152940, 995781531, 51762726, 131386257, 177728840, 240578815, 269590778, 349224269, 429104020, 491947555, -248556018, -168932423, -122852000, -60002089, -500490030, -420856475, -341238852, -278395381, -685261898, -739858943, -559578920, -630940305, -1004286614, -1058877219, -845023740, -916395085, -1119974018, -1174433591, -1262701040, -1333941337, -1371866206, -1426332139, -1481064244, -1552294533, -1690935098, -1611170447, -1833673816, -1770699233, -2009983462, -1930228819, -2119160460, -2056179517, 1569362073, 1498123566, 1409854455, 1355396672, 1317987909, 1246755826, 1192025387, 1137557660, 2072149281, 2135122070, 1912620623, 1992383480, 1753615357, 1816598090, 1627664531, 1707420964, 295390185, 358241886, 404320391, 483945776, 43990325, 106832002, 186451547, 266083308, 932423249, 861060070, 1041341759, 986742920, 613929101, 542559546, 756411363, 701822548, -978770311, -1050133554, -869589737, -924188512, -693284699, -764654318, -550540341, -605129092, -475935807, -413084042, -366743377, -287118056, -257573603, -194731862, -114850189, -35218492, -1984365303, -1921392450, -2143631769, -2063868976, -1698919467, -1635936670, -1824608069, -1744851700, -1347415887, -1418654458, -1506661409, -1561119128, -1129027987, -1200260134, -1254728445, -1309196108};
        A08 = new int[]{0, 4129, 8258, 12387, 16516, 20645, 24774, 28903, 33032, 37161, 41290, 45419, 49548, 53677, 57806, 61935};
        A0A = new int[]{0, 7, 14, 9, 28, 27, 18, 21, 56, 63, 54, 49, 36, 35, 42, 45, 112, 119, 126, 121, MinidumpReader.MODULE_FULL_SIZE, 107, 98, 101, 72, 79, 70, 65, 84, 83, 90, 93, 224, 231, 238, 233, 252, 251, 242, 245, 216, 223, 214, 209, 196, 195, 202, 205, 144, 151, 158, 153, 140, 139, 130, 133, 168, 175, 166, 161, 180, 179, 186, 189, 199, 192, 201, 206, 219, 220, 213, 210, 255, 248, 241, 246, 227, 228, 237, 234, 183, 176, 185, 190, 171, 172, 165, 162, 143, 136, 129, 134, 147, 148, 157, 154, 39, 32, 41, 46, 59, 60, 53, 50, 31, 24, 17, 22, 3, 4, 13, 10, 87, 80, 89, 94, 75, 76, 69, 66, 111, EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1, 97, 102, 115, 116, AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS, 122, 137, 142, 135, 128, 149, 146, 155, 156, 177, 182, 191, 184, 173, 170, 163, 164, 249, 254, 247, 240, 229, 226, 235, 236, 193, 198, 207, 200, 221, 218, 211, 212, 105, 110, 103, 96, 117, 114, 123, 124, 81, 86, 95, 88, 77, 74, 67, 68, 25, 30, 23, 16, 5, 2, 11, 12, 33, 38, 47, 40, 61, 58, 51, 52, 78, 73, 64, 71, 82, 85, 92, 91, 118, 113, HucClient.BODY_UPLOAD_TIMEOUT_SECONDS, StringTreeSet.OFFSET_BASE_ENCODING, 106, 109, 100, 99, 62, 57, 48, 55, 34, 37, 44, 43, 6, 1, 8, 15, 26, 29, 20, 19, 174, 169, 160, 167, 178, 181, 188, 187, MapboxConstants.ANIMATION_DURATION_SHORT, 145, 152, 159, 138, 141, 132, 131, 222, 217, 208, 215, 194, 197, 204, 203, 230, 225, 232, 239, 250, 253, 244, 243};
    }

    public static int A00(int i) {
        if (i != 10) {
            if (i == 12) {
                return 743676;
            }
            if (i != 24) {
                switch (i) {
                    case 1:
                        return 4;
                    case 2:
                        return 12;
                    case 3:
                        return 28;
                    case 4:
                        return 204;
                    case 5:
                        return 220;
                    case 6:
                        return 252;
                    case 7:
                        return 1276;
                }
            }
            if (Build.VERSION.SDK_INT >= 32) {
                return 67108860;
            }
            return 0;
        }
        if (Build.VERSION.SDK_INT >= 32) {
            return 737532;
        }
        return 6396;
    }

    public static int A01(int i) {
        if (i == 2) {
            return 2;
        }
        if (i == 3) {
            return 1;
        }
        if (i != 4) {
            if (i != 21) {
                if (i != 22) {
                    if (i == 268435456) {
                        return 2;
                    }
                    if (i != 1342177280) {
                        if (i != 1610612736) {
                            throw new IllegalArgumentException();
                        }
                    }
                }
            }
            return 3;
        }
        return 4;
    }

    public static int A02(int i) {
        if (i == 2 || i == 4) {
            return 6005;
        }
        if (i == 10) {
            return 6004;
        }
        if (i == 7) {
            return 6005;
        }
        if (i == 8) {
            return 6003;
        }
        switch (i) {
            case 15:
                return 6003;
            case 16:
            case 18:
                return 6005;
            case 17:
            case 19:
            case 20:
            case 21:
            case 22:
                return 6004;
            default:
                switch (i) {
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                        return 6002;
                    default:
                        return 6006;
                }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:125:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int A03(Uri uri, String str) {
        int i;
        String path;
        String str2;
        if (str == null) {
            String scheme = uri.getScheme();
            if (scheme != null && (Ascii.equalsIgnoreCase("rtsp", scheme) || Ascii.equalsIgnoreCase("rtspt", scheme))) {
                return 3;
            }
            String lastPathSegment = uri.getLastPathSegment();
            if (lastPathSegment == null) {
                return 4;
            }
            int iLastIndexOf = lastPathSegment.lastIndexOf(46);
            i = 1;
            if (iLastIndexOf >= 0) {
                String lowerCase = Ascii.toLowerCase(lastPathSegment.substring(iLastIndexOf + 1));
                switch (lowerCase.hashCode()) {
                    case 104579:
                        str2 = "ism";
                        if (!lowerCase.equals(str2)) {
                            Pattern pattern = A05;
                            path = uri.getPath();
                            if (path == null) {
                                AbstractC116205dI.A01(path);
                                throw C0RU.createAndThrow();
                            }
                            Matcher matcher = pattern.matcher(path);
                            if (!matcher.matches()) {
                                return 4;
                            }
                            String strGroup = matcher.group(2);
                            if (strGroup != null) {
                                if (strGroup.contains("format=mpd-time-csf")) {
                                    return 0;
                                }
                                if (strGroup.contains("format=m3u8-aapl")) {
                                    return 2;
                                }
                            }
                        }
                        break;
                    case 108321:
                        if (lowerCase.equals("mpd")) {
                            return 0;
                        }
                        Pattern pattern2 = A05;
                        path = uri.getPath();
                        if (path == null) {
                        }
                        break;
                    case 3242057:
                        str2 = "isml";
                        if (!lowerCase.equals(str2)) {
                        }
                        break;
                    case 3299913:
                        if (lowerCase.equals("m3u8")) {
                            return 2;
                        }
                        Pattern pattern22 = A05;
                        path = uri.getPath();
                        if (path == null) {
                        }
                        break;
                }
            }
        } else {
            i = 1;
            switch (str.hashCode()) {
                case -979127466:
                    return !str.equals("application/x-mpegURL") ? 4 : 2;
                case -156749520:
                    if (!str.equals("application/vnd.ms-sstr+xml")) {
                        return 4;
                    }
                    break;
                case 64194685:
                    return str.equals("application/dash+xml") ? 0 : 4;
                case 1154777587:
                    return str.equals("application/x-rtsp") ? 3 : 4;
                default:
                    return 4;
            }
        }
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int A04(String str) throws NumberFormatException {
        String[] strArrSplit;
        int length;
        boolean z;
        int i = 0;
        if (str == null || (length = (strArrSplit = str.split("_", -1)).length) < 2) {
            return 0;
        }
        String str2 = strArrSplit[length - 1];
        if (length >= 3) {
            z = "neg".equals(strArrSplit[length - 2]);
        }
        try {
            AbstractC116205dI.A01(str2);
            i = Integer.parseInt(str2);
            if (z) {
                return -i;
            }
        } catch (NumberFormatException unused) {
        }
        return i;
    }

    public static int A05(ByteOrder byteOrder, int i) {
        if (i == 8) {
            return 3;
        }
        if (i == 16) {
            return byteOrder.equals(ByteOrder.LITTLE_ENDIAN) ? 2 : 268435456;
        }
        if (i == 24) {
            return byteOrder.equals(ByteOrder.LITTLE_ENDIAN) ? 21 : 1342177280;
        }
        if (i != 32) {
            return 0;
        }
        return byteOrder.equals(ByteOrder.LITTLE_ENDIAN) ? 22 : 1610612736;
    }

    public static int A06(long[] jArr, long j, boolean z) {
        int iBinarySearch = Arrays.binarySearch(jArr, j);
        if (iBinarySearch < 0) {
            return iBinarySearch ^ (-1);
        }
        do {
            iBinarySearch++;
            if (iBinarySearch >= jArr.length) {
                break;
            }
        } while (jArr[iBinarySearch] == j);
        return z ? iBinarySearch - 1 : iBinarySearch;
    }

    public static int A07(long[] jArr, long j, boolean z) {
        int i;
        int iBinarySearch = Arrays.binarySearch(jArr, j);
        if (iBinarySearch < 0) {
            i = -(iBinarySearch + 2);
        } else {
            do {
                iBinarySearch--;
                if (iBinarySearch < 0) {
                    break;
                }
            } while (jArr[iBinarySearch] == j);
            i = iBinarySearch + 1;
        }
        return z ? Math.max(0, i) : i;
    }

    public static long A08(float f, long j) {
        return f == 1.0f ? j : Math.round(j * f);
    }

    public static long A09(float f, long j) {
        return f == 1.0f ? j : Math.round(j / f);
    }

    public static long A0A(long j) {
        return j == -9223372036854775807L ? System.currentTimeMillis() : j + SystemClock.elapsedRealtime();
    }

    public static long A0B(long j) {
        return (j == -9223372036854775807L || j == Long.MIN_VALUE) ? j : j * 1000;
    }

    public static long A0C(long j) {
        return (j == -9223372036854775807L || j == Long.MIN_VALUE) ? j : j / 1000;
    }

    public static long A0D(long j, long j2) {
        return A0F(RoundingMode.DOWN, j, 1000000L, j2);
    }

    public static long A0E(String str) throws C152217Ae {
        Matcher matcher = A0D.matcher(str);
        if (!matcher.matches()) {
            throw C152217Ae.A00(AbstractC10760Rg.A0Z("Invalid date/time format: ", str));
        }
        int i = 0;
        if (matcher.group(9) != null && !matcher.group(9).equalsIgnoreCase("Z")) {
            i = (Integer.parseInt(matcher.group(12)) * 60) + Integer.parseInt(matcher.group(13));
            if ("-".equals(matcher.group(11))) {
                i = -i;
            }
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar(TimeZone.getTimeZone("GMT"));
        gregorianCalendar.clear();
        gregorianCalendar.set(Integer.parseInt(matcher.group(1)), Integer.parseInt(matcher.group(2)) - 1, Integer.parseInt(matcher.group(3)), Integer.parseInt(matcher.group(4)), Integer.parseInt(matcher.group(5)), Integer.parseInt(matcher.group(6)));
        if (!TextUtils.isEmpty(matcher.group(8))) {
            gregorianCalendar.set(14, new BigDecimal(AbstractC10760Rg.A0Z("0.", matcher.group(8))).movePointRight(3).intValue());
        }
        long timeInMillis = gregorianCalendar.getTimeInMillis();
        return i != 0 ? timeInMillis - (i * 60000) : timeInMillis;
    }

    public static long A0F(RoundingMode roundingMode, long j, long j2, long j3) {
        if (j == 0 || j2 == 0) {
            return 0L;
        }
        return (j3 < j2 || j3 % j2 != 0) ? (j3 >= j2 || j2 % j3 != 0) ? (j3 < j || j3 % j != 0) ? (j3 >= j || j % j3 != 0) ? A0G(roundingMode, j, j2, j3) : C6OZ.A02(j2, C6OZ.A03(RoundingMode.UNNECESSARY, j, j3)) : C6OZ.A03(roundingMode, j2, C6OZ.A03(RoundingMode.UNNECESSARY, j3, j)) : C6OZ.A02(j, C6OZ.A03(RoundingMode.UNNECESSARY, j2, j3)) : C6OZ.A03(roundingMode, j, C6OZ.A03(RoundingMode.UNNECESSARY, j3, j2));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:117:0x00ea A[PHI: r6
      0x00ea: PHI (r6v4 double) = 
      (r6v3 double)
      (r6v3 double)
      (r6v3 double)
      (r6v3 double)
      (r6v3 double)
      (r6v3 double)
      (r6v5 double)
      (r6v3 double)
      (r6v6 double)
      (r6v9 double)
      (r6v3 double)
     binds: [B:86:0x007f, B:112:0x00df, B:114:0x00e5, B:108:0x00d2, B:103:0x00c3, B:105:0x00c9, B:116:0x00e9, B:97:0x00b5, B:95:0x00ac, B:94:0x00a5, B:90:0x0094] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x00f8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static long A0G(RoundingMode roundingMode, long j, long j2, long j3) {
        double dRint;
        long j4;
        long jA03 = j3;
        long jA02 = C6OZ.A02(j, j2);
        if (jA02 == Long.MAX_VALUE || jA02 == Long.MIN_VALUE) {
            long jA01 = C6OZ.A01(Math.abs(j2), Math.abs(jA03));
            RoundingMode roundingMode2 = RoundingMode.UNNECESSARY;
            long jA032 = C6OZ.A03(roundingMode2, j2, jA01);
            long jA033 = C6OZ.A03(roundingMode2, jA03, jA01);
            long jA012 = C6OZ.A01(Math.abs(j), Math.abs(jA033));
            long jA034 = C6OZ.A03(roundingMode2, j, jA012);
            jA03 = C6OZ.A03(roundingMode2, jA033, jA012);
            jA02 = C6OZ.A02(jA034, jA032);
            if (jA02 == Long.MAX_VALUE || jA02 == Long.MIN_VALUE) {
                double d = jA034 * (jA032 / jA03);
                if (d > 9.223372036854776E18d) {
                    return Long.MAX_VALUE;
                }
                if (d < -9.223372036854776E18d) {
                    return Long.MIN_VALUE;
                }
                double dRint2 = d;
                if (Math.getExponent(d) > 1023) {
                    throw new ArithmeticException("input is infinite or NaN");
                }
                switch (C7WM.A00[roundingMode.ordinal()]) {
                    case 1:
                        if (!A0R(d)) {
                            throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
                        }
                        dRint = dRint2;
                        boolean zA1S = AbstractC93754aD.A1S((((-9.223372036854776E18d) - dRint) > 1.0d ? 1 : (((-9.223372036854776E18d) - dRint) == 1.0d ? 0 : -1)));
                        if (dRint >= 9.223372036854776E18d && (zA1S && true)) {
                            return (long) dRint;
                        }
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("rounded value is out of range for input ");
                        sbA0k.append(d);
                        throw new ArithmeticException(AnonymousClass001.A0Z(roundingMode, " and rounding mode ", sbA0k));
                    case 2:
                        if (d < 0.0d && !A0R(d)) {
                            j4 = ((long) d) - 1;
                            dRint2 = j4;
                        }
                        dRint = dRint2;
                        boolean zA1S2 = AbstractC93754aD.A1S((((-9.223372036854776E18d) - dRint) > 1.0d ? 1 : (((-9.223372036854776E18d) - dRint) == 1.0d ? 0 : -1)));
                        if (dRint >= 9.223372036854776E18d) {
                            break;
                        }
                        StringBuilder sbA0k2 = AnonymousClass001.A0k();
                        sbA0k2.append("rounded value is out of range for input ");
                        sbA0k2.append(d);
                        throw new ArithmeticException(AnonymousClass001.A0Z(roundingMode, " and rounding mode ", sbA0k2));
                    case 3:
                        if (d > 0.0d && !A0R(d)) {
                            j4 = ((long) d) + 1;
                            dRint2 = j4;
                        }
                        dRint = dRint2;
                        boolean zA1S22 = AbstractC93754aD.A1S((((-9.223372036854776E18d) - dRint) > 1.0d ? 1 : (((-9.223372036854776E18d) - dRint) == 1.0d ? 0 : -1)));
                        if (dRint >= 9.223372036854776E18d) {
                        }
                        StringBuilder sbA0k22 = AnonymousClass001.A0k();
                        sbA0k22.append("rounded value is out of range for input ");
                        sbA0k22.append(d);
                        throw new ArithmeticException(AnonymousClass001.A0Z(roundingMode, " and rounding mode ", sbA0k22));
                    case 4:
                        dRint = dRint2;
                        boolean zA1S222 = AbstractC93754aD.A1S((((-9.223372036854776E18d) - dRint) > 1.0d ? 1 : (((-9.223372036854776E18d) - dRint) == 1.0d ? 0 : -1)));
                        if (dRint >= 9.223372036854776E18d) {
                        }
                        StringBuilder sbA0k222 = AnonymousClass001.A0k();
                        sbA0k222.append("rounded value is out of range for input ");
                        sbA0k222.append(d);
                        throw new ArithmeticException(AnonymousClass001.A0Z(roundingMode, " and rounding mode ", sbA0k222));
                    case 5:
                        if (!A0R(d)) {
                            j4 = ((long) d) + (d > 0.0d ? 1 : -1);
                            dRint2 = j4;
                        }
                        dRint = dRint2;
                        boolean zA1S2222 = AbstractC93754aD.A1S((((-9.223372036854776E18d) - dRint) > 1.0d ? 1 : (((-9.223372036854776E18d) - dRint) == 1.0d ? 0 : -1)));
                        if (dRint >= 9.223372036854776E18d) {
                        }
                        StringBuilder sbA0k2222 = AnonymousClass001.A0k();
                        sbA0k2222.append("rounded value is out of range for input ");
                        sbA0k2222.append(d);
                        throw new ArithmeticException(AnonymousClass001.A0Z(roundingMode, " and rounding mode ", sbA0k2222));
                    case 6:
                        dRint2 = Math.rint(d);
                        dRint = dRint2;
                        boolean zA1S22222 = AbstractC93754aD.A1S((((-9.223372036854776E18d) - dRint) > 1.0d ? 1 : (((-9.223372036854776E18d) - dRint) == 1.0d ? 0 : -1)));
                        if (dRint >= 9.223372036854776E18d) {
                        }
                        StringBuilder sbA0k22222 = AnonymousClass001.A0k();
                        sbA0k22222.append("rounded value is out of range for input ");
                        sbA0k22222.append(d);
                        throw new ArithmeticException(AnonymousClass001.A0Z(roundingMode, " and rounding mode ", sbA0k22222));
                    case 7:
                        dRint = Math.rint(d);
                        if (Math.abs(d - dRint) == 0.5d) {
                            dRint2 = d + Math.copySign(0.5d, d);
                            dRint = dRint2;
                        }
                        boolean zA1S222222 = AbstractC93754aD.A1S((((-9.223372036854776E18d) - dRint) > 1.0d ? 1 : (((-9.223372036854776E18d) - dRint) == 1.0d ? 0 : -1)));
                        if (dRint >= 9.223372036854776E18d) {
                        }
                        StringBuilder sbA0k222222 = AnonymousClass001.A0k();
                        sbA0k222222.append("rounded value is out of range for input ");
                        sbA0k222222.append(d);
                        throw new ArithmeticException(AnonymousClass001.A0Z(roundingMode, " and rounding mode ", sbA0k222222));
                    case 8:
                        dRint = Math.rint(d);
                        if (Math.abs(d - dRint) == 0.5d) {
                        }
                        boolean zA1S2222222 = AbstractC93754aD.A1S((((-9.223372036854776E18d) - dRint) > 1.0d ? 1 : (((-9.223372036854776E18d) - dRint) == 1.0d ? 0 : -1)));
                        if (dRint >= 9.223372036854776E18d) {
                        }
                        StringBuilder sbA0k2222222 = AnonymousClass001.A0k();
                        sbA0k2222222.append("rounded value is out of range for input ");
                        sbA0k2222222.append(d);
                        throw new ArithmeticException(AnonymousClass001.A0Z(roundingMode, " and rounding mode ", sbA0k2222222));
                    default:
                        throw new AssertionError();
                }
            }
        }
        return C6OZ.A03(roundingMode, jA02, jA03);
    }

    public static Handler A0H(Handler.Callback callback) {
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != null) {
            return new Handler(looperMyLooper, callback);
        }
        AbstractC116205dI.A02(looperMyLooper);
        throw C0RU.createAndThrow();
    }

    public static C132756Mc A0I(int i, int i2, int i3) {
        C133136No c133136No = new C133136No();
        c133136No.A02("audio/raw");
        c133136No.A04 = i2;
        c133136No.A0J = i3;
        c133136No.A0F = i;
        return new C132756Mc(c133136No);
    }

    public static String A0J(int i) {
        if (i == 0) {
            return "NO";
        }
        if (i == 1) {
            return "NO_UNSUPPORTED_TYPE";
        }
        if (i == 2) {
            return "NO_UNSUPPORTED_DRM";
        }
        if (i == 3) {
            return "NO_EXCEEDS_CAPABILITIES";
        }
        if (i == 4) {
            return "YES";
        }
        throw new IllegalStateException();
    }

    public static String A0K(String str) {
        if (str == null) {
            return null;
        }
        try {
            return new Locale(str).getISO3Language();
        } catch (MissingResourceException unused) {
            return Ascii.toLowerCase(str);
        }
    }

    public static String A0L(String str) {
        int length = str.length();
        int iEnd = 0;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            if (str.charAt(i2) == '%') {
                i++;
            }
        }
        if (i == 0) {
            return str;
        }
        int i3 = length - (i * 2);
        StringBuilder sbA0l = AnonymousClass001.A0l(i3);
        Matcher matcher = A0C.matcher(str);
        while (i > 0 && matcher.find()) {
            String strGroup = matcher.group(1);
            AbstractC116205dI.A01(strGroup);
            char c = (char) Integer.parseInt(strGroup, 16);
            sbA0l.append((CharSequence) str, iEnd, matcher.start());
            sbA0l.append(c);
            iEnd = matcher.end();
            i--;
        }
        if (iEnd < length) {
            sbA0l.append((CharSequence) str, iEnd, length);
        }
        if (sbA0l.length() != i3) {
            return null;
        }
        return sbA0l.toString();
    }

    public static String A0M(byte[] bArr) {
        int length = bArr.length;
        StringBuilder sbA0l = AnonymousClass001.A0l(length * 2);
        for (int i = 0; i < length; i++) {
            sbA0l.append(Character.forDigit((bArr[i] >> 4) & 15, 16));
            sbA0l.append(Character.forDigit(bArr[i] & 15, 16));
        }
        return sbA0l.toString();
    }

    public static void A0N(Context context) {
        String str;
        String str2;
        if (Build.VERSION.SDK_INT < 29 || context.getApplicationInfo().targetSdkVersion < 29) {
            return;
        }
        int i = Build.VERSION.SDK_INT;
        if (i == 30) {
            str = Build.MODEL;
            if (Ascii.equalsIgnoreCase(str, "moto g(20)")) {
                return;
            } else {
                str2 = "rmx3231";
            }
        } else {
            if (i != 34) {
                return;
            }
            str = Build.MODEL;
            str2 = "sm-x200";
        }
        Ascii.equalsIgnoreCase(str, str2);
    }

    public static void A0O(Handler handler, Runnable runnable) {
        Looper looper = handler.getLooper();
        if (looper.getThread().isAlive()) {
            if (looper == Looper.myLooper()) {
                runnable.run();
            } else {
                handler.post(runnable);
            }
        }
    }

    public static void A0P(long[] jArr, long j) {
        RoundingMode roundingMode = RoundingMode.DOWN;
        int i = 0;
        if (j >= 1000000 && j % 1000000 == 0) {
            long jA03 = C6OZ.A03(RoundingMode.UNNECESSARY, j, 1000000L);
            while (i < jArr.length) {
                jArr[i] = C6OZ.A03(roundingMode, jArr[i], jA03);
                i++;
            }
            return;
        }
        if (j < 1000000 && 1000000 % j == 0) {
            long jA032 = C6OZ.A03(RoundingMode.UNNECESSARY, 1000000L, j);
            while (i < jArr.length) {
                jArr[i] = C6OZ.A02(jArr[i], jA032);
                i++;
            }
            return;
        }
        while (i < jArr.length) {
            long j2 = jArr[i];
            if (j2 != 0) {
                jArr[i] = (j < j2 || j % j2 != 0) ? (j >= j2 || j2 % j != 0) ? A0G(roundingMode, j2, 1000000L, j) : C6OZ.A02(1000000L, C6OZ.A03(RoundingMode.UNNECESSARY, j2, j)) : C6OZ.A03(roundingMode, 1000000L, C6OZ.A03(RoundingMode.UNNECESSARY, j, j2));
            }
            i++;
        }
    }

    public static boolean A0Q(char c) {
        return c == '\"' || c == '%' || c == '*' || c == '/' || c == ':' || c == '<' || c == '\\' || c == '|' || c == '>' || c == '?';
    }

    public static boolean A0R(double x) {
        int exponent = Math.getExponent(x);
        if (exponent <= 1023) {
            return x == 0.0d || 52 - Long.numberOfTrailingZeros(AbstractC156477Vh.A00(x)) <= exponent;
        }
        return false;
    }

    public static boolean A0S(int i) {
        return i == 3 || i == 2 || i == 268435456 || i == 21 || i == 1342177280 || i == 22 || i == 1610612736 || i == 4;
    }

    public static boolean A0T(Context context) {
        UiModeManager uiModeManager = (UiModeManager) context.getApplicationContext().getSystemService("uimode");
        return uiModeManager != null && uiModeManager.getCurrentModeType() == 4;
    }

    public static boolean A0U(C6OJ c6oj, C6OJ c6oj2, Inflater inflater) {
        int iA05 = c6oj.A05();
        if (iA05 <= 0 || (c6oj.A02[c6oj.A01] & 255) != 120) {
            return false;
        }
        if (c6oj2.A02.length < iA05) {
            c6oj2.A0U(iA05 * 2);
        }
        if (inflater == null) {
            inflater = new Inflater();
        }
        inflater.setInput(c6oj.A02, c6oj.A01, c6oj.A05());
        int iInflate = 0;
        while (true) {
            try {
                byte[] bArr = c6oj2.A02;
                iInflate += inflater.inflate(bArr, iInflate, bArr.length - iInflate);
                if (inflater.finished()) {
                    c6oj2.A0W(iInflate);
                    inflater.reset();
                    return true;
                }
                if (inflater.needsDictionary() || inflater.needsInput()) {
                    break;
                }
                int length = c6oj2.A02.length;
                if (iInflate == length) {
                    c6oj2.A0U(length * 2);
                }
            } catch (DataFormatException unused) {
                return false;
            } finally {
                inflater.reset();
            }
        }
        return false;
    }

    public static boolean A0V(String str) {
        String str2;
        switch (str.hashCode()) {
            case -1487656890:
                if (!str.equals("image/avif") || Build.VERSION.SDK_INT < 34) {
                }
                break;
            case -1487464693:
                str2 = "image/heic";
                if (str.equals(str2)) {
                }
                break;
            case -1487464690:
                str2 = "image/heif";
                if (str.equals(str2)) {
                }
                break;
            case -1487394660:
                str2 = "image/jpeg";
                if (str.equals(str2)) {
                }
                break;
            case -1487018032:
                str2 = "image/webp";
                if (str.equals(str2)) {
                }
                break;
            case -879272239:
                str2 = "image/bmp";
                if (str.equals(str2)) {
                }
                break;
            case -879258763:
                str2 = "image/png";
                if (str.equals(str2)) {
                }
                break;
        }
        return false;
    }
}
