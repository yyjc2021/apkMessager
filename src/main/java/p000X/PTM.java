package p000X;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class PTM extends AbstractC51190OmI<String> implements InterfaceC56205Ry6, RandomAccess {

    @Deprecated
    public static final InterfaceC56205Ry6 A01;
    public static final PTM A02;
    public List A00;

    static {
        PTM ptm = new PTM(false);
        ptm.A00 = Collections.emptyList();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A02 = ptm;
        A01 = ptm;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PTM() {
        super(true);
        ArrayList arrayListA0u = AnonymousClass001.A0u(10);
        this.A00 = arrayListA0u;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.InterfaceC56205Ry6
    public void A4z(AbstractC51192OmL element) {
        A01();
        this.A00.add(element);
        ((AbstractList) this).modCount++;
    }

    @Override // p000X.InterfaceC56205Ry6
    public Object B8U(int index) {
        return this.A00.get(index);
    }

    @Override // p000X.InterfaceC56205Ry6
    public List BLn() {
        return Collections.unmodifiableList(this.A00);
    }

    @Override // p000X.InterfaceC56205Ry6
    public InterfaceC56205Ry6 BLx() {
        return super.A00 ? new C55221Rcl(this) : this;
    }

    @Override // p000X.InterfaceC56206RyA
    public /* bridge */ /* synthetic */ InterfaceC56206RyA Bkp(int capacity) {
        if (capacity < size()) {
            throw AbstractC50863Ofy.A0f();
        }
        ArrayList arrayListA0u = AnonymousClass001.A0u(capacity);
        arrayListA0u.addAll(this.A00);
        PTM ptm = new PTM(true);
        ptm.A00 = arrayListA0u;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ptm;
    }

    @Override // java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ void add(int index, Object element) {
        A01();
        this.A00.add(index, element);
        ((AbstractList) this).modCount++;
    }

    @Override // p000X.AbstractC51190OmI, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection c) {
        return addAll(size(), c);
    }

    @Override // p000X.AbstractC51190OmI, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        A01();
        this.A00.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object get(int index) {
        String str;
        int iA02;
        List list = this.A00;
        Object obj = list.get(index);
        if (obj instanceof String) {
            return obj;
        }
        if (obj instanceof AbstractC51192OmL) {
            AbstractC51192OmL abstractC51192OmL = (AbstractC51192OmL) obj;
            str = abstractC51192OmL.A04();
            C51193OmM c51193OmM = (C51193OmM) abstractC51192OmL;
            int iA06 = c51193OmM.A06();
            iA02 = AbstractC51203Omc.A00.A02(c51193OmM.bytes, iA06, c51193OmM.A02() + iA06);
        } else {
            byte[] bArr = (byte[]) obj;
            str = new String(bArr, AbstractC53355QDl.A04);
            iA02 = AbstractC51203Omc.A00.A02(bArr, 0, bArr.length);
        }
        if (iA02 == 0) {
            list.set(index, str);
        }
        return str;
    }

    @Override // java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object remove(int index) {
        A01();
        Object objRemove = this.A00.remove(index);
        ((AbstractList) this).modCount++;
        return objRemove instanceof String ? objRemove : objRemove instanceof AbstractC51192OmL ? ((AbstractC51192OmL) objRemove).A04() : new String((byte[]) objRemove, AbstractC53355QDl.A04);
    }

    @Override // java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object set(int index, Object s) {
        A01();
        Object obj = this.A00.set(index, s);
        return obj instanceof String ? obj : obj instanceof AbstractC51192OmL ? ((AbstractC51192OmL) obj).A04() : new String((byte[]) obj, AbstractC53355QDl.A04);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.A00.size();
    }

    @Override // p000X.AbstractC51190OmI, java.util.AbstractList, java.util.List
    public boolean addAll(int index, Collection c) {
        A01();
        if (c instanceof InterfaceC56205Ry6) {
            c = ((InterfaceC56205Ry6) c).BLn();
        }
        boolean zAddAll = this.A00.addAll(index, c);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }
}
