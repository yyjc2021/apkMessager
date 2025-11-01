package p000X;

/* renamed from: X.0CO, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0CO {
    public static void A01(Boolean bool) {
        if (bool != null && !bool.booleanValue()) {
            throw new IllegalArgumentException();
        }
    }

    public static void A02(Object obj) {
        if (obj == null) {
            throw new NullPointerException();
        }
    }

    public static void A03(Object obj, Object obj2) {
        if (obj == null) {
            throw AnonymousClass001.A0R(String.valueOf(obj2));
        }
    }

    public static void A04(boolean z) {
        if (!z) {
            throw new IllegalStateException();
        }
    }

    public static void A05(boolean z, Object obj) {
        if (!z) {
            throw AnonymousClass001.A0L(String.valueOf(obj));
        }
    }

    public static void A06(boolean z, Object obj) {
        if (!z) {
            throw AnonymousClass001.A0P(String.valueOf(obj));
        }
    }

    public static void A07(boolean z, String str, Object... objArr) {
        if (!z) {
            throw AnonymousClass001.A0L(A00(str, objArr));
        }
    }

    public static String A00(String str, Object... objArr) {
        String strValueOf = String.valueOf(str);
        int length = strValueOf.length();
        int length2 = objArr.length;
        StringBuilder sbA0l = AnonymousClass001.A0l(length + (length2 * 16));
        int i = 0;
        int i2 = 0;
        while (i < length2) {
            int iIndexOf = strValueOf.indexOf("%s", i2);
            if (iIndexOf == -1) {
                break;
            }
            sbA0l.append(strValueOf.substring(i2, iIndexOf));
            sbA0l.append(objArr[i]);
            i2 = iIndexOf + 2;
            i++;
        }
        sbA0l.append(strValueOf.substring(i2));
        if (i < length2) {
            sbA0l.append(" [");
            sbA0l.append(objArr[i]);
            for (int i3 = i + 1; i3 < length2; i3++) {
                AnonymousClass001.A1G(sbA0l);
                sbA0l.append(objArr[i3]);
            }
            sbA0l.append(']');
        }
        return sbA0l.toString();
    }
}
