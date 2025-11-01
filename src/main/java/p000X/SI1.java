package p000X;

import java.util.List;

/* loaded from: classes11.dex */
public final class SI1 extends AbstractC56261RzD {
    public int A00;
    public UAp A01;
    public InterfaceC163547kd A02;
    public List A03;
    public boolean A04;

    public static void A00(AbstractC56261RzD abstractC56261RzD, SI1 si1) {
        List list = si1.A03;
        if (abstractC56261RzD != list.get(si1.A00)) {
            throw AnonymousClass001.A0T("Unexpected Binding completed");
        }
        UAp uAp = si1.A01;
        abstractC56261RzD.A01.remove(uAp);
        int i = si1.A00 + 1;
        si1.A00 = i;
        if (i >= list.size()) {
            si1.A03();
            si1.A04 = false;
            si1.A02 = null;
        } else {
            AbstractC56261RzD abstractC56261RzD2 = (AbstractC56261RzD) list.get(si1.A00);
            abstractC56261RzD2.A01.add(uAp);
            abstractC56261RzD2.A09(si1.A02);
        }
    }
}
