package p000X;

import java.util.Iterator;

/* loaded from: classes10.dex */
public class POY<E> extends POe<E> {
    public final /* synthetic */ AbstractC51025Oij A00;

    public POY(final AbstractC51025Oij this$0) {
        this.A00 = this$0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return this.A00.A04();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.A00.A02();
    }
}
