package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.2DQ, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2DQ {
    public final C4JU A01;
    public final LinkedHashMap A02 = new LinkedHashMap();
    public int A00 = 0;

    public C2DQ(C4JU c4ju) {
        this.A01 = c4ju;
    }

    public synchronized int A00() {
        return this.A02.size();
    }

    public synchronized int A01() {
        return this.A00;
    }

    public synchronized Object A02() {
        LinkedHashMap linkedHashMap;
        linkedHashMap = this.A02;
        return linkedHashMap.isEmpty() ? null : linkedHashMap.keySet().iterator().next();
    }

    public synchronized Object A03(Object obj) {
        Object objRemove;
        objRemove = this.A02.remove(obj);
        this.A00 -= objRemove == null ? 0 : this.A01.BEJ(objRemove);
        return objRemove;
    }

    public synchronized ArrayList A04(InterfaceC75593dJ interfaceC75593dJ) {
        ArrayList arrayListA0u;
        LinkedHashMap linkedHashMap = this.A02;
        arrayListA0u = AnonymousClass001.A0u(linkedHashMap.entrySet().size());
        Iterator itA10 = AnonymousClass001.A10(linkedHashMap);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            if (interfaceC75593dJ.apply(entryA13.getKey())) {
                arrayListA0u.add(entryA13);
            }
        }
        return arrayListA0u;
    }

    public synchronized ArrayList A05(InterfaceC75593dJ interfaceC75593dJ) {
        ArrayList arrayListA0t;
        arrayListA0t = AnonymousClass001.A0t();
        Iterator itA10 = AnonymousClass001.A10(this.A02);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            if (interfaceC75593dJ.apply(entryA13.getKey())) {
                arrayListA0t.add(entryA13.getValue());
                int i = this.A00;
                Object value = entryA13.getValue();
                this.A00 = i - (value == null ? 0 : this.A01.BEJ(value));
                itA10.remove();
            }
        }
        return arrayListA0t;
    }

    public synchronized void A06(Object obj, Object obj2) {
        LinkedHashMap linkedHashMap = this.A02;
        Object objRemove = linkedHashMap.remove(obj);
        this.A00 -= objRemove == null ? 0 : this.A01.BEJ(objRemove);
        linkedHashMap.put(obj, obj2);
        this.A00 += this.A01.BEJ(obj2);
    }
}
