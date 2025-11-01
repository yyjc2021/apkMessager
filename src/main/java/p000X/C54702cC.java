package p000X;

import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import java.util.Iterator;

/* renamed from: X.2cC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C54702cC extends AbstractC88604Ay {
    public final /* synthetic */ Predicate A00;
    public final /* synthetic */ Iterable A01;

    public C54702cC(final Predicate val$unfiltered, final Iterable val$retainIfTrue) {
        this.A01 = val$retainIfTrue;
        this.A00 = val$unfiltered;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        Iterator it = this.A01.iterator();
        Predicate predicate = this.A00;
        if (it != null) {
            return new C62862su(predicate, it);
        }
        Preconditions.checkNotNull(it);
        throw C0RU.createAndThrow();
    }
}
