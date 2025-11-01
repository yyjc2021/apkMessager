package p000X;

import java.util.ListIterator;

/* renamed from: X.TxQ, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59773TxQ implements ListIterator, C0SI {
    public final /* synthetic */ C59770TxM A00;
    public final /* synthetic */ C0CN A01;

    public C59773TxQ(C59770TxM c59770TxM, C0CN c0cn) {
        this.A01 = c0cn;
        this.A00 = c59770TxM;
    }

    @Override // java.util.ListIterator
    public /* bridge */ /* synthetic */ void add(Object obj) {
        throw AnonymousClass001.A0P("Cannot modify a state list through an iterator");
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public boolean hasNext() {
        return this.A01.element < this.A00.size() - 1;
    }

    @Override // java.util.ListIterator
    public boolean hasPrevious() {
        return this.A01.element >= 0;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public Object next() {
        C0CN c0cn = this.A01;
        int i = c0cn.element + 1;
        C59770TxM c59770TxM = this.A00;
        TUw.A03(i, c59770TxM.size());
        c0cn.element = i;
        return c59770TxM.get(i);
    }

    @Override // java.util.ListIterator
    public int nextIndex() {
        return this.A01.element + 1;
    }

    @Override // java.util.ListIterator
    public Object previous() {
        C0CN c0cn = this.A01;
        int i = c0cn.element;
        C59770TxM c59770TxM = this.A00;
        TUw.A03(i, c59770TxM.size());
        c0cn.element = i - 1;
        return c59770TxM.get(i);
    }

    @Override // java.util.ListIterator
    public int previousIndex() {
        return this.A01.element;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public /* bridge */ /* synthetic */ void remove() {
        throw AnonymousClass001.A0P("Cannot modify a state list through an iterator");
    }

    @Override // java.util.ListIterator
    public /* bridge */ /* synthetic */ void set(Object obj) {
        throw AnonymousClass001.A0P("Cannot modify a state list through an iterator");
    }
}
