package p000X;

import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.8cR */
/* loaded from: classes5.dex */
public final class C179638cR extends C2S4 {
    public final int A00;

    public C179638cR(AbstractC51872Rq abstractC51872Rq, int i) {
        super(abstractC51872Rq);
        this.A00 = i;
    }

    @Override // p000X.C2S4
    public AbstractC56261RzD A04(List list) {
        if (list.size() != 1) {
            throw AnonymousClass002.A05(list, "DelayTransitionSet is expected to have exactly one child, provided=", AnonymousClass001.A0k());
        }
        int i = this.A00;
        AbstractC56261RzD abstractC56261RzD = (AbstractC56261RzD) list.get(0);
        SI0 si0 = new SI0();
        si0.A03 = false;
        si0.A04 = false;
        si0.A00 = i;
        si0.A01 = abstractC56261RzD;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return si0;
    }
}
