package p000X;

import android.os.Build;
import com.facebook.common.hiddenapis.exempt.HiddenApis$TestGetCallingClassClass;
import dalvik.system.VMStack;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import redex.C$StoreFenceHelper;
import sun.reflect.Reflection;

/* renamed from: X.0ji */
/* loaded from: classes.dex */
public final class C17140ji {
    public static int A01 = -2;
    public static Method A02;
    public static boolean A03;
    public static boolean A04;
    public static boolean A05;
    public static boolean A06;
    public static boolean A07;
    public static boolean A08;
    public static boolean A09;
    public static boolean A0A;
    public static boolean A0B;
    public static boolean A0C;
    public static volatile C17110je A0I;
    public static volatile boolean A0J;
    public final ClassLoader A00 = A0E;
    public static final C09990Nr A0D = C09990Nr.A00("HiddenApis");
    public static final Object A0H = AnonymousClass001.A0S();
    public static final ClassLoader A0E = C17140ji.class.getClassLoader();
    public static final Object A0F = AnonymousClass001.A0S();
    public static final Map A0G = AnonymousClass001.A0w();

    public static Class A04(EnumC17120jf enumC17120jf, ClassLoader classLoader, String str) throws Throwable {
        if (A00() != null && AnonymousClass001.A1S(C17110je.A0A)) {
            int i = !A0I(enumC17120jf, str) ? 1 : 0;
            int i2 = i ^ 1;
            ClassNotFoundException classNotFoundException = null;
            for (int i3 = 0; i3 < 2; i3++) {
                int i4 = (i2 + i3) % 2;
                if (i4 != 0) {
                    return Class.forName(str, true, classLoader);
                }
                try {
                    Method method = C17110je.A09;
                    if (method == null) {
                        return Class.forName(str, true, classLoader);
                    }
                    try {
                        e = null;
                        Class cls = (Class) method.invoke(null, str, true, classLoader);
                        if (cls != null) {
                            return cls;
                        }
                    } catch (Exception e) {
                        e = e;
                        for (Throwable cause = e; cause != null; cause = cause.getCause()) {
                            if (cause instanceof ClassNotFoundException) {
                                throw cause;
                            }
                        }
                    }
                    throw new ClassNotFoundException(String.format("Class %s could not be found with given class loader. Error: %s", str, e != null ? e.getMessage() : "None found"));
                } catch (ClassNotFoundException e2) {
                    C09990Nr c09990Nr = A0D;
                    Object[] objArr = {str, i4 % 2 != 0 ? "normal" : "internal Reflect"};
                    if (C09990Nr.A02) {
                        C09990Nr.A03(c09990Nr.A01, "Could not load class %s from %s forName.", e2, objArr, 3, 2);
                    }
                    if (i4 == 1) {
                        classNotFoundException = e2;
                    }
                }
            }
            C09990Nr c09990Nr2 = A0D;
            Object[] objArr2 = new Object[2];
            objArr2[0] = str;
            if (classNotFoundException != null) {
                objArr2[1] = i != 0 ? "" : "NOT ";
                c09990Nr2.A0A(classNotFoundException, "Could not find class %s (can%s be hidden)", objArr2);
                throw classNotFoundException;
            }
            objArr2[1] = i != 0 ? "" : "NOT ";
            c09990Nr2.A08("Internal with forName and also could not find class %s (can%s be hidden)", objArr2);
        }
        return Class.forName(str, true, classLoader);
    }

    /* JADX WARN: Removed duplicated region for block: B:352:0x00aa A[Catch: NoSuchMethodException -> 0x0153, Exception -> 0x016a, TryCatch #3 {NoSuchMethodException -> 0x0153, blocks: (B:315:0x0035, B:317:0x003a, B:319:0x003e, B:320:0x0040, B:322:0x0046, B:323:0x0049, B:327:0x0053, B:334:0x006e, B:335:0x0072, B:331:0x0060, B:342:0x0083, B:344:0x0089, B:345:0x008d, B:346:0x009c, B:339:0x007a, B:341:0x007e, B:349:0x00a1, B:351:0x00a9, B:352:0x00aa), top: B:424:0x0035, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A05(Class cls, Object... objArr) throws Exception {
        Constructor declaredConstructor;
        Object objInvoke;
        Class<?> cls2;
        try {
            int length = objArr.length;
            Class<?>[] clsArr = new Class[length];
            for (int i = 0; i < length; i++) {
                Object obj = objArr[i];
                if (obj instanceof C17130jg) {
                    cls2 = ((C17130jg) obj).A00;
                    if (cls2 == null) {
                        AnonymousClass066.A00(null);
                        throw C0RU.createAndThrow();
                    }
                } else {
                    AnonymousClass066.A06(AnonymousClass001.A1S(obj), "Param cannot be null use NullInstance");
                    cls2 = obj.getClass();
                }
                clsArr[i] = cls2;
            }
            Arrays.toString(clsArr);
            Exception e = null;
            EnumC17120jf enumC17120jf = EnumC17120jf.A01;
            try {
                boolean z = true;
                if (A03 && !A0J) {
                    z = enumC17120jf.maybeNotHidden;
                }
                C17110je c17110jeA00 = A00();
                if (c17110jeA00 == null) {
                    Arrays.toString(clsArr);
                }
                Method method = C17110je.A0B;
                if (!AnonymousClass001.A1S(method) || c17110jeA00 == null) {
                    declaredConstructor = cls.getDeclaredConstructor(clsArr);
                } else {
                    String name = cls.getName();
                    if (!A0I(enumC17120jf, name)) {
                        try {
                            if (method == null) {
                                declaredConstructor = cls.getDeclaredConstructor(clsArr);
                            } else {
                                try {
                                    declaredConstructor = (Constructor) method.invoke(cls, clsArr);
                                } catch (Exception e2) {
                                    e = e2;
                                    for (Throwable cause = e; cause != null; cause = cause.getCause()) {
                                        if (cause instanceof NoSuchMethodException) {
                                            throw cause;
                                        }
                                    }
                                }
                                if (declaredConstructor == null) {
                                    e = null;
                                    throw new NoSuchMethodException(String.format("Constructor for %s ( %s ) could not be found. Error msg: %s", name, Arrays.toString(clsArr), e != null ? e.getMessage() : "None found"));
                                }
                            }
                            Arrays.toString(clsArr);
                        } catch (NoSuchMethodException e3) {
                            Arrays.toString(clsArr);
                            e3.getMessage();
                            if (!z) {
                                throw e3;
                            }
                        }
                    }
                }
                if (declaredConstructor != null) {
                    declaredConstructor.setAccessible(true);
                }
                Object[] objArr2 = new Object[length];
                for (int i2 = 0; i2 < length; i2++) {
                    Object obj2 = objArr[i2];
                    if (obj2 != null && (obj2 instanceof C17130jg)) {
                        obj2 = ((C17130jg) obj2).A01;
                    }
                    objArr2[i2] = obj2;
                }
                Arrays.toString(objArr2);
                Class<?> declaringClass = declaredConstructor.getDeclaringClass();
                C17110je c17110jeA002 = A00();
                if (c17110jeA002 == null) {
                    Arrays.toString(objArr2);
                }
                Method method2 = C17110je.A0E;
                if (AnonymousClass001.A1S(method2) && c17110jeA002 != null && !A0I(null, declaringClass.getName())) {
                    try {
                        if (method2 != null) {
                            try {
                                objInvoke = method2.invoke(declaredConstructor, objArr2);
                                if (objInvoke != null) {
                                }
                            } catch (Exception e4) {
                                e = e4;
                                Throwable cause2 = e;
                                while (cause2 != null) {
                                    if ((cause2 instanceof InstantiationException) || (cause2 instanceof IllegalAccessException) || (cause2 instanceof IllegalArgumentException) || (cause2 instanceof InvocationTargetException)) {
                                        throw cause2;
                                    }
                                    cause2 = cause2.getCause();
                                }
                            }
                            throw new InstantiationException(String.format("Could not construct a new instance for %s with ( %s ). Error msg from %s: %s", declaredConstructor.getDeclaringClass(), Arrays.toString(objArr2), e != null ? AnonymousClass001.A0X(e) : "Unknown", e != null ? e.getMessage() : "None found"));
                        }
                        objInvoke = declaredConstructor.newInstance(objArr2);
                        Arrays.toString(objArr2);
                        return objInvoke;
                    } catch (IllegalAccessException | IllegalArgumentException | InstantiationException | InvocationTargetException e5) {
                        Arrays.toString(objArr2);
                        e5.getMessage();
                    }
                }
                return declaredConstructor.newInstance(objArr2);
            } catch (NoSuchMethodException e6) {
                if (A0H(enumC17120jf)) {
                    throw e6;
                }
                if (!enumC17120jf.maybeHidden) {
                    throw new IllegalStateException();
                }
                A0B(cls, null, "<init>", clsArr);
                throw e6;
            }
        } catch (Exception e7) {
            String str = String.format("Could not construct hidden api class %s", cls);
            A0D.A0B(e7, str, new Object[0]);
            if (e7 instanceof C17100jd) {
                throw e7;
            }
            throw new C17100jd(str, e7);
        }
    }

    private Class A0M(String str, ClassLoader classLoader) {
        return A03(null, classLoader, str);
    }

    public Field A0O(EnumC17120jf enumC17120jf, Class cls, String str) throws SecurityException {
        try {
            Field fieldA07 = A07(enumC17120jf, cls, null, str);
            if (fieldA07 != null) {
                fieldA07.setAccessible(true);
            }
            return fieldA07;
        } catch (NoSuchFieldException e) {
            e.getMessage();
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C17110je A00() {
        if (A0J) {
            return null;
        }
        C17110je c17110je = A0I;
        if (c17110je != null) {
            return c17110je;
        }
        synchronized (A0H) {
            C17110je c17110je2 = A0I;
            if (c17110je2 == null) {
                int i = A01;
                if (i < 0) {
                    i = 0;
                }
                boolean z = A03;
                c17110je2 = new C17110je();
                c17110je2.A04 = false;
                if (!C17110je.A0F) {
                    boolean z2 = C17110je.A0G;
                    c17110je2.A03 = z2;
                    c17110je2.A02 = C17110je.A0G;
                    c17110je2.A01 = new CopyOnWriteArrayList();
                    c17110je2.A00 = i;
                    c17110je2.A04 = z;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    if (!c17110je2.A02()) {
                        A0J = true;
                        return null;
                    }
                    A0I = c17110je2;
                }
            }
            return c17110je2;
        }
    }

    public static C17140ji A01(int i, boolean z) throws ClassNotFoundException {
        C17110je c17110je = A0I;
        if (c17110je != null) {
            c17110je.A04 = z;
        }
        A03 = z;
        int i2 = A01;
        if (i2 < 0) {
            if (i != -4) {
                A01 = i;
            } else {
                A0D.A07("TargetSdkVersion is not set yet, so cannot rely on cached value", new Object[0]);
            }
        } else if (i != -4 && i >= 0 && i != i2) {
            A0D.A07("The given target sdk version %s is different than the cached sdk version %d", AnonymousClass001.A1a(Integer.valueOf(i), i2));
        }
        return new C17140ji();
    }

    public static String A06(Object obj) {
        return obj != null ? "found" : "NOT found";
    }

    public static Field A07(EnumC17120jf enumC17120jf, Class cls, Class cls2, String str) {
        C17110je c17110jeA00;
        Field field;
        if (enumC17120jf == null) {
            enumC17120jf = EnumC17120jf.A01;
        }
        AnonymousClass066.A00(cls);
        try {
            boolean z = true;
            if (A03 && !A0J && enumC17120jf != null) {
                z = enumC17120jf.maybeNotHidden;
            }
            C17110je c17110jeA002 = A00();
            Method method = C17110je.A0C;
            if (AnonymousClass001.A1S(method) && c17110jeA002 != null) {
                String name = cls.getName();
                if (!A0I(enumC17120jf, name)) {
                    try {
                        if (str == null) {
                            throw new NullPointerException();
                        }
                        if (method == null) {
                            return cls.getDeclaredField(str);
                        }
                        try {
                            field = (Field) method.invoke(cls, str);
                        } catch (Exception e) {
                            e = e;
                            for (Throwable cause = e; cause != null; cause = cause.getCause()) {
                                if (cause instanceof NoSuchFieldException) {
                                    throw cause;
                                }
                            }
                        }
                        if (field != null) {
                            return field;
                        }
                        e = null;
                        throw new NoSuchFieldException(String.format("Method %s.%s ( %s ) could not be found. Error msg: %s", name, str, e != null ? e.getMessage() : "None found"));
                    } catch (NoSuchFieldException e2) {
                        e2.getMessage();
                        if (!z) {
                            throw e2;
                        }
                    }
                }
            }
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e3) {
            if (!A0H(enumC17120jf)) {
                AnonymousClass066.A05(enumC17120jf.maybeHidden);
                if (!A0J && (c17110jeA00 = A00()) != null) {
                    StringBuilder sbA0o = AnonymousClass001.A0o(C17110je.A00(cls));
                    sbA0o.append("->");
                    if (str != null) {
                        sbA0o.append(str);
                        sbA0o.append(':');
                        if (cls2 != null) {
                            sbA0o.append(C17110je.A01(cls2));
                        }
                    }
                    String string = sbA0o.toString();
                    if (string != null) {
                        c17110jeA00.A02();
                        Arrays.toString(new String[]{string});
                    }
                }
            }
            throw e3;
        }
    }

    public static Method A08() throws ClassNotFoundException {
        boolean z = A04;
        Method methodA0A = A02;
        if (!z) {
            try {
                try {
                    EnumC17120jf enumC17120jf = EnumC17120jf.A00;
                    methodA0A = A0A(enumC17120jf, A04(enumC17120jf, A0E, "dalvik.system.VMStack"), "getStackClass2", new Class[0], false);
                    if (methodA0A != null) {
                        methodA0A.setAccessible(true);
                    }
                    A02 = methodA0A;
                } catch (Exception e) {
                    A0D.A08("Could not get VMStack.getStackClass2. Error %s: %s", e.getClass(), e.getMessage());
                    A04 = true;
                    methodA0A = null;
                }
            } finally {
                A04 = true;
            }
        }
        if (methodA0A != null) {
            boolean z2 = A08;
            boolean zCallAndCheckVMStackGetStackClass2 = A0C;
            if (!z2) {
                zCallAndCheckVMStackGetStackClass2 = HiddenApis$TestGetCallingClassClass.callAndCheckVMStackGetStackClass2(methodA0A);
                A0C = zCallAndCheckVMStackGetStackClass2;
                A08 = true;
            }
            if (zCallAndCheckVMStackGetStackClass2) {
                return methodA0A;
            }
        }
        return null;
    }

    public static Method A09(EnumC17120jf enumC17120jf, Class cls, Class cls2, String str, Class... clsArr) throws NoSuchMethodException {
        if (enumC17120jf == null) {
            enumC17120jf = EnumC17120jf.A01;
        }
        AnonymousClass066.A00(cls);
        try {
            boolean z = true;
            if (A03 && !A0J && enumC17120jf != null) {
                z = enumC17120jf.maybeNotHidden;
            }
            return A0A(enumC17120jf, cls, str, clsArr, z);
        } catch (NoSuchMethodException e) {
            if (!A0H(enumC17120jf)) {
                AnonymousClass066.A05(enumC17120jf.maybeHidden);
                A0B(cls, cls2, str, clsArr);
            }
            throw e;
        }
    }

    public static void A0B(Class cls, Class cls2, String str, Class... clsArr) {
        C17110je c17110jeA00;
        if (A0J || (c17110jeA00 = A00()) == null) {
            return;
        }
        StringBuilder sbA0o = AnonymousClass001.A0o(C17110je.A00(cls));
        sbA0o.append("->");
        sbA0o.append(str);
        sbA0o.append('(');
        for (Class cls3 : clsArr) {
            sbA0o.append(C17110je.A01(cls3));
        }
        if (cls2 != null) {
            sbA0o.append(')');
            sbA0o.append(C17110je.A01(cls2));
        }
        String string = sbA0o.toString();
        if (string != null) {
            c17110jeA00.A02();
            Arrays.toString(new String[]{string});
        }
        Arrays.toString(clsArr);
    }

    public static void A0C(Object obj, Throwable th) throws ClassNotFoundException {
        A0D.A0D(th, "%s: Cannot call sun.reflect.Reflection.getCallerClass on this platform", obj);
    }

    public static boolean A0D() throws ClassNotFoundException {
        boolean z = A05;
        boolean z2 = A09;
        if (z) {
            return z2;
        }
        boolean zTestJdkInternalReflectGetCallingClass = HiddenApis$TestGetCallingClassClass.testJdkInternalReflectGetCallingClass();
        A09 = zTestJdkInternalReflectGetCallingClass;
        A05 = true;
        return zTestJdkInternalReflectGetCallingClass;
    }

    public static boolean A0E() throws ClassNotFoundException {
        if (33 <= Build.VERSION.SDK_INT) {
            return false;
        }
        boolean z = A06;
        boolean z2 = A0A;
        if (z) {
            return z2;
        }
        boolean zTestSunReflectGetCallingClass = HiddenApis$TestGetCallingClassClass.testSunReflectGetCallingClass();
        A0A = zTestSunReflectGetCallingClass;
        A06 = true;
        return zTestSunReflectGetCallingClass;
    }

    public static boolean A0F() throws ClassNotFoundException {
        boolean z = A07;
        boolean z2 = A0B;
        if (z) {
            return z2;
        }
        boolean zTestVMStackGetCallingClassLoader = HiddenApis$TestGetCallingClassClass.testVMStackGetCallingClassLoader();
        A0B = zTestVMStackGetCallingClassLoader;
        A07 = true;
        return zTestVMStackGetCallingClassLoader;
    }

    public static boolean A0G(C17110je c17110je, String str) {
        Map map;
        Boolean bool;
        Object obj = A0F;
        synchronized (obj) {
            map = A0G;
            bool = (Boolean) map.get(str);
        }
        if (bool != null) {
            return bool.booleanValue();
        }
        String[] strArr = {AbstractC10760Rg.A0O(new String[]{str}[0].replace('.', '/'), 'L', ';')};
        Arrays.toString(strArr);
        c17110je.A02();
        Arrays.toString(strArr);
        synchronized (obj) {
            map.put(str, false);
        }
        return false;
    }

    public static boolean A0H(EnumC17120jf enumC17120jf) {
        if (!A03 || A0J || enumC17120jf == null) {
            return true;
        }
        return !enumC17120jf.maybeHidden;
    }

    public static boolean A0I(EnumC17120jf enumC17120jf, String str) {
        if (!str.contains("com.facebook")) {
            return false;
        }
        if (enumC17120jf == null || enumC17120jf.equals(EnumC17120jf.A00)) {
            return true;
        }
        return !enumC17120jf.maybeNotHidden && enumC17120jf.maybeHidden;
    }

    public static Class A03(EnumC17120jf enumC17120jf, ClassLoader classLoader, String str) throws ClassNotFoundException {
        C17110je c17110jeA00;
        AnonymousClass066.A00(classLoader);
        if (enumC17120jf == null) {
            enumC17120jf = EnumC17120jf.A01;
        }
        try {
            return A04(enumC17120jf, classLoader, str);
        } catch (ClassNotFoundException e) {
            if (!A0H(enumC17120jf)) {
                AnonymousClass066.A05(enumC17120jf.maybeHidden);
                boolean zA0G = false;
                if (!A0J && (c17110jeA00 = A00()) != null) {
                    zA0G = A0G(c17110jeA00, str);
                }
                if (zA0G) {
                    return Class.forName(str, true, classLoader);
                }
            }
            throw e;
        }
    }

    public static Method A0A(EnumC17120jf enumC17120jf, Class cls, String str, Class[] clsArr, boolean z) throws Throwable {
        Method declaredMethod;
        C17110je c17110jeA00 = A00();
        if (c17110jeA00 == null) {
            Arrays.toString(clsArr);
        }
        Method method = C17110je.A0D;
        if (AnonymousClass001.A1S(method) && c17110jeA00 != null) {
            String name = cls.getName();
            if (!A0I(enumC17120jf, name)) {
                try {
                    if (method == null) {
                        declaredMethod = cls.getDeclaredMethod(str, clsArr);
                    } else {
                        try {
                            declaredMethod = (Method) method.invoke(cls, str, clsArr);
                        } catch (Exception e) {
                            e = e;
                            for (Throwable cause = e; cause != null; cause = cause.getCause()) {
                                if (cause instanceof NoSuchMethodException) {
                                    throw cause;
                                }
                            }
                        }
                        if (declaredMethod == null) {
                            e = null;
                            throw new NoSuchMethodException(String.format("Method %s.%s ( %s ) could not be found. Error msg: %s", name, str, Arrays.toString(clsArr), e != null ? e.getMessage() : "None found"));
                        }
                    }
                    Arrays.toString(clsArr);
                    return declaredMethod;
                } catch (NoSuchMethodException e2) {
                    Arrays.toString(clsArr);
                    if (!z) {
                        throw e2;
                    }
                }
            }
        }
        return cls.getDeclaredMethod(str, clsArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:163:0x0010  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0051 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0071 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Class A0J(EnumC17120jf enumC17120jf, String str) {
        ClassLoader callingClassLoader;
        Method methodA08;
        Class cls;
        Class callerClass;
        ClassLoader classLoader = null;
        if (A0F()) {
            try {
                callingClassLoader = VMStack.getCallingClassLoader();
                if (callingClassLoader == null) {
                    callingClassLoader = null;
                }
            } catch (NoClassDefFoundError | NoSuchMethodError e) {
                A0D.A0D(e, "%s: Cannot call VMStack.getCallingClassLoader on this platform", "forName W/ Hint");
                callingClassLoader = null;
            }
        }
        if (Build.VERSION.SDK_INT < 33 && callingClassLoader == null && A0E()) {
            try {
                Class callerClass2 = Reflection.getCallerClass();
                if (callerClass2 != null) {
                    try {
                        callingClassLoader = callerClass2.getClassLoader();
                    } catch (NoClassDefFoundError e2) {
                        e = e2;
                        A0C("forName W/ Hint", e);
                        callingClassLoader = null;
                        if (callingClassLoader == null) {
                            try {
                                callerClass = jdk.internal.reflect.Reflection.getCallerClass();
                                if (callerClass != null) {
                                }
                            } catch (NoClassDefFoundError e3) {
                                e = e3;
                            } catch (NoSuchMethodError e4) {
                                e = e4;
                            }
                        }
                        if (callingClassLoader == null) {
                        }
                        if (callingClassLoader == null) {
                        }
                        return A03(enumC17120jf, callingClassLoader, str);
                    } catch (NoSuchMethodError e5) {
                        e = e5;
                        A0C("forName W/ Hint", e);
                        callingClassLoader = null;
                        if (callingClassLoader == null) {
                        }
                        if (callingClassLoader == null) {
                        }
                        if (callingClassLoader == null) {
                        }
                        return A03(enumC17120jf, callingClassLoader, str);
                    }
                }
            } catch (NoClassDefFoundError e6) {
                e = e6;
            } catch (NoSuchMethodError e7) {
                e = e7;
            }
        }
        if (callingClassLoader == null && A0D()) {
            callerClass = jdk.internal.reflect.Reflection.getCallerClass();
            if (callerClass != null) {
                try {
                    callingClassLoader = callerClass.getClassLoader();
                } catch (NoClassDefFoundError e8) {
                    e = e8;
                    A0C("forName W/ Hint", e);
                    callingClassLoader = null;
                    if (callingClassLoader == null) {
                        try {
                            cls = (Class) methodA08.invoke(null, null);
                            if (cls == null) {
                            }
                        } catch (IllegalAccessException e9) {
                            e = e9;
                        } catch (IllegalArgumentException e10) {
                            e = e10;
                        } catch (InvocationTargetException e11) {
                            e = e11;
                        }
                        callingClassLoader = classLoader;
                    }
                    if (callingClassLoader == null) {
                    }
                    return A03(enumC17120jf, callingClassLoader, str);
                } catch (NoSuchMethodError e12) {
                    e = e12;
                    A0C("forName W/ Hint", e);
                    callingClassLoader = null;
                    if (callingClassLoader == null) {
                    }
                    if (callingClassLoader == null) {
                    }
                    return A03(enumC17120jf, callingClassLoader, str);
                }
            }
        }
        if (callingClassLoader == null && (methodA08 = A08()) != null) {
            cls = (Class) methodA08.invoke(null, null);
            if (cls == null) {
                try {
                    classLoader = cls.getClassLoader();
                } catch (IllegalAccessException e13) {
                    e = e13;
                    A0D.A0D(e, "%s: Cannot call VMStack.getStackClass2 on this platform", "forName W/ Hint");
                    callingClassLoader = classLoader;
                    if (callingClassLoader == null) {
                    }
                    return A03(enumC17120jf, callingClassLoader, str);
                } catch (IllegalArgumentException e14) {
                    e = e14;
                    A0D.A0D(e, "%s: Cannot call VMStack.getStackClass2 on this platform", "forName W/ Hint");
                    callingClassLoader = classLoader;
                    if (callingClassLoader == null) {
                    }
                    return A03(enumC17120jf, callingClassLoader, str);
                } catch (InvocationTargetException e15) {
                    e = e15;
                    A0D.A0D(e, "%s: Cannot call VMStack.getStackClass2 on this platform", "forName W/ Hint");
                    callingClassLoader = classLoader;
                    if (callingClassLoader == null) {
                    }
                    return A03(enumC17120jf, callingClassLoader, str);
                }
            } else {
                classLoader = callingClassLoader;
            }
            callingClassLoader = classLoader;
        }
        if (callingClassLoader == null) {
            callingClassLoader = this.A00;
        }
        return A03(enumC17120jf, callingClassLoader, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:175:0x0010  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0051 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0071 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Class A0K(EnumC17120jf enumC17120jf, String str) throws ClassNotFoundException {
        ClassLoader callingClassLoader;
        Method methodA08;
        Class cls;
        Class callerClass;
        ClassLoader classLoader = null;
        if (A0F()) {
            try {
                callingClassLoader = VMStack.getCallingClassLoader();
                if (callingClassLoader == null) {
                    callingClassLoader = null;
                }
            } catch (NoClassDefFoundError | NoSuchMethodError e) {
                A0D.A0D(e, "%s: Cannot call VMStack.getCallingClassLoader on this platform", "getClassOrNull W/ Hint");
                callingClassLoader = null;
            }
        }
        if (Build.VERSION.SDK_INT < 33 && callingClassLoader == null && A0E()) {
            try {
                Class callerClass2 = Reflection.getCallerClass();
                if (callerClass2 != null) {
                    try {
                        callingClassLoader = callerClass2.getClassLoader();
                    } catch (NoClassDefFoundError e2) {
                        e = e2;
                        A0C("getClassOrNull W/ Hint", e);
                        callingClassLoader = null;
                        if (callingClassLoader == null) {
                            try {
                                callerClass = jdk.internal.reflect.Reflection.getCallerClass();
                                if (callerClass != null) {
                                }
                            } catch (NoClassDefFoundError e3) {
                                e = e3;
                            } catch (NoSuchMethodError e4) {
                                e = e4;
                            }
                        }
                        if (callingClassLoader == null) {
                        }
                        if (callingClassLoader == null) {
                        }
                        AnonymousClass066.A00(str);
                        AnonymousClass066.A00(callingClassLoader);
                        return A03(enumC17120jf, callingClassLoader, str);
                    } catch (NoSuchMethodError e5) {
                        e = e5;
                        A0C("getClassOrNull W/ Hint", e);
                        callingClassLoader = null;
                        if (callingClassLoader == null) {
                        }
                        if (callingClassLoader == null) {
                        }
                        if (callingClassLoader == null) {
                        }
                        AnonymousClass066.A00(str);
                        AnonymousClass066.A00(callingClassLoader);
                        return A03(enumC17120jf, callingClassLoader, str);
                    }
                }
            } catch (NoClassDefFoundError e6) {
                e = e6;
            } catch (NoSuchMethodError e7) {
                e = e7;
            }
        }
        if (callingClassLoader == null && A0D()) {
            callerClass = jdk.internal.reflect.Reflection.getCallerClass();
            if (callerClass != null) {
                try {
                    callingClassLoader = callerClass.getClassLoader();
                } catch (NoClassDefFoundError e8) {
                    e = e8;
                    A0C("getClassOrNull W/ Hint", e);
                    callingClassLoader = null;
                    if (callingClassLoader == null) {
                        try {
                            cls = (Class) methodA08.invoke(null, null);
                            if (cls == null) {
                            }
                        } catch (IllegalAccessException e9) {
                            e = e9;
                        } catch (IllegalArgumentException e10) {
                            e = e10;
                        } catch (InvocationTargetException e11) {
                            e = e11;
                        }
                        callingClassLoader = classLoader;
                    }
                    if (callingClassLoader == null) {
                    }
                    AnonymousClass066.A00(str);
                    AnonymousClass066.A00(callingClassLoader);
                    return A03(enumC17120jf, callingClassLoader, str);
                } catch (NoSuchMethodError e12) {
                    e = e12;
                    A0C("getClassOrNull W/ Hint", e);
                    callingClassLoader = null;
                    if (callingClassLoader == null) {
                    }
                    if (callingClassLoader == null) {
                    }
                    AnonymousClass066.A00(str);
                    AnonymousClass066.A00(callingClassLoader);
                    return A03(enumC17120jf, callingClassLoader, str);
                }
            }
        }
        if (callingClassLoader == null && (methodA08 = A08()) != null) {
            cls = (Class) methodA08.invoke(null, null);
            if (cls == null) {
                try {
                    classLoader = cls.getClassLoader();
                } catch (IllegalAccessException e13) {
                    e = e13;
                    A0D.A0D(e, "%s: Cannot call VMStack.getStackClass2 on this platform", "getClassOrNull W/ Hint");
                    callingClassLoader = classLoader;
                    if (callingClassLoader == null) {
                    }
                    AnonymousClass066.A00(str);
                    AnonymousClass066.A00(callingClassLoader);
                    return A03(enumC17120jf, callingClassLoader, str);
                } catch (IllegalArgumentException e14) {
                    e = e14;
                    A0D.A0D(e, "%s: Cannot call VMStack.getStackClass2 on this platform", "getClassOrNull W/ Hint");
                    callingClassLoader = classLoader;
                    if (callingClassLoader == null) {
                    }
                    AnonymousClass066.A00(str);
                    AnonymousClass066.A00(callingClassLoader);
                    return A03(enumC17120jf, callingClassLoader, str);
                } catch (InvocationTargetException e15) {
                    e = e15;
                    A0D.A0D(e, "%s: Cannot call VMStack.getStackClass2 on this platform", "getClassOrNull W/ Hint");
                    callingClassLoader = classLoader;
                    if (callingClassLoader == null) {
                    }
                    AnonymousClass066.A00(str);
                    AnonymousClass066.A00(callingClassLoader);
                    return A03(enumC17120jf, callingClassLoader, str);
                }
            } else {
                classLoader = callingClassLoader;
            }
            callingClassLoader = classLoader;
        }
        if (callingClassLoader == null) {
            callingClassLoader = this.A00;
        }
        AnonymousClass066.A00(str);
        AnonymousClass066.A00(callingClassLoader);
        try {
            return A03(enumC17120jf, callingClassLoader, str);
        } catch (ClassNotFoundException e16) {
            e16.getMessage();
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:175:0x0010  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0051 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0071 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Class A0L(String str) throws ClassNotFoundException {
        ClassLoader callingClassLoader;
        Method methodA08;
        Class cls;
        Class callerClass;
        ClassLoader classLoader = null;
        if (A0F()) {
            try {
                callingClassLoader = VMStack.getCallingClassLoader();
                if (callingClassLoader == null) {
                    callingClassLoader = null;
                }
            } catch (NoClassDefFoundError | NoSuchMethodError e) {
                A0D.A0D(e, "%s: Cannot call VMStack.getCallingClassLoader on this platform", "getClassOrNull");
                callingClassLoader = null;
            }
        }
        if (Build.VERSION.SDK_INT < 33 && callingClassLoader == null && A0E()) {
            try {
                Class callerClass2 = Reflection.getCallerClass();
                if (callerClass2 != null) {
                    try {
                        callingClassLoader = callerClass2.getClassLoader();
                    } catch (NoClassDefFoundError e2) {
                        e = e2;
                        A0C("getClassOrNull", e);
                        callingClassLoader = null;
                        if (callingClassLoader == null) {
                            try {
                                callerClass = jdk.internal.reflect.Reflection.getCallerClass();
                                if (callerClass != null) {
                                }
                            } catch (NoClassDefFoundError e3) {
                                e = e3;
                            } catch (NoSuchMethodError e4) {
                                e = e4;
                            }
                        }
                        if (callingClassLoader == null) {
                        }
                        if (callingClassLoader == null) {
                        }
                        AnonymousClass066.A00(callingClassLoader);
                        return A03(null, callingClassLoader, str);
                    } catch (NoSuchMethodError e5) {
                        e = e5;
                        A0C("getClassOrNull", e);
                        callingClassLoader = null;
                        if (callingClassLoader == null) {
                        }
                        if (callingClassLoader == null) {
                        }
                        if (callingClassLoader == null) {
                        }
                        AnonymousClass066.A00(callingClassLoader);
                        return A03(null, callingClassLoader, str);
                    }
                }
            } catch (NoClassDefFoundError e6) {
                e = e6;
            } catch (NoSuchMethodError e7) {
                e = e7;
            }
        }
        if (callingClassLoader == null && A0D()) {
            callerClass = jdk.internal.reflect.Reflection.getCallerClass();
            if (callerClass != null) {
                try {
                    callingClassLoader = callerClass.getClassLoader();
                } catch (NoClassDefFoundError e8) {
                    e = e8;
                    A0C("getClassOrNull", e);
                    callingClassLoader = null;
                    if (callingClassLoader == null) {
                        try {
                            cls = (Class) methodA08.invoke(null, null);
                            if (cls == null) {
                            }
                        } catch (IllegalAccessException e9) {
                            e = e9;
                        } catch (IllegalArgumentException e10) {
                            e = e10;
                        } catch (InvocationTargetException e11) {
                            e = e11;
                        }
                        callingClassLoader = classLoader;
                    }
                    if (callingClassLoader == null) {
                    }
                    AnonymousClass066.A00(callingClassLoader);
                    return A03(null, callingClassLoader, str);
                } catch (NoSuchMethodError e12) {
                    e = e12;
                    A0C("getClassOrNull", e);
                    callingClassLoader = null;
                    if (callingClassLoader == null) {
                    }
                    if (callingClassLoader == null) {
                    }
                    AnonymousClass066.A00(callingClassLoader);
                    return A03(null, callingClassLoader, str);
                }
            }
        }
        if (callingClassLoader == null && (methodA08 = A08()) != null) {
            cls = (Class) methodA08.invoke(null, null);
            if (cls == null) {
                try {
                    classLoader = cls.getClassLoader();
                } catch (IllegalAccessException e13) {
                    e = e13;
                    A0D.A0D(e, "%s: Cannot call VMStack.getStackClass2 on this platform", "getClassOrNull");
                    callingClassLoader = classLoader;
                    if (callingClassLoader == null) {
                    }
                    AnonymousClass066.A00(callingClassLoader);
                    return A03(null, callingClassLoader, str);
                } catch (IllegalArgumentException e14) {
                    e = e14;
                    A0D.A0D(e, "%s: Cannot call VMStack.getStackClass2 on this platform", "getClassOrNull");
                    callingClassLoader = classLoader;
                    if (callingClassLoader == null) {
                    }
                    AnonymousClass066.A00(callingClassLoader);
                    return A03(null, callingClassLoader, str);
                } catch (InvocationTargetException e15) {
                    e = e15;
                    A0D.A0D(e, "%s: Cannot call VMStack.getStackClass2 on this platform", "getClassOrNull");
                    callingClassLoader = classLoader;
                    if (callingClassLoader == null) {
                    }
                    AnonymousClass066.A00(callingClassLoader);
                    return A03(null, callingClassLoader, str);
                }
            } else {
                classLoader = callingClassLoader;
            }
            callingClassLoader = classLoader;
        }
        if (callingClassLoader == null) {
            callingClassLoader = this.A00;
        }
        AnonymousClass066.A00(callingClassLoader);
        try {
            return A03(null, callingClassLoader, str);
        } catch (ClassNotFoundException e16) {
            e16.getMessage();
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:219:0x0012  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x00a6 A[Catch: Exception -> 0x00e0, TryCatch #11 {Exception -> 0x00e0, blocks: (B:275:0x0099, B:279:0x00a6, B:281:0x00af, B:284:0x00b7, B:287:0x00c3, B:290:0x00cb, B:291:0x00da, B:292:0x00db, B:277:0x00a1), top: B:300:0x0099, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:285:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x00c3 A[Catch: Exception -> 0x00e0, TryCatch #11 {Exception -> 0x00e0, blocks: (B:275:0x0099, B:279:0x00a6, B:281:0x00af, B:284:0x00b7, B:287:0x00c3, B:290:0x00cb, B:291:0x00da, B:292:0x00db, B:277:0x00a1), top: B:300:0x0099, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:289:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x00db A[Catch: Exception -> 0x00e0, TryCatch #11 {Exception -> 0x00e0, blocks: (B:275:0x0099, B:279:0x00a6, B:281:0x00af, B:284:0x00b7, B:287:0x00c3, B:290:0x00cb, B:291:0x00da, B:292:0x00db, B:277:0x00a1), top: B:300:0x0099, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0053 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0073 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0N(String str, Object[] objArr, String... strArr) throws Exception {
        ClassLoader callingClassLoader;
        Class<?> cls;
        boolean zA0G;
        Method methodA08;
        Class cls2;
        Class callerClass;
        ClassLoader classLoader = null;
        if (A0F()) {
            try {
                callingClassLoader = VMStack.getCallingClassLoader();
                if (callingClassLoader == null) {
                    callingClassLoader = null;
                }
            } catch (NoClassDefFoundError | NoSuchMethodError e) {
                A0D.A0D(e, "%s: Cannot call VMStack.getCallingClassLoader on this platform", "constructNewInstance");
                callingClassLoader = null;
            }
        }
        if (Build.VERSION.SDK_INT < 33 && callingClassLoader == null && A0E()) {
            try {
                Class callerClass2 = Reflection.getCallerClass();
                if (callerClass2 != null) {
                    try {
                        callingClassLoader = callerClass2.getClassLoader();
                    } catch (NoClassDefFoundError e2) {
                        e = e2;
                        A0C("constructNewInstance", e);
                        callingClassLoader = null;
                        if (callingClassLoader == null) {
                            try {
                                callerClass = jdk.internal.reflect.Reflection.getCallerClass();
                                if (callerClass != null) {
                                }
                            } catch (NoClassDefFoundError e3) {
                                e = e3;
                            } catch (NoSuchMethodError e4) {
                                e = e4;
                            }
                        }
                        if (callingClassLoader == null) {
                            try {
                                cls2 = (Class) methodA08.invoke(null, null);
                                if (cls2 == null) {
                                }
                            } catch (IllegalAccessException e5) {
                                e = e5;
                            } catch (IllegalArgumentException e6) {
                                e = e6;
                            } catch (InvocationTargetException e7) {
                                e = e7;
                            }
                            callingClassLoader = classLoader;
                        }
                        if (callingClassLoader == null) {
                        }
                        AnonymousClass066.A00(callingClassLoader);
                        cls = null;
                        try {
                            e = null;
                            cls = A03(null, callingClassLoader, str);
                            if (cls != null) {
                            }
                            if (zA0G) {
                            }
                            if (cls == null) {
                            }
                        } catch (Exception e8) {
                            String str2 = String.format(str, new Object[0]);
                            A0D.A0B(e8, str2, new Object[0]);
                            if (e8 instanceof C17100jd) {
                                throw e8;
                            }
                            throw new C17100jd(str2, e8);
                        }
                    } catch (NoSuchMethodError e9) {
                        e = e9;
                        A0C("constructNewInstance", e);
                        callingClassLoader = null;
                        if (callingClassLoader == null) {
                        }
                        if (callingClassLoader == null) {
                        }
                        if (callingClassLoader == null) {
                        }
                        AnonymousClass066.A00(callingClassLoader);
                        cls = null;
                        e = null;
                        cls = A03(null, callingClassLoader, str);
                        if (cls != null) {
                        }
                        if (zA0G) {
                        }
                        if (cls == null) {
                        }
                    }
                }
            } catch (NoClassDefFoundError e10) {
                e = e10;
            } catch (NoSuchMethodError e11) {
                e = e11;
            }
        }
        if (callingClassLoader == null && A0D()) {
            callerClass = jdk.internal.reflect.Reflection.getCallerClass();
            if (callerClass != null) {
                try {
                    callingClassLoader = callerClass.getClassLoader();
                } catch (NoClassDefFoundError e12) {
                    e = e12;
                    A0C("constructNewInstance", e);
                    callingClassLoader = null;
                    if (callingClassLoader == null) {
                    }
                    if (callingClassLoader == null) {
                    }
                    AnonymousClass066.A00(callingClassLoader);
                    cls = null;
                    e = null;
                    cls = A03(null, callingClassLoader, str);
                    if (cls != null) {
                    }
                    if (zA0G) {
                    }
                    if (cls == null) {
                    }
                } catch (NoSuchMethodError e13) {
                    e = e13;
                    A0C("constructNewInstance", e);
                    callingClassLoader = null;
                    if (callingClassLoader == null) {
                    }
                    if (callingClassLoader == null) {
                    }
                    AnonymousClass066.A00(callingClassLoader);
                    cls = null;
                    e = null;
                    cls = A03(null, callingClassLoader, str);
                    if (cls != null) {
                    }
                    if (zA0G) {
                    }
                    if (cls == null) {
                    }
                }
            }
        }
        if (callingClassLoader == null && (methodA08 = A08()) != null) {
            cls2 = (Class) methodA08.invoke(null, null);
            if (cls2 == null) {
                try {
                    classLoader = cls2.getClassLoader();
                } catch (IllegalAccessException e14) {
                    e = e14;
                    A0D.A0D(e, "%s: Cannot call VMStack.getStackClass2 on this platform", "constructNewInstance");
                    callingClassLoader = classLoader;
                    if (callingClassLoader == null) {
                    }
                    AnonymousClass066.A00(callingClassLoader);
                    cls = null;
                    e = null;
                    cls = A03(null, callingClassLoader, str);
                    if (cls != null) {
                    }
                    if (zA0G) {
                    }
                    if (cls == null) {
                    }
                } catch (IllegalArgumentException e15) {
                    e = e15;
                    A0D.A0D(e, "%s: Cannot call VMStack.getStackClass2 on this platform", "constructNewInstance");
                    callingClassLoader = classLoader;
                    if (callingClassLoader == null) {
                    }
                    AnonymousClass066.A00(callingClassLoader);
                    cls = null;
                    e = null;
                    cls = A03(null, callingClassLoader, str);
                    if (cls != null) {
                    }
                    if (zA0G) {
                    }
                    if (cls == null) {
                    }
                } catch (InvocationTargetException e16) {
                    e = e16;
                    A0D.A0D(e, "%s: Cannot call VMStack.getStackClass2 on this platform", "constructNewInstance");
                    callingClassLoader = classLoader;
                    if (callingClassLoader == null) {
                    }
                    AnonymousClass066.A00(callingClassLoader);
                    cls = null;
                    e = null;
                    cls = A03(null, callingClassLoader, str);
                    if (cls != null) {
                    }
                    if (zA0G) {
                    }
                    if (cls == null) {
                    }
                }
            } else {
                classLoader = callingClassLoader;
            }
            callingClassLoader = classLoader;
        }
        if (callingClassLoader == null) {
            callingClassLoader = this.A00;
        }
        AnonymousClass066.A00(callingClassLoader);
        cls = null;
        try {
            e = null;
            cls = A03(null, callingClassLoader, str);
        } catch (ClassNotFoundException e17) {
            e = e17;
            Arrays.toString(objArr);
        }
        if (cls != null) {
            Arrays.toString(strArr);
            C17110je c17110jeA00 = A00();
            if (c17110jeA00 == null) {
                Arrays.toString(strArr);
                zA0G = false;
            } else {
                zA0G = false;
                for (char c = 0; c < 1; c = 1) {
                    zA0G |= A0G(c17110jeA00, strArr[c]);
                }
            }
        } else {
            zA0G = false;
        }
        if (zA0G) {
            cls = Class.forName(str, true, callingClassLoader);
        }
        if (cls == null) {
            return A05(cls, objArr);
        }
        if (e == null) {
            throw new ClassNotFoundException(String.format("Could not find a class name %s", str));
        }
        throw e;
    }

    /* JADX WARN: Removed duplicated region for block: B:211:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0080 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:265:0x00b5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Class forName(String str) throws ClassNotFoundException {
        ClassLoader callingClassLoader;
        ClassLoader classLoader;
        Method methodA08;
        Class cls;
        Class callerClass;
        Class callerClass2;
        ClassLoader classLoader2 = null;
        if (A0F()) {
            try {
                callingClassLoader = VMStack.getCallingClassLoader();
            } catch (NoClassDefFoundError | NoSuchMethodError e) {
                A0D.A0D(e, "%s: Cannot call VMStack.getCallingClassLoader on this platform", "forName");
                callingClassLoader = null;
            }
            if (callingClassLoader != null) {
                classLoader = callingClassLoader;
                Object[] objArr = {"forName", callingClassLoader, str, A06(classLoader)};
            } else {
                classLoader = null;
                Object[] objArr2 = {"forName", callingClassLoader, str, A06(classLoader)};
            }
        } else {
            classLoader = null;
        }
        if (Build.VERSION.SDK_INT < 33 && classLoader == null && A0E()) {
            try {
                callerClass2 = Reflection.getCallerClass();
                if (callerClass2 != null) {
                    try {
                        classLoader = callerClass2.getClassLoader();
                    } catch (NoClassDefFoundError e2) {
                        e = e2;
                        A0D.A0D(e, "%s: Cannot call sun.reflect.Reflection.getCallerClass on this platform", "forName");
                        classLoader = null;
                        Object[] objArr3 = {"forName", callerClass2, str, A06(classLoader)};
                        if (classLoader == null) {
                            try {
                                callerClass = jdk.internal.reflect.Reflection.getCallerClass();
                                if (callerClass != null) {
                                }
                            } catch (NoClassDefFoundError | NoSuchMethodError e3) {
                                e = e3;
                                callerClass = null;
                            }
                            Object[] objArr4 = {"forName", callerClass, str, A06(classLoader)};
                        }
                        if (classLoader == null) {
                            try {
                                cls = (Class) methodA08.invoke(null, null);
                                if (cls == null) {
                                }
                            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e4) {
                                e = e4;
                                cls = null;
                            }
                            Object[] objArr5 = {"forName", cls, str, A06(classLoader2)};
                            classLoader = classLoader2;
                        }
                        if (classLoader == null) {
                        }
                        Object[] objArr6 = new Object[2];
                        objArr6[0] = "forName";
                        objArr6[1] = classLoader == null ? classLoader.getClass().getName() : "<Not Found>";
                        return A0M(str, classLoader);
                    } catch (NoSuchMethodError e5) {
                        e = e5;
                        A0D.A0D(e, "%s: Cannot call sun.reflect.Reflection.getCallerClass on this platform", "forName");
                        classLoader = null;
                        Object[] objArr32 = {"forName", callerClass2, str, A06(classLoader)};
                        if (classLoader == null) {
                        }
                        if (classLoader == null) {
                        }
                        if (classLoader == null) {
                        }
                        Object[] objArr62 = new Object[2];
                        objArr62[0] = "forName";
                        objArr62[1] = classLoader == null ? classLoader.getClass().getName() : "<Not Found>";
                        return A0M(str, classLoader);
                    }
                }
            } catch (NoClassDefFoundError | NoSuchMethodError e6) {
                e = e6;
                callerClass2 = null;
            }
            Object[] objArr322 = {"forName", callerClass2, str, A06(classLoader)};
        }
        if (classLoader == null && A0D()) {
            callerClass = jdk.internal.reflect.Reflection.getCallerClass();
            if (callerClass != null) {
                try {
                    classLoader = callerClass.getClassLoader();
                } catch (NoClassDefFoundError e7) {
                    e = e7;
                    A0D.A0D(e, "%s: Cannot call sun.reflect.Reflection.getCallerClass on this platform", "forName");
                    classLoader = null;
                    Object[] objArr42 = {"forName", callerClass, str, A06(classLoader)};
                    if (classLoader == null) {
                    }
                    if (classLoader == null) {
                    }
                    Object[] objArr622 = new Object[2];
                    objArr622[0] = "forName";
                    objArr622[1] = classLoader == null ? classLoader.getClass().getName() : "<Not Found>";
                    return A0M(str, classLoader);
                } catch (NoSuchMethodError e8) {
                    e = e8;
                    A0D.A0D(e, "%s: Cannot call sun.reflect.Reflection.getCallerClass on this platform", "forName");
                    classLoader = null;
                    Object[] objArr422 = {"forName", callerClass, str, A06(classLoader)};
                    if (classLoader == null) {
                    }
                    if (classLoader == null) {
                    }
                    Object[] objArr6222 = new Object[2];
                    objArr6222[0] = "forName";
                    objArr6222[1] = classLoader == null ? classLoader.getClass().getName() : "<Not Found>";
                    return A0M(str, classLoader);
                }
            }
            Object[] objArr4222 = {"forName", callerClass, str, A06(classLoader)};
        }
        if (classLoader == null && (methodA08 = A08()) != null) {
            cls = (Class) methodA08.invoke(null, null);
            if (cls == null) {
                try {
                    classLoader2 = cls.getClassLoader();
                } catch (IllegalAccessException e9) {
                    e = e9;
                    A0D.A0D(e, "%s: Cannot call VMStack.getStackClass2 on this platform", "forName");
                    Object[] objArr52 = {"forName", cls, str, A06(classLoader2)};
                    classLoader = classLoader2;
                    if (classLoader == null) {
                    }
                    Object[] objArr62222 = new Object[2];
                    objArr62222[0] = "forName";
                    objArr62222[1] = classLoader == null ? classLoader.getClass().getName() : "<Not Found>";
                    return A0M(str, classLoader);
                } catch (IllegalArgumentException e10) {
                    e = e10;
                    A0D.A0D(e, "%s: Cannot call VMStack.getStackClass2 on this platform", "forName");
                    Object[] objArr522 = {"forName", cls, str, A06(classLoader2)};
                    classLoader = classLoader2;
                    if (classLoader == null) {
                    }
                    Object[] objArr622222 = new Object[2];
                    objArr622222[0] = "forName";
                    objArr622222[1] = classLoader == null ? classLoader.getClass().getName() : "<Not Found>";
                    return A0M(str, classLoader);
                } catch (InvocationTargetException e11) {
                    e = e11;
                    A0D.A0D(e, "%s: Cannot call VMStack.getStackClass2 on this platform", "forName");
                    Object[] objArr5222 = {"forName", cls, str, A06(classLoader2)};
                    classLoader = classLoader2;
                    if (classLoader == null) {
                    }
                    Object[] objArr6222222 = new Object[2];
                    objArr6222222[0] = "forName";
                    objArr6222222[1] = classLoader == null ? classLoader.getClass().getName() : "<Not Found>";
                    return A0M(str, classLoader);
                }
            } else {
                classLoader2 = classLoader;
            }
            Object[] objArr52222 = {"forName", cls, str, A06(classLoader2)};
            classLoader = classLoader2;
        }
        if (classLoader == null) {
            Object[] objArr7 = {"forName", str};
            classLoader = this.A00;
        }
        Object[] objArr62222222 = new Object[2];
        objArr62222222[0] = "forName";
        objArr62222222[1] = classLoader == null ? classLoader.getClass().getName() : "<Not Found>";
        return A0M(str, classLoader);
    }
}
