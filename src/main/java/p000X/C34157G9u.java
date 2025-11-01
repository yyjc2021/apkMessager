package p000X;

import java.util.List;
import java.util.Set;

/* renamed from: X.G9u */
/* loaded from: classes7.dex */
public final class C34157G9u {
    public final C1XE A00 = (C1XE) C272118f.A01(114737);
    public final Set A01 = AbstractC272018e.A0A(317);

    public void A00(G7E g7e, FLP flp, Long l, List list) {
        int i;
        for (C33991FzW c33991FzW : this.A01) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("qt = ");
            sbA0k.append(flp.apiString);
            sbA0k.append(", ");
            sbA0k.append(l);
            sbA0k.append(": ");
            int size = list.size();
            int i2 = 0;
            while (true) {
                i = size - 1;
                if (i2 < i) {
                    sbA0k.append(g7e.A00((H08) list.get(i2)));
                    sbA0k.append("\n    ");
                    i2++;
                }
            }
            sbA0k.append(g7e.A00((H08) list.get(i)));
            c33991FzW.A00.A04(AbstractC71243Pk.A00, sbA0k.toString());
        }
    }
}
