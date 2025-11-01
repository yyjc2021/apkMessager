package p000X;

import com.google.common.collect.ImmutableList;
import java.io.Closeable;
import java.util.Iterator;

/* renamed from: X.4sp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C103554sp implements Iterator, Closeable {
    public int A00;
    public final ImmutableList A01;

    public C103554sp(ImmutableList immutableList) {
        this.A01 = immutableList;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.A00 < this.A01.size();
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Object next() {
        ImmutableList immutableList = this.A01;
        int i = this.A00;
        this.A00 = i + 1;
        E e = immutableList.get(i);
        C24750yX.A0C(e);
        return e;
    }

    @Override // java.util.Iterator
    public void remove() {
    }
}
