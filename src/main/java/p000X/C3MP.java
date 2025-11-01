package p000X;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;

/* renamed from: X.3MP, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3MP {
    public static ParameterizedType A00(Type type) {
        if (type instanceof ParameterizedType) {
            return (ParameterizedType) type;
        }
        if (!(type instanceof WildcardType)) {
            return null;
        }
        WildcardType wildcardType = (WildcardType) type;
        if (wildcardType.getLowerBounds().length != 0) {
            return null;
        }
        Type[] upperBounds = wildcardType.getUpperBounds();
        if (upperBounds.length == 1) {
            return A00(upperBounds[0]);
        }
        return null;
    }

    public static TypeVariable A01(Type type) {
        if (type instanceof TypeVariable) {
            return (TypeVariable) type;
        }
        if (!(type instanceof WildcardType)) {
            return null;
        }
        WildcardType wildcardType = (WildcardType) type;
        if (wildcardType.getLowerBounds().length != 0) {
            return null;
        }
        Type[] upperBounds = wildcardType.getUpperBounds();
        if (upperBounds.length == 1) {
            return A01(upperBounds[0]);
        }
        return null;
    }

    public static boolean A02(AbstractC38111ku abstractC38111ku, C4BL c4bl, Type type) {
        AbstractC38111ku abstractC38111ku2;
        if (!abstractC38111ku.A0d(c4bl.CsO(type)._class)) {
            return false;
        }
        ParameterizedType parameterizedTypeA00 = A00(type);
        if (parameterizedTypeA00 != null && AbstractC57752iI.A00(abstractC38111ku._class, parameterizedTypeA00.getRawType())) {
            Type[] actualTypeArguments = parameterizedTypeA00.getActualTypeArguments();
            C38131kw c38131kwA0P = abstractC38111ku.A0P();
            if (c38131kwA0P._types.length != actualTypeArguments.length) {
                return false;
            }
            int i = 0;
            while (true) {
                AbstractC38111ku[] abstractC38111kuArr = c38131kwA0P._types;
                int length = abstractC38111kuArr.length;
                if (i >= length) {
                    break;
                }
                if (i < 0 || i >= length) {
                    abstractC38111ku2 = null;
                } else {
                    abstractC38111ku2 = abstractC38111kuArr[i];
                    if (abstractC38111ku2 == null) {
                        abstractC38111ku2 = C38101kt.A05;
                    }
                }
                if (!A02(abstractC38111ku2, c4bl, actualTypeArguments[i])) {
                    return false;
                }
                i++;
            }
        }
        return true;
    }
}
