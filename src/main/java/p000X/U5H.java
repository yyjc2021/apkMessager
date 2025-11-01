package p000X;

import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class U5H<E> extends AbstractC59918Tzr<E> implements InterfaceC60216UDy<E> {
    public static final U5H A01;
    public Object[] A00;

    static {
        Object[] objArrA1Z = C18N.A1Z();
        U5H u5h = new U5H();
        u5h.A00 = objArrA1Z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A01 = u5h;
    }

    @Override // p000X.AbstractC18270lw
    public int A08() {
        return this.A00.length;
    }

    public InterfaceC60214UDw A09(Collection collection) {
        C24750yX.A0G(collection, 0);
        if (AbstractC56224RyX.A0D(collection, size()) > 32) {
            C59926Tzz c59926TzzA0A = A0A();
            c59926TzzA0A.addAll(collection);
            return c59926TzzA0A.ACU();
        }
        Object[] objArrA1b = AbstractC56224RyX.A1b(this.A00, AbstractC56224RyX.A0D(collection, size()));
        int size = size();
        Iterator<E> it = collection.iterator();
        while (it.hasNext()) {
            objArrA1b[size] = it.next();
            size++;
        }
        U5H u5h = new U5H();
        u5h.A00 = objArrA1b;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return u5h;
    }

    public C59926Tzz A0A() {
        Object[] objArr = this.A00;
        C24750yX.A0G(objArr, 3);
        C59926Tzz c59926Tzz = new C59926Tzz();
        c59926Tzz.A02 = this;
        c59926Tzz.A06 = null;
        c59926Tzz.A07 = objArr;
        c59926Tzz.A00 = 0;
        c59926Tzz.A03 = new C57731SuC();
        c59926Tzz.A04 = null;
        c59926Tzz.A05 = objArr;
        c59926Tzz.A01 = size();
        return c59926Tzz;
    }

    @Override // p000X.InterfaceC60214UDw
    public InterfaceC60214UDw A4t(Object obj) {
        if (size() >= 32) {
            Object[] objArr = new Object[32];
            objArr[0] = obj;
            return new U5I(this.A00, objArr, size() + 1, 0);
        }
        Object[] objArrA1b = AbstractC56224RyX.A1b(this.A00, size() + 1);
        objArrA1b[size()] = obj;
        U5H u5h = new U5H();
        u5h.A00 = objArrA1b;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return u5h;
    }

    @Override // p000X.InterfaceC60214UDw
    public InterfaceC60214UDw Cvr(Object obj, int i) {
        TIU.A00(i, size());
        Object[] objArr = this.A00;
        Object[] objArrA1a = AbstractC56224RyX.A1a(obj, objArr, objArr.length, i);
        U5H u5h = new U5H();
        u5h.A00 = objArrA1a;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return u5h;
    }

    @Override // p000X.AbstractC19080nT, java.util.List
    public Object get(int i) {
        TIU.A00(i, size());
        return this.A00[i];
    }

    @Override // p000X.AbstractC19080nT, java.util.List
    public int indexOf(Object obj) {
        return AbstractC061004r.A00(this.A00, obj);
    }

    @Override // p000X.AbstractC19080nT, java.util.List
    public int lastIndexOf(Object obj) {
        return AbstractC061004r.A01(this.A00, obj);
    }

    @Override // p000X.AbstractC19080nT, java.util.List
    public ListIterator listIterator(int i) {
        TIU.A01(i, size());
        Object[] objArr = this.A00;
        int size = size();
        C24750yX.A0G(objArr, 1);
        U5C u5c = new U5C();
        ((AbstractC59772TxO) u5c).A00 = i;
        u5c.A01 = size;
        u5c.A00 = objArr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return u5c;
    }
}
