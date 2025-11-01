package p000X;

import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.mapbox.mapboxsdk.location.LocationComponentCompassEngine;
import dalvik.annotation.optimization.NeverInline;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import java.util.regex.Pattern;

/* renamed from: X.3tU */
/* loaded from: classes3.dex */
public final class C83213tU {
    public static final String A01 = String.valueOf(Long.MIN_VALUE).substring(1);
    public static final String A00 = String.valueOf(Long.MAX_VALUE);
    public static final Pattern A02 = Pattern.compile("[+-]?[0-9]*[\\.]?[0-9]+([eE][+-]?[0-9]+)?");
    public static final Pattern A03 = Pattern.compile("[+-]?[0-9]+[\\.]");

    @NeverInline
    public static double A00(String str, boolean z) {
        return z ? Double.longBitsToDouble(C4VA.A01.A00(str, str.length())) : Double.parseDouble(str);
    }

    @NeverInline
    public static double A01(char[] cArr, int i, int i2, boolean z) {
        return z ? Double.longBitsToDouble(C4VA.A00.A00(cArr, i, i2)) : Double.parseDouble(new String(cArr, i, i2));
    }

    @NeverInline
    public static float A02(String str, boolean z) {
        return z ? Float.intBitsToFloat((int) C4VB.A01.A00(str, str.length())) : Float.parseFloat(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0065 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int A03(String str) {
        boolean z = false;
        char cCharAt = str.charAt(0);
        int length = str.length();
        int i = 1;
        if (cCharAt == '-') {
            z = true;
            if (length != 1 && length <= 10) {
                cCharAt = str.charAt(1);
                i = 2;
                if (cCharAt <= '9' && cCharAt >= '0') {
                    int i2 = cCharAt - '0';
                    if (i < length) {
                        int i3 = i + 1;
                        char cCharAt2 = str.charAt(i);
                        if (cCharAt2 <= '9' && cCharAt2 >= '0') {
                            i2 = (i2 * 10) + (cCharAt2 - '0');
                            if (i3 < length) {
                                int i4 = i3 + 1;
                                char cCharAt3 = str.charAt(i3);
                                if (cCharAt3 <= '9' && cCharAt3 >= '0') {
                                    i2 = (i2 * 10) + (cCharAt3 - '0');
                                    if (i4 < length) {
                                        while (true) {
                                            int i5 = i4 + 1;
                                            char cCharAt4 = str.charAt(i4);
                                            if (cCharAt4 <= '9' && cCharAt4 >= '0') {
                                                i2 = (i2 * 10) + (cCharAt4 - '0');
                                                if (i5 >= length) {
                                                    break;
                                                }
                                                i4 = i5;
                                            } else {
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    return !z ? -i2 : i2;
                }
            }
        } else if (length <= 9) {
            if (cCharAt <= '9') {
                int i22 = cCharAt - '0';
                if (i < length) {
                }
                if (!z) {
                }
            }
        }
        return Integer.parseInt(str);
    }

    public static int A04(String str, int i) {
        String strTrim;
        int length;
        if (str == null || (length = (strTrim = str.trim()).length()) == 0) {
            return i;
        }
        int i2 = 0;
        char cCharAt = strTrim.charAt(0);
        if (cCharAt == '+') {
            strTrim = strTrim.substring(1);
            length = strTrim.length();
        } else if (cCharAt == '-') {
            i2 = 1;
        }
        while (i2 < length) {
            try {
                char cCharAt2 = strTrim.charAt(i2);
                if (cCharAt2 > '9' || cCharAt2 < '0') {
                    return (int) Double.longBitsToDouble(C4VA.A01.A00(strTrim, strTrim.length()));
                }
                i2++;
            } catch (NumberFormatException unused) {
                return i;
            }
        }
        return Integer.parseInt(strTrim);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static int A05(char[] cArr, int i, int i2) {
        if (i2 > 0 && cArr[i] == '+') {
            i++;
            i2--;
        }
        int i3 = cArr[(i + i2) - 1] - '0';
        switch (i2) {
            case 2:
                return i3 + ((cArr[i] - '0') * 10);
            case 3:
                i3 += (cArr[i] - '0') * 100;
                i++;
                return i3 + ((cArr[i] - '0') * 10);
            case 4:
                i3 += (cArr[i] - '0') * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                i++;
                i3 += (cArr[i] - '0') * 100;
                i++;
                return i3 + ((cArr[i] - '0') * 10);
            case 5:
                i3 += (cArr[i] - '0') * HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS;
                i++;
                i3 += (cArr[i] - '0') * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                i++;
                i3 += (cArr[i] - '0') * 100;
                i++;
                return i3 + ((cArr[i] - '0') * 10);
            case 6:
                i3 += (cArr[i] - '0') * LocationComponentCompassEngine.SENSOR_DELAY_MICROS;
                i++;
                i3 += (cArr[i] - '0') * HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS;
                i++;
                i3 += (cArr[i] - '0') * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                i++;
                i3 += (cArr[i] - '0') * 100;
                i++;
                return i3 + ((cArr[i] - '0') * 10);
            case 7:
                i3 += (cArr[i] - '0') * 1000000;
                i++;
                i3 += (cArr[i] - '0') * LocationComponentCompassEngine.SENSOR_DELAY_MICROS;
                i++;
                i3 += (cArr[i] - '0') * HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS;
                i++;
                i3 += (cArr[i] - '0') * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                i++;
                i3 += (cArr[i] - '0') * 100;
                i++;
                return i3 + ((cArr[i] - '0') * 10);
            case 8:
                i3 += (cArr[i] - '0') * 10000000;
                i++;
                i3 += (cArr[i] - '0') * 1000000;
                i++;
                i3 += (cArr[i] - '0') * LocationComponentCompassEngine.SENSOR_DELAY_MICROS;
                i++;
                i3 += (cArr[i] - '0') * HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS;
                i++;
                i3 += (cArr[i] - '0') * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                i++;
                i3 += (cArr[i] - '0') * 100;
                i++;
                return i3 + ((cArr[i] - '0') * 10);
            case 9:
                i3 += (cArr[i] - '0') * 100000000;
                i++;
                i3 += (cArr[i] - '0') * 10000000;
                i++;
                i3 += (cArr[i] - '0') * 1000000;
                i++;
                i3 += (cArr[i] - '0') * LocationComponentCompassEngine.SENSOR_DELAY_MICROS;
                i++;
                i3 += (cArr[i] - '0') * HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS;
                i++;
                i3 += (cArr[i] - '0') * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                i++;
                i3 += (cArr[i] - '0') * 100;
                i++;
                return i3 + ((cArr[i] - '0') * 10);
            default:
                return i3;
        }
    }

    public static long A06(String str) {
        return str.length() <= 9 ? A03(str) : Long.parseLong(str);
    }

    public static long A07(String str, long j) {
        String strTrim;
        int length;
        if (str == null || (length = (strTrim = str.trim()).length()) == 0) {
            return j;
        }
        int i = 0;
        char cCharAt = strTrim.charAt(0);
        if (cCharAt == '+') {
            strTrim = strTrim.substring(1);
            length = strTrim.length();
        } else if (cCharAt == '-') {
            i = 1;
        }
        while (i < length) {
            try {
                char cCharAt2 = strTrim.charAt(i);
                if (cCharAt2 > '9' || cCharAt2 < '0') {
                    return (long) Double.longBitsToDouble(C4VA.A01.A00(strTrim, strTrim.length()));
                }
                i++;
            } catch (NumberFormatException unused) {
                return j;
            }
        }
        return Long.parseLong(strTrim);
    }

    public static long A08(char[] cArr, int i, int i2) {
        int i3 = i2 - 9;
        return (A05(cArr, i, i3) * 1000000000) + A05(cArr, i + i3, 9);
    }

    public static BigDecimal A09(String str, boolean z) {
        Object[] objArrA1a;
        String str2;
        try {
            if (!z && str.length() < 500) {
                return new BigDecimal(str);
            }
            return C53953Qjl.A00(str);
        } catch (ArithmeticException | NumberFormatException e) {
            String message = e.getMessage();
            if (message == null) {
                message = "Not a valid number representation";
            }
            int length = str.length();
            if (length <= 1000) {
                objArrA1a = new Object[]{str};
                str2 = "\"%s\"";
            } else {
                objArrA1a = C18O.A1a(str.substring(0, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE), Integer.valueOf(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE), length);
                str2 = "\"%s\" (truncated to %d chars (from %d))";
            }
            throw new NumberFormatException(String.format("Value %s can not be deserialized as `java.math.BigDecimal`, reason:  %s", String.format(str2, objArrA1a), message));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:95:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static BigInteger A0A(String str, boolean z) {
        int i;
        if (!z) {
            return new BigInteger(str);
        }
        try {
            QTR qtr = QTR.$redex_init_class;
            int length = str.length();
            try {
                if (((length - length) | length) < 0) {
                    throw AnonymousClass001.A0L(AbstractC50862Ofx.A00(258));
                }
                char cCharAt = str.charAt(0);
                boolean zA1P = AnonymousClass001.A1P(cCharAt, 45);
                if (!zA1P) {
                    i = 0;
                    if (cCharAt == '+') {
                        i = 1;
                        if ((1 < length ? str.charAt(1) : (char) 0) == 0) {
                            throw new NumberFormatException("illegal syntax");
                        }
                    }
                }
                int i2 = length - i;
                if (i2 > 18) {
                    while (i < length && str.charAt(i) == '0') {
                        i++;
                    }
                    if (length - i > 646456993) {
                        throw new NumberFormatException(AbstractC50862Ofx.A00(129));
                    }
                    BigInteger bigInteger = C54030Qma.A01;
                    TreeMap treeMap = new TreeMap();
                    treeMap.put(0, BigInteger.valueOf(5L));
                    treeMap.put(16, C54030Qma.A01);
                    C54030Qma.A03(treeMap, i, length);
                    Iterator itA10 = AnonymousClass001.A10(treeMap);
                    while (itA10.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                        entryA13.setValue(((BigInteger) entryA13.getValue()).shiftLeft(AnonymousClass001.A01(entryA13.getKey())));
                    }
                    BigInteger bigIntegerA01 = C53805Qbc.A01(str, treeMap, i, length);
                    return zA1P ? bigIntegerA01.negate() : bigIntegerA01;
                }
                int i3 = (i2 & 7) + i;
                int i4 = 0;
                boolean z2 = true;
                while (i < i3) {
                    char cCharAt2 = str.charAt(i);
                    boolean z3 = false;
                    if (((char) (cCharAt2 - '0')) < '\n') {
                        z3 = true;
                    }
                    z2 &= z3;
                    i4 = ((i4 * 10) + cCharAt2) - 48;
                    i++;
                }
                if (!z2) {
                    i4 = -1;
                }
                long j = i4;
                boolean z4 = j >= 0;
                while (i3 < length) {
                    int iA02 = C54045Qmw.A02(str, i3);
                    boolean z5 = false;
                    if (iA02 >= 0) {
                        z5 = true;
                    }
                    z4 &= z5;
                    j = (j * 100000000) + iA02;
                    i3 += 8;
                }
                if (!z4) {
                    throw new NumberFormatException("illegal syntax");
                }
                if (zA1P) {
                    j = -j;
                }
                return BigInteger.valueOf(j);
            } catch (ArithmeticException e) {
                NumberFormatException numberFormatException = new NumberFormatException(AbstractC50862Ofx.A00(129));
                numberFormatException.initCause(e);
                throw numberFormatException;
            }
        } catch (NumberFormatException e2) {
            if (str.length() > 1000) {
                str = AbstractC10760Rg.A0Z(str.substring(0, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE), " [truncated]");
            }
            throw new NumberFormatException(AbstractC10760Rg.A0x("Value \"", str, "\" can not be represented as `java.math.BigInteger`, reason: ", e2.getMessage()));
        }
    }

    public static boolean A0B(String str) {
        if (str != null && !str.isEmpty()) {
            if (str.length() == 1) {
                char cCharAt = str.charAt(0);
                if (cCharAt <= '9' && cCharAt >= '0') {
                    return true;
                }
            } else if (A02.matcher(str).matches() || A03.matcher(str).matches()) {
                return true;
            }
        }
        return false;
    }
}
