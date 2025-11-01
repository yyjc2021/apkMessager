package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Cvq */
/* loaded from: classes6.dex */
public final class C27481Cvq {
    public BTQ A00;
    public AtomicReference A01;

    private final C27208Cqd A00(Object obj) {
        Map map = (Map) this.A00.A02;
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            if (((C27833D8q) entryA13.getKey()).A02(obj)) {
                linkedHashMapA10.put(entryA13.getKey(), entryA13.getValue());
            }
        }
        ArrayList arrayListA0u = AnonymousClass001.A0u(linkedHashMapA10.size());
        Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
        while (itA10.hasNext()) {
            arrayListA0u.add(C18P.A0g(itA10));
        }
        C27208Cqd c27208Cqd = (C27208Cqd) AbstractC12100Xa.A0V(arrayListA0u);
        if (c27208Cqd != null) {
            return c27208Cqd;
        }
        throw AnonymousClass001.A0P(AbstractC10760Rg.A0a("Missing definition for state ", AnonymousClass001.A0X(obj), '!'));
    }

    public final void A01(Object obj) {
        Object obj2;
        boolean z;
        C24750yX.A0G(obj, 0);
        synchronized (this) {
            AtomicReference atomicReference = this.A01;
            Object obj3 = atomicReference.get();
            C24750yX.A0F(obj3);
            Iterator itA10 = AnonymousClass001.A10(A00(obj3).A00);
            while (true) {
                if (!itA10.hasNext()) {
                    C24750yX.A0G(obj3, 1);
                    B6L b6l = new B6L();
                    b6l.A01 = obj3;
                    b6l.A00 = obj;
                    obj2 = b6l;
                    break;
                }
                Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                C27833D8q c27833D8q = (C27833D8q) entryA13.getKey();
                Function2 function2 = (Function2) entryA13.getValue();
                if (c27833D8q.A02(obj)) {
                    BTS bts = (BTS) function2.invoke(obj3, obj);
                    Object obj4 = bts.A01;
                    Object obj5 = bts.A00;
                    C18P.A1J(obj3, obj4);
                    B6M b6m = new B6M();
                    b6m.A01 = obj3;
                    b6m.A00 = obj;
                    b6m.A03 = obj4;
                    b6m.A02 = obj5;
                    obj2 = b6m;
                    break;
                }
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            z = obj2 instanceof B6M;
            if (z) {
                atomicReference.set(((B6M) obj2).A03);
            }
        }
        Iterator itA102 = AbstractC22353AkE.A10(this.A00.A01);
        while (itA102.hasNext()) {
            AbstractC22352AkD.A1V(itA102.next(), obj2);
        }
        if (z) {
            B6M b6m2 = (B6M) obj2;
            Object obj6 = b6m2.A01;
            Iterator it = A00(obj6).A02.iterator();
            while (it.hasNext()) {
                ((Function2) it.next()).invoke(obj6, obj);
            }
            Object obj7 = b6m2.A03;
            Iterator it2 = A00(obj7).A01.iterator();
            while (it2.hasNext()) {
                ((Function2) it2.next()).invoke(obj7, obj);
            }
        }
    }
}
