package p000X;

import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.google.common.base.Optional;
import dalvik.annotation.optimization.NeverInline;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.BaseStream;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;
import java.util.stream.LongStream;
import java.util.stream.Stream;
import redex.C$StoreFenceHelper;

/* renamed from: X.1kt */
/* loaded from: classes2.dex */
public final class C38101kt implements Serializable {
    public static final C38151ky A00;
    public static final C38151ky A01;
    public static final C38151ky A02;
    public static final C38151ky A03;
    public static final C38151ky A04;
    public static final C38151ky A05;
    public static final C38151ky A06;
    public static final Class A0A;
    public static final Class A0B;
    public static final Class A0C;
    public static final Class A0D;
    public static final C38151ky A0E;
    public static final C38151ky A0F;
    public static final long serialVersionUID = 1;
    public final ClassLoader _classLoader;
    public final AbstractC78083jy[] _modifiers;
    public final C38121kv _parser;
    public final C49I _typeCache;
    public static final AbstractC38111ku[] A09 = new AbstractC38111ku[0];
    public static final C38101kt A08 = new C38101kt();
    public static final C38131kw A07 = C38131kw.A00;

    static {
        Class cls = Boolean.TYPE;
        A0A = cls;
        Class cls2 = Double.TYPE;
        A0B = cls2;
        Class cls3 = Integer.TYPE;
        A0C = cls3;
        Class cls4 = Long.TYPE;
        A0D = cls4;
        A0E = new C38151ky(cls);
        A01 = new C38151ky(cls2);
        A03 = new C38151ky(cls3);
        A04 = new C38151ky(cls4);
        A06 = new C38151ky(String.class);
        A05 = new C38151ky(Object.class);
        A00 = new C38151ky(Comparable.class);
        A02 = new C38151ky(Enum.class);
        A0F = new C38151ky(AbstractC38141kx.class);
    }

    public C38101kt(C38121kv c38121kv, C49I c49i, ClassLoader classLoader, AbstractC78083jy[] abstractC78083jyArr) {
        this._typeCache = c49i == null ? new C38031km(16, 200) : c49i;
        this._parser = this != c38121kv._factory ? new C38121kv(this) : c38121kv;
        this._modifiers = abstractC78083jyArr;
        this._classLoader = classLoader;
    }

    public static AbstractC38111ku A00(AbstractC38111ku abstractC38111ku, C38101kt c38101kt) {
        AbstractC78083jy[] abstractC78083jyArr = c38101kt._modifiers;
        if (abstractC78083jyArr != null) {
            int length = abstractC78083jyArr.length;
            for (int i = 0; i < length; i++) {
                if (!abstractC38111ku.A0A() && !abstractC38111ku.A0c()) {
                    Class cls = abstractC38111ku._class;
                    if (cls == C4G6.class || cls == InterfaceC50553OYf.class) {
                        AbstractC38111ku abstractC38111kuA00 = AbstractC38111ku.A00(abstractC38111ku, 0);
                        AbstractC38111ku abstractC38111kuA002 = AbstractC38111ku.A00(abstractC38111ku, 1);
                        C38131kw c38131kw = C4F1.A00;
                        if (!(abstractC38111ku instanceof C4F1)) {
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            AnonymousClass001.A1D(abstractC38111ku, "Cannot upgrade from an instance of ", sbA0k);
                            throw C18O.A0R(sbA0k);
                        }
                        abstractC38111ku = new C63862uu(abstractC38111kuA00, abstractC38111kuA002, (C4F1) abstractC38111ku);
                    } else if (cls == Optional.class) {
                        abstractC38111ku = AnonymousClass372.A02(abstractC38111ku, AbstractC38111ku.A00(abstractC38111ku, 0));
                    }
                }
            }
        }
        return abstractC38111ku;
    }

    public static AbstractC38111ku A01(AbstractC38111ku abstractC38111ku, Class cls) {
        Class cls2 = abstractC38111ku._class;
        if (cls2 == cls) {
            return abstractC38111ku;
        }
        AbstractC38111ku abstractC38111kuA0K = abstractC38111ku.A0K(cls);
        if (abstractC38111kuA0K != null) {
            return abstractC38111kuA0K;
        }
        boolean zIsAssignableFrom = cls.isAssignableFrom(cls2);
        Object[] objArr = {cls.getName(), abstractC38111ku};
        if (zIsAssignableFrom) {
            throw C18O.A0T("Internal error: class %s not included as super-type for %s", objArr);
        }
        throw C18O.A0T("Class %s not a super-type of %s", objArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:167:0x00d8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static AbstractC38111ku A02(C39251nB c39251nB, C38131kw c38131kw, C38101kt c38101kt, Type type) {
        AbstractC38111ku abstractC38111kuA02;
        int i;
        String[] strArr;
        Type[] bounds;
        AbstractC38111ku abstractC38111ku;
        C38131kw c38131kwA02;
        int length;
        if (type instanceof Class) {
            abstractC38111kuA02 = c38101kt.A08(c39251nB, A07, (Class) type);
        } else if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            Class cls = (Class) parameterizedType.getRawType();
            if (cls == Enum.class) {
                abstractC38111kuA02 = A02;
            } else if (cls == Comparable.class) {
                abstractC38111kuA02 = A00;
            } else {
                Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                int i2 = 0;
                if (actualTypeArguments == null || (length = actualTypeArguments.length) == 0) {
                    c38131kwA02 = A07;
                } else {
                    AbstractC38111ku[] abstractC38111kuArr = new AbstractC38111ku[length];
                    do {
                        abstractC38111kuArr[i2] = A02(c39251nB, c38131kw, c38101kt, actualTypeArguments[i2]);
                        i2++;
                    } while (i2 < length);
                    c38131kwA02 = C38131kw.A02(cls, abstractC38111kuArr);
                }
                abstractC38111kuA02 = c38101kt.A08(c39251nB, c38131kwA02, cls);
            }
        } else {
            if (type instanceof AbstractC38111ku) {
                return (AbstractC38111ku) type;
            }
            if (type instanceof GenericArrayType) {
                AbstractC38111ku abstractC38111kuA022 = A02(c39251nB, c38131kw, c38101kt, ((GenericArrayType) type).getGenericComponentType());
                C38131kw c38131kw2 = C4F1.A00;
                abstractC38111kuA02 = new AnonymousClass373(abstractC38111kuA022, c38131kw, Array.newInstance((Class<?>) abstractC38111kuA022._class, 0), null, null, false);
            } else if (type instanceof TypeVariable) {
                TypeVariable typeVariable = (TypeVariable) type;
                String name = typeVariable.getName();
                if (c38131kw == null) {
                    throw C18O.A0S("Null `bindings` passed (type variable \"", name, "\")");
                }
                String[] strArr2 = c38131kw._names;
                int length2 = strArr2.length;
                int i3 = 0;
                while (true) {
                    if (i3 >= length2) {
                        break;
                    }
                    if (name.equals(strArr2[i3])) {
                        abstractC38111kuA02 = c38131kw._types[i3];
                        if ((abstractC38111kuA02 instanceof C83683uZ) && (abstractC38111ku = ((C83683uZ) abstractC38111kuA02)._referencedType) != null) {
                            abstractC38111kuA02 = abstractC38111ku;
                        }
                        if (abstractC38111kuA02 == null) {
                            break;
                        }
                    } else {
                        i3++;
                    }
                }
                String[] strArr3 = c38131kw._unboundVariables;
                if (strArr3 != null) {
                    int length3 = strArr3.length;
                    i = length3;
                    do {
                        length3--;
                        if (length3 < 0) {
                            if (i != 0) {
                                strArr = (String[]) Arrays.copyOf(strArr3, i + 1);
                            }
                            strArr[i] = name;
                            C38131kw c38131kw3 = new C38131kw(c38131kw._types, c38131kw._names, strArr);
                            synchronized (typeVariable) {
                                bounds = typeVariable.getBounds();
                            }
                            abstractC38111kuA02 = A02(c39251nB, c38131kw3, c38101kt, bounds[0]);
                        }
                    } while (!name.equals(strArr3[length3]));
                    abstractC38111kuA02 = A05;
                } else {
                    i = 0;
                }
                strArr = new String[1];
                strArr[i] = name;
                C38131kw c38131kw32 = new C38131kw(c38131kw._types, c38131kw._names, strArr);
                synchronized (typeVariable) {
                }
            } else {
                if (!(type instanceof WildcardType)) {
                    throw AbstractC10760Rg.A04("Unrecognized Type: ", type == null ? "[null]" : type.toString());
                }
                abstractC38111kuA02 = A02(c39251nB, c38131kw, c38101kt, ((WildcardType) type).getUpperBounds()[0]);
            }
        }
        return A00(abstractC38111kuA02, c38101kt);
    }

    public static C38151ky A03(Class cls) {
        if (!cls.isPrimitive()) {
            if (cls == String.class) {
                return A06;
            }
            if (cls == Object.class) {
                return A05;
            }
            if (cls == AbstractC38141kx.class) {
                return A0F;
            }
            return null;
        }
        if (cls == A0A) {
            return A0E;
        }
        if (cls == A0C) {
            return A03;
        }
        if (cls == A0D) {
            return A04;
        }
        if (cls == A0B) {
            return A01;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:94:0x00ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private C38131kw A04(AbstractC38111ku abstractC38111ku, Class cls, int i, boolean z) {
        Class<?> cls2;
        Class cls3;
        AnonymousClass370[] anonymousClass370Arr = new AnonymousClass370[i];
        for (int i2 = 0; i2 < i; i2++) {
            C38131kw c38131kw = C4F1.A00;
            AnonymousClass370 anonymousClass370 = new AnonymousClass370(A05, C38131kw.A00, Object.class, null, null, null, 1, false);
            anonymousClass370._ordinal = i2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            anonymousClass370Arr[i2] = anonymousClass370;
        }
        AbstractC38111ku abstractC38111kuA0K = A08(null, C38131kw.A02(cls, anonymousClass370Arr), cls).A0K(abstractC38111ku._class);
        if (abstractC38111kuA0K == null) {
            throw C18O.A0T("Internal error: unable to locate supertype (%s) from resolved subtype %s", new Object[]{abstractC38111ku._class.getName(), cls.getName()});
        }
        List listA03 = abstractC38111ku.A0P().A03();
        List listA032 = abstractC38111kuA0K.A0P().A03();
        int size = listA032.size();
        int size2 = listA03.size();
        int i3 = 0;
        while (i3 < size2) {
            AbstractC38111ku abstractC38111ku2 = (AbstractC38111ku) listA03.get(i3);
            AbstractC38111ku abstractC38111ku3 = i3 < size ? (AbstractC38111ku) listA032.get(i3) : A05;
            if (!A05(abstractC38111ku2, abstractC38111ku3) && abstractC38111ku2._class != Object.class && ((i3 != 0 || !abstractC38111ku.A0Z() || abstractC38111ku3._class != Object.class) && (!abstractC38111ku2._class.isInterface() || ((cls3 = abstractC38111ku2._class) != (cls2 = abstractC38111ku3._class) && !cls3.isAssignableFrom(cls2))))) {
                String str = String.format("Type parameter #%d/%d differs; can not specialize %s with %s", Integer.valueOf(i3 + 1), Integer.valueOf(size2), ((C4F1) abstractC38111ku2).A0e(), ((C4F1) abstractC38111ku3).A0e());
                if (str != null && !z) {
                    throw AnonymousClass001.A0L(AbstractC10760Rg.A13("Failed to specialize base type ", ((C4F1) abstractC38111ku).A0e(), " as ", cls.getName(), ", problem: ", str));
                }
                AbstractC38111ku[] abstractC38111kuArr = new AbstractC38111ku[i];
                for (int i4 = 0; i4 < i; i4++) {
                    AbstractC38111ku abstractC38111ku4 = anonymousClass370Arr[i4]._actualType;
                    if (abstractC38111ku4 == null) {
                        abstractC38111ku4 = A05;
                    }
                    abstractC38111kuArr[i4] = abstractC38111ku4;
                }
                return C38131kw.A02(cls, abstractC38111kuArr);
            }
            i3++;
        }
        AbstractC38111ku[] abstractC38111kuArr2 = new AbstractC38111ku[i];
        while (i4 < i) {
        }
        return C38131kw.A02(cls, abstractC38111kuArr2);
    }

    private boolean A05(AbstractC38111ku abstractC38111ku, AbstractC38111ku abstractC38111ku2) {
        if (!(abstractC38111ku2 instanceof AnonymousClass370)) {
            if (abstractC38111ku._class == abstractC38111ku2._class) {
                List listA03 = abstractC38111ku.A0P().A03();
                List listA032 = abstractC38111ku2.A0P().A03();
                int size = listA03.size();
                for (int i = 0; i < size; i++) {
                    if (A05((AbstractC38111ku) listA03.get(i), (AbstractC38111ku) listA032.get(i))) {
                    }
                }
            }
            return false;
        }
        ((AnonymousClass370) abstractC38111ku2)._actualType = abstractC38111ku;
        return true;
    }

    @NeverInline
    public static AbstractC38111ku[] A06(AbstractC38111ku abstractC38111ku, Class cls) {
        AbstractC38111ku abstractC38111kuA0K = abstractC38111ku.A0K(cls);
        return abstractC38111kuA0K == null ? A09 : abstractC38111kuA0K.A0P()._types;
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AbstractC38111ku A07(AbstractC38111ku abstractC38111ku, Class cls, boolean z) {
        C38131kw c38131kwA04;
        int length;
        Class cls2 = abstractC38111ku._class;
        if (cls2 == cls) {
            return abstractC38111ku;
        }
        if (cls2 == Object.class) {
            c38131kwA04 = A07;
        } else {
            if (!cls2.isAssignableFrom(cls)) {
                throw C18O.A0T("Class %s not subtype of %s", new Object[]{C38991mN.A06(cls), C38991mN.A04(abstractC38111ku)});
            }
            if (abstractC38111ku.A0c()) {
                if (abstractC38111ku.A0Z()) {
                    if (cls == HashMap.class || cls == LinkedHashMap.class || cls == EnumMap.class || cls == TreeMap.class) {
                        c38131kwA04 = C38131kw.A00(abstractC38111ku.A0C(), abstractC38111ku.A0B(), cls);
                    }
                } else if (abstractC38111ku.A0X()) {
                    if (cls == ArrayList.class || cls == LinkedList.class || cls == HashSet.class || cls == TreeSet.class) {
                        c38131kwA04 = C38131kw.A01(abstractC38111ku.A0B(), cls);
                    } else {
                        if (cls2 == EnumSet.class) {
                            return abstractC38111ku;
                        }
                        if (abstractC38111ku.A0P()._types.length == 0) {
                            c38131kwA04 = A07;
                        }
                    }
                }
            } else if (abstractC38111ku.A0P()._types.length == 0 && (length = cls.getTypeParameters().length) != 0) {
                c38131kwA04 = A04(abstractC38111ku, cls, length, z);
            }
        }
        return A08(null, c38131kwA04, cls).A0H(abstractC38111ku);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC38111ku A08(C39251nB c39251nB, C38131kw c38131kw, final Class cls) {
        Object obj;
        C39251nB c39251nB2;
        AbstractC38111ku[] abstractC38111kuArr;
        int length;
        AbstractC38111ku abstractC38111ku;
        AbstractC38111ku anonymousClass371;
        AbstractC38111ku abstractC38111ku2;
        AbstractC38111ku abstractC38111ku3;
        AbstractC38111ku abstractC38111ku4;
        AbstractC38111ku abstractC38111ku5;
        int length2;
        final AbstractC38111ku[] abstractC38111kuArr2;
        int length3;
        C39251nB c39251nB3 = c39251nB;
        AbstractC38111ku abstractC38111kuA03 = A03(cls);
        if (abstractC38111kuA03 == null) {
            if (c38131kw != null && (length3 = (abstractC38111kuArr2 = c38131kw._types).length) != 0) {
                int i = 0;
                while (true) {
                    if (abstractC38111kuArr2[i] instanceof AbstractC83663uX) {
                        obj = null;
                        break;
                    }
                    i++;
                    if (i >= length3) {
                        final int i2 = c38131kw._hashCode;
                        obj = new Object(cls, abstractC38111kuArr2, i2) { // from class: X.3uY
                            public final int A00;
                            public final Class A01;
                            public final AbstractC38111ku[] A02;

                            {
                                this.A01 = cls;
                                this.A02 = abstractC38111kuArr2;
                                this.A00 = (cls.hashCode() * 31) + i2;
                            }

                            public boolean equals(Object obj2) {
                                if (obj2 != this) {
                                    if (obj2 != null && obj2.getClass() == getClass()) {
                                        C83673uY c83673uY = (C83673uY) obj2;
                                        if (this.A00 == c83673uY.A00 && this.A01 == c83673uY.A01) {
                                            AbstractC38111ku[] abstractC38111kuArr3 = c83673uY.A02;
                                            AbstractC38111ku[] abstractC38111kuArr4 = this.A02;
                                            int length4 = abstractC38111kuArr4.length;
                                            if (length4 == abstractC38111kuArr3.length) {
                                                for (int i3 = 0; i3 < length4; i3++) {
                                                    if (AbstractC57752iI.A00(abstractC38111kuArr4[i3], abstractC38111kuArr3[i3])) {
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    return false;
                                }
                                return true;
                            }

                            public int hashCode() {
                                return this.A00;
                            }

                            public String toString() {
                                return AbstractC10760Rg.A0Z(this.A01.getName(), "<>");
                            }
                        };
                        break;
                    }
                }
            } else {
                obj = cls;
            }
            if (obj == null || (abstractC38111kuA03 = (AbstractC38111ku) ((C38031km) this._typeCache).A00.get(obj)) == null) {
                if (c39251nB != null) {
                    if (c39251nB3.A02 != cls) {
                        for (C39251nB c39251nB4 = c39251nB3.A01; c39251nB4 != null; c39251nB4 = c39251nB4.A01) {
                            if (c39251nB4.A02 == cls) {
                                c39251nB3 = c39251nB4;
                            }
                        }
                        c39251nB2 = new C39251nB(c39251nB3, cls);
                    }
                    C38131kw c38131kw2 = C4F1.A00;
                    C83683uZ c83683uZ = new C83683uZ(null, A07, cls, null, null, null, 0, false);
                    ArrayList arrayListA0t = c39251nB3.A00;
                    if (arrayListA0t == null) {
                        arrayListA0t = AnonymousClass001.A0t();
                        c39251nB3.A00 = arrayListA0t;
                    }
                    arrayListA0t.add(c83683uZ);
                    return c83683uZ;
                }
                c39251nB2 = new C39251nB(null, cls);
                if (cls.isArray()) {
                    AbstractC38111ku abstractC38111kuA02 = A02(c39251nB2, c38131kw, this, cls.getComponentType());
                    C38131kw c38131kw3 = C4F1.A00;
                    anonymousClass371 = new AnonymousClass373(abstractC38111kuA02, c38131kw, Array.newInstance((Class<?>) abstractC38111kuA02._class, 0), null, null, false);
                } else {
                    boolean zIsInterface = cls.isInterface();
                    C39001mO[] c39001mOArr = C38991mN.A01;
                    if (zIsInterface) {
                        Type[] genericInterfaces = cls.getGenericInterfaces();
                        if (genericInterfaces == null || (length2 = genericInterfaces.length) == 0) {
                            abstractC38111kuArr = A09;
                        } else {
                            abstractC38111kuArr = new AbstractC38111ku[length2];
                            int i3 = 0;
                            do {
                                abstractC38111kuArr[i3] = A02(c39251nB2, c38131kw, this, genericInterfaces[i3]);
                                i3++;
                            } while (i3 < length2);
                        }
                    } else {
                        Type genericSuperclass = cls.getGenericSuperclass();
                        abstractC38111kuA02 = genericSuperclass != null ? A02(c39251nB2, c38131kw, this, genericSuperclass) : null;
                        Type[] genericInterfaces2 = cls.getGenericInterfaces();
                        if (genericInterfaces2 == null || (length = genericInterfaces2.length) == 0) {
                            abstractC38111kuArr = A09;
                        } else {
                            abstractC38111kuArr = new AbstractC38111ku[length];
                            int i4 = 0;
                            do {
                                abstractC38111kuArr[i4] = A02(c39251nB2, c38131kw, this, genericInterfaces2[i4]);
                                i4++;
                            } while (i4 < length);
                        }
                    }
                    if (cls == Properties.class) {
                        C38151ky c38151ky = A06;
                        anonymousClass371 = new C83603uR(abstractC38111kuA02, c38151ky, c38151ky, c38131kw, cls, null, null, abstractC38111kuArr, false);
                    } else if (abstractC38111kuA02 == null || (anonymousClass371 = abstractC38111kuA02.A0J(abstractC38111kuA02, c38131kw, cls, abstractC38111kuArr)) == null) {
                        C38131kw c38131kw4 = c38131kw;
                        if (c38131kw == null) {
                            c38131kw4 = A07;
                        }
                        if (cls == Map.class) {
                            List listA03 = c38131kw4.A03();
                            int size = listA03.size();
                            if (size == 0) {
                                abstractC38111ku4 = A05;
                                abstractC38111ku5 = abstractC38111ku4;
                            } else {
                                if (size != 2) {
                                    throw C18O.A0T("Strange Map type %s with %d type parameter%s (%s), can not resolve", new Object[]{C38991mN.A06(cls), Integer.valueOf(size), size == 1 ? "" : MDp.__redex_internal_original_name, c38131kw4});
                                }
                                abstractC38111ku4 = (AbstractC38111ku) listA03.get(0);
                                abstractC38111ku5 = (AbstractC38111ku) listA03.get(1);
                            }
                            anonymousClass371 = new C83603uR(abstractC38111kuA02, abstractC38111ku4, abstractC38111ku5, c38131kw4, cls, null, null, abstractC38111kuArr, false);
                        } else if (cls == Collection.class) {
                            List listA032 = c38131kw4.A03();
                            if (listA032.isEmpty()) {
                                abstractC38111ku3 = A05;
                            } else {
                                if (listA032.size() != 1) {
                                    throw C18O.A0S("Strange Collection type ", cls.getName(), ": cannot determine type parameters");
                                }
                                abstractC38111ku3 = (AbstractC38111ku) listA032.get(0);
                            }
                            anonymousClass371 = new C83823us(abstractC38111kuA02, abstractC38111ku3, c38131kw4, cls, null, null, abstractC38111kuArr, false);
                        } else if (cls == AtomicReference.class) {
                            List listA033 = c38131kw4.A03();
                            if (listA033.isEmpty()) {
                                abstractC38111ku2 = A05;
                            } else {
                                if (listA033.size() != 1) {
                                    throw C18O.A0S("Strange Reference type ", cls.getName(), ": cannot determine type parameters");
                                }
                                abstractC38111ku2 = (AbstractC38111ku) C18N.A0p(listA033);
                            }
                            anonymousClass371 = new AnonymousClass372(abstractC38111kuA02, abstractC38111ku2, null, c38131kw4, cls, null, null, abstractC38111kuArr, false);
                        } else {
                            if (cls != Iterator.class && cls != Stream.class) {
                                if (BaseStream.class.isAssignableFrom(cls)) {
                                    if (DoubleStream.class.isAssignableFrom(cls)) {
                                        abstractC38111ku = A01;
                                    } else if (IntStream.class.isAssignableFrom(cls)) {
                                        abstractC38111ku = A03;
                                    } else if (LongStream.class.isAssignableFrom(cls)) {
                                        abstractC38111ku = A04;
                                    }
                                }
                                int length4 = abstractC38111kuArr.length;
                                int i5 = 0;
                                while (true) {
                                    if (i5 >= length4) {
                                        anonymousClass371 = new C38151ky(abstractC38111kuA02, c38131kw, cls, null, null, abstractC38111kuArr, false);
                                        break;
                                    }
                                    anonymousClass371 = abstractC38111kuArr[i5].A0J(abstractC38111kuA02, c38131kw, cls, abstractC38111kuArr);
                                    if (anonymousClass371 != null) {
                                        break;
                                    }
                                    i5++;
                                }
                            } else {
                                List listA034 = c38131kw4.A03();
                                if (listA034.isEmpty()) {
                                    abstractC38111ku = A05;
                                } else {
                                    if (listA034.size() != 1) {
                                        throw C18O.A0S("Strange Iteration type ", cls.getName(), ": cannot determine type parameters");
                                    }
                                    abstractC38111ku = (AbstractC38111ku) C18N.A0p(listA034);
                                }
                            }
                            anonymousClass371 = new AnonymousClass371(abstractC38111kuA02, abstractC38111ku, c38131kw4, cls, null, null, abstractC38111kuArr, false);
                        }
                    }
                }
                ArrayList arrayList = c39251nB2.A00;
                if (arrayList != null) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        C83683uZ c83683uZ2 = (C83683uZ) it.next();
                        AbstractC38111ku abstractC38111ku6 = c83683uZ2._referencedType;
                        if (abstractC38111ku6 != null) {
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            sbA0k.append("Trying to re-set self reference; old value = ");
                            sbA0k.append(abstractC38111ku6);
                            throw C18P.A0d(anonymousClass371, ", new = ", sbA0k);
                        }
                        c83683uZ2._referencedType = anonymousClass371;
                    }
                }
                if (obj == null || anonymousClass371.A0U()) {
                    return anonymousClass371;
                }
                ((C38031km) this._typeCache).A00.putIfAbsent(obj, anonymousClass371);
                return anonymousClass371;
            }
        }
        return abstractC38111kuA03;
    }

    public AbstractC38111ku A09(String str) {
        C38121kv c38121kv = this._parser;
        int length = str.length();
        if (length > 64000) {
            throw C18O.A0T("Failed to parse type %s: too long (%d characters), maximum length allowed: %d", C18O.A1a(C38121kv.A02(str), Integer.valueOf(length), 64000));
        }
        String strTrim = str.trim();
        C74743bh c74743bh = new C74743bh(strTrim, "<,>", true);
        c74743bh.A01 = strTrim;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC38111ku abstractC38111kuA00 = C38121kv.A00(c74743bh, c38121kv, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
        if (c74743bh.hasMoreTokens()) {
            throw C38121kv.A01(c74743bh, "Unexpected tokens after complete type");
        }
        return abstractC38111kuA00;
    }

    public AbstractC38111ku A0A(Type type) {
        return A02(null, A07, this, type);
    }

    public C83823us A0B(AbstractC38111ku abstractC38111ku, Class cls) {
        C38131kw c38131kw;
        int length;
        C38131kw c38131kw2 = C38131kw.A00;
        TypeVariable[] typeParameters = cls.getTypeParameters();
        if (typeParameters == null || (length = typeParameters.length) == 0) {
            c38131kw = C38131kw.A00;
        } else {
            if (length != 1) {
                throw AnonymousClass001.A0L(AbstractC10760Rg.A0H(length, "Cannot create TypeBindings for class ", cls.getName(), " with 1 type parameter: class expects "));
            }
            c38131kw = new C38131kw(new AbstractC38111ku[]{abstractC38111ku}, new String[]{typeParameters[0].getName()}, null);
        }
        C83823us c83823us = (C83823us) A08(null, c38131kw, cls);
        if (c38131kw._types.length == 0 && abstractC38111ku != null) {
            AbstractC38111ku abstractC38111kuA0B = c83823us.A0K(Collection.class).A0B();
            if (!abstractC38111kuA0B.equals(abstractC38111ku)) {
                throw C18O.A0T("Non-generic Collection class %s did not resolve to something with element type %s but %s ", new Object[]{C38991mN.A06(cls), abstractC38111ku, abstractC38111kuA0B});
            }
        }
        return c83823us;
    }

    public C83603uR A0C(AbstractC38111ku abstractC38111ku, AbstractC38111ku abstractC38111ku2, Class cls) {
        C38131kw c38131kw;
        int length;
        AbstractC38111ku[] abstractC38111kuArr = {abstractC38111ku, abstractC38111ku2};
        C38131kw c38131kw2 = C38131kw.A00;
        TypeVariable[] typeParameters = cls.getTypeParameters();
        if (typeParameters == null || (length = typeParameters.length) == 0) {
            c38131kw = C38131kw.A00;
        } else {
            String[] strArr = new String[length];
            int i = 0;
            do {
                strArr[i] = typeParameters[i].getName();
                i++;
            } while (i < length);
            if (length != 2) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                C18P.A1G(cls, "Cannot create TypeBindings for class ", sbA0k);
                sbA0k.append(" with ");
                sbA0k.append(2);
                sbA0k.append(" type parameter");
                sbA0k.append(MDp.__redex_internal_original_name);
                sbA0k.append(": class expects ");
                sbA0k.append(length);
                throw C18O.A0R(sbA0k);
            }
            c38131kw = new C38131kw(abstractC38111kuArr, strArr, null);
        }
        C83603uR c83603uR = (C83603uR) A08(null, c38131kw, cls);
        if (c38131kw._types.length == 0) {
            AbstractC38111ku abstractC38111kuA0K = c83603uR.A0K(Map.class);
            AbstractC38111ku abstractC38111kuA0C = abstractC38111kuA0K.A0C();
            if (!abstractC38111kuA0C.equals(abstractC38111ku)) {
                throw C18O.A0T("Non-generic Map class %s did not resolve to something with key type %s but %s ", new Object[]{C38991mN.A06(cls), abstractC38111ku, abstractC38111kuA0C});
            }
            AbstractC38111ku abstractC38111kuA0B = abstractC38111kuA0K.A0B();
            if (!abstractC38111kuA0B.equals(abstractC38111ku2)) {
                throw C18O.A0T("Non-generic Map class %s did not resolve to something with value type %s but %s ", new Object[]{C38991mN.A06(cls), abstractC38111ku2, abstractC38111kuA0B});
            }
        }
        return c83603uR;
    }

    public C83603uR A0D(Class cls, Class cls2, Class cls3) {
        AbstractC38111ku abstractC38111kuA08;
        AbstractC38111ku abstractC38111kuA082;
        if (cls == Properties.class) {
            abstractC38111kuA08 = A06;
            abstractC38111kuA082 = abstractC38111kuA08;
        } else {
            C38131kw c38131kw = A07;
            abstractC38111kuA08 = A08(null, c38131kw, cls2);
            abstractC38111kuA082 = A08(null, c38131kw, cls3);
        }
        return A0C(abstractC38111kuA08, abstractC38111kuA082, cls);
    }

    @Deprecated
    public C38151ky A0E(Class cls) {
        C38151ky c38151kyA03;
        C38131kw c38131kw = A07;
        return (c38131kw._types.length != 0 || (c38151kyA03 = A03(cls)) == null) ? new C38151ky(null, c38131kw, cls, null, null, null, false) : c38151kyA03;
    }

    public Class A0F(String str) throws ClassNotFoundException {
        if (str.indexOf(46) < 0) {
            Class cls = "int".equals(str) ? Integer.TYPE : "long".equals(str) ? Long.TYPE : "float".equals(str) ? Float.TYPE : "double".equals(str) ? Double.TYPE : "boolean".equals(str) ? Boolean.TYPE : "byte".equals(str) ? Byte.TYPE : "char".equals(str) ? Character.TYPE : "short".equals(str) ? Short.TYPE : "void".equals(str) ? Void.TYPE : null;
            if (cls != null) {
                return cls;
            }
        }
        ClassLoader contextClassLoader = this._classLoader;
        if (contextClassLoader == null) {
            contextClassLoader = Thread.currentThread().getContextClassLoader();
        }
        if (contextClassLoader != null) {
            try {
                return Class.forName(str, true, contextClassLoader);
            } catch (Exception e) {
                e = e;
                C39001mO[] c39001mOArr = C38991mN.A01;
                while (e.getCause() != null) {
                    e = e.getCause();
                }
            }
        } else {
            e = null;
        }
        try {
            return Class.forName(str);
        } catch (Exception e2) {
            e = e2;
            if (e == null) {
                C39001mO[] c39001mOArr2 = C38991mN.A01;
                while (e.getCause() != null) {
                    e = e.getCause();
                }
                e = e;
            }
            C38991mN.A0H(e);
            throw new ClassNotFoundException(e.getMessage(), e);
        }
    }

    public C38101kt() {
        this._typeCache = new C38031km(16, 200);
        this._parser = new C38121kv(this);
        this._modifiers = null;
        this._classLoader = null;
    }
}
