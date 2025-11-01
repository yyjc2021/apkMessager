package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* renamed from: X.0Aa */
/* loaded from: classes.dex */
public final class C07260Aa {
    public static Collection A00(Object obj) {
        if ((obj instanceof C0SI) && !(obj instanceof C0SL)) {
            A05(obj, "kotlin.collections.MutableCollection");
            throw C0RU.createAndThrow();
        }
        try {
            return (Collection) obj;
        } catch (ClassCastException e) {
            C24750yX.A0P(C07260Aa.class.getName(), e);
            throw e;
        }
    }

    public static List A01(Object obj) {
        if ((obj instanceof C0SI) && !(obj instanceof C0KQ)) {
            A05(obj, "kotlin.collections.MutableList");
            throw C0RU.createAndThrow();
        }
        try {
            return (List) obj;
        } catch (ClassCastException e) {
            C24750yX.A0P(C07260Aa.class.getName(), e);
            throw e;
        }
    }

    @NeverInline
    public static Map A02(Object obj) {
        if ((obj instanceof C0SI) && !(obj instanceof InterfaceC21290rP)) {
            A05(obj, "kotlin.collections.MutableMap");
            throw C0RU.createAndThrow();
        }
        try {
            return (Map) obj;
        } catch (ClassCastException e) {
            C24750yX.A0P(C07260Aa.class.getName(), e);
            throw e;
        }
    }

    public static Set A03(Object obj) {
        if ((obj instanceof C0SI) && !(obj instanceof C0SM)) {
            A05(obj, "kotlin.collections.MutableSet");
            throw C0RU.createAndThrow();
        }
        try {
            return (Set) obj;
        } catch (ClassCastException e) {
            C24750yX.A0P(C07260Aa.class.getName(), e);
            throw e;
        }
    }

    public static void A04(Object obj, int i) {
        if (obj == null || A06(i, obj)) {
            return;
        }
        A05(obj, AbstractC10760Rg.A0V("kotlin.jvm.functions.Function", i));
        throw C0RU.createAndThrow();
    }

    public static void A05(Object obj, String str) {
        ClassCastException classCastException = new ClassCastException(AbstractC10760Rg.A0k(obj == null ? StrictModeDI.empty : AnonymousClass001.A0Y(obj), " cannot be cast to ", str));
        C24750yX.A0P(C07260Aa.class.getName(), classCastException);
        throw classCastException;
    }

    public static boolean A06(int i, Object obj) {
        int arity;
        if (!(obj instanceof C0RO)) {
            return false;
        }
        if (obj instanceof C0RP) {
            arity = ((C0RP) obj).getArity();
        } else if (obj instanceof Function0) {
            arity = 0;
        } else if (obj instanceof Function1) {
            arity = 1;
        } else if (obj instanceof Function2) {
            arity = 2;
        } else if (obj instanceof Function3) {
            arity = 3;
        } else if (obj instanceof C08Q) {
            arity = 4;
        } else if (obj instanceof C08R) {
            arity = 5;
        } else if (obj instanceof C08S) {
            arity = 6;
        } else if (obj instanceof C08T) {
            arity = 7;
        } else if (obj instanceof C08U) {
            arity = 8;
        } else if (obj instanceof C08V) {
            arity = 9;
        } else if (obj instanceof C08W) {
            arity = 10;
        } else if (obj instanceof C08X) {
            arity = 11;
        } else if (obj instanceof C08Z) {
            arity = 13;
        } else if (obj instanceof InterfaceC068108b) {
            arity = 14;
        } else if (obj instanceof InterfaceC068208c) {
            arity = 15;
        } else if (obj instanceof InterfaceC068308d) {
            arity = 16;
        } else if (obj instanceof InterfaceC068508f) {
            arity = 17;
        } else if (obj instanceof InterfaceC068608g) {
            arity = 18;
        } else if (obj instanceof InterfaceC068808i) {
            arity = 19;
        } else if (obj instanceof InterfaceC068908j) {
            arity = 20;
        } else {
            arity = -1;
            if (obj instanceof C08l) {
                arity = 21;
            }
        }
        return arity == i;
    }
}
