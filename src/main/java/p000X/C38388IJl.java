package p000X;

import java.util.Collections;
import java.util.List;

/* renamed from: X.IJl */
/* loaded from: classes8.dex */
public final class C38388IJl extends AbstractC88894Cm {
    public IVM A00;
    public C41681s6 A01;

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        A0D();
        return this.A00;
    }

    public void A2O(float f) {
        this.A00.A00 = AbstractC22352AkD.A01(this, f);
    }

    public void A2P(float f) {
        this.A00.A01 = AbstractC22352AkD.A01(this, f);
    }

    public void A2Q(int i) {
        this.A00.A02 = this.A02.A05(i);
    }

    public void A2R(C1GB c1gb) {
        if (c1gb != null) {
            IVM ivm = this.A00;
            List listA0t = ivm.A08;
            if (listA0t == Collections.EMPTY_LIST) {
                listA0t = AnonymousClass001.A0t();
                ivm.A08 = listA0t;
            }
            listA0t.add(c1gb);
        }
    }

    public void A2S(C1GB c1gb) {
        this.A00.A04 = AbstractC165627oS.A0U(c1gb);
    }

    public void A2T(Integer num) {
        if (num != null) {
            IVM ivm = this.A00;
            List listA0t = ivm.A09;
            if (listA0t == null) {
                listA0t = AnonymousClass001.A0t();
                ivm.A09 = listA0t;
            }
            listA0t.add(num);
        }
    }
}
