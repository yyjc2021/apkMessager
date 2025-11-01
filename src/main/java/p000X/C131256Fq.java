package p000X;

import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableEntry;
import com.google.common.collect.ImmutableMultimap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.6Fq */
/* loaded from: classes4.dex */
public final class C131256Fq extends C4GG {
    public Object A00 = null;
    public Iterator A01 = C101614od.A01;
    public final Iterator A02;
    public final /* synthetic */ ImmutableMultimap A03;

    public C131256Fq(final ImmutableMultimap this$0) {
        this.A03 = this$0;
        this.A02 = this$0.A01.entrySet().iterator();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.A01.hasNext() || this.A02.hasNext();
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Object next() {
        if (!this.A01.hasNext()) {
            Map.Entry entry = (Map.Entry) this.A02.next();
            this.A00 = entry.getKey();
            this.A01 = ((ImmutableCollection) entry.getValue()).iterator();
        }
        Object obj = this.A00;
        obj.getClass();
        return new ImmutableEntry(obj, this.A01.next());
    }
}
