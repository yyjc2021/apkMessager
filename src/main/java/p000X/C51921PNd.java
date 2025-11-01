package p000X;

import com.google.common.collect.ConcurrentHashMultiset;
import java.util.ArrayList;

/* renamed from: X.PNd */
/* loaded from: classes10.dex */
public final class C51921PNd extends AbstractC51025Oij<E>.EntrySet {
    public final /* synthetic */ ConcurrentHashMultiset A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C51921PNd(final ConcurrentHashMultiset this$0) {
        super(this$0);
        this.A00 = this$0;
    }

    public Object[] toArray(Object[] array) {
        ArrayList arrayListA01 = AbstractC29301Ir.A01(size());
        AbstractC29311Iu.A04(arrayListA01, iterator());
        return arrayListA01.toArray(array);
    }

    public Object[] toArray() {
        ArrayList arrayListA01 = AbstractC29301Ir.A01(size());
        AbstractC29311Iu.A04(arrayListA01, iterator());
        return arrayListA01.toArray();
    }
}
