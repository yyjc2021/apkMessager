package p000X;

import android.content.Context;
import java.util.Iterator;
import java.util.NoSuchElementException;

@Deprecated
/* renamed from: X.2ut, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC63852ut implements Iterator, Iterable {
    public Object[] A02;
    public final Context A03;
    public final int[] A04;
    public final Object A05 = AnonymousClass001.A0S();
    public int A01 = -1;
    public int A00 = 0;

    public AbstractC63852ut(Context context, int i) {
        this.A03 = context;
        this.A04 = i != 7 ? new int[0] : new int[]{1};
    }

    public void A00() {
        synchronized (this.A05) {
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.A00 < this.A04.length;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        this.A01 = 0;
        return this;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i = this.A00;
        int[] iArr = this.A04;
        if (i == iArr.length) {
            throw new NoSuchElementException("There were no registered Plugins for this Socket/PluginList combination.");
        }
        this.A00 = i + 1;
        this.A01 = iArr[i];
        return this;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw AnonymousClass001.A0p();
    }
}
