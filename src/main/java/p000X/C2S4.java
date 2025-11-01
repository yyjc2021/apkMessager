package p000X;

import java.util.ArrayList;
import java.util.List;

/* renamed from: X.2S4 */
/* loaded from: classes2.dex */
public abstract class C2S4 extends AbstractC51872Rq {
    public final ArrayList A00 = new ArrayList();

    public C2S4(List list) {
        for (int i = 0; i < list.size(); i++) {
            A03((AbstractC51872Rq) list.get(i));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void A03(AbstractC51872Rq abstractC51872Rq) {
        ArrayList arrayList;
        AbstractC51872Rq c123295rH;
        if (abstractC51872Rq instanceof C49U) {
            C49U c49u = (C49U) abstractC51872Rq;
            c49u.A00();
            ArrayList arrayList2 = c49u.A06;
            int size = arrayList2.size();
            arrayList = this.A00;
            c123295rH = size > 1 ? new C123295rH(arrayList2) : arrayList2.get(0);
        } else {
            if (abstractC51872Rq == null) {
                return;
            }
            arrayList = this.A00;
            c123295rH = abstractC51872Rq;
        }
        arrayList.add(c123295rH);
    }

    public abstract AbstractC56261RzD A04(List list);

    public C2S4(AbstractC51872Rq... abstractC51872RqArr) {
        for (AbstractC51872Rq abstractC51872Rq : abstractC51872RqArr) {
            A03(abstractC51872Rq);
        }
    }
}
