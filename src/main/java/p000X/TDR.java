package p000X;

import java.util.List;

/* loaded from: classes11.dex */
public final class TDR {
    public int A00;
    public int A01;
    public boolean A02;
    public final List A03;
    public final List[] A04;
    public final /* synthetic */ TZQ A05;

    public TDR(TZQ tzq, List list) {
        this.A05 = tzq;
        this.A03 = list;
        this.A04 = new List[list.size()];
        if (list.isEmpty()) {
            throw AnonymousClass001.A0L("NestedPrefetchController shouldn't be created with no states");
        }
    }
}
