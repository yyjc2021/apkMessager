package p000X;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes10.dex */
public final class POi extends AbstractC90804Lq {
    public final /* synthetic */ C103594st A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public POi(final C103594st this$0, Iterator backingIterator) {
        super(backingIterator);
        this.A00 = this$0;
    }

    @Override // p000X.AbstractC90804Lq
    public /* bridge */ /* synthetic */ Object A00(final Object backingEntry) {
        return new POU(this, (Map.Entry) backingEntry);
    }
}
