package p000X;

import com.google.common.collect.LinkedListMultimap;
import java.util.AbstractSequentialList;
import java.util.ListIterator;

/* renamed from: X.Rct */
/* loaded from: classes10.dex */
public final class C55228Rct<V> extends AbstractSequentialList<V> {
    public final /* synthetic */ LinkedListMultimap A00;

    public C55228Rct(final LinkedListMultimap this$0) {
        this.A00 = this$0;
    }

    @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
    public ListIterator listIterator(int index) {
        C55014RXb c55014RXb = new C55014RXb(this.A00, index);
        return new C51927POk(this, c55014RXb, c55014RXb);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.A00.A01;
    }
}
