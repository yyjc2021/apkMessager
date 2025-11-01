package p000X;

import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function0;

/* renamed from: X.4LI */
/* loaded from: classes3.dex */
public abstract class C4LI {
    public final ConcurrentHashMap objects = new ConcurrentHashMap();

    public Object getAdaptedObject(int i, Function0 function0) {
        C24750yX.A0G(function0, 1);
        ConcurrentHashMap concurrentHashMap = this.objects;
        Integer numValueOf = Integer.valueOf(i);
        Object objPutIfAbsent = concurrentHashMap.get(numValueOf);
        if (objPutIfAbsent == null) {
            Object adaptedObject = toAdaptedObject(function0.invoke());
            C24750yX.A0F(adaptedObject);
            if (adaptedObject == null) {
                throw new IllegalStateException("Required value was null.");
            }
            C0CW c0cw = new C0CW(adaptedObject);
            objPutIfAbsent = concurrentHashMap.putIfAbsent(numValueOf, c0cw);
            if (objPutIfAbsent == null) {
                objPutIfAbsent = c0cw;
            }
        }
        Object obj = ((C0CW) objPutIfAbsent).A00;
        if (obj != null) {
            return obj;
        }
        throw new NoSuchElementException();
    }

    public Object getNullableAdaptedObject(int i, Function0 function0) {
        C0CW c0cwA00;
        C24750yX.A0G(function0, 1);
        ConcurrentHashMap concurrentHashMap = this.objects;
        Integer numValueOf = Integer.valueOf(i);
        Object objPutIfAbsent = concurrentHashMap.get(numValueOf);
        if (objPutIfAbsent == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(numValueOf, (c0cwA00 = C0CW.A01.A00(toNullableAdaptedObject(function0.invoke()))))) == null) {
            objPutIfAbsent = c0cwA00;
        }
        return ((C0CW) objPutIfAbsent).A00;
    }

    public abstract Object toAdaptedObject(Object obj);

    public abstract Object toNullableAdaptedObject(Object obj);
}
