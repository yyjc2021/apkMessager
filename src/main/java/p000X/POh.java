package p000X;

import com.google.common.base.Function;
import com.google.common.collect.ImmutableEntry;
import java.util.Iterator;

/* loaded from: classes10.dex */
public final class POh extends AbstractC90804Lq {
    public final /* synthetic */ Function A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public POh(Function backingIterator, final Iterator val$function) {
        super(val$function);
        this.A00 = backingIterator;
    }

    @Override // p000X.AbstractC90804Lq
    public /* bridge */ /* synthetic */ Object A00(final Object key) {
        return new ImmutableEntry(key, this.A00.apply(key));
    }
}
