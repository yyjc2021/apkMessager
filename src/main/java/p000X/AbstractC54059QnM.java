package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.Map;

/* renamed from: X.QnM */
/* loaded from: classes10.dex */
public abstract class AbstractC54059QnM {
    public static final Type[] A00 = new Type[0];

    public static Class A00(Type type) {
        Class<?> clsA00;
        if (type instanceof Class) {
            clsA00 = (Class) type;
        } else if (type instanceof ParameterizedType) {
            type = ((ParameterizedType) type).getRawType();
            if (!(type instanceof Class)) {
                throw AbstractC50863Ofy.A0f();
            }
            clsA00 = (Class) type;
        } else if (type instanceof GenericArrayType) {
            clsA00 = Array.newInstance((Class<?>) A00(((GenericArrayType) type).getGenericComponentType()), 0).getClass();
        } else if (type instanceof TypeVariable) {
            clsA00 = Object.class;
        } else {
            if (!(type instanceof WildcardType)) {
                String strA0Y = type == null ? StrictModeDI.empty : AnonymousClass001.A0Y(type);
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Expected a Class, ParameterizedType, or GenericArrayType, but <");
                sbA0k.append(type);
                sbA0k.append("> is of type ");
                throw AnonymousClass001.A0M(strA0Y, sbA0k);
            }
            clsA00 = A00(((WildcardType) type).getUpperBounds()[0]);
        }
        return clsA00;
    }

    public static String A01(Type type) {
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0021 A[LOOP:1: B:50:0x0021->B:59:0x003b, LOOP_START, PHI: r4
      0x0021: PHI (r4v1 java.lang.Class) = (r4v0 java.lang.Class), (r4v2 java.lang.Class) binds: [B:49:0x001f, B:59:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Type A02(Class cls, Class cls2, Type type) {
        Class<?> superclass;
        Type genericSuperclass;
        if (cls2 == cls) {
            return type;
        }
        if (!cls2.isInterface()) {
            if (!cls.isInterface()) {
            }
            return cls2;
        }
        Class<?>[] interfaces = cls.getInterfaces();
        int length = interfaces.length;
        for (int i = 0; i < length; i++) {
            Class<?> cls3 = interfaces[i];
            if (cls3 == cls2) {
                return cls.getGenericInterfaces()[i];
            }
            if (cls2.isAssignableFrom(cls3)) {
                genericSuperclass = cls.getGenericInterfaces()[i];
                superclass = interfaces[i];
                break;
            }
        }
        if (!cls.isInterface()) {
            while (cls != Object.class) {
                superclass = cls.getSuperclass();
                if (superclass == cls2) {
                    return cls.getGenericSuperclass();
                }
                if (cls2.isAssignableFrom(superclass)) {
                    genericSuperclass = cls.getGenericSuperclass();
                } else {
                    cls = superclass;
                }
            }
        }
        return cls2;
        return A02(superclass, cls2, genericSuperclass);
    }

    /* JADX WARN: Code restructure failed: missing block: B:162:0x0119, code lost:
    
        if (r6 == null) goto L170;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x011b, code lost:
    
        r11.put(r6, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x011e, code lost:
    
        return r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x0127, code lost:
    
        return r10;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0119 A[EDGE_INSN: B:175:0x0119->B:162:0x0119 BREAK  A[LOOP:0: B:96:0x0001->B:181:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:181:? A[LOOP:0: B:96:0x0001->B:181:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v37, types: [java.lang.reflect.Type[]] */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11, types: [java.lang.Object, java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.reflect.WildcardType] */
    /* JADX WARN: Type inference failed for: r10v3, types: [X.RWi] */
    /* JADX WARN: Type inference failed for: r10v4, types: [X.RWi] */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.lang.reflect.ParameterizedType] */
    /* JADX WARN: Type inference failed for: r10v6, types: [X.RWh] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9, types: [X.RWe] */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.util.Map] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Type A03(Class cls, Type type, Type type2, Map map) {
        Type typeA03;
        Type genericComponentType;
        Class cls2;
        TypeVariable typeVariable = null;
        while (true) {
            if (type2 instanceof TypeVariable) {
                TypeVariable typeVariable2 = type2;
                Type type3 = (Type) map.get(typeVariable2);
                Class cls3 = Void.TYPE;
                if (type3 != null) {
                    return type3 == cls3 ? type2 : type3;
                }
                map.put(typeVariable2, cls3);
                if (typeVariable == null) {
                    typeVariable = typeVariable2;
                }
                GenericDeclaration genericDeclaration = typeVariable2.getGenericDeclaration();
                if (!(genericDeclaration instanceof Class) || (cls2 = (Class) genericDeclaration) == null) {
                    type2 = typeVariable2;
                    if (type2 != typeVariable2) {
                        break;
                    }
                } else {
                    Type typeA02 = A02(cls, cls2, type);
                    if (typeA02 instanceof ParameterizedType) {
                        TypeVariable[] typeParameters = cls2.getTypeParameters();
                        int length = typeParameters.length;
                        for (int i = 0; i < length; i++) {
                            if (typeVariable2.equals(typeParameters[i])) {
                                type2 = ((ParameterizedType) typeA02).getActualTypeArguments()[i];
                            }
                        }
                        throw AnonymousClass001.A14();
                    }
                    if (type2 != typeVariable2) {
                    }
                }
            } else if (type2 instanceof Class) {
                Class cls4 = type2;
                if (cls4.isArray()) {
                    type2 = cls4;
                    genericComponentType = cls4.getComponentType();
                } else if (type2 instanceof GenericArrayType) {
                    GenericArrayType genericArrayType = (GenericArrayType) type2;
                    genericComponentType = genericArrayType.getGenericComponentType();
                    type2 = genericArrayType;
                } else {
                    if (type2 instanceof ParameterizedType) {
                        type2 = (ParameterizedType) type2;
                        Type ownerType = type2.getOwnerType();
                        Type typeA032 = A03(cls, type, ownerType, map);
                        boolean z = !AbstractC57752iI.A00(typeA032, ownerType);
                        Type[] actualTypeArguments = type2.getActualTypeArguments();
                        int length2 = actualTypeArguments.length;
                        for (int i2 = 0; i2 < length2; i2++) {
                            Type typeA033 = A03(cls, type, actualTypeArguments[i2], map);
                            if (!AbstractC57752iI.A00(typeA033, actualTypeArguments[i2])) {
                                if (!z) {
                                    actualTypeArguments = (Type[]) actualTypeArguments.clone();
                                    z = true;
                                }
                                actualTypeArguments[i2] = typeA033;
                            }
                        }
                        if (z) {
                            type2 = new C54999RWh(typeA032, type2.getRawType(), actualTypeArguments);
                        }
                    } else if (type2 instanceof WildcardType) {
                        type2 = (WildcardType) type2;
                        Type[] lowerBounds = type2.getLowerBounds();
                        Type[] upperBounds = type2.getUpperBounds();
                        if (lowerBounds.length == 1) {
                            Type typeA034 = A03(cls, type, lowerBounds[0], map);
                            if (typeA034 != lowerBounds[0]) {
                                type2 = new C55000RWi(new Type[]{Object.class}, typeA034 instanceof WildcardType ? ((WildcardType) typeA034).getLowerBounds() : new Type[]{typeA034});
                            }
                        } else if (upperBounds.length == 1 && (typeA03 = A03(cls, type, upperBounds[0], map)) != upperBounds[0]) {
                            type2 = new C55000RWi(typeA03 instanceof WildcardType ? ((WildcardType) typeA03).getUpperBounds() : new Type[]{typeA03}, A00);
                        }
                    }
                }
                Type typeA035 = A03(cls, type, genericComponentType, map);
                if (!AbstractC57752iI.A00(genericComponentType, typeA035)) {
                    type2 = new C54996RWe(typeA035);
                }
            }
        }
    }

    public static Type A04(Type type) {
        if (type instanceof Class) {
            Class cls = (Class) type;
            boolean zIsArray = cls.isArray();
            Type c54996RWe = cls;
            if (zIsArray) {
                c54996RWe = new C54996RWe(A04(cls.getComponentType()));
            }
            return c54996RWe;
        }
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            return new C54999RWh(parameterizedType.getOwnerType(), parameterizedType.getRawType(), parameterizedType.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            return new C54996RWe(((GenericArrayType) type).getGenericComponentType());
        }
        if (!(type instanceof WildcardType)) {
            return type;
        }
        WildcardType wildcardType = (WildcardType) type;
        return new C55000RWi(wildcardType.getUpperBounds(), wildcardType.getLowerBounds());
    }

    public static void A05(Type type) {
        if ((type instanceof Class) && ((Class) type).isPrimitive()) {
            throw AbstractC50863Ofy.A0f();
        }
    }

    public static boolean A06(Type type, Type type2) {
        boolean zEquals;
        Type[] lowerBounds;
        Type[] lowerBounds2;
        if (type == type2) {
            return true;
        }
        if (type instanceof Class) {
            return type.equals(type2);
        }
        if (type instanceof ParameterizedType) {
            if (type2 instanceof ParameterizedType) {
                ParameterizedType parameterizedType = (ParameterizedType) type;
                ParameterizedType parameterizedType2 = (ParameterizedType) type2;
                if (AbstractC57752iI.A00(parameterizedType.getOwnerType(), parameterizedType2.getOwnerType()) && parameterizedType.getRawType().equals(parameterizedType2.getRawType())) {
                    lowerBounds = parameterizedType.getActualTypeArguments();
                    lowerBounds2 = parameterizedType2.getActualTypeArguments();
                    zEquals = Arrays.equals(lowerBounds, lowerBounds2);
                }
            }
        }
        if (type instanceof GenericArrayType) {
            if (type2 instanceof GenericArrayType) {
                return A06(((GenericArrayType) type).getGenericComponentType(), ((GenericArrayType) type2).getGenericComponentType());
            }
        } else if (type instanceof WildcardType) {
            if (type2 instanceof WildcardType) {
                WildcardType wildcardType = (WildcardType) type;
                WildcardType wildcardType2 = (WildcardType) type2;
                if (Arrays.equals(wildcardType.getUpperBounds(), wildcardType2.getUpperBounds())) {
                    lowerBounds = wildcardType.getLowerBounds();
                    lowerBounds2 = wildcardType2.getLowerBounds();
                    zEquals = Arrays.equals(lowerBounds, lowerBounds2);
                }
            }
        } else if ((type instanceof TypeVariable) && (type2 instanceof TypeVariable)) {
            TypeVariable typeVariable = (TypeVariable) type;
            TypeVariable typeVariable2 = (TypeVariable) type2;
            if (typeVariable.getGenericDeclaration() == typeVariable2.getGenericDeclaration()) {
                zEquals = typeVariable.getName().equals(typeVariable2.getName());
            }
        }
        return zEquals;
    }
}
