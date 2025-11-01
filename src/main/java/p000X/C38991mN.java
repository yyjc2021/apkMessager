package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import dalvik.annotation.optimization.NeverInline;
import java.io.Closeable;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;

/* renamed from: X.1mN */
/* loaded from: classes2.dex */
public final class C38991mN {
    public static final Annotation[] A02 = new Annotation[0];
    public static final C39001mO[] A01 = new C39001mO[0];
    public static final Iterator A00 = Collections.emptyList().iterator();

    /* JADX WARN: Removed duplicated region for block: B:58:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Class A00(Class cls) {
        boolean z;
        Class<?> enclosingClass = null;
        if (!Modifier.isStatic(cls.getModifiers())) {
            if (cls != Object.class) {
                try {
                    if (!cls.isPrimitive()) {
                        z = cls.getEnclosingMethod() != null;
                    }
                } catch (SecurityException unused) {
                }
            }
            if (z || cls == Object.class || cls.isPrimitive()) {
                return null;
            }
            enclosingClass = cls.getEnclosingClass();
            return enclosingClass;
        }
        return enclosingClass;
    }

    public static Class A01(Class cls) {
        if (cls.isPrimitive()) {
            return cls;
        }
        if (cls == Integer.class) {
            return Integer.TYPE;
        }
        if (cls == Long.class) {
            return Long.TYPE;
        }
        if (cls == Boolean.class) {
            return Boolean.TYPE;
        }
        if (cls == Double.class) {
            return Double.TYPE;
        }
        if (cls == Float.class) {
            return Float.TYPE;
        }
        if (cls == Byte.class) {
            return Byte.TYPE;
        }
        if (cls == Short.class) {
            return Short.TYPE;
        }
        if (cls == Character.class) {
            return Character.TYPE;
        }
        return null;
    }

    public static Class A02(Class cls) {
        Class cls2;
        if (cls == Integer.TYPE) {
            cls2 = Integer.class;
        } else if (cls == Long.TYPE) {
            cls2 = Long.class;
        } else if (cls == Boolean.TYPE) {
            cls2 = Boolean.class;
        } else if (cls == Double.TYPE) {
            cls2 = Double.class;
        } else if (cls == Float.TYPE) {
            cls2 = Float.class;
        } else if (cls == Byte.TYPE) {
            cls2 = Byte.class;
        } else if (cls == Short.TYPE) {
            cls2 = Short.class;
        } else {
            if (cls != Character.TYPE) {
                throw C18O.A0S("Class ", cls.getName(), " is not a primitive type");
            }
            cls2 = Character.class;
        }
        return cls2;
    }

    public static Object A03(Class cls, boolean z) {
        Constructor constructorA0B = A0B(cls, z);
        if (constructorA0B == null) {
            throw C18O.A0S("Class ", cls.getName(), " has no default (no arg) constructor");
        }
        try {
            return constructorA0B.newInstance(null);
        } catch (Exception e) {
            A0I(e, AbstractC10760Rg.A0x("Failed to instantiate class ", cls.getName(), ", problem: ", e.getMessage()));
            throw C0RU.createAndThrow();
        }
    }

    public static String A04(AbstractC38111ku abstractC38111ku) {
        if (abstractC38111ku == null) {
            return "[null]";
        }
        int i = 0;
        while (abstractC38111ku.A0W()) {
            i++;
            abstractC38111ku = abstractC38111ku.A0B();
        }
        StringBuilder sbA0l = AnonymousClass001.A0l(80);
        sbA0l.append('`');
        sbA0l.append(((C4F1) abstractC38111ku).A0e());
        while (true) {
            int i2 = i - 1;
            if (i <= 0) {
                return AnonymousClass001.A0g(sbA0l, '`');
            }
            sbA0l.append("[]");
            i = i2;
        }
    }

    public static String A05(Class cls) {
        if (cls.isAnnotation()) {
            return "annotation";
        }
        if (cls.isArray()) {
            return "array";
        }
        if (Enum.class.isAssignableFrom(cls)) {
            return "enum";
        }
        if (cls.isPrimitive()) {
            return "primitive";
        }
        return null;
    }

    public static String A06(Class cls) {
        if (cls == null) {
            return "[null]";
        }
        int i = 0;
        while (cls.isArray()) {
            i++;
            cls = cls.getComponentType();
        }
        String simpleName = cls.isPrimitive() ? cls.getSimpleName() : cls.getName();
        if (i > 0) {
            StringBuilder sbA0o = AnonymousClass001.A0o(simpleName);
            do {
                sbA0o.append("[]");
                i--;
            } while (i > 0);
            simpleName = sbA0o.toString();
        }
        if (simpleName == null) {
            return "[null]";
        }
        StringBuilder sbA0l = AnonymousClass001.A0l(simpleName.length() + 2);
        sbA0l.append('`');
        sbA0l.append(simpleName);
        return AnonymousClass001.A0g(sbA0l, '`');
    }

    public static String A07(Object obj) {
        if (obj == null) {
            return "[null]";
        }
        return A06(obj instanceof Class ? (Class) obj : obj.getClass());
    }

    public static String A08(Object obj) {
        if (obj == null) {
            return XplatRemoteAsset.UNKNOWN;
        }
        return A06(obj instanceof Class ? (Class) obj : obj.getClass());
    }

    @NeverInline
    public static String A09(String str) {
        if (str == null) {
            return "[null]";
        }
        StringBuilder sbA0l = AnonymousClass001.A0l(str.length() + 2);
        sbA0l.append('\'');
        sbA0l.append(str);
        return AnonymousClass001.A0g(sbA0l, '\'');
    }

    @NeverInline
    public static String A0A(Throwable th) {
        if (th instanceof C4S8) {
            return ((C4S8) th).A05();
        }
        if ((th instanceof InvocationTargetException) && th.getCause() != null) {
            th = th.getCause();
        }
        return th.getMessage();
    }

    public static Constructor A0B(Class cls, boolean z) throws Throwable {
        try {
            Constructor declaredConstructor = cls.getDeclaredConstructor(null);
            if (z) {
                A0J(declaredConstructor, z);
                return declaredConstructor;
            }
            if (Modifier.isPublic(declaredConstructor.getModifiers())) {
                return declaredConstructor;
            }
            throw C18O.A0S("Default constructor for ", cls.getName(), " is not accessible (non-public?): not allowed to try modify access via Reflection: cannot instantiate type");
        } catch (NoSuchMethodException unused) {
            return null;
        } catch (Exception e) {
            A0I(e, AbstractC10760Rg.A0x("Failed to find default constructor of class ", cls.getName(), ", problem: ", e.getMessage()));
            throw C0RU.createAndThrow();
        }
    }

    public static void A0C(C4MK c4mk, Closeable closeable, Exception exc) {
        if (c4mk != null) {
            c4mk.A0T(EnumC38481lV.AUTO_CLOSE_JSON_CONTENT);
            try {
                c4mk.close();
            } catch (Exception e) {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(exc, e);
            }
        }
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception e2) {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(exc, e2);
            }
        }
        if (exc instanceof IOException) {
            throw exc;
        }
        A0H(exc);
        throw AnonymousClass001.A0U(exc);
    }

    public static void A0D(C4MK c4mk, Exception exc) {
        c4mk.A0T(EnumC38481lV.AUTO_CLOSE_JSON_CONTENT);
        try {
            c4mk.close();
        } catch (Exception e) {
            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(exc, e);
        }
        if (exc instanceof IOException) {
            throw exc;
        }
        A0H(exc);
        throw AnonymousClass001.A0U(exc);
    }

    public static void A0E(C4MV c4mv, IOException iOException) throws IOException {
        if (iOException instanceof C79333mP) {
            throw iOException;
        }
        C79333mP c79333mP = new C79333mP(c4mv == null ? null : c4mv.A00, iOException.getMessage());
        c79333mP.initCause(iOException);
        throw c79333mP;
    }

    public static void A0F(Class cls, Class cls2, Collection collection) {
        if (cls == cls2 || cls == null || cls == Object.class || collection.contains(cls)) {
            return;
        }
        collection.add(cls);
        for (Class<?> cls3 : cls.getInterfaces()) {
            A0F(cls3, cls2, collection);
        }
        A0F(cls.getSuperclass(), cls2, collection);
    }

    public static void A0G(Class cls, Object obj, String str) {
        Class<?> cls2 = obj.getClass();
        if (cls2 != cls) {
            throw AnonymousClass001.A0P(String.format("Sub-class %s (of class %s) must override method '%s'", cls2.getName(), cls.getName(), str));
        }
    }

    public static void A0H(Throwable th) {
        if (th instanceof RuntimeException) {
            throw th;
        }
    }

    public static void A0I(Throwable th, String str) throws Throwable {
        while (th.getCause() != null) {
            th = th.getCause();
        }
        A0H(th);
        if (!(th instanceof Error)) {
            throw new IllegalArgumentException(str, th);
        }
        throw th;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void A0J(Member member, boolean z) {
        AccessibleObject accessibleObject = (AccessibleObject) member;
        try {
            Class<?> declaringClass = member.getDeclaringClass();
            if (Modifier.isPublic(member.getModifiers()) && Modifier.isPublic(declaringClass.getModifiers()) && (!z || A0L(declaringClass))) {
                return;
            }
            accessibleObject.setAccessible(true);
        } catch (SecurityException e) {
            if (accessibleObject.isAccessible()) {
                return;
            }
            Class<?> declaringClass2 = member.getDeclaringClass();
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Cannot access ");
            sbA0k.append(member);
            C18P.A1G(declaringClass2, " (from class ", sbA0k);
            sbA0k.append("; failed to set access: ");
            throw AnonymousClass001.A0M(e.getMessage(), sbA0k);
        } catch (RuntimeException e2) {
            Class<?> cls = e2.getClass();
            if (!"InaccessibleObjectException".equals(cls.getSimpleName())) {
                throw e2;
            }
            throw new IllegalArgumentException(String.format("Failed to call `setAccess()` on %s '%s' (of class %s) due to `%s`, problem: %s", AnonymousClass001.A0X(member), member.getName(), A06(member.getDeclaringClass()), cls.getName(), e2.getMessage()), e2);
        }
    }

    @NeverInline
    public static boolean A0K(Class cls) {
        return cls == Void.class || cls == Void.TYPE || cls == C53261Q9n.class;
    }

    public static boolean A0L(Class cls) {
        String name = cls.getName();
        return name.startsWith("java.") || name.startsWith("javax.") || name.startsWith("sun.");
    }

    public static boolean A0M(Class cls, Object obj) {
        return obj != null && obj.getClass() == cls;
    }

    public static boolean A0N(Object obj) {
        return obj == null || obj.getClass().getAnnotation(JacksonStdImpl.class) != null;
    }

    public static C39001mO[] A0O(Class cls) {
        if (cls.isInterface() || cls == Object.class || cls.isPrimitive()) {
            return A01;
        }
        Constructor<?>[] declaredConstructors = cls.getDeclaredConstructors();
        int length = declaredConstructors.length;
        C39001mO[] c39001mOArr = new C39001mO[length];
        for (int i = 0; i < length; i++) {
            c39001mOArr[i] = new C39001mO(declaredConstructors[i]);
        }
        return c39001mOArr;
    }

    public static Annotation[] A0P(Class cls) {
        return (cls == Object.class || cls.isPrimitive()) ? A02 : cls.getDeclaredAnnotations();
    }

    public static Method[] A0Q(Class cls) {
        try {
            try {
                return cls.getDeclaredMethods();
            } catch (NoClassDefFoundError e) {
                e = e;
                ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
                if (contextClassLoader != null) {
                    try {
                        return contextClassLoader.loadClass(cls.getName()).getDeclaredMethods();
                    } catch (ClassNotFoundException e2) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(e, e2);
                        throw new IllegalArgumentException(String.format("Failed on call to `getDeclaredMethods()` on class `%s`, problem: (%s) %s", cls.getName(), AnonymousClass001.A0Y(e), e.getMessage()), e);
                    }
                }
                throw new IllegalArgumentException(String.format("Failed on call to `getDeclaredMethods()` on class `%s`, problem: (%s) %s", cls.getName(), AnonymousClass001.A0Y(e), e.getMessage()), e);
            }
        } catch (Exception e3) {
            e = e3;
            throw new IllegalArgumentException(String.format("Failed on call to `getDeclaredMethods()` on class `%s`, problem: (%s) %s", cls.getName(), AnonymousClass001.A0Y(e), e.getMessage()), e);
        }
    }
}
