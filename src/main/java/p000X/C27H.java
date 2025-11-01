package p000X;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: X.27H */
/* loaded from: classes2.dex */
public final class C27H<K, V> extends C46Y<Map.Entry<K, V>> {
    public final /* synthetic */ C27A A00;

    public C27H(final C27A this$0) {
        this.A00 = this$0;
    }

    @Override // p000X.C4IG
    public /* bridge */ /* synthetic */ Object A01() {
        return this.A00.A00;
    }

    @Override // p000X.C44M
    public /* bridge */ /* synthetic */ Collection A02() {
        return this.A00.A00;
    }

    @Override // p000X.C46Y
    public Set A03() {
        return this.A00.A00;
    }

    @Override // p000X.C44M, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return new C62842ss(this, this.A00.A00.iterator(), 1);
    }
}
