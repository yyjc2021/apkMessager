package com.facebook.common.dextricks.classifier;

import android.util.Log;
import com.facebook.common.dextricks.StringTreeSet;
import p000X.AbstractC10760Rg;

/* loaded from: classes.dex */
public final class NameClassifier {
    /* JADX WARN: Removed duplicated region for block: B:36:0x0073 A[Catch: IndexOutOfBoundsException -> 0x011e, TryCatch #0 {IndexOutOfBoundsException -> 0x011e, blocks: (B:3:0x0001, B:5:0x0008, B:68:0x00c1, B:70:0x00c7, B:72:0x00cd, B:74:0x00d5, B:76:0x00dd, B:78:0x00e6, B:80:0x00ec, B:83:0x00f3, B:55:0x00a3, B:86:0x00fb, B:90:0x0106, B:92:0x010e, B:94:0x0114, B:62:0x00b2, B:10:0x0027, B:12:0x002d, B:14:0x0033, B:16:0x003b, B:21:0x0046, B:23:0x004c, B:25:0x0052, B:27:0x005a, B:29:0x0060, B:31:0x0068, B:36:0x0073, B:38:0x0079, B:40:0x007f), top: B:101:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A00(String str) {
        try {
            int length = str.length();
            if (length > 6) {
                char cCharAt = str.charAt(0);
                if (cCharAt == 'a') {
                    if (length >= 10) {
                        if (str.charAt(7) == 'x' && str.charAt(8) == '.') {
                            if (!str.startsWith("ndroidx.", 1) || str.startsWith("test.", 9)) {
                                return true;
                            }
                        } else if (length >= 16) {
                            if (str.charAt(8) == 's' && str.charAt(9) == 'u' && str.charAt(15) == '.' && str.charAt(7) == '.') {
                                if (!str.startsWith("ndroid.support", 1) || str.startsWith("test.", 16)) {
                                    return true;
                                }
                            } else if (str.charAt(8) == 'a' && str.charAt(12) == '.') {
                                return !str.startsWith("ndroid.arch.", 1);
                            }
                        } else if (length >= 13) {
                        }
                    }
                    return true;
                }
                if (cCharAt == 'j') {
                    char cCharAt2 = str.charAt(1);
                    if (cCharAt2 != 'a' && cCharAt2 != 'u') {
                        return false;
                    }
                } else if (cCharAt != 'l') {
                    if (cCharAt == 'o') {
                        char cCharAt3 = str.charAt(4);
                        if (cCharAt3 != 'a') {
                            if (cCharAt3 != 'j') {
                                if (cCharAt3 != 'w') {
                                    if (cCharAt3 != 'x') {
                                        return false;
                                    }
                                } else if (str.charAt(5) == '3') {
                                    return true;
                                }
                            }
                        } else if (length >= 12 && str.charAt(5) == 'p' && str.charAt(6) == 'a' && str.charAt(10) == '.') {
                            return true;
                        }
                    } else if (cCharAt != 's') {
                        if (cCharAt != 'c') {
                            if (cCharAt != 'd' || length < 8) {
                            }
                        } else {
                            if (length >= 29 && str.charAt(4) == 'a' && str.charAt(5) == 'n' && str.charAt(12) == 'i' && str.charAt(27) == '.') {
                                return !str.startsWith("om.android.installreferrer.", 1);
                            }
                            if (str.charAt(4) == 'a' && str.charAt(5) == 'n') {
                                return true;
                            }
                        }
                    } else if (str.charAt(3) == '.') {
                        return true;
                    }
                }
                return true;
            }
            return false;
        } catch (IndexOutOfBoundsException e) {
            Log.e("NameClassifier", AbstractC10760Rg.A0Z("Class out of bounds: ", str), e);
            return false;
        }
    }

    public static boolean A01(String str, String str2) {
        if (str != null) {
            try {
                if (StringTreeSet.search(str2, str)) {
                    return true;
                }
            } catch (IndexOutOfBoundsException e) {
                Log.e("NameClassifier", AbstractC10760Rg.A0Z("StringTreeSet search out of bounds for class: ", str2), e);
            }
        }
        return str2.length() == 38 && str2.charAt(3) == '.' && str2.charAt(13) == 'r' && str2.charAt(19) == 'L' && str2.charAt(23) == 'T' && str2.charAt(27) == 'P';
    }
}
