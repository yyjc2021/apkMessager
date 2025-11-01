package p000X;

import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;

/* loaded from: classes10.dex */
public final class QPd {
    public List A00;
    public Map A01;
    public boolean A02;

    public static String A00(Class cls) {
        StringBuilder sbA0k;
        String str;
        int modifiers = cls.getModifiers();
        if (Modifier.isInterface(modifiers)) {
            sbA0k = AnonymousClass001.A0k();
            str = "Interfaces can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Interface name: ";
        } else {
            if (!Modifier.isAbstract(modifiers)) {
                return null;
            }
            sbA0k = AnonymousClass001.A0k();
            str = "Abstract classes can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Class name: ";
        }
        sbA0k.append(str);
        return AnonymousClass001.A0e(cls.getName(), sbA0k);
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x00cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InterfaceC55757Ro1 A01(TypeToken typeToken) throws NoSuchMethodException, SecurityException {
        int i;
        int i2;
        int i3;
        Type type = typeToken.type;
        Class cls = typeToken.rawType;
        Map map = this.A01;
        map.get(type);
        map.get(cls);
        if (EnumSet.class.isAssignableFrom(cls)) {
            i3 = 0;
        } else {
            if (cls != EnumMap.class) {
                QAI.A00(this.A00);
                if (!Modifier.isAbstract(cls.getModifiers())) {
                    try {
                        Constructor declaredConstructor = cls.getDeclaredConstructor(null);
                        PlL plL = AbstractC54006Qle.A00;
                        try {
                            declaredConstructor.setAccessible(true);
                        } catch (Exception e) {
                            String strA0x = AbstractC10760Rg.A0x("Failed making constructor '", AbstractC54006Qle.A01(declaredConstructor), "' accessible; either increase its visibility or write a custom InstanceCreator or TypeAdapter for its declaring type: ", e.getMessage());
                            if (strA0x != null) {
                                return new RF0(strA0x);
                            }
                        }
                        return new RF1(declaredConstructor, 2);
                    } catch (NoSuchMethodException unused) {
                    }
                }
                if (Collection.class.isAssignableFrom(cls)) {
                    if (SortedSet.class.isAssignableFrom(cls)) {
                        i2 = 0;
                    } else if (Set.class.isAssignableFrom(cls)) {
                        i2 = 1;
                    } else {
                        i2 = 3;
                        if (Queue.class.isAssignableFrom(cls)) {
                            i2 = 2;
                        }
                    }
                } else {
                    if (!Map.class.isAssignableFrom(cls)) {
                        String strA00 = A00(cls);
                        if (strA00 != null) {
                            i = 1;
                        } else {
                            if (this.A02) {
                                return new RF2(this, cls);
                            }
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            sbA0k.append("Unable to create instance of ");
                            sbA0k.append(cls);
                            strA00 = AnonymousClass001.A0e("; usage of JDK Unsafe is disabled. Registering an InstanceCreator or a TypeAdapter for this type, adding a no-args constructor, or enabling usage of JDK Unsafe may fix this problem.", sbA0k);
                            i = 0;
                        }
                        return new RF3(this, strA00, i);
                    }
                    if (ConcurrentNavigableMap.class.isAssignableFrom(cls)) {
                        i2 = 4;
                    } else if (ConcurrentMap.class.isAssignableFrom(cls)) {
                        i2 = 5;
                    } else if (SortedMap.class.isAssignableFrom(cls)) {
                        i2 = 6;
                    } else if (type instanceof ParameterizedType) {
                        boolean zIsAssignableFrom = String.class.isAssignableFrom(new TypeToken(((ParameterizedType) type).getActualTypeArguments()[0]).rawType);
                        i2 = 7;
                        if (zIsAssignableFrom) {
                            i2 = 8;
                        }
                    }
                }
                return new C54641REz(i2);
            }
            i3 = 1;
        }
        return new RF1(type, i3);
    }

    public String toString() {
        return this.A01.toString();
    }
}
