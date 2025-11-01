package p000X;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

@Deprecated
/* renamed from: X.Rcl */
/* loaded from: classes10.dex */
public final class C55221Rcl extends AbstractList<String> implements InterfaceC56205Ry6, RandomAccess {
    public final InterfaceC56205Ry6 A00;

    public C55221Rcl(InterfaceC56205Ry6 list) {
        this.A00 = list;
    }

    @Override // p000X.InterfaceC56205Ry6
    public void A4z(AbstractC51192OmL element) {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.InterfaceC56205Ry6
    public Object B8U(int index) {
        return this.A00.B8U(index);
    }

    @Override // p000X.InterfaceC56205Ry6
    public List BLn() {
        return this.A00.BLn();
    }

    @Override // p000X.InterfaceC56205Ry6
    public InterfaceC56205Ry6 BLx() {
        return this;
    }

    @Override // java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object get(int index) {
        return this.A00.get(index);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return new RXR(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator(final int index) {
        return new RXT(this, index);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.A00.size();
    }
}
