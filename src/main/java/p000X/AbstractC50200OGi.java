package p000X;

import java.util.Iterator;

/* renamed from: X.OGi */
/* loaded from: classes9.dex */
public abstract class AbstractC50200OGi implements Iterator {
    public Iterator A00;

    public Object A00(Object obj) {
        return (this instanceof MD3 ? ((MD3) this).A00.zzb : ((MD2) this).A00.zzb).DNY(obj);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.A00.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return A00(this.A00.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.A00.remove();
    }
}
