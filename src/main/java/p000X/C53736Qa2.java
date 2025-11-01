package p000X;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* renamed from: X.Qa2, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53736Qa2 {
    public static C53736Qa2 A01 = new C53736Qa2();
    public final AtomicReference A00 = AbstractC50863Ofy.A19(new QI0(AnonymousClass001.A0w(), AnonymousClass001.A0w()));

    public Object A00(PlJ key, Class primitiveClass) {
        QI0 qi0 = (QI0) this.A00.get();
        Class<?> cls = key.getClass();
        C52853PuY c52853PuY = new C52853PuY();
        c52853PuY.A00 = cls;
        c52853PuY.A01 = primitiveClass;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Map map = qi0.A00;
        if (map.containsKey(c52853PuY)) {
            return ((QJ8) map.get(c52853PuY)).A02.AHr(key);
        }
        throw AbstractC50865Og0.A13(c52853PuY, "No PrimitiveConstructor for ", AnonymousClass001.A0k());
    }

    public synchronized void A01(InterfaceC55884Rrf wrapper) {
        AtomicReference atomicReference = this.A00;
        QI0 qi0 = (QI0) atomicReference.get();
        HashMap mapA12 = AbstractC50863Ofy.A12(qi0.A00);
        HashMap mapA122 = AbstractC50863Ofy.A12(qi0.A01);
        Class clsB7W = wrapper.B7W();
        if (mapA122.containsKey(clsB7W)) {
            Object obj = mapA122.get(clsB7W);
            if (!obj.equals(wrapper) || !wrapper.equals(obj)) {
                throw AbstractC50865Og0.A14(clsB7W, "Attempt to register non-equal PrimitiveWrapper object or input class object for already existing object of type", AnonymousClass001.A0k());
            }
        } else {
            mapA122.put(clsB7W, wrapper);
        }
        atomicReference.set(new QI0(mapA12, mapA122));
    }

    public synchronized void A02(QJ8 constructor) {
        AtomicReference atomicReference = this.A00;
        QI0 qi0 = (QI0) atomicReference.get();
        HashMap mapA12 = AbstractC50863Ofy.A12(qi0.A00);
        HashMap mapA122 = AbstractC50863Ofy.A12(qi0.A01);
        Class cls = constructor.A00;
        Class cls2 = constructor.A01;
        C52853PuY c52853PuY = new C52853PuY();
        c52853PuY.A00 = cls;
        c52853PuY.A01 = cls2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (mapA12.containsKey(c52853PuY)) {
            Object obj = mapA12.get(c52853PuY);
            if (!obj.equals(constructor) || !constructor.equals(obj)) {
                throw AbstractC50865Og0.A14(c52853PuY, "Attempt to register non-equal PrimitiveConstructor object for already existing object of type: ", AnonymousClass001.A0k());
            }
        } else {
            mapA12.put(c52853PuY, constructor);
        }
        atomicReference.set(new QI0(mapA12, mapA122));
    }
}
