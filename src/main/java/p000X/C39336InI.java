package p000X;

import com.google.common.collect.ArrayTable;

/* renamed from: X.InI */
/* loaded from: classes8.dex */
public final class C39336InI extends AbstractC40990JaK {
    public final int A00;
    public final int A01;
    public final /* synthetic */ ArrayTable A02;

    public C39336InI(final ArrayTable this$0, final int val$index) {
        this.A02 = this$0;
        this.A01 = val$index / this$0.columnList.size();
        this.A00 = val$index % this$0.columnList.size();
    }
}
