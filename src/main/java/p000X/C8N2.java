package p000X;

import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.io.Closeable;
import java.util.Iterator;

/* renamed from: X.8N2, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8N2 implements Iterator, Closeable {
    public int A00 = -1;
    public final ImmutableList A01;

    @NeverInline
    public C8N2(ImmutableList immutableList) {
        this.A01 = immutableList;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // java.util.Iterator
    @NeverInline
    public boolean hasNext() {
        return this.A00 + 1 < this.A01.size();
    }

    @Override // java.util.Iterator
    @NeverInline
    public /* bridge */ /* synthetic */ Object next() {
        if (!hasNext()) {
            throw AnonymousClass001.A0T(C18M.A00(882));
        }
        int i = this.A00 + 1;
        this.A00 = i;
        E e = this.A01.get(i);
        C24750yX.A0C(e);
        return e;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw AnonymousClass001.A0q("ContactMsysIterator does not support remove()");
    }
}
