package p000X;

import com.google.common.collect.ImmutableList;
import java.io.Closeable;
import java.util.Iterator;

/* renamed from: X.2fa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C56432fa implements Iterator, Closeable {
    public int A00 = -1;
    public final ImmutableList A01;

    public C56432fa(ImmutableList immutableList) {
        this.A01 = immutableList;
    }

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
            throw AnonymousClass001.A0T("Users exhausted");
        }
        int i = this.A00 + 1;
        this.A00 = i;
        E e = this.A01.get(i);
        C24750yX.A0C(e);
        return e;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw AnonymousClass001.A0q("UserMsysIterator does not support remove()");
    }
}
