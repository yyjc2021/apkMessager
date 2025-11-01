package p000X;

import android.app.Activity;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import dalvik.annotation.optimization.NeverInline;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* renamed from: X.0yX */
/* loaded from: classes.dex */
public final class C24750yX {
    public static int A02(List list) {
        A0G(list, 0);
        return list.size() - 1;
    }

    public static Iterator A06(Iterable iterable) {
        A0G(iterable, 0);
        return iterable.iterator();
    }

    public static void A0I(Object obj, Object obj2) {
        A0G(obj, 0);
        A0G(obj2, 1);
    }

    public static void A0J(Object obj, Object obj2) {
        A0G(obj, 2);
        A0G(obj2, 3);
    }

    public static boolean A0S(Float f, Float f2) {
        return f == null ? f2 == null : f2 != null && f.floatValue() == f2.floatValue();
    }

    @NeverInline
    public static boolean A0U(Object obj, Object obj2) {
        A0G(obj, 0);
        A0G(obj2, 1);
        return false;
    }

    public static boolean A0V(Object obj, Object obj2) {
        A0G(obj, 0);
        A0G(obj2, 1);
        return true;
    }

    public static Object[] A0X(Collection collection, Object[] objArr) {
        A0G(objArr, 0);
        return C04q.A01(collection, objArr);
    }

    public static int A00(int i, int i2) {
        if (i < i2) {
            return -1;
        }
        return i == i2 ? 0 : 1;
    }

    public static int A01(long j, long j2) {
        if (j < j2) {
            return -1;
        }
        return j == j2 ? 0 : 1;
    }

    @NeverInline
    public static String A04(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        A0C(lowerCase);
        return lowerCase;
    }

    public static void A08() {
        NullPointerException nullPointerException = new NullPointerException();
        A0P(C24750yX.class.getName(), nullPointerException);
        throw nullPointerException;
    }

    public static void A0A(Object obj) {
        if (obj == null) {
            A0L(obj, "ARRAY_ELEMENT");
            throw C0RU.createAndThrow();
        }
    }

    public static void A0B(Object obj) {
        if (obj == null) {
            A0L(obj, "INSTANCE_FIELD");
            throw C0RU.createAndThrow();
        }
    }

    public static void A0C(Object obj) {
        if (obj == null) {
            A0L(obj, "INVOKE_RETURN");
            throw C0RU.createAndThrow();
        }
    }

    public static void A0D(Object obj) {
        if (obj == null) {
            A0L(obj, "STATIC_FIELD");
            throw C0RU.createAndThrow();
        }
    }

    public static void A0E(Object obj) {
        if (obj == null) {
            A0L(obj, OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID);
            throw C0RU.createAndThrow();
        }
    }

    public static void A0F(Object obj) {
        if (obj == null) {
            A08();
            throw C0RU.createAndThrow();
        }
    }

    public static void A0G(Object obj, int i) {
        if (obj == null) {
            A0N(AbstractC10760Rg.A0Z("param at index = ", Integer.toString(i)));
            throw C0RU.createAndThrow();
        }
    }

    public static void A0K(Object obj, String str) {
        if (obj == null) {
            NullPointerException nullPointerException = new NullPointerException(str);
            A0P(C24750yX.class.getName(), nullPointerException);
            throw nullPointerException;
        }
    }

    @NeverInline
    public static void A0L(Object obj, String str) {
        if (obj != null) {
            return;
        }
        NullPointerException nullPointerExceptionA0R = AnonymousClass001.A0R(AbstractC10760Rg.A0Z(str, " must not be null"));
        A0P(C24750yX.class.getName(), nullPointerExceptionA0R);
        throw nullPointerExceptionA0R;
    }

    public static void A0M(Object obj, String str) {
        if (obj == null) {
            A0N(str);
            throw C0RU.createAndThrow();
        }
    }

    public static void A0O(String str) {
        C13850cW c13850cW = new C13850cW(AbstractC10760Rg.A0k("lateinit property ", str, " has not been initialized"));
        A0P(C24750yX.class.getName(), c13850cW);
        throw c13850cW;
    }

    @NeverInline
    public static boolean A0R(Float f, float f2) {
        return f != null && f.floatValue() == f2;
    }

    public static boolean areEqual(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    public static String A03(Object obj) {
        String string = obj.toString();
        A0C(string);
        return string;
    }

    @NeverInline
    public static String A05(String str, int i, int i2) {
        String strSubstring = str.substring(i, i2);
        A0C(strSubstring);
        return strSubstring;
    }

    public static List A07(Object obj) {
        List listSingletonList = Collections.singletonList(obj);
        A0C(listSingletonList);
        return listSingletonList;
    }

    public static void A09(Activity activity) {
        A0K(activity.getApplication(), "null cannot be cast to non-null type com.facebook.base.app.SplashHacks.SplashHacksApplication");
    }

    public static void A0H(Object obj, int i, Object obj2) {
        A0G(obj, i);
        A0G(obj2, 2);
    }

    public static void A0N(String str) {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        String name = C24750yX.class.getName();
        int i = 0;
        while (!stackTrace[i].getClassName().equals(name)) {
            i++;
        }
        while (stackTrace[i].getClassName().equals(name)) {
            i++;
        }
        StackTraceElement stackTraceElement = stackTrace[i];
        NullPointerException nullPointerExceptionA0R = AnonymousClass001.A0R(AbstractC10760Rg.A13("Parameter specified as non-null is null: method ", stackTraceElement.getClassName(), ".", stackTraceElement.getMethodName(), ", parameter ", str));
        A0P(name, nullPointerExceptionA0R);
        throw nullPointerExceptionA0R;
    }

    public static void A0P(String str, Throwable th) {
        StackTraceElement[] stackTrace = th.getStackTrace();
        int length = stackTrace.length;
        int i = -1;
        for (int i2 = 0; i2 < length; i2++) {
            if (str.equals(stackTrace[i2].getClassName())) {
                i = i2;
            }
        }
        th.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, i + 1, length));
    }

    public static boolean A0Q(int i, Object obj, Object obj2) {
        A0G(obj, i);
        A0G(obj2, 1);
        return true;
    }

    public static boolean A0T(Object obj, Object obj2) {
        return areEqual(obj.getClass(), obj2.getClass());
    }

    public static boolean A0W(String str, int i, String str2) {
        A0G(str, i);
        return str2.startsWith(str);
    }
}
