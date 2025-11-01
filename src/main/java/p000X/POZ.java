package p000X;

import com.google.common.collect.TreeMultiset;
import java.util.Iterator;

/* loaded from: classes10.dex */
public final class POZ<E> extends POe<E> {
    public final /* synthetic */ C51925PNz A00;

    public POZ(final C51925PNz this$0) {
        this.A00 = this$0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return new RXH((TreeMultiset) this.A00.A03, 1);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.A00.A03.entrySet().size();
    }
}
