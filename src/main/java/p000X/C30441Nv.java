package p000X;

import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.1Nv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C30441Nv implements InterfaceC90614Ks {
    public ArrayList A00;

    public C30441Nv(InterfaceC90614Ks interfaceC90614Ks) {
        this.A00 = new ArrayList(interfaceC90614Ks.size());
        Iterator it = interfaceC90614Ks.iterator();
        while (it.hasNext()) {
            A00(it.next());
        }
    }

    public void A00(Object obj) {
        this.A00.add(obj);
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (obj instanceof C30441Nv) {
            return this.A00.equals(((C30441Nv) obj).A00);
        }
        return false;
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    @Override // p000X.InterfaceC90614Ks, java.lang.Iterable
    public Iterator iterator() {
        return this.A00.iterator();
    }

    @Override // p000X.InterfaceC90614Ks
    public int size() {
        return this.A00.size();
    }

    public C30441Nv(Object... objArr) {
        ArrayList arrayListA0u = AnonymousClass001.A0u(objArr.length);
        this.A00 = arrayListA0u;
        for (Object obj : objArr) {
            arrayListA0u.add(obj);
        }
    }

    public C30441Nv() {
        this.A00 = new ArrayList();
    }
}
