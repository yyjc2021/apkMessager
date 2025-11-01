package p000X;

import com.google.common.collect.ImmutableList;
import java.io.Closeable;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class HG5 implements Iterator, Closeable {
    public int A00;
    public ImmutableList A01;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.A00 + 1 < this.A01.size();
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Object next() {
        if (!hasNext()) {
            throw AnonymousClass001.A0T("User Ids exhausted");
        }
        int i = this.A00 + 1;
        this.A00 = i;
        return AbstractC93744aC.A0g(this.A01, i);
    }

    @Override // java.util.Iterator
    public void remove() {
        throw AnonymousClass001.A0q("UserIdOmnistoreIterator does not support remove()");
    }
}
