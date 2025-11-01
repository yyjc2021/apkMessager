package p000X;

import java.util.List;

/* loaded from: classes8.dex */
public final class J7I {
    public HYP A00;
    public volatile int A01;
    public volatile List A02;

    public final void A00(int i) {
        List listA0m;
        C2IO.A02("Handler's active status can only be changed on the main thread");
        int i2 = this.A01;
        if (i2 != i) {
            if (i2 > i) {
                throw AnonymousClass001.A0P(AbstractC10760Rg.A0C(i2, i, "Invalid transition from ", " to "));
            }
            synchronized (this) {
                this.A01 = i;
                List list = this.A02;
                listA0m = list != null ? AbstractC12100Xa.A0m(list) : null;
                List list2 = this.A02;
                if (list2 != null) {
                    list2.clear();
                }
                this.A02 = null;
            }
            if (listA0m == null || i != 1) {
                return;
            }
            int size = listA0m.size();
            for (int i3 = 0; i3 < size; i3++) {
                HYP hyp = this.A00;
                C36815Hdj c36815Hdj = (C36815Hdj) listA0m.get(i3);
                if (C2IO.A03()) {
                    HYP.A03(hyp, c36815Hdj);
                } else {
                    HYP.A0P.post(new KXC(hyp, c36815Hdj, this));
                }
            }
        }
    }
}
