package p000X;

import java.util.Map;
import java.util.Set;

/* JADX INFO: Add missing generic type declarations: [V, K] */
/* renamed from: X.4sw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C103624sw<K, V> extends AbstractC50880OgH<K, V>.Entries implements Set<Map.Entry<K, V>> {
    public final /* synthetic */ AbstractC50880OgH A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C103624sw(final AbstractC50880OgH this$0) {
        super(this$0);
        this.A00 = this$0;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean equals(Object obj) {
        return C27C.A08(obj, this);
    }

    @Override // java.util.Set, java.util.Collection
    public int hashCode() {
        return C27C.A00(this);
    }
}
