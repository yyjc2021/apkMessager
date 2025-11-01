package p000X;

import com.google.common.collect.ArrayTable;
import redex.C$StoreFenceHelper;

/* renamed from: X.InA */
/* loaded from: classes8.dex */
public final class C39330InA<C, V> extends AbstractC39332InD<C, V> {
    public final int A00;
    public final /* synthetic */ ArrayTable A01;

    public C39330InA(final ArrayTable this$0, int rowIndex) {
        this.A01 = this$0;
        super.A00 = this$0.columnKeyToIndex;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = rowIndex;
    }
}
