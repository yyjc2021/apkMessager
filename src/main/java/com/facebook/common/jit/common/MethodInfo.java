package com.facebook.common.jit.common;

import android.util.Log;
import java.lang.reflect.Constructor;
import java.lang.reflect.Executable;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p000X.AbstractC10760Rg;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.AnonymousClass066;
import redex.C$StoreFenceHelper;

/* loaded from: classes.dex */
public class MethodInfo {
    public static final Map PRIMITIVE_TO_SIGNATURE;
    public static final Map SIGNATURE_TO_PRIMITIVE;
    public Class cls = null;
    public Method method = null;
    public Constructor constructor = null;
    public String name = null;
    public String signature = null;

    public static MethodInfo getMethod(String str, String str2, String str3) throws ClassNotFoundException {
        int iIndexOf;
        int iIndexOf2;
        if (str != null && str2 != null) {
            try {
                if (str3 != null) {
                    try {
                        Class<?> cls = Class.forName(str);
                        if (str3.charAt(0) == '(' && (iIndexOf = str3.indexOf(41)) >= 0) {
                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                            int i = 1;
                            while (true) {
                                if (i < iIndexOf) {
                                    char cCharAt = str3.charAt(i);
                                    int i2 = 0;
                                    while (cCharAt == '[') {
                                        i2++;
                                        i++;
                                        cCharAt = str3.charAt(i);
                                    }
                                    boolean z = i2 > 0;
                                    Class cls2 = (Class) SIGNATURE_TO_PRIMITIVE.get(Character.valueOf(cCharAt));
                                    if (cls2 == null) {
                                        if (cCharAt == 'L' && (iIndexOf2 = str3.indexOf(59, i)) >= 0) {
                                            int i3 = i + 1;
                                            Class<?> cls3 = null;
                                            if (iIndexOf2 <= i3) {
                                                break;
                                            }
                                            try {
                                                cls3 = Class.forName(str3.substring(i3, iIndexOf2).replace('/', '.'));
                                            } catch (ClassNotFoundException | NoClassDefFoundError unused) {
                                            }
                                            if (cls3 == null) {
                                                break;
                                            }
                                            if (!z) {
                                                arrayListA0t.add(cls3);
                                            } else if (!addArrayType(arrayListA0t, cls3, i2)) {
                                                break;
                                            }
                                            i = iIndexOf2 + 1;
                                        } else {
                                            break;
                                        }
                                    } else {
                                        if (!z) {
                                            arrayListA0t.add(cls2);
                                        } else if (!addArrayType(arrayListA0t, cls2, i2)) {
                                            break;
                                        }
                                        i++;
                                    }
                                } else {
                                    Class[] clsArr = (Class[]) arrayListA0t.toArray(new Class[arrayListA0t.size()]);
                                    if (clsArr != null) {
                                        return getMethod(cls, str2, clsArr);
                                    }
                                }
                            }
                        }
                        Log.w("JitMethodInfo", String.format("Cannot find class: %s for method: %s sig: %s. Cannot parse sig", str, str2, str3));
                        return null;
                    } catch (ClassNotFoundException | NoClassDefFoundError e) {
                        Log.w("JitMethodInfo", String.format("Cannot find class: %s for method: %s sig: %s", str, str2, str3), e);
                        return null;
                    }
                }
            } catch (Error | RuntimeException e2) {
                Log.w("JitMethodInfo", String.format("Programming Error: class: %s for method: %s sig: %s", str, str2, str3), e2);
                return null;
            }
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof MethodInfo)) {
            return false;
        }
        MethodInfo methodInfo = (MethodInfo) obj;
        Class cls = this.cls;
        Class cls2 = methodInfo.cls;
        if (cls == null) {
            if (cls2 != null) {
                return false;
            }
        } else if (!cls.equals(cls2)) {
            return false;
        }
        Method method = this.method;
        Method method2 = methodInfo.method;
        if (method == null) {
            if (method2 != null) {
                return false;
            }
        } else if (!method.equals(method2)) {
            return false;
        }
        Constructor constructor = this.constructor;
        Constructor constructor2 = methodInfo.constructor;
        if (constructor == null) {
            if (constructor2 != null) {
                return false;
            }
        } else if (!constructor.equals(constructor2)) {
            return false;
        }
        String str = this.name;
        String str2 = methodInfo.name;
        if (str == null) {
            if (str2 != null) {
                return false;
            }
        } else if (!str.equals(str2)) {
            return false;
        }
        String str3 = this.signature;
        String str4 = methodInfo.signature;
        if (str3 == null) {
            if (str4 != null) {
                return false;
            }
        } else if (!str3.equals(str4)) {
            return false;
        }
        return true;
    }

    static {
        HashMap map = new HashMap(9);
        PRIMITIVE_TO_SIGNATURE = map;
        AnonymousClass002.A0H(map);
        map.put(Void.TYPE, "V");
        map.put(Boolean.TYPE, "Z");
        HashMap map2 = new HashMap(9);
        SIGNATURE_TO_PRIMITIVE = map2;
        map2.put('B', Byte.TYPE);
        map2.put('C', Character.TYPE);
        map2.put('S', Short.TYPE);
        map2.put('I', Integer.TYPE);
        map2.put('J', Long.TYPE);
        map2.put('F', Float.TYPE);
        map2.put('D', Double.TYPE);
        map2.put('V', Void.TYPE);
        map2.put('Z', Boolean.TYPE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Class, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.String] */
    public static boolean addArrayType(List list, Class cls, int i) throws ClassNotFoundException {
        if (i <= 0) {
            throw AbstractC10760Rg.A05("Array count ", " is not valid", i);
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        int i2 = 0;
        do {
            sbA0k.append('[');
            i2++;
        } while (i2 < i);
        String string = sbA0k.toString();
        String strA0c = AnonymousClass001.A0c(cls, PRIMITIVE_TO_SIGNATURE);
        StringBuilder sbA0k2 = AnonymousClass001.A0k();
        if (strA0c != null) {
            sbA0k2.append(string);
        } else {
            sbA0k2.append(string);
            sbA0k2.append("L");
            sbA0k2.append(cls.getName());
            strA0c = ";";
        }
        sbA0k2.append(strA0c);
        Object string2 = sbA0k2.toString();
        try {
            string2 = Class.forName(string2);
            if (string2 == 0) {
                return false;
            }
            list.add(string2);
            return true;
        } catch (ClassNotFoundException | NoClassDefFoundError e) {
            Log.w("JitMethodInfo", String.format("Cannot find array class: %s", string2), e);
            return false;
        }
    }

    public static String getSignatureFromType(Class cls) {
        String signatureFromType;
        String strA0c = AnonymousClass001.A0c(cls, PRIMITIVE_TO_SIGNATURE);
        if (strA0c != null) {
            return strA0c;
        }
        AnonymousClass066.A00(cls);
        boolean zIsArray = cls.isArray();
        StringBuilder sbA0k = AnonymousClass001.A0k();
        if (zIsArray) {
            sbA0k.append("[");
            signatureFromType = getSignatureFromType(cls.getComponentType());
        } else {
            sbA0k.append("L");
            sbA0k.append(cls.getName().replace('.', '/'));
            signatureFromType = ";";
        }
        return AnonymousClass001.A0e(signatureFromType, sbA0k);
    }

    public int hashCode() {
        int iHashCode = ((((this.cls.hashCode() * 31) + AnonymousClass001.A03(this.method)) * 31) + AnonymousClass001.A03(this.constructor)) * 31;
        String str = this.name;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.signature;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        String str;
        StringBuilder sbA0o = AnonymousClass001.A0o("[ MethodInfo ");
        sbA0o.append("cls: ");
        Class cls = this.cls;
        sbA0o.append(cls != null ? cls.getName() : "<null>");
        sbA0o.append(", ");
        Executable executable = this.method;
        if (executable == null) {
            executable = this.constructor;
            str = executable != null ? "constructor: " : "method: ";
            sbA0o.append("name: ");
            sbA0o.append(this.name);
            sbA0o.append(", ");
            sbA0o.append("signature: ");
            sbA0o.append(this.signature);
            return AnonymousClass001.A0g(sbA0o, ']');
        }
        sbA0o.append(str);
        sbA0o.append(executable.getName());
        sbA0o.append(", ");
        sbA0o.append("name: ");
        sbA0o.append(this.name);
        sbA0o.append(", ");
        sbA0o.append("signature: ");
        sbA0o.append(this.signature);
        return AnonymousClass001.A0g(sbA0o, ']');
    }

    public MethodInfo() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static String getSignature(Class[] clsArr, Class cls) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append('(');
        for (Class cls2 : clsArr) {
            sbA0k.append(getSignatureFromType(cls2));
        }
        sbA0k.append(')');
        return AnonymousClass001.A0e(getSignatureFromType(cls), sbA0k);
    }

    public static MethodInfo getMethod(Class cls, String str, Class... clsArr) throws NoSuchMethodException, SecurityException {
        Constructor declaredConstructor;
        String signature;
        MethodInfo methodInfo;
        Class superclass;
        Class cls2;
        if (cls != null) {
            if ("<clinit>".equals(str)) {
                signature = getSignature(clsArr, Void.TYPE);
                methodInfo = new MethodInfo();
                methodInfo.cls = cls;
                methodInfo.method = null;
                methodInfo.constructor = null;
            } else {
                if (!"<init>".equals(str)) {
                    Class cls3 = cls;
                    do {
                        try {
                            Method declaredMethod = cls.getDeclaredMethod(str, clsArr);
                            if (declaredMethod != null) {
                                signature = getSignature(declaredMethod.getParameterTypes(), declaredMethod.getReturnType());
                                methodInfo = new MethodInfo();
                                methodInfo.cls = cls;
                                methodInfo.method = declaredMethod;
                                methodInfo.constructor = null;
                            }
                        } catch (NoSuchMethodException unused) {
                        }
                        superclass = cls3.getSuperclass();
                        cls2 = cls3;
                        cls3 = superclass;
                        if (superclass == null) {
                            break;
                        }
                    } while (superclass != cls2);
                    Arrays.toString(clsArr);
                    Arrays.toString(clsArr);
                    return null;
                }
                try {
                    declaredConstructor = cls.getDeclaredConstructor(clsArr);
                } catch (NoSuchMethodException unused2) {
                }
                if (declaredConstructor == null) {
                    if (cls.getEnclosingClass() != null) {
                        int length = clsArr.length;
                        int i = length + 1;
                        if (i >= i) {
                            if (length >= length) {
                                for (int i2 = 0; i2 < length; i2++) {
                                }
                                try {
                                    declaredConstructor = cls.getDeclaredConstructor(clsArr);
                                } catch (NoSuchMethodException unused3) {
                                }
                                if (declaredConstructor == null) {
                                    Arrays.toString(clsArr);
                                    return null;
                                }
                            } else {
                                throw AnonymousClass001.A0L("Src array lacks the num of needed elements");
                            }
                        } else {
                            throw AnonymousClass001.A0L("Dest array is not big enough");
                        }
                    }
                }
                signature = getSignature(declaredConstructor.getParameterTypes(), Void.TYPE);
                methodInfo = new MethodInfo();
                methodInfo.cls = cls;
                methodInfo.method = null;
                methodInfo.constructor = declaredConstructor;
            }
            methodInfo.name = str;
            methodInfo.signature = signature;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return methodInfo;
        }
        return null;
    }
}
