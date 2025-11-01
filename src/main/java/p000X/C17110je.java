package p000X;

import android.os.Build;
import android.util.Log;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.0je, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C17110je {
    public static Class A05;
    public static Method A06;
    public static boolean A07;
    public static boolean A08;
    public static final Method A09;
    public static final Method A0A;
    public static final Method A0B;
    public static final Method A0C;
    public static final Method A0D;
    public static final Method A0E;
    public static final boolean A0F;
    public static final boolean A0G;
    public static final boolean A0H;
    public static final Method A0I;
    public static final Map A0J;
    public int A00;
    public List A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;

    /* JADX WARN: Can't wrap try/catch for region: R(31:0|2|(1:4)|5|(3:70|6|(5:64|7|74|8|11))|(2:66|17)|(2:62|18)|(2:25|(1:27))(0)|28|(1:30)(1:37)|31|(1:33)|(1:35)|36|(3:60|38|(1:40))|42|76|43|(1:45)|47|68|48|(1:50)|52|72|53|(1:55)|57|58|59|(1:(0))) */
    /* JADX WARN: Can't wrap try/catch for region: R(33:0|2|(1:4)|5|70|6|(5:64|7|74|8|11)|(2:66|17)|(2:62|18)|(2:25|(1:27))(0)|28|(1:30)(1:37)|31|(1:33)|(1:35)|36|(3:60|38|(1:40))|42|76|43|(1:45)|47|68|48|(1:50)|52|72|53|(1:55)|57|58|59|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00d2, code lost:
    
        java.util.Arrays.toString(r1);
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00ea, code lost:
    
        java.util.Arrays.toString(r1);
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0106, code lost:
    
        java.util.Arrays.toString(r1);
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ba A[Catch: Exception -> 0x00be, TRY_LEAVE, TryCatch #0 {Exception -> 0x00be, blocks: (B:38:0x00b4, B:40:0x00ba), top: B:60:0x00b4 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ce A[Catch: Exception -> 0x00d2, TRY_LEAVE, TryCatch #8 {Exception -> 0x00d2, blocks: (B:43:0x00c8, B:45:0x00ce), top: B:76:0x00c8 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00e6 A[Catch: Exception -> 0x00ea, TRY_LEAVE, TryCatch #4 {Exception -> 0x00ea, blocks: (B:48:0x00e0, B:50:0x00e6), top: B:68:0x00e0 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0102 A[Catch: Exception -> 0x0106, TRY_LEAVE, TryCatch #6 {Exception -> 0x0106, blocks: (B:53:0x00fc, B:55:0x0102), top: B:72:0x00fc }] */
    static {
        Method declaredMethod;
        Method declaredMethod2;
        boolean z;
        Method declaredMethod3;
        boolean z2;
        Class[] clsArr;
        Method declaredMethod4;
        Method declaredMethod5;
        Method declaredMethod6;
        Method declaredMethod7;
        A0F = Build.VERSION.SDK_INT < 30;
        HashMap mapA0w = AnonymousClass001.A0w();
        A0J = mapA0w;
        Class cls = Boolean.TYPE;
        mapA0w.put(cls, "Z");
        AnonymousClass002.A0H(mapA0w);
        Method method = null;
        try {
            declaredMethod = Class.class.getDeclaredMethod("forName", String.class);
            try {
                declaredMethod.setAccessible(true);
                declaredMethod2 = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class);
                try {
                    declaredMethod2.setAccessible(true);
                    z = false;
                } catch (Exception e) {
                    e = e;
                    Log.e("ApiBlockListExemption", "Failed to init api exemption dependencies.", e);
                    z = true;
                    declaredMethod3 = Class.class.getDeclaredMethod("forName", String.class, cls, ClassLoader.class);
                    declaredMethod3.setAccessible(true);
                    if (declaredMethod != null) {
                    }
                    A0A = declaredMethod;
                    A09 = declaredMethod3;
                    A0D = declaredMethod2;
                    A0H = z2;
                    A0G = z;
                    Log.w("ApiBlockListExemption", String.format("We %s getting the needed hidden api deps on this platform. Can we try to remove hidden APIs: %s. Got Class.forName with ClassLoader: %s", z ? "Failed" : "Succeeded", z2 ? "Yes" : "No", declaredMethod3 == null ? "No" : "Yes"));
                    clsArr = new Class[]{String.class};
                    declaredMethod4 = Class.class.getDeclaredMethod("getDeclaredField", clsArr);
                    if (declaredMethod4 != null) {
                    }
                    A0C = declaredMethod4;
                    Class[] clsArr2 = new Class[0];
                    declaredMethod5 = Class.class.getDeclaredMethod("getDeclaredFields", clsArr2);
                    if (declaredMethod5 != null) {
                    }
                    A0I = declaredMethod5;
                    Class[] clsArr3 = {Class[].class};
                    declaredMethod6 = Class.class.getDeclaredMethod("getDeclaredConstructor", clsArr3);
                    if (declaredMethod6 != null) {
                    }
                    A0B = declaredMethod6;
                    Class[] clsArr4 = {Object[].class};
                    declaredMethod7 = Constructor.class.getDeclaredMethod("newInstance", clsArr4);
                    if (declaredMethod7 != null) {
                    }
                    method = declaredMethod7;
                    A0E = method;
                }
            } catch (Exception e2) {
                e = e2;
                declaredMethod2 = null;
            }
        } catch (Exception e3) {
            e = e3;
            declaredMethod = null;
            declaredMethod2 = null;
        }
        try {
            declaredMethod3 = Class.class.getDeclaredMethod("forName", String.class, cls, ClassLoader.class);
        } catch (NoSuchMethodException e4) {
            e = e4;
            declaredMethod3 = null;
        }
        try {
            declaredMethod3.setAccessible(true);
        } catch (NoSuchMethodException e5) {
            e = e5;
            AbstractC10760Rg.A1F("Could not get Class.forName with CL. Msg: ", e.getMessage(), "ApiBlockListExemption");
            if (declaredMethod != null) {
            }
            A0A = declaredMethod;
            A09 = declaredMethod3;
            A0D = declaredMethod2;
            A0H = z2;
            A0G = z;
            Log.w("ApiBlockListExemption", String.format("We %s getting the needed hidden api deps on this platform. Can we try to remove hidden APIs: %s. Got Class.forName with ClassLoader: %s", z ? "Failed" : "Succeeded", z2 ? "Yes" : "No", declaredMethod3 == null ? "No" : "Yes"));
            clsArr = new Class[]{String.class};
            declaredMethod4 = Class.class.getDeclaredMethod("getDeclaredField", clsArr);
            if (declaredMethod4 != null) {
            }
            A0C = declaredMethod4;
            Class[] clsArr22 = new Class[0];
            declaredMethod5 = Class.class.getDeclaredMethod("getDeclaredFields", clsArr22);
            if (declaredMethod5 != null) {
            }
            A0I = declaredMethod5;
            Class[] clsArr32 = {Class[].class};
            declaredMethod6 = Class.class.getDeclaredMethod("getDeclaredConstructor", clsArr32);
            if (declaredMethod6 != null) {
            }
            A0B = declaredMethod6;
            Class[] clsArr42 = {Object[].class};
            declaredMethod7 = Constructor.class.getDeclaredMethod("newInstance", clsArr42);
            if (declaredMethod7 != null) {
            }
            method = declaredMethod7;
            A0E = method;
        }
        if (declaredMethod != null) {
            z2 = declaredMethod2 != null;
        }
        A0A = declaredMethod;
        A09 = declaredMethod3;
        A0D = declaredMethod2;
        A0H = z2;
        A0G = z;
        Log.w("ApiBlockListExemption", String.format("We %s getting the needed hidden api deps on this platform. Can we try to remove hidden APIs: %s. Got Class.forName with ClassLoader: %s", z ? "Failed" : "Succeeded", z2 ? "Yes" : "No", declaredMethod3 == null ? "No" : "Yes"));
        clsArr = new Class[]{String.class};
        try {
            declaredMethod4 = Class.class.getDeclaredMethod("getDeclaredField", clsArr);
            if (declaredMethod4 != null) {
                declaredMethod4.setAccessible(true);
            }
        } catch (Exception unused) {
            Arrays.toString(clsArr);
            declaredMethod4 = null;
        }
        A0C = declaredMethod4;
        Class[] clsArr222 = new Class[0];
        declaredMethod5 = Class.class.getDeclaredMethod("getDeclaredFields", clsArr222);
        if (declaredMethod5 != null) {
            declaredMethod5.setAccessible(true);
        }
        A0I = declaredMethod5;
        Class[] clsArr322 = {Class[].class};
        declaredMethod6 = Class.class.getDeclaredMethod("getDeclaredConstructor", clsArr322);
        if (declaredMethod6 != null) {
            declaredMethod6.setAccessible(true);
        }
        A0B = declaredMethod6;
        Class[] clsArr422 = {Object[].class};
        declaredMethod7 = Constructor.class.getDeclaredMethod("newInstance", clsArr422);
        if (declaredMethod7 != null) {
            declaredMethod7.setAccessible(true);
        }
        method = declaredMethod7;
        A0E = method;
    }

    public static String A01(Class cls) {
        String str;
        String strA00;
        if (cls == null) {
            throw new IllegalArgumentException();
        }
        if (Void.TYPE.equals(cls)) {
            return "V";
        }
        if (cls.isArray()) {
            cls = cls.getComponentType();
            str = "[";
            if (cls == null) {
                throw new IllegalStateException();
            }
        } else {
            str = "";
        }
        if (!cls.isPrimitive() || (strA00 = AnonymousClass001.A0c(cls, A0J)) == null) {
            strA00 = A00(cls);
        }
        return AbstractC10760Rg.A0Z(str, strA00);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0016  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A02() {
        boolean z;
        Method method;
        Method method2;
        Method method3;
        if (!this.A04) {
            return false;
        }
        if (!this.A03) {
            if (!A0F) {
                boolean z2 = this.A00 < 30;
                if (!z2) {
                    Log.w("ApiBlockListExemption", "Removing hidden api check failed.");
                }
                this.A02 = !z2;
                this.A03 = true;
            }
        }
        if (!A07) {
            if (!A0H || A0G || (method = A0A) == null || (method2 = A0D) == null) {
                z = false;
                A08 |= z;
                A07 = true;
                if (!z) {
                    Log.e("ApiBlockListExemption", String.format("Enable api exemption failed. Hidden API check removal was a %s.", this.A02 ? "succeeded" : "failed"));
                }
            } else {
                if (A05 == null || A06 == null) {
                    try {
                        Class cls = (Class) method.invoke(null, "com.android.internal.os.ZygoteInit");
                        if (cls != null) {
                            String[] strArr = new String[2];
                            if (Build.VERSION.SDK_INT <= 30) {
                                strArr[0] = "setApiBlacklistExemptions";
                                strArr[1] = "setApiDenylistExemptions";
                            } else {
                                strArr[0] = "setApiDenylistExemptions";
                                strArr[1] = "setApiBlacklistExemptions";
                            }
                            int i = 0;
                            do {
                                String str = strArr[i];
                                try {
                                    method3 = (Method) method2.invoke(cls, str, new Class[]{String[].class});
                                    if (method3 != null) {
                                        method3.setAccessible(true);
                                    }
                                } catch (Exception e) {
                                    Log.w("ApiBlockListExemption", String.format("Failed to get api exemption method %s.", str), e);
                                    method3 = null;
                                }
                                i++;
                                if (method3 != null) {
                                    A05 = cls;
                                    A06 = method3;
                                }
                            } while (i < 2);
                        }
                    } catch (Exception e2) {
                        Log.e("ApiBlockListExemption", "Failed to init api exemption dependencies.", e2);
                    }
                    z = false;
                    A08 |= z;
                    A07 = true;
                    if (!z) {
                    }
                }
                z = true;
                A08 |= z;
                A07 = true;
                if (!z) {
                }
            }
        }
        return A08;
    }

    public static String A00(Class cls) {
        String name;
        String simpleName;
        Class<?> enclosingClass = cls.getEnclosingClass();
        if (enclosingClass != null) {
            name = enclosingClass.getName();
            simpleName = cls.getSimpleName();
        } else {
            name = cls.getName();
            simpleName = null;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append('L');
        sbA0k.append(name.replace('.', '/'));
        if (simpleName != null) {
            sbA0k.append('$');
            sbA0k.append(simpleName);
        }
        return AnonymousClass001.A0g(sbA0k, ';');
    }
}
