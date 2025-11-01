package p000X;

import com.facebook.common.dextricks.OdexSchemeArtXdex;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.reflect.Method;
import java.net.IDN;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* renamed from: X.QoN */
/* loaded from: classes10.dex */
public abstract class AbstractC54088QoN {
    public static final Method A00;
    public static final Comparator A01;
    public static final TimeZone A02;
    public static final Pattern A03;
    public static final QW9 A05;
    public static final RJM A06;
    public static final byte[] A07;
    public static final Charset A09;
    public static final Charset A0A;
    public static final C111915Mi A0B;
    public static final String[] A08 = new String[0];
    public static final Qm5 A04 = Qm5.A01(new String[0]);

    static {
        byte[] bArr = new byte[0];
        A07 = bArr;
        Method declaredMethod = null;
        C5MX c5mx = new C5MX();
        c5mx.A0I(bArr, 0);
        A06 = new C55466RiM(c5mx);
        A05 = new QW9(bArr);
        A0B = C111915Mi.A00(C111865Md.A02("efbbbf"), C111865Md.A02("feff"), C111865Md.A02("fffe"), C111865Md.A02("0000ffff"), C111865Md.A02("ffff0000"));
        A09 = Charset.forName("UTF-32BE");
        A0A = Charset.forName("UTF-32LE");
        A02 = TimeZone.getTimeZone("GMT");
        A01 = new C50913Ogt(18);
        try {
            declaredMethod = Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class);
        } catch (Exception unused) {
        }
        A00 = declaredMethod;
        A03 = Pattern.compile("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");
    }

    public static int A00(char c) {
        char c2;
        if (c < '0') {
            return -1;
        }
        if (c <= '9') {
            return c - '0';
        }
        char c3 = 'a';
        if (c >= 'a') {
            c2 = 'f';
        } else {
            c3 = 'A';
            if (c < 'A') {
                return -1;
            }
            c2 = 'F';
        }
        if (c <= c2) {
            return (c - c3) + 10;
        }
        return -1;
    }

    public static int A01(String str, String str2, int i, int i2) {
        while (i < i2) {
            if (str2.indexOf(str.charAt(i)) != -1) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static int A02(TimeUnit timeUnit) {
        long millis = timeUnit.toMillis(20L);
        if (millis > 2147483647L) {
            throw AbstractC10760Rg.A04("timeout", " too large.");
        }
        if (millis == 0) {
            throw AbstractC10760Rg.A04("timeout", " too small.");
        }
        return (int) millis;
    }

    /* JADX WARN: Removed duplicated region for block: B:188:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x00d8 A[LOOP:5: B:204:0x008d->B:229:0x00d8, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:237:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x00f2 A[ADDED_TO_REGION, EDGE_INSN: B:294:0x00f2->B:236:0x00f2 BREAK  A[LOOP:0: B:176:0x002b->B:195:0x0062], REMOVE, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:319:0x00b3 A[EDGE_INSN: B:319:0x00b3->B:219:0x00b3 BREAK  A[LOOP:5: B:204:0x008d->B:229:0x00d8], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String A03(String str) throws UnknownHostException {
        boolean z;
        int i;
        int length;
        InetAddress byAddress;
        boolean z2;
        int i2;
        if (str.contains(":")) {
            if (str.startsWith("[") && str.endsWith("]")) {
                i = 1;
                length = str.length() - 1;
            } else {
                i = 0;
                length = str.length();
            }
            byte[] bArr = new byte[16];
            int i3 = 0;
            int i4 = 0;
            int i5 = -1;
            int i6 = -1;
            while (true) {
                byAddress = null;
                if (i >= length) {
                    break;
                }
                if (i4 == 16) {
                    break;
                }
                if (i + 2 <= length && str.regionMatches(i, "::", 0, 2)) {
                    if (i5 != -1) {
                        break;
                    }
                    i += 2;
                    i4 += 2;
                    i5 = i4;
                    if (i == length) {
                        break;
                    }
                    i6 = i;
                    int i7 = 0;
                    while (i < length) {
                    }
                    i2 = i - i6;
                    if (i2 != 0) {
                    }
                } else if (i4 == 0) {
                    i6 = i;
                    int i72 = 0;
                    while (i < length) {
                        int iA00 = A00(str.charAt(i));
                        if (iA00 == -1) {
                            break;
                        }
                        i72 = (i72 << 4) + iA00;
                        i++;
                    }
                    i2 = i - i6;
                    if (i2 != 0 || i2 > 4) {
                        break;
                    }
                    int i8 = i4 + 1;
                    AbstractC50863Ofy.A1C(i72 >>> 8, bArr, i4);
                    i4 = i8 + 1;
                    AbstractC50863Ofy.A1C(i72, bArr, i8);
                } else {
                    if (str.regionMatches(i, ":", 0, 1)) {
                        i++;
                        i6 = i;
                        int i722 = 0;
                        while (i < length) {
                        }
                        i2 = i - i6;
                        if (i2 != 0) {
                            break;
                        }
                        break;
                        break;
                    }
                    if (str.regionMatches(i, ".", 0, 1)) {
                        int i9 = i4 - 2;
                        int i10 = i6;
                        int i11 = i9;
                        loop5: while (true) {
                            z2 = false;
                            if (i6 < length) {
                                if (i11 == 16) {
                                    break;
                                }
                                if (i11 != i9) {
                                    if (str.charAt(i6) != '.') {
                                        break;
                                    }
                                    i10 = i6 + 1;
                                    i6 = i10;
                                    int i12 = 0;
                                    while (i6 < length) {
                                    }
                                    if (i6 - i10 != 0) {
                                    }
                                } else {
                                    i6 = i10;
                                    int i122 = 0;
                                    while (i6 < length) {
                                        char cCharAt = str.charAt(i6);
                                        if (cCharAt < '0' || cCharAt > '9') {
                                            break;
                                        }
                                        if ((i122 == 0 && i10 != i6) || (i122 = ((i122 * 10) + cCharAt) - 48) > 255) {
                                            break loop5;
                                        }
                                        i6++;
                                    }
                                    if (i6 - i10 != 0) {
                                        break;
                                    }
                                    bArr[i11] = (byte) i122;
                                    i11++;
                                    i10 = i6;
                                }
                            } else if (i11 == i9 + 4) {
                                z2 = true;
                            }
                        }
                        if (z2) {
                            i4 += 2;
                        }
                    }
                }
            }
            if (i4 == 16) {
                try {
                    byAddress = InetAddress.getByAddress(bArr);
                    if (byAddress != null) {
                        byte[] address = byAddress.getAddress();
                        int length2 = address.length;
                        if (length2 != 16) {
                            if (length2 == 4) {
                                return byAddress.getHostAddress();
                            }
                            throw AnonymousClass001.A0J(AbstractC10760Rg.A0k("Invalid IPv6 address: '", str, "'"));
                        }
                        int i13 = -1;
                        int i14 = 0;
                        int i15 = 0;
                        while (i14 < length2) {
                            int i16 = i14;
                            while (i16 < 16 && address[i16] == 0 && address[i16 + 1] == 0) {
                                i16 += 2;
                            }
                            int i17 = i16 - i14;
                            if (i17 > i15 && i17 >= 4) {
                                i13 = i14;
                                i15 = i17;
                            }
                            i14 = i16 + 2;
                        }
                        C5MX c5mx = new C5MX();
                        while (i3 < length2) {
                            if (i3 == i13) {
                                c5mx.DME(58);
                                i3 += i15;
                                if (i3 == 16) {
                                    c5mx.DME(58);
                                }
                            } else {
                                if (i3 > 0) {
                                    c5mx.DME(58);
                                }
                                c5mx.DMN(((address[i3] & 255) << 8) | (address[i3 + 1] & 255));
                                i3 += 2;
                            }
                        }
                        return c5mx.A06();
                    }
                } catch (UnknownHostException unused) {
                    throw new AssertionError();
                }
            } else {
                if (i5 != -1) {
                    int i18 = i4 - i5;
                    System.arraycopy(bArr, i5, bArr, 16 - i18, i18);
                    Arrays.fill(bArr, i5, (16 - i4) + i5, (byte) 0);
                    byAddress = InetAddress.getByAddress(bArr);
                }
                if (byAddress != null) {
                }
            }
        } else {
            try {
                String lowerCase = IDN.toASCII(str).toLowerCase(Locale.US);
                if (!lowerCase.isEmpty()) {
                    for (int i19 = 0; i19 < lowerCase.length(); i19++) {
                        char cCharAt2 = lowerCase.charAt(i19);
                        if (cCharAt2 <= 31 || cCharAt2 >= '\u007f' || " #%/:?@[\\]".indexOf(cCharAt2) != -1) {
                            z = true;
                            break;
                        }
                    }
                    z = false;
                    if (z) {
                        return null;
                    }
                    return lowerCase;
                }
            } catch (IllegalArgumentException unused2) {
                return null;
            }
        }
        return null;
    }

    public static String A04(String str, int i, int i2) {
        int i3;
        while (true) {
            if (i < i2) {
                char cCharAt = str.charAt(i);
                if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                    break;
                }
                i++;
            } else {
                i = i2;
                break;
            }
        }
        while (true) {
            i2--;
            if (i2 < i) {
                i3 = i;
                break;
            }
            char cCharAt2 = str.charAt(i2);
            if (cCharAt2 != '\t' && cCharAt2 != '\n' && cCharAt2 != '\f' && cCharAt2 != '\r' && cCharAt2 != ' ') {
                i3 = i2 + 1;
                break;
            }
        }
        return str.substring(i, i3);
    }

    public static String A05(C54056QnG c54056QnG, boolean z) {
        String strA0k = c54056QnG.A02;
        if (strA0k.contains(":")) {
            strA0k = AbstractC10760Rg.A0k("[", strA0k, "]");
        }
        return (z || c54056QnG.A00 != C54056QnG.A00(c54056QnG.A04)) ? AbstractC10760Rg.A0h(strA0k, ":", c54056QnG.A00) : strA0k;
    }

    public static List A06(Object... objArr) {
        return Collections.unmodifiableList(Arrays.asList((Object[]) objArr.clone()));
    }

    public static Qm5 A07(List list) {
        QQW qqw = new QQW();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C53918Qir c53918Qir = (C53918Qir) it.next();
            qqw.A01(c53918Qir.A01.A09(), c53918Qir.A02.A09());
        }
        return new Qm5(qqw);
    }

    public static void A08(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    public static void A09(Socket socket) throws IOException {
        if (socket != null) {
            try {
                socket.close();
            } catch (AssertionError e) {
                if (!A0A(e)) {
                    throw e;
                }
            } catch (RuntimeException e2) {
                throw e2;
            } catch (Exception unused) {
            }
        }
    }

    public static boolean A0A(AssertionError assertionError) {
        return (assertionError.getCause() == null || assertionError.getMessage() == null || !assertionError.getMessage().contains("getsockname failed")) ? false : true;
    }

    public static boolean A0B(TimeUnit timeUnit, InterfaceC56200Ry1 interfaceC56200Ry1, int i) {
        long jNanoTime = System.nanoTime();
        long jA00 = interfaceC56200Ry1.DEx().A06() ? interfaceC56200Ry1.DEx().A00() - jNanoTime : Long.MAX_VALUE;
        interfaceC56200Ry1.DEx().A03(Math.min(jA00, timeUnit.toNanos(i)) + jNanoTime);
        try {
            C5MX c5mx = new C5MX();
            while (interfaceC56200Ry1.Ckm(c5mx, OdexSchemeArtXdex.STATE_PGO_ATTEMPTED) != -1) {
                c5mx.A0A();
            }
            C5MT c5mtDEx = interfaceC56200Ry1.DEx();
            if (jA00 == Long.MAX_VALUE) {
                c5mtDEx.A01();
                return true;
            }
            c5mtDEx.A03(jNanoTime + jA00);
            return true;
        } catch (InterruptedIOException unused) {
            C5MT c5mtDEx2 = interfaceC56200Ry1.DEx();
            if (jA00 == Long.MAX_VALUE) {
                c5mtDEx2.A01();
                return false;
            }
            c5mtDEx2.A03(jNanoTime + jA00);
            return false;
        } catch (Throwable th) {
            C5MT c5mtDEx3 = interfaceC56200Ry1.DEx();
            if (jA00 == Long.MAX_VALUE) {
                c5mtDEx3.A01();
                throw th;
            }
            c5mtDEx3.A03(jNanoTime + jA00);
            throw th;
        }
    }

    public static boolean A0C(C54056QnG c54056QnG, C54056QnG c54056QnG2) {
        return c54056QnG.A02.equals(c54056QnG2.A02) && c54056QnG.A00 == c54056QnG2.A00 && c54056QnG.A04.equals(c54056QnG2.A04);
    }
}
