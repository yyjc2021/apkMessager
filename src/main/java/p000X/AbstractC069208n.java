package p000X;

import java.lang.reflect.Executable;

/* renamed from: X.08n */
/* loaded from: classes.dex */
public abstract class AbstractC069208n {
    public static final String A00(Class cls) {
        String str;
        String strA0Z;
        if (cls.isAnonymousClass() || cls.isLocalClass()) {
            return null;
        }
        if (cls.isArray()) {
            Class<?> componentType = cls.getComponentType();
            return (!componentType.isPrimitive() || (str = (String) C08O.A01.get(componentType.getName())) == null || (strA0Z = AbstractC10760Rg.A0Z(str, "Array")) == null) ? "kotlin.Array" : strA0Z;
        }
        String str2 = (String) C08O.A01.get(cls.getName());
        return str2 == null ? cls.getCanonicalName() : str2;
    }

    public static final String A01(Class cls) {
        String strA0Z;
        if (cls.isAnonymousClass()) {
            return null;
        }
        if (!cls.isLocalClass()) {
            if (!cls.isArray()) {
                String str = (String) C08O.A03.get(cls.getName());
                return str == null ? cls.getSimpleName() : str;
            }
            Class<?> componentType = cls.getComponentType();
            if (!componentType.isPrimitive()) {
                return "Array";
            }
            String strA0c = AnonymousClass001.A0c(componentType.getName(), C08O.A03);
            return (strA0c == null || (strA0Z = AbstractC10760Rg.A0Z(strA0c, "Array")) == null) ? "Array" : strA0Z;
        }
        String simpleName = cls.getSimpleName();
        Executable enclosingMethod = cls.getEnclosingMethod();
        if (enclosingMethod != null || (enclosingMethod = cls.getEnclosingConstructor()) != null) {
            C24750yX.A0F(simpleName);
            return AbstractC18130li.A0H(simpleName, AbstractC10760Rg.A0M(enclosingMethod.getName(), '$'), simpleName);
        }
        C24750yX.A0F(simpleName);
        C24750yX.A0G(simpleName, 0);
        int iA04 = AbstractC18130li.A04(simpleName, '$', 0);
        return iA04 != -1 ? C24750yX.A05(simpleName, iA04 + 1, simpleName.length()) : simpleName;
    }
}
