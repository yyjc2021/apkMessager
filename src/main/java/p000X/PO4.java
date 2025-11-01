package p000X;

import com.google.common.base.Preconditions;
import com.google.common.collect.ConcurrentHashMultiset;
import java.util.Collection;
import java.util.Set;

/* JADX INFO: Add missing generic type declarations: [E] */
/* loaded from: classes10.dex */
public final class PO4<E> extends C46Y<E> {
    public final /* synthetic */ ConcurrentHashMultiset A00;
    public final /* synthetic */ Set A01;

    public PO4(final ConcurrentHashMultiset this$0, final Set val$delegate) {
        this.A01 = val$delegate;
        this.A00 = this$0;
    }

    @Override // p000X.C4IG
    public /* bridge */ /* synthetic */ Object A01() {
        return this.A01;
    }

    @Override // p000X.C44M
    public /* bridge */ /* synthetic */ Collection A02() {
        return this.A01;
    }

    @Override // p000X.C46Y
    public Set A03() {
        return this.A01;
    }

    @Override // p000X.C44M, java.util.Collection
    public boolean contains(Object object) {
        if (object == null) {
            return false;
        }
        Set set = this.A01;
        Preconditions.checkNotNull(set);
        try {
            return set.contains(object);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // p000X.C44M, java.util.Collection
    public boolean containsAll(Collection collection) {
        return AbstractC1072852c.A01(this, collection);
    }

    @Override // p000X.C44M, java.util.Collection
    public boolean remove(Object object) {
        if (object == null) {
            return false;
        }
        Set set = this.A01;
        Preconditions.checkNotNull(set);
        try {
            return set.remove(object);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // p000X.C44M, java.util.Collection
    public boolean removeAll(Collection c) {
        Preconditions.checkNotNull(c);
        return C27C.A09(c, this);
    }
}
