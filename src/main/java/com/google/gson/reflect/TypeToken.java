package com.google.gson.reflect;

import dalvik.annotation.optimization.NeverInline;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.Map;
import p000X.AbstractC10760Rg;
import p000X.AbstractC50863Ofy;
import p000X.AbstractC54059QnM;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C54996RWe;
import p000X.C54999RWh;

/* loaded from: classes10.dex */
public class TypeToken<T> {
    public final int hashCode;
    public final Class rawType;
    public final Type type;

    public TypeToken(Type type) {
        type.getClass();
        Type typeA04 = AbstractC54059QnM.A04(type);
        this.type = typeA04;
        this.rawType = AbstractC54059QnM.A00(typeA04);
        this.hashCode = typeA04.hashCode();
    }

    public static AssertionError buildUnexpectedTypeError(Type type, Class... clsArr) {
        StringBuilder sbA0o = AnonymousClass001.A0o("Unexpected type. Expected one of: ");
        for (Class cls : clsArr) {
            sbA0o.append(cls.getName());
            AnonymousClass001.A1G(sbA0o);
        }
        sbA0o.append("but got: ");
        sbA0o.append(AnonymousClass001.A0Y(type));
        sbA0o.append(", for type token: ");
        AnonymousClass001.A1H(sbA0o, type);
        return AnonymousClass001.A0J(AnonymousClass001.A0g(sbA0o, '.'));
    }

    public static TypeToken get(Class cls) {
        return new TypeToken(cls);
    }

    public static TypeToken getArray(Type type) {
        return new TypeToken(new C54996RWe(type));
    }

    public static TypeToken getParameterized(Type type, Type... typeArr) {
        type.getClass();
        typeArr.getClass();
        if (!(type instanceof Class)) {
            throw AnonymousClass002.A05(type, "rawType must be of type Class, but was ", AnonymousClass001.A0k());
        }
        Class cls = (Class) type;
        TypeVariable<Class<T>>[] typeParameters = cls.getTypeParameters();
        int length = typeParameters.length;
        int length2 = typeArr.length;
        if (length2 != length) {
            throw AnonymousClass001.A0L(AbstractC10760Rg.A0r(cls.getName(), " requires ", " type arguments, but got ", length, length2));
        }
        for (int i = 0; i < length; i++) {
            Type type2 = typeArr[i];
            Class<?> clsA00 = AbstractC54059QnM.A00(type2);
            TypeVariable<Class<T>> typeVariable = typeParameters[i];
            for (Type type3 : typeVariable.getBounds()) {
                if (!AbstractC54059QnM.A00(type3).isAssignableFrom(clsA00)) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("Type argument ");
                    sbA0k.append(type2);
                    sbA0k.append(" does not satisfy bounds for type variable ");
                    sbA0k.append(typeVariable);
                    throw AnonymousClass002.A05(type, " declared by ", sbA0k);
                }
            }
        }
        return new TypeToken(new C54999RWh(null, type, typeArr));
    }

    private Type getTypeTokenTypeArgument() {
        Type genericSuperclass = getClass().getGenericSuperclass();
        if (genericSuperclass instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) genericSuperclass;
            if (parameterizedType.getRawType() == TypeToken.class) {
                return AbstractC54059QnM.A04(parameterizedType.getActualTypeArguments()[0]);
            }
        } else if (genericSuperclass == TypeToken.class) {
            throw AnonymousClass001.A0P("TypeToken must be created with a type argument: new TypeToken<...>() {}; When using code shrinkers (ProGuard, R8, ...) make sure that generic signatures are preserved.");
        }
        throw AnonymousClass001.A0P("Must only create direct subclasses of TypeToken");
    }

    public static boolean matches(Type type, Type type2, Map map) {
        if (type2.equals(type)) {
            return true;
        }
        return (type instanceof TypeVariable) && type2.equals(map.get(((TypeVariable) type).getName()));
    }

    public static boolean typeEquals(ParameterizedType parameterizedType, ParameterizedType parameterizedType2, Map map) {
        if (!parameterizedType.getRawType().equals(parameterizedType2.getRawType())) {
            return false;
        }
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        Type[] actualTypeArguments2 = parameterizedType2.getActualTypeArguments();
        for (int i = 0; i < actualTypeArguments.length; i++) {
            if (!matches(actualTypeArguments[i], actualTypeArguments2[i], map)) {
                return false;
            }
        }
        return true;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof TypeToken) && AbstractC54059QnM.A06(this.type, ((TypeToken) obj).type);
    }

    public final Class getRawType() {
        return this.rawType;
    }

    public final Type getType() {
        return this.type;
    }

    public final int hashCode() {
        return this.hashCode;
    }

    @Deprecated
    public boolean isAssignableFrom(Type type) {
        if (type != null) {
            if (this.type.equals(type)) {
                return true;
            }
            Type type2 = this.type;
            if (type2 instanceof Class) {
                return this.rawType.isAssignableFrom(AbstractC54059QnM.A00(type));
            }
            if (type2 instanceof ParameterizedType) {
                return isAssignableFrom(type, (ParameterizedType) type2, AnonymousClass001.A0w());
            }
            if (!(type2 instanceof GenericArrayType)) {
                throw buildUnexpectedTypeError(type2, Class.class, ParameterizedType.class, GenericArrayType.class);
            }
            if (this.rawType.isAssignableFrom(AbstractC54059QnM.A00(type)) && isAssignableFrom(type, (GenericArrayType) this.type)) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        return AbstractC54059QnM.A01(this.type);
    }

    @NeverInline
    public TypeToken() {
        Type typeTokenTypeArgument = getTypeTokenTypeArgument();
        this.type = typeTokenTypeArgument;
        this.rawType = AbstractC54059QnM.A00(typeTokenTypeArgument);
        this.hashCode = typeTokenTypeArgument.hashCode();
    }

    public static TypeToken get(Type type) {
        return new TypeToken(type);
    }

    public static boolean isAssignableFrom(Type type, ParameterizedType parameterizedType, Map map) {
        ParameterizedType parameterizedType2;
        if (type == null) {
            return false;
        }
        if (!parameterizedType.equals(type)) {
            Class clsA00 = AbstractC54059QnM.A00(type);
            if ((type instanceof ParameterizedType) && (parameterizedType2 = (ParameterizedType) type) != null) {
                Type[] actualTypeArguments = parameterizedType2.getActualTypeArguments();
                TypeVariable<Class<T>>[] typeParameters = clsA00.getTypeParameters();
                for (int i = 0; i < actualTypeArguments.length; i++) {
                    Type type2 = actualTypeArguments[i];
                    TypeVariable<Class<T>> typeVariable = typeParameters[i];
                    while (type2 instanceof TypeVariable) {
                        type2 = (Type) map.get(((TypeVariable) type2).getName());
                    }
                    map.put(typeVariable.getName(), type2);
                }
                if (typeEquals(parameterizedType2, parameterizedType, map)) {
                    return true;
                }
            }
            for (Type type3 : clsA00.getGenericInterfaces()) {
                if (!isAssignableFrom(type3, parameterizedType, AbstractC50863Ofy.A12(map))) {
                }
            }
            return isAssignableFrom(clsA00.getGenericSuperclass(), parameterizedType, AbstractC50863Ofy.A12(map));
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    public static boolean isAssignableFrom(Type type, GenericArrayType genericArrayType) {
        Type genericComponentType = genericArrayType.getGenericComponentType();
        if (genericComponentType instanceof ParameterizedType) {
            if (type instanceof GenericArrayType) {
                type = ((GenericArrayType) type).getGenericComponentType();
            } else if (type instanceof Class) {
                type = (Class) type;
                while (type.isArray()) {
                    type = type.getComponentType();
                }
            }
            return isAssignableFrom(type, (ParameterizedType) genericComponentType, AnonymousClass001.A0w());
        }
        return true;
    }

    @Deprecated
    public boolean isAssignableFrom(Class cls) {
        return isAssignableFrom((Type) cls);
    }

    @Deprecated
    public boolean isAssignableFrom(TypeToken typeToken) {
        return isAssignableFrom(typeToken.type);
    }
}
