package p000X;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.REx, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54639REx implements InterfaceC55756Ro0 {
    public InterfaceC55584Rkr A00;
    public QPd A01;
    public C54640REy A02;
    public C54637REt A03;
    public List A04;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0142 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0044 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private LinkedHashMap A00(Gson gson, TypeToken typeToken, Class cls, boolean z) throws NoSuchMethodException, SecurityException {
        Method method;
        SerializedName serializedName;
        String strValue;
        ArrayList arrayListSingletonList;
        int size;
        int i;
        boolean z2;
        boolean z3;
        boolean z4;
        TypeAdapter typeAdapterA04;
        TypeToken typeToken2 = typeToken;
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        if (!cls.isInterface()) {
            Class cls2 = cls;
            while (cls2 != Object.class) {
                Field[] declaredFields = cls2.getDeclaredFields();
                if (cls2 != cls && declaredFields.length > 0) {
                    QAI.A00(this.A04);
                }
                for (Field field : declaredFields) {
                    boolean zA01 = A01(field, true);
                    boolean zA012 = A01(field, false);
                    if (zA01 || zA012) {
                        C53511QKw c53511QKw = null;
                        if (!z) {
                            method = null;
                        } else if (Modifier.isStatic(field.getModifiers())) {
                            method = null;
                            zA012 = false;
                        } else {
                            if (!(AbstractC54006Qle.A00 instanceof PRN)) {
                                throw AnonymousClass001.A0q("Records are not supported on this JVM, this method should not be called");
                            }
                            try {
                                method = cls2.getMethod(field.getName(), null);
                                AbstractC54006Qle.A03(method);
                                if (method.getAnnotation(SerializedName.class) != null && field.getAnnotation(SerializedName.class) == null) {
                                    throw new C51981PQq(AbstractC10760Rg.A0k("@SerializedName on ", AbstractC54006Qle.A00(method), AnonymousClass000.A00(22)));
                                }
                                Type typeA03 = AbstractC54059QnM.A03(cls2, typeToken2.type, field.getGenericType(), AnonymousClass001.A0w());
                                serializedName = (SerializedName) field.getAnnotation(SerializedName.class);
                                if (serializedName != null) {
                                    strValue = field.getName();
                                } else {
                                    strValue = serializedName.value();
                                    String[] strArrAlternate = serializedName.alternate();
                                    int length = strArrAlternate.length;
                                    if (length != 0) {
                                        ArrayList arrayListA0u = AnonymousClass001.A0u(length + 1);
                                        arrayListA0u.add(strValue);
                                        Collections.addAll(arrayListA0u, strArrAlternate);
                                        arrayListSingletonList = arrayListA0u;
                                    }
                                    size = arrayListSingletonList.size();
                                    for (i = 0; i < size; i++) {
                                        String strA0i = AbstractC44811L6q.A0i(arrayListSingletonList, i);
                                        if (i != 0) {
                                            zA01 = false;
                                        }
                                        TypeToken typeToken3 = new TypeToken(typeA03);
                                        Class cls3 = typeToken3.rawType;
                                        if (cls3 != null) {
                                            z2 = cls3.isPrimitive();
                                        }
                                        int modifiers = field.getModifiers();
                                        if (Modifier.isStatic(modifiers)) {
                                            z3 = Modifier.isFinal(modifiers);
                                        }
                                        JsonAdapter jsonAdapter = (JsonAdapter) field.getAnnotation(JsonAdapter.class);
                                        if (jsonAdapter != null) {
                                            typeAdapterA04 = C54637REt.A00(gson, jsonAdapter, this.A01, typeToken3);
                                            z4 = true;
                                            if (typeAdapterA04 == null) {
                                                z4 = false;
                                                typeAdapterA04 = gson.A04(typeToken3);
                                            }
                                        }
                                        C53511QKw c53511QKw2 = (C53511QKw) linkedHashMapA10.put(strA0i, new C53511QKw(gson, typeAdapterA04, this, typeToken3, strA0i, field, method, zA01, zA012, z4, z2, z3));
                                        if (c53511QKw == null) {
                                            c53511QKw = c53511QKw2;
                                        }
                                    }
                                    if (c53511QKw != null) {
                                        String name = cls.getName();
                                        String str = c53511QKw.A01;
                                        Field field2 = c53511QKw.A02;
                                        throw AnonymousClass001.A0L(AbstractC10760Rg.A16("Class ", name, " declares multiple JSON fields named '", str, "'; conflict is caused by fields ", AbstractC10760Rg.A0k(field2.getDeclaringClass().getName(), "#", field2.getName()), " and ", AbstractC10760Rg.A0k(field.getDeclaringClass().getName(), "#", field.getName())));
                                    }
                                }
                                arrayListSingletonList = Collections.singletonList(strValue);
                                size = arrayListSingletonList.size();
                                while (i < size) {
                                }
                                if (c53511QKw != null) {
                                }
                            } catch (ReflectiveOperationException e) {
                                throw C18N.A0r("Unexpected ReflectiveOperationException occurred (Gson 2.10.1). To support Java records, reflection is utilized to read out information about records. All these invocations happens after it is established that records exist in the JVM. This exception is unexpected behavior.", e);
                            }
                        }
                        AbstractC54006Qle.A03(field);
                        Type typeA032 = AbstractC54059QnM.A03(cls2, typeToken2.type, field.getGenericType(), AnonymousClass001.A0w());
                        serializedName = (SerializedName) field.getAnnotation(SerializedName.class);
                        if (serializedName != null) {
                        }
                        arrayListSingletonList = Collections.singletonList(strValue);
                        size = arrayListSingletonList.size();
                        while (i < size) {
                        }
                        if (c53511QKw != null) {
                        }
                    }
                }
                typeToken2 = new TypeToken(AbstractC54059QnM.A03(cls2, typeToken2.type, cls2.getGenericSuperclass(), AnonymousClass001.A0w()));
                cls2 = typeToken2.rawType;
            }
        }
        return linkedHashMapA10;
    }

    private boolean A01(Field field, boolean z) {
        C54640REy c54640REy = this.A02;
        if (C54640REy.A00(field.getType())) {
            return false;
        }
        Iterator it = (z ? c54640REy.A01 : c54640REy.A00).iterator();
        if (it.hasNext()) {
            it.next();
            throw AnonymousClass001.A0R("shouldSkipClass");
        }
        if ((136 & field.getModifiers()) != 0 || field.isSynthetic() || C54640REy.A00(field.getType())) {
            return false;
        }
        List list = z ? c54640REy.A01 : c54640REy.A00;
        if (list.isEmpty()) {
            return true;
        }
        Iterator it2 = list.iterator();
        if (!it2.hasNext()) {
            return true;
        }
        it2.next();
        throw AnonymousClass001.A0R("shouldSkipField");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00be  */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.lang.reflect.Method] */
    /* JADX WARN: Type inference failed for: r0v21, types: [java.lang.reflect.Method] */
    /* JADX WARN: Type inference failed for: r0v25, types: [java.lang.reflect.Method] */
    /* JADX WARN: Type inference failed for: r10v0, types: [X.REx] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Class, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Class[]] */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.PQw, X.PRI, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v1, types: [com.google.gson.TypeAdapter] */
    /* JADX WARN: Type inference failed for: r5v2, types: [X.PQw, X.PRJ, java.lang.Object] */
    @Override // p000X.InterfaceC55756Ro0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public TypeAdapter create(Gson gson, TypeToken typeToken) throws NoSuchMethodException, SecurityException {
        ?? pri;
        ?? r3 = typeToken.rawType;
        if (!Object.class.isAssignableFrom(r3)) {
            return null;
        }
        QAI.A00(this.A04);
        PlL plL = AbstractC54006Qle.A00;
        if (plL instanceof PRN) {
            PRN prn = (PRN) plL;
            try {
                if (AnonymousClass001.A1U(prn.A03.invoke(r3, null))) {
                    Map map = PRJ.A03;
                    LinkedHashMap linkedHashMapA00 = A00(gson, typeToken, r3, true);
                    pri = new PRJ();
                    pri.A00 = linkedHashMapA00;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    pri.A01 = AnonymousClass001.A0w();
                    try {
                        Object[] objArr = (Object[]) prn.A01.invoke(r3, null);
                        int length = objArr.length;
                        ?? r4 = new Class[length];
                        for (int i = 0; i < length; i++) {
                            r4[i] = prn.A02.invoke(objArr[i], null);
                        }
                        Constructor declaredConstructor = r3.getDeclaredConstructor(r4);
                        pri.A00 = declaredConstructor;
                        AbstractC54006Qle.A03(declaredConstructor);
                        try {
                            Object[] objArr2 = (Object[]) prn.A01.invoke(r3, null);
                            int length2 = objArr2.length;
                            Object[] objArr3 = new String[length2];
                            for (int i2 = 0; i2 < length2; i2++) {
                                objArr3[i2] = prn.A00.invoke(objArr2[i2], null);
                            }
                            for (int i3 = 0; i3 < length2; i3++) {
                                C18N.A1N(objArr3[i3], pri.A01, i3);
                            }
                            Class<?>[] parameterTypes = pri.A00.getParameterTypes();
                            int length3 = parameterTypes.length;
                            pri.A02 = new Object[length3];
                            for (int i4 = 0; i4 < length3; i4++) {
                                pri.A02[i4] = PRJ.A03.get(parameterTypes[i4]);
                            }
                        } catch (ReflectiveOperationException e) {
                            throw C18N.A0r("Unexpected ReflectiveOperationException occurred (Gson 2.10.1). To support Java records, reflection is utilized to read out information about records. All these invocations happens after it is established that records exist in the JVM. This exception is unexpected behavior.", e);
                        }
                    } catch (ReflectiveOperationException e2) {
                        throw C18N.A0r("Unexpected ReflectiveOperationException occurred (Gson 2.10.1). To support Java records, reflection is utilized to read out information about records. All these invocations happens after it is established that records exist in the JVM. This exception is unexpected behavior.", e2);
                    }
                } else {
                    InterfaceC55757Ro1 interfaceC55757Ro1A01 = this.A01.A01(typeToken);
                    LinkedHashMap linkedHashMapA002 = A00(gson, typeToken, r3, false);
                    pri = new PRI();
                    pri.A00 = linkedHashMapA002;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    pri.A00 = interfaceC55757Ro1A01;
                }
            } catch (ReflectiveOperationException e3) {
                throw C18N.A0r("Unexpected ReflectiveOperationException occurred (Gson 2.10.1). To support Java records, reflection is utilized to read out information about records. All these invocations happens after it is established that records exist in the JVM. This exception is unexpected behavior.", e3);
            }
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return pri;
    }
}
