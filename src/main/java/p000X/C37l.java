package p000X;

import com.google.common.base.Predicate;
import java.util.Set;

/* renamed from: X.37l, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C37l<K, V> extends AnonymousClass279<K, V> {
    public Predicate A00;

    @Override // p000X.C4EO
    public Set A02() {
        return C27C.A07(this.A00, ((AnonymousClass279) this).A01.keySet());
    }

    @Override // p000X.C4EO
    public Set A03() {
        return C27C.A07(((AnonymousClass279) this).A00, ((AnonymousClass279) this).A01.entrySet());
    }

    @Override // p000X.AnonymousClass279, java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object key) {
        return ((AnonymousClass279) this).A01.containsKey(key) && this.A00.apply(key);
    }
}
