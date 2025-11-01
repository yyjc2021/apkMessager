package p000X;

import com.google.common.base.Preconditions;
import com.google.common.collect.ArrayTable;
import com.google.common.collect.ImmutableEntry;
import com.google.common.collect.StandardTable;
import com.google.common.collect.Table;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: Add missing generic type declarations: [R, C, V] */
/* renamed from: X.KcB, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43281KcB<C, R, V> extends AbstractSet<Table.Cell<R, C, V>> {
    public final /* synthetic */ AbstractC41802Jnr A00;

    public C43281KcB(final AbstractC41802Jnr this$0) {
        this.A00 = this$0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        AbstractC41802Jnr abstractC41802Jnr = this.A00;
        if (!(abstractC41802Jnr instanceof StandardTable)) {
            throw AnonymousClass001.A0p();
        }
        ((StandardTable) abstractC41802Jnr).backingMap.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object o) {
        if (o instanceof AbstractC40990JaK) {
            AbstractC40990JaK abstractC40990JaK = (AbstractC40990JaK) o;
            Map map = (Map) AnonymousClass272.A03(abstractC40990JaK.A01(), this.A00.A04());
            if (map != null) {
                Set setEntrySet = map.entrySet();
                ImmutableEntry immutableEntry = new ImmutableEntry(abstractC40990JaK.A00(), abstractC40990JaK.A02());
                Preconditions.checkNotNull(setEntrySet);
                try {
                    if (setEntrySet.contains(immutableEntry)) {
                        return true;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        AbstractC41802Jnr abstractC41802Jnr = this.A00;
        if (abstractC41802Jnr instanceof StandardTable) {
            return new C43206Kao((StandardTable) abstractC41802Jnr);
        }
        ArrayTable arrayTable = (ArrayTable) abstractC41802Jnr;
        return new C39327In5(arrayTable, arrayTable.A01());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object o) {
        if (o instanceof AbstractC40990JaK) {
            AbstractC40990JaK abstractC40990JaK = (AbstractC40990JaK) o;
            Map map = (Map) AnonymousClass272.A03(abstractC40990JaK.A01(), this.A00.A04());
            if (map != null) {
                Set setEntrySet = map.entrySet();
                ImmutableEntry immutableEntry = new ImmutableEntry(abstractC40990JaK.A00(), abstractC40990JaK.A02());
                Preconditions.checkNotNull(setEntrySet);
                try {
                    if (setEntrySet.remove(immutableEntry)) {
                        return true;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.A00.A01();
    }
}
