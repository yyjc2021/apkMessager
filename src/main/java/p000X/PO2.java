package p000X;

import com.google.common.base.Preconditions;
import com.google.common.collect.ConcurrentHashMultiset;
import java.util.Iterator;

/* loaded from: classes10.dex */
public final class PO2 extends C4IG implements Iterator {
    public QRh A00;
    public final /* synthetic */ ConcurrentHashMultiset A01;
    public final /* synthetic */ Iterator A02;

    public PO2(final ConcurrentHashMultiset this$0, final Iterator val$readOnlyIterator) {
        this.A02 = val$readOnlyIterator;
        this.A01 = this$0;
    }

    @Override // p000X.C4IG
    public /* bridge */ /* synthetic */ Object A01() {
        return this.A02;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.A02.hasNext();
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Object next() {
        QRh qRh = (QRh) this.A02.next();
        this.A00 = qRh;
        return qRh;
    }

    @Override // java.util.Iterator
    public void remove() {
        Preconditions.checkState(AnonymousClass001.A1S(this.A00), "no calls to next() since the last call to remove()");
        this.A01.A05(this.A00.A01());
        this.A00 = null;
    }

    public PO2() {
    }
}
