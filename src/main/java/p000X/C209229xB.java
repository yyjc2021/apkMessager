package p000X;

import java.util.Iterator;

/* renamed from: X.9xB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C209229xB {
    public final /* synthetic */ A62 A00;

    public C209229xB(A62 a62) {
        this.A00 = a62;
    }

    public void A00() {
        C199429ba c199429ba = this.A00.A01;
        if (c199429ba == null) {
            C24750yX.A0O("callback");
            throw C0RU.createAndThrow();
        }
        Iterator it = c199429ba.A00.iterator();
        while (it.hasNext()) {
            ((InterfaceC22247AiR) it.next()).CKV();
        }
    }

    public void A01(Integer num, int i) {
        C24750yX.A0G(num, 0);
        A62 a62 = this.A00;
        if (a62.A04 != null) {
            int iIntValue = num.intValue();
            if (iIntValue == 0) {
                ((C133736Py) C273418w.A0D(a62.A09)).Bgt(A62.A00(a62));
                return;
            }
            Object objA0D = C273418w.A0D(a62.A09);
            if (iIntValue != 1) {
                ((C133736Py) objA0D).Bgw(i, A62.A00(a62));
            } else {
                ((C133736Py) objA0D).Bgs(i, A62.A00(a62));
            }
        }
    }
}
