package p000X;

import com.google.common.base.Preconditions;
import java.util.Iterator;

/* renamed from: X.37Z, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C37Z extends AbstractC88604Ay {
    public Iterable A00;

    @Override // java.lang.Iterable
    public Iterator iterator() {
        Iterator it = this.A00.iterator();
        Preconditions.checkNotNull(it);
        return it instanceof C4GG ? it : new C678937q(it);
    }

    @Override // p000X.AbstractC88604Ay
    public String toString() {
        return this.A00.toString();
    }
}
