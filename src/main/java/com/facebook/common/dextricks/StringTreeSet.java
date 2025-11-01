package com.facebook.common.dextricks;

import android.os.Build;
import p000X.AbstractC10760Rg;
import p000X.AnonymousClass001;

/* loaded from: classes.dex */
public class StringTreeSet {
    public static final int BITS_PER_PAYLOAD_UNIT = 6;
    public static final int CHILDREN_SIZE = 4;
    public static final int FLAG_NONTERMINAL = 16;
    public static final int FLAG_NO_PAYLOAD = 8;
    public static final int FLAG_PAYLOAD_UNIT = 64;
    public static final boolean IS_OS_VERSION_CHAOTIC;
    public static final int OFFSET_BASE_ENCODING = 127;
    public static final int PAYLOAD_MASK = 63;
    public static final int PAYLOAD_UNITS_MASK = 7;
    public static final int SINGLE_SYMBOL_MIN_VALUE = 32;
    public static final String TAG = "StringTreeSet";
    public static volatile Logger sLogger;

    public interface Logger {
        void onStringTreeLookup(String str);
    }

    public static boolean search(String str, String str2) {
        return searchMapAtPos(str, str2, 0, 1) != 1;
    }

    public static int searchMap(String str, String str2, int i) {
        return searchMapAtPos(str, str2, 0, i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x00a4, code lost:
    
        return r13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int searchMapAtPos(String str, String str2, int i, int i2) {
        int i3 = 0;
        int i4 = i;
        int i5 = 0;
        while (true) {
            int i6 = 3;
            if (i5 < str.length()) {
                char cCharAt = str.charAt(i5);
                int i7 = i4 + 1;
                char cCharAt2 = str2.charAt(i4);
                if (cCharAt2 < ' ') {
                    int i8 = i7 + (cCharAt2 & 7);
                    int i9 = i8 + 1;
                    int iCharAt = str2.charAt(i8) - 1;
                    if (iCharAt < 1) {
                        break;
                    }
                    int i10 = i9 + 1;
                    int i11 = iCharAt - 1;
                    if (str2.charAt(i9) != cCharAt) {
                        int iBinarySearch = binarySearch(cCharAt, str2, i10, i11);
                        if (iBinarySearch == -1) {
                            break;
                        }
                        int i12 = i10 + (iBinarySearch * 4);
                        int iCharAt2 = 0;
                        do {
                            iCharAt2 = ((iCharAt2 * OFFSET_BASE_ENCODING) + str2.charAt(i12 + i6)) - 1;
                            i6--;
                        } while (i6 > 0);
                        i7 = iCharAt2 + i;
                    } else {
                        i7 = i10 + (i11 * 4);
                    }
                } else if (cCharAt2 != cCharAt) {
                    return i2;
                }
                i4 = i7;
                i5++;
            } else {
                int i13 = i4 + 1;
                char cCharAt3 = str2.charAt(i4);
                if (cCharAt3 < ' ' && (cCharAt3 & 16) != 16) {
                    if ((cCharAt3 & '\b') == 8) {
                        return 0;
                    }
                    int i14 = cCharAt3 & 7;
                    i2 = 0;
                    while (i3 < i14) {
                        int i15 = i13 + 1;
                        char cCharAt4 = str2.charAt(i13);
                        if ((cCharAt4 & '@') != 64) {
                            throw AnonymousClass001.A0P(AbstractC10760Rg.A0V("Bad data at ", i15 - 1));
                        }
                        int i16 = cCharAt4 & '?';
                        if (i3 == 5) {
                            if (i16 > 3) {
                                throw new ArithmeticException("overflow");
                            }
                            i2 |= i16 << (i3 * 6);
                            i3++;
                            i13 = i15;
                        } else {
                            if (i3 == 6 && i16 != 0) {
                                throw new ArithmeticException("overflow");
                            }
                            i2 |= i16 << (i3 * 6);
                            i3++;
                            i13 = i15;
                        }
                    }
                }
            }
        }
    }

    static {
        IS_OS_VERSION_CHAOTIC = Build.VERSION.SDK_INT <= 30;
    }

    public static int binarySearch(char c, String str, int i, int i2) {
        int i3 = i2 - 1;
        int i4 = 0;
        while (i4 <= i3) {
            int i5 = (i4 + i3) >> 1;
            char cCharAt = str.charAt((i5 * 4) + i);
            if (cCharAt == c) {
                return i5;
            }
            if (cCharAt > c) {
                i3 = i5 - 1;
            } else {
                i4 = i5 + 1;
            }
        }
        return -1;
    }

    public static Logger getLogger() {
        return sLogger;
    }

    public static int searchMapStringify(Object obj, String str, int i) {
        int iSearchMapAtPos;
        Logger logger = sLogger;
        if (obj == null) {
            if (logger != null) {
                logger.onStringTreeLookup(null);
            }
            return i;
        }
        if (!IS_OS_VERSION_CHAOTIC) {
            String name = obj instanceof Class ? ((Class) obj).getName() : obj.toString();
            if (logger != null) {
                logger.onStringTreeLookup(name);
            }
            return searchMapAtPos(name, str, 0, i);
        }
        synchronized (StringTreeSet.class) {
            String name2 = obj instanceof Class ? ((Class) obj).getName() : obj.toString();
            if (logger != null) {
                logger.onStringTreeLookup(name2);
            }
            iSearchMapAtPos = searchMapAtPos(name2, str, 0, i);
        }
        return iSearchMapAtPos;
    }

    public static int decodeBase127Int(String str, int i) {
        return (str.charAt(i) - 1) + ((str.charAt(i + 1) - 1) * OFFSET_BASE_ENCODING) + ((str.charAt(i + 2) - 1) * OFFSET_BASE_ENCODING * OFFSET_BASE_ENCODING);
    }

    public static String searchStringToStringMap(String str, String str2, String str3) {
        int length = str2.length();
        if (length < 6) {
            throw AnonymousClass001.A0L(String.valueOf(length));
        }
        int iDecodeBase127Int = decodeBase127Int(str2, 0);
        if (iDecodeBase127Int < 6) {
            throw new IllegalStateException();
        }
        int iDecodeBase127Int2 = decodeBase127Int(str2, 3);
        if (iDecodeBase127Int2 < 6) {
            throw new IllegalStateException();
        }
        int iSearchMapAtPos = searchMapAtPos(str, str2, iDecodeBase127Int, Integer.MAX_VALUE);
        if (iSearchMapAtPos == Integer.MAX_VALUE) {
            return str3;
        }
        if (iSearchMapAtPos < 0) {
            throw AnonymousClass001.A0P(String.valueOf(iSearchMapAtPos));
        }
        int i = iSearchMapAtPos + iDecodeBase127Int2;
        int iDecodeBase127Int3 = decodeBase127Int(str2, i);
        int i2 = i + 3;
        return str2.substring(i2, iDecodeBase127Int3 + i2);
    }

    public static void setLogger(Logger logger) {
        sLogger = logger;
    }
}
