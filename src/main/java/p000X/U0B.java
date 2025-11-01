package p000X;

import androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableSet;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes11.dex */
public final class U0B<K, V> extends AbstractC20780qW<K> implements ImmutableSet<K>, Collection, C0SI {
    public C59919Tzs A00;

    @Override // p000X.AbstractC18270lw
    public int A08() {
        return this.A00.size();
    }

    @Override // p000X.AbstractC18270lw, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return this.A00.containsKey(obj);
    }

    @Override // p000X.AbstractC18270lw, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        TW8 tw8 = this.A00.A00;
        Tx9[] tx9Arr = new Tx9[8];
        int i = 0;
        do {
            tx9Arr[i] = new S5C();
            i++;
        } while (i < 8);
        return new S54(tw8, tx9Arr);
    }
}
