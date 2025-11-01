package p000X;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.1lL */
/* loaded from: classes2.dex */
public final class C38381lL extends C3K1 implements C4BL {
    public static final C38391lM A0E = new C38391lM(null, Collections.emptyList(), Collections.emptyList());
    public C38391lM A00;
    public C1084657l A01;
    public List A02;
    public final AbstractC38111ku A03;
    public final C4EZ A04;
    public final Class A05;
    public final AbstractC72713Vx A06;
    public final InterfaceC76043eP A07;
    public final C38131kw A08;
    public final C38101kt A09;
    public final Class A0A;
    public final List A0B;
    public final boolean A0C;
    public transient Boolean A0D;

    public C38381lL(Class cls) {
        this.A03 = null;
        this.A05 = cls;
        this.A0B = Collections.emptyList();
        this.A0A = null;
        this.A04 = AbstractC38401lN.A01;
        this.A08 = C38131kw.A00;
        this.A06 = null;
        this.A07 = null;
        this.A09 = null;
        this.A0C = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x019e  */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.AbstractCollection, java.util.AbstractList, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C38391lM A00(C38381lL c38381lL) throws SecurityException {
        C39001mO c39001mO;
        ArrayList arrayList;
        ?? EmptyList;
        int size;
        ?? A0u;
        AbstractC38111ku abstractC38111ku;
        int i;
        C38391lM c38391lM = c38381lL.A00;
        if (c38391lM == null) {
            AbstractC38111ku abstractC38111ku2 = c38381lL.A03;
            if (abstractC38111ku2 == null) {
                c38391lM = A0E;
            } else {
                AbstractC72713Vx abstractC72713Vx = c38381lL.A06;
                C38101kt c38101kt = c38381lL.A09;
                Class cls = c38381lL.A0A;
                C1084757n c1084757n = new C1084757n(abstractC72713Vx, c38381lL, c38381lL.A0C | (cls != null));
                ArrayList arrayListA0q = null;
                if (abstractC38111ku2.A0a()) {
                    c39001mO = null;
                    arrayList = null;
                } else {
                    c39001mO = null;
                    arrayList = null;
                    for (C39001mO c39001mO2 : C38991mN.A0O(abstractC38111ku2._class)) {
                        if (!c39001mO2.A01.isSynthetic()) {
                            int parameterCount = c39001mO2.A00;
                            if (parameterCount < 0) {
                                parameterCount = c39001mO2.A01.getParameterCount();
                                c39001mO2.A00 = parameterCount;
                            }
                            if (parameterCount == 0) {
                                c39001mO = c39001mO2;
                            } else {
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                arrayList.add(c39001mO2);
                            }
                        }
                    }
                    if (arrayList != null) {
                        size = arrayList.size();
                        EmptyList = new ArrayList(size);
                        for (int i2 = 0; i2 < size; i2++) {
                            EmptyList.add(null);
                        }
                    }
                    if (cls != null) {
                        C1084357i[] c1084357iArr = null;
                        for (C39001mO c39001mO3 : C38991mN.A0O(cls)) {
                            int parameterCount2 = c39001mO3.A00;
                            if (parameterCount2 < 0) {
                                parameterCount2 = c39001mO3.A01.getParameterCount();
                                c39001mO3.A00 = parameterCount2;
                            }
                            if (parameterCount2 == 0) {
                                if (c39001mO != null) {
                                    c1084757n.A00 = new C1084857o(C1084757n.A02(c1084757n, c39001mO, c39001mO3), c1084757n.A01, c39001mO.A01, C7BI.A01);
                                    c39001mO = null;
                                }
                            } else if (arrayList != null) {
                                if (c1084357iArr == null) {
                                    c1084357iArr = new C1084357i[size];
                                    for (int i3 = 0; i3 < size; i3++) {
                                        Constructor constructor = ((C39001mO) arrayList.get(i3)).A01;
                                        c1084357iArr[i3] = new C1084357i("", constructor.getParameterCount() > 0 ? constructor.getParameterTypes() : C1084357i.A02);
                                    }
                                }
                                Constructor constructor2 = c39001mO3.A01;
                                C1084357i c1084357i = new C1084357i("", constructor2.getParameterCount() > 0 ? constructor2.getParameterTypes() : C1084357i.A02);
                                int i4 = 0;
                                while (true) {
                                    if (i4 >= size) {
                                        break;
                                    }
                                    if (c1084357i.equals(c1084357iArr[i4])) {
                                        EmptyList.set(i4, C1084757n.A00(c1084757n, (C39001mO) arrayList.get(i4), c39001mO3));
                                        break;
                                    }
                                    i4++;
                                }
                            }
                        }
                    }
                    if (c39001mO != null) {
                        c1084757n.A00 = new C1084857o(C1084757n.A02(c1084757n, c39001mO, null), c1084757n.A01, c39001mO.A01, C7BI.A01);
                    }
                    for (int i5 = 0; i5 < size; i5++) {
                        if (EmptyList.get(i5) == null) {
                            EmptyList.set(i5, C1084757n.A00(c1084757n, (C39001mO) arrayList.get(i5), null));
                        }
                    }
                    for (Method method : C38991mN.A0Q(abstractC38111ku2._class)) {
                        if (Modifier.isStatic(method.getModifiers()) && (!method.isSynthetic())) {
                            arrayListA0q = C18O.A0q(arrayListA0q);
                            arrayListA0q.add(method);
                        }
                    }
                    if (arrayListA0q != null) {
                        A0u = Collections.emptyList();
                    } else {
                        C4BL c4bl = c1084757n.A01;
                        int size2 = arrayListA0q.size();
                        A0u = AnonymousClass001.A0u(size2);
                        for (int i6 = 0; i6 < size2; i6++) {
                            A0u.add(null);
                        }
                        if (cls != null) {
                            C1084357i[] c1084357iArr2 = null;
                            for (Method method2 : cls.getDeclaredMethods()) {
                                if (Modifier.isStatic(method2.getModifiers()) && (!method2.isSynthetic())) {
                                    if (c1084357iArr2 == null) {
                                        c1084357iArr2 = new C1084357i[size2];
                                        for (int i7 = 0; i7 < size2; i7++) {
                                            c1084357iArr2[i7] = new C1084357i((Method) arrayListA0q.get(i7));
                                        }
                                    }
                                    C1084357i c1084357i2 = new C1084357i(method2);
                                    int i8 = 0;
                                    while (true) {
                                        if (i8 >= size2) {
                                            break;
                                        }
                                        if (c1084357i2.equals(c1084357iArr2[i8])) {
                                            A0u.set(i8, C1084757n.A01(c1084757n, c4bl, (Method) arrayListA0q.get(i8), method2));
                                            break;
                                        }
                                        i8++;
                                    }
                                }
                            }
                        }
                        for (int i9 = 0; i9 < size2; i9++) {
                            if (A0u.get(i9) == null) {
                                Method method3 = (Method) arrayListA0q.get(i9);
                                C4BL c57u = c4bl;
                                TypeVariable<?>[] typeParameters = method3.getTypeParameters();
                                int length = typeParameters.length;
                                if (length != 0 && abstractC38111ku2.A0P()._types.length != 0) {
                                    Type genericReturnType = method3.getGenericReturnType();
                                    if (genericReturnType instanceof ParameterizedType) {
                                        ParameterizedType parameterizedType = (ParameterizedType) genericReturnType;
                                        if (AbstractC57752iI.A00(abstractC38111ku2._class, parameterizedType.getRawType())) {
                                            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                                            ArrayList arrayListA0u = AnonymousClass001.A0u(length);
                                            ArrayList arrayListA0u2 = AnonymousClass001.A0u(length);
                                            int i10 = 0;
                                            while (true) {
                                                if (i10 < actualTypeArguments.length) {
                                                    TypeVariable typeVariableA01 = C3MP.A01(actualTypeArguments[i10]);
                                                    if (typeVariableA01 != null) {
                                                        String name = typeVariableA01.getName();
                                                        if (name == null) {
                                                            break;
                                                        }
                                                        C38131kw c38131kwA0P = abstractC38111ku2.A0P();
                                                        if (i10 < 0) {
                                                            break;
                                                        }
                                                        AbstractC38111ku[] abstractC38111kuArr = c38131kwA0P._types;
                                                        if (i10 >= abstractC38111kuArr.length || (abstractC38111ku = abstractC38111kuArr[i10]) == null) {
                                                            break;
                                                        }
                                                        int i11 = 0;
                                                        while (true) {
                                                            TypeVariable<?> typeVariable = typeParameters[i11];
                                                            if (!name.equals(typeVariable.getName())) {
                                                                i11++;
                                                                if (i11 >= length) {
                                                                    break;
                                                                }
                                                            } else {
                                                                Type[] bounds = typeVariable.getBounds();
                                                                int length2 = bounds.length;
                                                                while (true) {
                                                                    if (i < length2) {
                                                                        i = C3MP.A02(abstractC38111ku, c4bl, bounds[i]) ? i + 1 : 0;
                                                                    } else {
                                                                        int iIndexOf = arrayListA0u.indexOf(name);
                                                                        if (iIndexOf != -1) {
                                                                            AbstractC38111ku abstractC38111ku3 = (AbstractC38111ku) arrayListA0u2.get(iIndexOf);
                                                                            if (!abstractC38111ku.equals(abstractC38111ku3)) {
                                                                                boolean zA0d = abstractC38111ku3.A0d(abstractC38111ku._class);
                                                                                boolean zA0d2 = abstractC38111ku.A0d(abstractC38111ku3._class);
                                                                                if (!zA0d && !zA0d2) {
                                                                                    break;
                                                                                }
                                                                                if ((zA0d ^ zA0d2) && zA0d2) {
                                                                                    arrayListA0u2.set(iIndexOf, abstractC38111ku);
                                                                                }
                                                                            } else {
                                                                                continue;
                                                                            }
                                                                        } else {
                                                                            arrayListA0u.add(name);
                                                                            arrayListA0u2.add(abstractC38111ku);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                    i10++;
                                                } else if (!arrayListA0u.isEmpty()) {
                                                    c57u = new C57U((arrayListA0u.isEmpty() || arrayListA0u2.isEmpty()) ? C38131kw.A00 : new C38131kw((AbstractC38111ku[]) arrayListA0u2.toArray(C38131kw.A01), (String[]) arrayListA0u.toArray(C38131kw.A02), null), c38101kt);
                                                }
                                            }
                                        }
                                    }
                                }
                                A0u.set(i9, C1084757n.A01(c1084757n, c57u, method3, null));
                            }
                        }
                    }
                    if (c1084757n.A02) {
                        C1084857o c1084857o = c1084757n.A00;
                        if (c1084857o != null && ((C7BI) c1084757n).A00.A0w(c1084857o)) {
                            c1084757n.A00 = null;
                        }
                        int size3 = EmptyList.size();
                        while (true) {
                            size3--;
                            if (size3 < 0) {
                                break;
                            }
                            if (((C7BI) c1084757n).A00.A0w((AbstractC65042x3) EmptyList.get(size3))) {
                                EmptyList.remove(size3);
                            }
                        }
                        int size4 = A0u.size();
                        while (true) {
                            size4--;
                            if (size4 < 0) {
                                break;
                            }
                            if (((C7BI) c1084757n).A00.A0w((AbstractC65042x3) A0u.get(size4))) {
                                A0u.remove(size4);
                            }
                        }
                    }
                    c38391lM = new C38391lM(c1084757n.A00, EmptyList, A0u);
                }
                EmptyList = Collections.emptyList();
                if (c39001mO != null) {
                    size = 0;
                    if (cls != null) {
                    }
                    if (c39001mO != null) {
                    }
                    while (i5 < size) {
                    }
                }
                while (i < r10) {
                }
                if (arrayListA0q != null) {
                }
                if (c1084757n.A02) {
                }
                c38391lM = new C38391lM(c1084757n.A00, EmptyList, A0u);
            }
            c38381lL.A00 = c38391lM;
        }
        return c38391lM;
    }

    /* JADX WARN: Removed duplicated region for block: B:95:0x00e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C1084657l A01(C38381lL c38381lL) throws NoSuchMethodException, SecurityException {
        Class clsAUU;
        C1084657l c1084657l = c38381lL.A01;
        if (c1084657l == null) {
            AbstractC38111ku abstractC38111ku = c38381lL.A03;
            if (abstractC38111ku != null) {
                AbstractC72713Vx abstractC72713Vx = c38381lL.A06;
                InterfaceC76043eP interfaceC76043eP = c38381lL.A07;
                C38101kt c38101kt = c38381lL.A09;
                List list = c38381lL.A0B;
                Class cls = c38381lL.A0A;
                C1084257h c1084257h = new C1084257h(abstractC72713Vx, interfaceC76043eP, c38381lL.A0C);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                C1084257h.A00(c1084257h, c38381lL, abstractC38111ku._class, cls, linkedHashMap);
                Iterator it = list.iterator();
                while (true) {
                    Class clsAUU2 = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    AbstractC38111ku abstractC38111ku2 = (AbstractC38111ku) it.next();
                    InterfaceC76043eP interfaceC76043eP2 = c1084257h.A00;
                    if (interfaceC76043eP2 != null) {
                        clsAUU2 = interfaceC76043eP2.AUU(abstractC38111ku2._class);
                    }
                    C1084257h.A00(c1084257h, new C57U(abstractC38111ku2.A0P(), c38101kt), abstractC38111ku2._class, clsAUU2, linkedHashMap);
                }
                InterfaceC76043eP interfaceC76043eP3 = c1084257h.A00;
                if (interfaceC76043eP3 != null && (clsAUU = interfaceC76043eP3.AUU(Object.class)) != null) {
                    C1084257h.A01(c1084257h, c38381lL, abstractC38111ku._class, clsAUU, linkedHashMap);
                    if (((C7BI) c1084257h).A00 != null && !linkedHashMap.isEmpty()) {
                        Iterator itA10 = AnonymousClass001.A10(linkedHashMap);
                        while (itA10.hasNext()) {
                            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                            C1084357i c1084357i = (C1084357i) entryA13.getKey();
                            String str = c1084357i.A00;
                            if ("hashCode".equals(str) && c1084357i.A01.length == 0) {
                                try {
                                    Method declaredMethod = Object.class.getDeclaredMethod(str, null);
                                    C1084457j c1084457j = (C1084457j) entryA13.getValue();
                                    c1084457j.A00 = c1084257h.A06(c1084457j.A00, declaredMethod.getDeclaredAnnotations());
                                    c1084457j.A02 = declaredMethod;
                                } catch (Exception unused) {
                                }
                            }
                        }
                    }
                }
                if (linkedHashMap.isEmpty()) {
                    c1084657l = new C1084657l();
                } else {
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap.size());
                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                        C1084457j c1084457j2 = (C1084457j) entry.getValue();
                        Method method = c1084457j2.A02;
                        if (method != null) {
                            linkedHashMap2.put(entry.getKey(), new C1084557k(c1084457j2.A00.A01(), c1084457j2.A01, method, null));
                        }
                    }
                    c1084657l = new C1084657l();
                    c1084657l.A00 = linkedHashMap2;
                }
                c38381lL.A01 = c1084657l;
            }
        }
        return c1084657l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004b  */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.57S] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final List A02(C38381lL c38381lL) {
        ?? EmptyList;
        List list = c38381lL.A02;
        if (list != null) {
            return list;
        }
        AbstractC38111ku abstractC38111ku = c38381lL.A03;
        if (abstractC38111ku != null) {
            final AbstractC72713Vx abstractC72713Vx = c38381lL.A06;
            final InterfaceC76043eP interfaceC76043eP = c38381lL.A07;
            final C38101kt c38101kt = c38381lL.A09;
            final boolean z = c38381lL.A0C;
            Map mapA00 = C57S.A00(abstractC38111ku, new C7BI(abstractC72713Vx, interfaceC76043eP, c38101kt, z) { // from class: X.57S
                public final InterfaceC76043eP A00;
                public final C38101kt A01;
                public final boolean A02;

                {
                    super(abstractC72713Vx);
                    this.A01 = c38101kt;
                    this.A00 = abstractC72713Vx == null ? null : interfaceC76043eP;
                    this.A02 = z;
                }

                public static Map A00(AbstractC38111ku abstractC38111ku2, C57S c57s, C4BL c4bl) {
                    InterfaceC76043eP interfaceC76043eP2;
                    Class clsAUU;
                    C57V c57v;
                    Map mapA002 = null;
                    AbstractC38111ku abstractC38111kuA0E = abstractC38111ku2.A0E();
                    if (abstractC38111kuA0E != null) {
                        Class cls = abstractC38111ku2._class;
                        mapA002 = A00(abstractC38111kuA0E, c57s, new C57U(abstractC38111kuA0E.A0P(), c57s.A01));
                        for (Field field : cls.getDeclaredFields()) {
                            if (field.isEnumConstant() || (!field.isSynthetic() && !Modifier.isStatic(field.getModifiers()))) {
                                if (mapA002 == null) {
                                    mapA002 = new LinkedHashMap();
                                }
                                C57V c57v2 = new C57V(c4bl, field);
                                if (c57s.A02) {
                                    AbstractC38401lN abstractC38401lNA05 = c57v2.A00;
                                    Annotation[] declaredAnnotations = field.getDeclaredAnnotations();
                                    if (0 < declaredAnnotations.length) {
                                        abstractC38401lNA05 = c57s.A05(abstractC38401lNA05, declaredAnnotations);
                                    }
                                    c57v2.A00 = abstractC38401lNA05;
                                }
                                mapA002.put(field.getName(), c57v2);
                            }
                        }
                        if (mapA002 != null && (interfaceC76043eP2 = c57s.A00) != null && (clsAUU = interfaceC76043eP2.AUU(cls)) != null) {
                            C39001mO[] c39001mOArr = C38991mN.A01;
                            ArrayList arrayListA0u = AnonymousClass001.A0u(8);
                            if (clsAUU != cls) {
                                do {
                                    arrayListA0u.add(clsAUU);
                                    clsAUU = clsAUU.getSuperclass();
                                    if (clsAUU == null) {
                                        break;
                                    }
                                } while (clsAUU != cls);
                            }
                            Iterator it = arrayListA0u.iterator();
                            while (it.hasNext()) {
                                for (Field field2 : ((Class) it.next()).getDeclaredFields()) {
                                    if ((field2.isEnumConstant() || (!field2.isSynthetic() && !Modifier.isStatic(field2.getModifiers()))) && (c57v = (C57V) mapA002.get(field2.getName())) != null) {
                                        c57v.A00 = c57s.A05(c57v.A00, field2.getDeclaredAnnotations());
                                    }
                                }
                            }
                        }
                    }
                    return mapA002;
                }
            }, c38381lL);
            if (mapA00 != null) {
                EmptyList = new ArrayList(mapA00.size());
                for (C57V c57v : mapA00.values()) {
                    EmptyList.add(new C57W(c57v.A00.A01(), c57v.A01, c57v.A02));
                }
            } else {
                EmptyList = Collections.emptyList();
            }
        }
        c38381lL.A02 = EmptyList;
        return EmptyList;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A09() {
        boolean z;
        Boolean boolValueOf = this.A0D;
        if (boolValueOf == null) {
            Class cls = this.A05;
            C39001mO[] c39001mOArr = C38991mN.A01;
            if (Modifier.isStatic(cls.getModifiers()) || cls == Object.class || cls.isPrimitive()) {
                z = false;
                boolValueOf = Boolean.valueOf(z);
                this.A0D = boolValueOf;
            } else {
                Class<?> enclosingClass = cls.getEnclosingClass();
                z = true;
                if (enclosingClass == null) {
                }
                boolValueOf = Boolean.valueOf(z);
                this.A0D = boolValueOf;
            }
        }
        return boolValueOf.booleanValue();
    }

    @Override // p000X.C4BL
    public AbstractC38111ku CsO(Type type) {
        return C38101kt.A02(null, this.A08, this.A09, type);
    }

    @Override // p000X.C3K1
    public boolean equals(Object obj) {
        return obj == this || (C38991mN.A0M(getClass(), obj) && ((C38381lL) obj).A05 == this.A05);
    }

    @Override // p000X.C3K1
    public int hashCode() {
        return this.A05.hashCode();
    }

    @Override // p000X.C3K1
    public String toString() {
        return AbstractC10760Rg.A0k("[AnnotedClass ", this.A05.getName(), "]");
    }

    public C38381lL(AbstractC72713Vx abstractC72713Vx, AbstractC38111ku abstractC38111ku, InterfaceC76043eP interfaceC76043eP, C38131kw c38131kw, C38101kt c38101kt, C4EZ c4ez, Class cls, Class cls2, List list, boolean z) {
        this.A03 = abstractC38111ku;
        this.A05 = cls;
        this.A0B = list;
        this.A0A = cls2;
        this.A04 = c4ez;
        this.A08 = c38131kw;
        this.A06 = abstractC72713Vx;
        this.A07 = interfaceC76043eP;
        this.A09 = c38101kt;
        this.A0C = z;
    }
}
