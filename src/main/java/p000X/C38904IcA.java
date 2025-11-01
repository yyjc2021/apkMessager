package p000X;

import com.facebook.java2js.JSContext;
import com.facebook.java2js.JSExecutionScope;
import com.facebook.java2js.JSValue;
import com.facebook.java2js.LocalJSRef;
import com.facebook.nativetemplates.p080fb.state.NTStateJSVM;
import com.google.common.collect.ImmutableList;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.IcA, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38904IcA extends AbstractC41993JtO {
    public C41855Jqa A00;
    public NTStateJSVM A01;
    public L02 A02;

    public static LocalJSRef A00(JSExecutionScope jSExecutionScope, Object obj) {
        long jDoubleToLongBits;
        if (obj == null) {
            return new LocalJSRef(-4222124650659839L);
        }
        Class<?> cls = obj.getClass();
        if (cls.equals(Boolean.class)) {
            jDoubleToLongBits = AnonymousClass001.A1U(obj) ? -3940649673949183L : -3940649673949184L;
        } else if (cls.equals(Integer.class)) {
            jDoubleToLongBits = (AnonymousClass001.A01(obj) & LocalJSRef.INTEGER_MASK) | (-3659174697238528L);
        } else {
            if (!cls.equals(Double.class) && !cls.equals(Float.class) && !cls.equals(Long.class)) {
                if (cls.equals(String.class)) {
                    return LocalJSRef.makeJavaScriptString(jSExecutionScope, (String) obj);
                }
                if (cls.isArray()) {
                    int length = Array.getLength(obj);
                    AnonymousClass066.A06(C18O.A1S(length), "Array size must be non-negative");
                    LocalJSRef localJSRef = new LocalJSRef(LocalJSRef.createJavaScriptArray(jSExecutionScope.jsContext.mNativeCtx, length));
                    for (int i = 0; i < length; i++) {
                        LocalJSRef.setPropertyAtIndex(jSExecutionScope.jsContext.mNativeCtx, localJSRef.mEncoded, i, A00(jSExecutionScope, Array.get(obj, i)).mEncoded);
                    }
                    return localJSRef;
                }
                if (List.class.isAssignableFrom(cls)) {
                    List list = (List) obj;
                    int size = list.size();
                    AnonymousClass066.A06(C18O.A1S(size), "Array size must be non-negative");
                    LocalJSRef localJSRef2 = new LocalJSRef(LocalJSRef.createJavaScriptArray(jSExecutionScope.jsContext.mNativeCtx, size));
                    Iterator it = list.iterator();
                    int i2 = 0;
                    while (it.hasNext()) {
                        LocalJSRef.setPropertyAtIndex(jSExecutionScope.jsContext.mNativeCtx, localJSRef2.mEncoded, i2, A00(jSExecutionScope, it.next()).mEncoded);
                        i2++;
                    }
                    return localJSRef2;
                }
                if (!Map.class.isAssignableFrom(cls)) {
                    return cls == JSValue.class ? ((JSValue) obj).toLocalRef(jSExecutionScope) : LocalJSRef.wrapJavaObject(jSExecutionScope, obj);
                }
                LocalJSRef localJSRef3 = new LocalJSRef(LocalJSRef.createJavaScriptObject(jSExecutionScope.jsContext.mNativeCtx));
                Iterator itA12 = AnonymousClass001.A12((Map) obj);
                while (itA12.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                    Object key = entryA13.getKey();
                    LocalJSRef localJSRefA00 = A00(jSExecutionScope, entryA13.getValue());
                    if (key instanceof Integer) {
                        LocalJSRef.setPropertyAtIndex(jSExecutionScope.jsContext.mNativeCtx, localJSRef3.mEncoded, AnonymousClass001.A01(key), localJSRefA00.mEncoded);
                    } else {
                        if (!(key instanceof String)) {
                            throw AbstractC10760Rg.A06("Invalid key of type ", key.getClass().toString());
                        }
                        localJSRef3.setPropertyByName(jSExecutionScope, LocalJSRef.makeJavaScriptString(jSExecutionScope, (String) key), localJSRefA00);
                    }
                }
                return localJSRef3;
            }
            double dDoubleValue = ((Number) obj).doubleValue();
            jDoubleToLongBits = Double.isNaN(dDoubleValue) ? 9218868437227405313L : Double.doubleToLongBits(dDoubleValue);
        }
        return new LocalJSRef(jDoubleToLongBits);
    }

    public static ImmutableList A01(L02 l02, int i) {
        Object objBLy = l02.BLy(i);
        if (objBLy instanceof L0O) {
            return ((HT4) ((L0O) objBLy)).A0c(1021740611, C58462jc.class, 1589723014);
        }
        if (objBLy != null) {
            return (ImmutableList) objBLy;
        }
        return null;
    }

    public static void A02(JSContext jSContext, ImmutableList immutableList) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (immutableList != null) {
            C4GG it = immutableList.iterator();
            while (it.hasNext()) {
                String strA0t = AbstractC93734aB.A0V(it).A0t(3401);
                if (strA0t != null && strA0t.length() != 0) {
                    jSContext.evaluateSourceCode(strA0t.getBytes(), "NTStateUtil");
                }
            }
        }
    }
}
