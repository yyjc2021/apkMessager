package p000X;

import com.google.common.collect.Lists$TransformingSequentialList;
import java.util.ListIterator;

/* loaded from: classes10.dex */
public final class POj extends AnonymousClass453 {
    public final /* synthetic */ Lists$TransformingSequentialList A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public POj(final Lists$TransformingSequentialList this$0, ListIterator backingIterator) {
        super(backingIterator);
        this.A00 = this$0;
    }

    @Override // p000X.AbstractC90804Lq
    public Object A00(Object from) {
        return this.A00.function.apply(from);
    }
}
