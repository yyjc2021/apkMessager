package p000X;

import com.google.common.base.Preconditions;
import java.util.Iterator;

/* renamed from: X.3aW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C74073aW implements Iterator {
    public Iterator A00;
    public Object A01;
    public boolean A02;

    public Object A00() {
        if (!this.A02) {
            this.A01 = this.A00.next();
            this.A02 = true;
        }
        return this.A01;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.A02 || this.A00.hasNext();
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!this.A02) {
            return this.A00.next();
        }
        Object obj = this.A01;
        this.A02 = false;
        this.A01 = null;
        return obj;
    }

    @Override // java.util.Iterator
    public void remove() {
        Preconditions.checkState(!this.A02, "Can't remove after you've peeked at next");
        this.A00.remove();
    }
}
