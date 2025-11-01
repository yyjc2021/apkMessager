package p000X;

import java.util.Iterator;

/* JADX INFO: Add missing generic type declarations: [E] */
/* loaded from: classes10.dex */
public final class POW<E> extends C4S0<E> {
    public final /* synthetic */ AbstractC51025Oij A00;

    public POW(final AbstractC51025Oij this$0) {
        this.A00 = this$0;
    }

    @Override // p000X.C4S0
    public InterfaceC83833ut A00() {
        return this.A00;
    }

    @Override // p000X.C4S0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return this.A00.A03();
    }
}
