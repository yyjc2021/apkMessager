package com.facebook.common.stringformat;

import com.facebook.secure.strictmodedi.StrictModeDI;
import dalvik.annotation.optimization.NeverInline;
import java.util.Formattable;
import java.util.Formatter;
import java.util.MissingFormatArgumentException;
import java.util.UnknownFormatConversionException;
import p000X.AbstractC10760Rg;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;

/* loaded from: classes.dex */
public class StringFormatUtil {
    public static final Object[] A00 = {null};

    public static int A00(Object obj, Object obj2, Object obj3, Object obj4, String str, StringBuilder sb, int i) {
        int iA01;
        boolean z = sb == null;
        int i2 = i == 0 ? -1 : 0;
        int i3 = i2;
        int iA02 = 0;
        int i4 = 0;
        while (true) {
            if (i3 >= i) {
                break;
            }
            if (i3 == -1) {
                iA01 = A01(null, str, sb, iA02, false);
            } else if (i3 == 0) {
                iA01 = A01(obj, str, sb, iA02, true);
            } else if (i3 == 1) {
                iA01 = A01(obj2, str, sb, iA02, true);
            } else if (i3 == 2) {
                iA01 = A01(obj3, str, sb, iA02, true);
            } else {
                if (i3 != 3) {
                    throw new AssertionError();
                }
                iA01 = A01(obj4, str, sb, iA02, true);
            }
            if (iA01 == -1) {
                return -1;
            }
            if (z) {
                i4 += iA01;
            }
            iA02 = A02(str, iA02);
            if (i3 == i2 && iA02 == -200) {
                return z ? -2 : -3;
            }
            if (iA02 >= 0) {
                i3++;
            } else if (iA02 == -200 || iA02 == -201) {
                if (z) {
                    return i4;
                }
                return -3;
            }
        }
        return A03(str, sb, iA02, i4, z);
    }

    public static int A04(String str, StringBuilder sb, Object... objArr) {
        boolean z;
        boolean z2 = true;
        int i = 0;
        boolean z3 = sb == null;
        if (objArr == null || objArr.length == 0) {
            objArr = A00;
            z = true;
        } else {
            z = false;
        }
        int length = objArr.length;
        int iA02 = 0;
        int i2 = 0;
        boolean z4 = false;
        while (i < length) {
            int iA01 = A01(objArr[i], str, sb, iA02, !z);
            if (iA01 == -1) {
                return -1;
            }
            if (z3) {
                i2 += iA01;
            }
            iA02 = A02(str, iA02);
            if (iA02 == -200) {
                break;
            }
            if (iA02 == -201) {
                break;
            }
            i++;
            z4 = true;
        }
        z2 = z4;
        if (z3 && !z2) {
            return -2;
        }
        if (iA02 != -200 && iA02 != -201) {
            return A03(str, sb, iA02, i2, z3);
        }
        if (z3) {
            return i2;
        }
        return -3;
    }

    public static String A05(Object obj, Object obj2, Object obj3, Object obj4, String str, Object[] objArr, int i) {
        Object[] objArr2 = objArr;
        int iA04 = i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? A04(str, null, objArr) : A00(obj, obj2, obj3, obj4, str, null, 4) : A00(obj, obj2, obj3, null, str, null, 3) : A00(obj, obj2, null, null, str, null, 2) : A00(obj, null, null, null, str, null, 1) : A00(null, null, null, null, str, null, 0);
        if (iA04 != -1) {
            if (iA04 == -2) {
                return str;
            }
            StringBuilder sbA0l = AnonymousClass001.A0l(iA04);
            if (i == -1) {
                A04(str, sbA0l, objArr2);
            } else {
                A00(obj, obj2, obj3, obj4, str, sbA0l, i);
            }
            return sbA0l.toString();
        }
        if (i == 0) {
            objArr2 = new Object[0];
        } else if (i == 1) {
            objArr2 = new Object[]{obj};
        } else if (i == 2) {
            objArr2 = new Object[]{obj, obj2};
        } else if (i == 3) {
            objArr2 = new Object[]{obj, obj2, obj3};
        } else if (i == 4) {
            objArr2 = new Object[]{obj, obj2, obj3, obj4};
        }
        try {
            return AnonymousClass002.A08(str, objArr2);
        } catch (MissingFormatArgumentException | UnknownFormatConversionException e) {
            throw AnonymousClass001.A0T(AbstractC10760Rg.A0k(e.getMessage(), ": ", str));
        }
    }

    public static void appendFormatStrLocaleSafe(StringBuilder sb, String str, Object... objArr) {
        int iA04 = A04(str, null, objArr);
        if (iA04 == -1) {
            new Formatter(sb).format(null, str, objArr);
        } else if (iA04 == -2) {
            sb.append(str);
        } else {
            sb.ensureCapacity(iA04);
            A04(str, sb, objArr);
        }
    }

    public static String formatStrLocaleSafe(String str, Object obj, Object obj2) {
        return A05(obj, obj2, null, null, str, null, 2);
    }

    /* JADX WARN: Removed duplicated region for block: B:137:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x006c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x007c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:196:0x00c2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:202:0x00c7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:203:0x00c7 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int A01(Object obj, String str, StringBuilder sb, int i, boolean z) {
        int length;
        String string;
        boolean z2;
        char cCharAt;
        int length2 = str.length();
        int i2 = 0;
        while (i < length2) {
            char cCharAt2 = str.charAt(i);
            if (cCharAt2 == '%') {
                int i3 = i + 1;
                if (((length2 <= i3 || !((cCharAt = str.charAt(i3)) == 's' || cCharAt == 'd' || cCharAt == '%')) ? '\uff9b' : '\uff9c') == '\uff9c') {
                    char cCharAt3 = str.charAt(i + 1);
                    if (z) {
                        if (cCharAt3 == 's') {
                            if (!(obj instanceof Formattable)) {
                                if (obj instanceof String) {
                                    string = (String) obj;
                                } else {
                                    if (obj != null) {
                                        string = obj.toString();
                                    }
                                    string = StrictModeDI.empty;
                                    if (sb == null) {
                                        sb.append(string);
                                        return -3;
                                    }
                                    length = string.length();
                                    z2 = true;
                                    if (length == -1) {
                                        return -1;
                                    }
                                }
                                if (string == null) {
                                    string = StrictModeDI.empty;
                                }
                                if (sb == null) {
                                }
                            } else if (sb != null) {
                                throw new AssertionError();
                            }
                        } else if (cCharAt3 == 'd') {
                            if (obj == null) {
                                if (sb != null) {
                                    string = StrictModeDI.empty;
                                    sb.append(string);
                                    return -3;
                                }
                            } else if (obj instanceof Integer) {
                                if (sb != null) {
                                    sb.append(((Number) obj).intValue());
                                    return -3;
                                }
                                length = 11;
                                z2 = true;
                                if (length == -1) {
                                }
                            } else if (obj instanceof Short) {
                                if (sb != null) {
                                    sb.append(((Number) obj).intValue());
                                    return -3;
                                }
                                length = 6;
                                z2 = true;
                                if (length == -1) {
                                }
                            } else if (obj instanceof Byte) {
                                if (sb != null) {
                                    sb.append(((Number) obj).intValue());
                                    return -3;
                                }
                            } else if (obj instanceof Long) {
                                if (sb != null) {
                                    sb.append(((Number) obj).longValue());
                                    return -3;
                                }
                                length = 20;
                                z2 = true;
                                if (length == -1) {
                                }
                            } else if (sb != null) {
                                throw new AssertionError();
                            }
                            length = 4;
                            z2 = true;
                            if (length == -1) {
                            }
                        } else {
                            if (cCharAt3 != '%') {
                            }
                            if (sb != null) {
                            }
                            i++;
                            length = 1;
                            z2 = false;
                            if (sb != null) {
                            }
                        }
                        i2 += length;
                        if (!z2) {
                        }
                    } else {
                        if (cCharAt3 != '%') {
                        }
                        if (sb != null) {
                            sb.append('%');
                        }
                        i++;
                        length = 1;
                        z2 = false;
                        if (sb != null) {
                            i2 += length;
                            if (!z2) {
                                return i2;
                            }
                        } else {
                            continue;
                        }
                    }
                }
                return -1;
            }
            if (sb == null) {
                i2++;
            } else {
                sb.append(cCharAt2);
            }
            i++;
        }
        if (sb == null) {
            return i2;
        }
        return -3;
    }

    public static int A02(String str, int i) {
        int i2;
        char cCharAt;
        int length = str.length();
        boolean z = false;
        while (i < length) {
            if (str.charAt(i) == '%' && length > (i2 = i + 1) && ((cCharAt = str.charAt(i2)) == 's' || cCharAt == 'd' || cCharAt == '%')) {
                if (str.charAt(i + 1) != '%') {
                    return i + 2;
                }
                i++;
                z = true;
            }
            i++;
        }
        return z ? -201 : -200;
    }

    public static int A03(String str, StringBuilder sb, int i, int i2, boolean z) {
        int length = str.length();
        int i3 = 0;
        while (i < length) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '%') {
                if (length <= i + 1 || str.charAt(i + 1) != '%') {
                    if (z) {
                        return -1;
                    }
                    throw new AssertionError();
                }
                i++;
            }
            if (sb == null) {
                i3++;
            } else {
                sb.append(cCharAt);
            }
            i++;
        }
        if (z) {
            return i2 + i3;
        }
        return -3;
    }

    @NeverInline
    public static String formatStrLocaleSafe(String str) {
        return A05(null, null, null, null, str, null, 0);
    }

    public static String formatStrLocaleSafe(String str, Object... objArr) {
        return A05(null, null, null, null, str, objArr, -1);
    }

    public static String formatStrLocaleSafe(String str, Object obj, Object obj2, Object obj3, Object obj4) {
        return A05(obj, obj2, obj3, obj4, str, null, 4);
    }

    public static String formatStrLocaleSafe(String str, Object obj, Object obj2, Object obj3) {
        return A05(obj, obj2, obj3, null, str, null, 3);
    }

    @NeverInline
    public static String formatStrLocaleSafe(String str, Object obj) {
        return A05(obj, null, null, null, str, null, 1);
    }
}
