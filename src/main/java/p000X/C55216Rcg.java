package p000X;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

@Deprecated
/* renamed from: X.Rcg */
/* loaded from: classes10.dex */
public final class C55216Rcg extends AbstractList implements InterfaceC56202Ry3, RandomAccess {
    public final InterfaceC56202Ry3 A00;

    public C55216Rcg(InterfaceC56202Ry3 interfaceC56202Ry3) {
        this.A00 = interfaceC56202Ry3;
    }

    @Override // p000X.InterfaceC56202Ry3
    public final InterfaceC56202Ry3 DO8() {
        return this;
    }

    @Override // p000X.InterfaceC56202Ry3
    public final Object DOG(int i) {
        return this.A00.DOG(i);
    }

    @Override // p000X.InterfaceC56202Ry3
    public final List DOQ() {
        return this.A00.DOQ();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        return ((C51902PMj) this.A00).get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new RXD(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        return new RXa(this, i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.A00.size();
    }
}
