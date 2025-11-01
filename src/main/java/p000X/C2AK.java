package p000X;

import com.google.common.base.Preconditions;
import java.util.Iterator;

/* renamed from: X.2AK, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2AK extends AbstractC88604Ay {
    public final /* synthetic */ int A00;
    public final /* synthetic */ Iterable A01;

    public C2AK(final Iterable val$iterable, final int val$limitSize) {
        this.A01 = val$iterable;
        this.A00 = val$limitSize;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        final Iterator it = this.A01.iterator();
        final int i = this.A00;
        if (it != null) {
            boolean z = i >= 0;
            if (z) {
                return new Iterator() { // from class: X.2AL
                    public int A00;

                    @Override // java.util.Iterator
                    public boolean hasNext() {
                        return this.A00 < i && it.hasNext();
                    }

                    @Override // java.util.Iterator
                    public Object next() {
                        if (!hasNext()) {
                            throw AnonymousClass001.A14();
                        }
                        this.A00++;
                        return it.next();
                    }

                    @Override // java.util.Iterator
                    public void remove() {
                        it.remove();
                    }
                };
            }
            Preconditions.checkArgument(z, "limit is negative");
        } else {
            Preconditions.checkNotNull(it);
        }
        throw C0RU.createAndThrow();
    }
}
