package p000X;

import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.4X1, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4X1 implements C4ZY {
    public long A00;
    public C4ZY A01;
    public InterfaceC76623fe A02;

    @Override // p000X.C4ZY
    public Collection AYb() {
        Collection collectionAYb = this.A01.AYb();
        C38191l2 c38191l2 = (C38191l2) this.A02;
        C24750yX.A0G(collectionAYb, 0);
        C38191l2.A00(c38191l2);
        HashMap map = c38191l2.A02;
        synchronized (map) {
            HashSet hashSetA0x = AnonymousClass001.A0x();
            Set setKeySet = map.keySet();
            C24750yX.A0C(setKeySet);
            hashSetA0x.addAll(setKeySet);
            Iterator it = hashSetA0x.iterator();
            while (it.hasNext()) {
                String strA0h = AnonymousClass001.A0h(it);
                if (!collectionAYb.contains(strA0h)) {
                    map.remove(strA0h);
                    c38191l2.A00 = true;
                }
            }
        }
        C38191l2.A01(c38191l2);
        return collectionAYb;
    }

    @Override // p000X.C4ZY
    public boolean BcF(String str) {
        return this.A01.BcF(str);
    }

    @Override // p000X.C4ZY
    public long Bco(String str) {
        InterfaceC76623fe interfaceC76623fe = this.A02;
        Object objAWN = interfaceC76623fe.AWN(str, "eviction_timestamps");
        if ((objAWN instanceof Long) && this.A00 > AnonymousClass001.A07(objAWN)) {
            return Long.MIN_VALUE;
        }
        Object objAWN2 = interfaceC76623fe.AWN(str, "eviction_priority");
        return objAWN2 instanceof Long ? AnonymousClass001.A07(objAWN2) : this.A01.Bco(str);
    }

    @Override // p000X.C4ZY
    public long[] getItemInformation(String str) {
        long[] itemInformation = this.A01.getItemInformation(str);
        itemInformation[0] = Bco(str);
        return itemInformation;
    }

    @Override // p000X.C4ZY
    public boolean remove(String str, int i) {
        this.A02.Co2(str);
        return this.A01.remove(str, i);
    }
}
