package p000X;

import android.util.Log;
import java.io.PrintStream;
import redex.C$StoreFenceHelper;

/* renamed from: X.0Nr */
/* loaded from: classes.dex */
public final class C09990Nr {
    public static boolean A02;
    public C0Ns A00 = null;
    public String A01 = "FBMinLog";

    public C09990Nr() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static void A01(int i, String str, String str2, Throwable th, int i2) throws ClassNotFoundException {
        String message;
        if (th != null && (i2 & 2) == 2) {
            C17820l4 c17820l4 = C17670ko.A02;
            String strA0x = AbstractC10760Rg.A0x("Err ", AnonymousClass001.A0Y(th), ": ", th.getMessage());
            th = null;
            if (strA0x != null) {
                str2 = AbstractC10760Rg.A0Z(str2, strA0x);
            }
        }
        if (!A02) {
            if (i == 3 || i == 4) {
                return;
            }
            try {
                if (i != 5) {
                    if (th != null) {
                        Log.e(str, str2, th);
                        return;
                    } else {
                        Log.e(str, str2);
                        return;
                    }
                }
                if (th != null) {
                    Log.w(str, str2, th);
                    return;
                } else {
                    Log.w(str, str2);
                    return;
                }
            } catch (RuntimeException e) {
                if (!RuntimeException.class.equals(e.getClass()) || (message = e.getMessage()) == null || !message.equals("Stub!")) {
                    throw e;
                }
                if (!A02) {
                    try {
                        Class.forName("org.junit.Test");
                        A02 = true;
                    } catch (ClassNotFoundException e2) {
                        throw new RuntimeException("We ain't running in no unit test bailing for safety", e2);
                    }
                }
                PrintStream printStream = System.err;
                printStream.println(AbstractC10760Rg.A12("Warn", ": ", "MinLog-UT", ": ", "Detected we are running in a unit test"));
                e.printStackTrace(printStream);
            }
        }
        PrintStream printStream2 = System.err;
        printStream2.println(AbstractC10760Rg.A12(i != 3 ? i != 4 ? i != 5 ? "Error" : "Warn" : "Info" : "Debug", ": ", str, ": ", str2));
        if (th != null) {
            th.printStackTrace(printStream2);
        }
    }

    public static void A02(C09990Nr c09990Nr, String str) {
        c09990Nr.A08(str, new Object[0]);
    }

    public void A04(String str, Throwable th) {
        A0A(th, str, new Object[0]);
    }

    public void A05(String str, Throwable th) {
        A0C(th, str, new Object[0]);
    }

    public void A06(String str, Throwable th) throws ClassNotFoundException {
        A0D(th, str, new Object[0]);
    }

    public void A07(String str, Object... objArr) throws ClassNotFoundException {
        A03(this.A01, str, null, objArr, 6, 0);
    }

    public void A08(String str, Object... objArr) {
        A0C(null, str, objArr);
    }

    public void A09(String str, Object[] objArr, int i) throws ClassNotFoundException {
        A03(this.A01, str, null, objArr, i, 0);
    }

    public void A0A(Throwable th, String str, Object... objArr) {
        A03(this.A01, str, th, objArr, 3, 2);
    }

    public void A0B(Throwable th, String str, Object... objArr) throws ClassNotFoundException {
        String str2 = this.A01;
        A03(str2, str, null, objArr, 5, 0);
        int i = 1;
        String str3 = "Error: ";
        while (true) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            int i2 = 0;
            do {
                sbA0k.append('\t');
                i2++;
            } while (i2 < i);
            String string = sbA0k.toString();
            String message = th.getMessage();
            String strA0X = AnonymousClass001.A0X(th);
            if (message == null || message.length() == 0) {
                message = "None Found";
            }
            A03(str2, "%s%s %s=%s", null, new Object[]{string, str3, strA0X, message}, 5, 0);
            for (StackTraceElement stackTraceElement : th.getStackTrace()) {
                A03(str2, "%s\t at %s", null, new Object[]{string, stackTraceElement.toString()}, 5, 0);
            }
            th = th.getCause();
            if (th == null) {
                return;
            }
            i = 2;
            str3 = "Cause: ";
        }
    }

    public void A0C(Throwable th, String str, Object... objArr) {
        A03(this.A01, str, th, objArr, 5, 0);
    }

    public void A0D(Throwable th, String str, Object... objArr) throws ClassNotFoundException {
        A03(this.A01, str, th, objArr, 5, 2);
    }

    public static C09990Nr A00(String str) {
        C09990Nr c09990Nr = new C09990Nr();
        c09990Nr.A00 = null;
        c09990Nr.A01 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c09990Nr;
    }

    /* JADX WARN: Removed duplicated region for block: B:157:0x006e A[Catch: all -> 0x0125, PHI: r3
      0x006e: PHI (r3v4 boolean) = (r3v2 boolean), (r3v9 boolean) binds: [B:136:0x003b, B:142:0x0046] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0125, blocks: (B:133:0x0034, B:138:0x003f, B:141:0x0044, B:143:0x0048, B:146:0x0051, B:149:0x0058, B:152:0x0060, B:155:0x0065, B:160:0x0074, B:162:0x0078, B:165:0x0081, B:167:0x0085, B:168:0x0091, B:172:0x0098, B:174:0x009c, B:176:0x00a1, B:177:0x00a3, B:179:0x00ae, B:181:0x00b4, B:206:0x0102, B:209:0x010b, B:189:0x00d2, B:191:0x00d9, B:193:0x00dd, B:195:0x00e1, B:203:0x00f8, B:205:0x00ff, B:198:0x00e9, B:200:0x00ed, B:202:0x00f1, B:204:0x00fb, B:184:0x00c6, B:185:0x00c9, B:157:0x006e), top: B:229:0x0034 }] */
    /* JADX WARN: Removed duplicated region for block: B:186:0x00cc A[PHI: r14 r16
      0x00cc: PHI (r14v5 int) = (r14v4 int), (r14v4 int), (r14v7 int), (r14v7 int), (r14v7 int), (r14v7 int) binds: [B:163:0x007d, B:164:0x007f, B:173:0x009a, B:178:0x00ac, B:180:0x00b2, B:171:0x0096] A[DONT_GENERATE, DONT_INLINE]
      0x00cc: PHI (r16v4 boolean) = (r16v3 boolean), (r16v3 boolean), (r16v6 boolean), (r16v6 boolean), (r16v6 boolean), (r16v6 boolean) binds: [B:163:0x007d, B:164:0x007f, B:173:0x009a, B:178:0x00ac, B:180:0x00b2, B:171:0x0096] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:187:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x00d2 A[Catch: all -> 0x0125, TryCatch #0 {all -> 0x0125, blocks: (B:133:0x0034, B:138:0x003f, B:141:0x0044, B:143:0x0048, B:146:0x0051, B:149:0x0058, B:152:0x0060, B:155:0x0065, B:160:0x0074, B:162:0x0078, B:165:0x0081, B:167:0x0085, B:168:0x0091, B:172:0x0098, B:174:0x009c, B:176:0x00a1, B:177:0x00a3, B:179:0x00ae, B:181:0x00b4, B:206:0x0102, B:209:0x010b, B:189:0x00d2, B:191:0x00d9, B:193:0x00dd, B:195:0x00e1, B:203:0x00f8, B:205:0x00ff, B:198:0x00e9, B:200:0x00ed, B:202:0x00f1, B:204:0x00fb, B:184:0x00c6, B:185:0x00c9, B:157:0x006e), top: B:229:0x0034 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A03(String str, String str2, Throwable th, Object[] objArr, int i, int i2) throws ClassNotFoundException {
        Object[] objArr2;
        int i3;
        Throwable th2 = th;
        int length = objArr.length;
        if (length == 0) {
            A01(i, str, str2, th2, i2);
            return;
        }
        C17820l4 c17820l4 = C17830l5.A04;
        C17830l5 c17830l5 = (C17830l5) (c17820l4.A03 != null ? C17820l4.A01(c17820l4, Object.class, null, 0, 0) : C17820l4.A02(c17820l4, Object.class));
        int i4 = length - 1;
        Object obj = null;
        int i5 = 0;
        boolean z = false;
        int i6 = 0;
        boolean z2 = false;
        do {
            try {
                Object obj2 = objArr[i5];
                boolean z3 = false;
                if (i4 == i5) {
                    z3 = true;
                    obj = obj2;
                }
                if (obj2 == null) {
                    i6++;
                } else {
                    if (!z && (obj2 instanceof InterfaceC15560fU)) {
                        z = true;
                    }
                    if (obj2 instanceof C17800l2) {
                        C17800l2 c17800l2 = (C17800l2) obj2;
                        int i7 = c17800l2.A00;
                        i6 += i7;
                        if (z3) {
                            if (i7 > 0) {
                                int i8 = i7 - 1;
                                AnonymousClass066.A04(i8 >= 0);
                                Object[] objArr3 = c17800l2.A01;
                                if (objArr3 == null) {
                                    obj = null;
                                } else {
                                    AnonymousClass066.A04(i8 < c17800l2.A00);
                                    obj = objArr3[i8];
                                }
                            } else {
                                obj = null;
                            }
                        }
                        z2 = true;
                    }
                }
                i5++;
            } catch (Throwable th3) {
                boolean z4 = c17830l5.A03 ? c17830l5.A02 : false;
                int i9 = 0;
                C17820l4.A04(c17830l5, false);
                if (z4) {
                    do {
                        C17820l4.A04(objArr[i9], true);
                        i9++;
                    } while (i9 < length);
                }
                throw th3;
            }
        } while (i5 < length);
        c17830l5.A02 = z;
        c17830l5.A03 = true;
        if (th2 == null && obj != null) {
            if (obj instanceof Throwable) {
                i6--;
                Throwable th4 = (Throwable) obj;
                AnonymousClass066.A00(th4);
                c17830l5.A01 = th4;
                z2 = true;
            }
            if ((A02 || i >= 5) && (obj instanceof C17670ko)) {
                C17670ko c17670ko = (C17670ko) obj;
                EnumC17660kn enumC17660kn = i >= 6 ? EnumC17660kn.A01 : i >= 5 ? EnumC17660kn.A03 : EnumC17660kn.A02;
                EnumC17660kn enumC17660kn2 = c17670ko.A00;
                AnonymousClass066.A05(enumC17660kn2.isSet);
                if (enumC17660kn.isSet && enumC17660kn.importance >= enumC17660kn2.importance) {
                    i6--;
                    Throwable th5 = c17670ko.A01;
                    AnonymousClass066.A01(th5, "This class has been cleaned or is not inited");
                    AnonymousClass066.A00(th5);
                    c17830l5.A01 = th5;
                }
                if (i6 < 0) {
                }
            }
        } else if (!z2) {
            objArr2 = objArr;
        } else if (i6 < 0) {
            objArr2 = new Object[i6];
            int i10 = 0;
            for (int i11 = 0; i11 < i6; i11++) {
                Object obj3 = objArr[i11];
                if (obj3 == null || !(obj3 instanceof C17800l2)) {
                    objArr2[i10] = obj3;
                    i10++;
                } else {
                    C17800l2 c17800l22 = (C17800l2) obj3;
                    Object[] objArr4 = c17800l22.A01;
                    int i12 = 0;
                    if (objArr4 != null) {
                        while (i12 < c17800l22.A00 && i6 > (i3 = i10 + i12)) {
                            objArr2[i3] = objArr4[i12];
                            i12++;
                        }
                    }
                    i10 += i12;
                }
            }
        }
        String str3 = String.format(str2, objArr2);
        Throwable th6 = c17830l5.A01;
        if (th6 != null) {
            th2 = th6;
        }
        A01(i, str, str3, th2, i2);
        boolean z5 = c17830l5.A03 ? c17830l5.A02 : false;
        int i13 = 0;
        C17820l4.A04(c17830l5, false);
        if (z5) {
            do {
                C17820l4.A04(objArr[i13], true);
                i13++;
            } while (i13 < length);
        }
    }
}
