package p000X;

import com.google.common.collect.HashBiMap;

/* JADX INFO: Add missing generic type declarations: [V, K] */
/* loaded from: classes10.dex */
public final class POA<K, V> extends AbstractC55231Rcx<K, V, V> {
    public final /* synthetic */ HashBiMap A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public POA(final HashBiMap this$0) {
        super(this$0);
        this.A00 = this$0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object o) {
        return this.A00.containsValue(o);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object o) {
        int iA02 = C1AH.A02(o);
        HashBiMap hashBiMap = this.A00;
        int iA0D = hashBiMap.A0D(o, iA02);
        if (iA0D == -1) {
            return false;
        }
        hashBiMap.A0F(iA0D, iA02);
        return true;
    }
}
