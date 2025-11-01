package p000X;

import com.google.common.collect.ArrayTable;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.InB */
/* loaded from: classes8.dex */
public final class C39331InB<C, R, V> extends AbstractC39332InD<R, Map<C, V>> {
    public final /* synthetic */ ArrayTable A00;

    public C39331InB(final ArrayTable this$0) {
        this.A00 = this$0;
        super.A00 = this$0.rowKeyToIndex;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.AbstractC39332InD, java.util.AbstractMap, java.util.Map
    public /* bridge */ /* synthetic */ Object put(Object key, Object value) {
        throw AnonymousClass001.A0p();
    }
}
