package p000X;

import java.util.ListIterator;

/* renamed from: X.TxS */
/* loaded from: classes11.dex */
public final class C59775TxS implements ListIterator, C0SI {
    public int A00;
    public final int A01;
    public final int A02;
    public final /* synthetic */ C59767TxJ A03;

    public C59775TxS(C59767TxJ c59767TxJ, int i, int i2, int i3) {
        this.A03 = c59767TxJ;
        this.A00 = i;
        this.A02 = i2;
        this.A01 = i3;
    }

    @Override // java.util.ListIterator
    public /* bridge */ /* synthetic */ void add(Object obj) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public boolean hasNext() {
        return this.A00 < this.A01;
    }

    @Override // java.util.ListIterator
    public boolean hasPrevious() {
        return this.A00 > this.A02;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public /* bridge */ /* synthetic */ Object next() {
        C56376S3v c56376S3v = this.A03.A02;
        int i = this.A00;
        this.A00 = i + 1;
        Object objA01 = c56376S3v.A01(i);
        C24750yX.A0K(objA01, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
        return objA01;
    }

    @Override // java.util.ListIterator
    public int nextIndex() {
        return this.A00 - this.A02;
    }

    @Override // java.util.ListIterator
    public /* bridge */ /* synthetic */ Object previous() {
        C56376S3v c56376S3v = this.A03.A02;
        int i = this.A00 - 1;
        this.A00 = i;
        Object objA01 = c56376S3v.A01(i);
        C24750yX.A0K(objA01, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
        return objA01;
    }

    @Override // java.util.ListIterator
    public int previousIndex() {
        return (this.A00 - this.A02) - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public void remove() {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.ListIterator
    public /* bridge */ /* synthetic */ void set(Object obj) {
        throw AnonymousClass002.A0B();
    }
}
