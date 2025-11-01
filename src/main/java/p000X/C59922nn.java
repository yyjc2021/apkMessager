package p000X;

import com.google.common.collect.AbstractMapBasedMultimap;
import java.util.List;
import java.util.RandomAccess;

/* renamed from: X.2nn */
/* loaded from: classes2.dex */
public final class C59922nn extends AbstractMapBasedMultimap<K, V>.WrappedList implements RandomAccess {
    public final /* synthetic */ AbstractMapBasedMultimap A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C59922nn(final AbstractC50872Og9 this$0, AbstractMapBasedMultimap key, Object delegate, List ancestor) {
        super(this$0, key, delegate, ancestor);
        this.A00 = key;
    }
}
