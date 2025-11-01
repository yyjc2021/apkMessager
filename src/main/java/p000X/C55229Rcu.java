package p000X;

import com.google.common.collect.LinkedListMultimap;
import java.util.AbstractSequentialList;
import java.util.ListIterator;

/* JADX INFO: Add missing generic type declarations: [V] */
/* renamed from: X.Rcu, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55229Rcu<V> extends AbstractSequentialList<V> {
    public final /* synthetic */ LinkedListMultimap A00;
    public final /* synthetic */ Object A01;

    public C55229Rcu(final LinkedListMultimap this$0, final Object val$key) {
        this.A01 = val$key;
        this.A00 = this$0;
    }

    @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
    public ListIterator listIterator(int index) {
        return new C55015RXc(this.A00, this.A01, index);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        C52557PpQ c52557PpQ = (C52557PpQ) this.A00.A04.get(this.A01);
        if (c52557PpQ == null) {
            return 0;
        }
        return c52557PpQ.A00;
    }
}
