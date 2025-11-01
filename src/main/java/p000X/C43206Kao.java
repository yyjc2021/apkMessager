package p000X;

import com.google.common.collect.Iterators$EmptyModifiableIterator;
import com.google.common.collect.StandardTable;
import com.google.common.collect.Tables$ImmutableCell;
import java.util.Iterator;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.Kao, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43206Kao implements Iterator {
    public Iterator A00 = Iterators$EmptyModifiableIterator.A01;
    public Map.Entry A01;
    public final Iterator A02;
    public final /* synthetic */ StandardTable A03;

    public C43206Kao(final StandardTable this$0) {
        this.A03 = this$0;
        this.A02 = AnonymousClass001.A12(this$0.backingMap);
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.A02.hasNext() || this.A00.hasNext();
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Object next() {
        if (!this.A00.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(this.A02);
            this.A01 = entryA13;
            this.A00 = AnonymousClass001.A12((Map) entryA13.getValue());
        }
        this.A01.getClass();
        Map.Entry entryA132 = AnonymousClass001.A13(this.A00);
        Object key = this.A01.getKey();
        Object key2 = entryA132.getKey();
        Object value = entryA132.getValue();
        Tables$ImmutableCell tables$ImmutableCell = new Tables$ImmutableCell();
        tables$ImmutableCell.rowKey = key;
        tables$ImmutableCell.columnKey = key2;
        tables$ImmutableCell.value = value;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return tables$ImmutableCell;
    }

    @Override // java.util.Iterator
    public void remove() {
        this.A00.remove();
        Map.Entry entry = this.A01;
        entry.getClass();
        if (((Map) entry.getValue()).isEmpty()) {
            this.A02.remove();
            this.A01 = null;
        }
    }
}
