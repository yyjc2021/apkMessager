package p000X;

import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes7.dex */
public final class GAU {
    public static final Set A03 = new C0SN(Arrays.asList(EnumC28011By.A0M, EnumC28011By.A0Q));
    public C4EB A00;
    public InterfaceC76673fl A01;
    public C34311GHp A02;

    public void A00(EnumC28011By enumC28011By, int i) {
        C0SN c0snA00 = C34311GHp.A00(this.A02, i);
        C0SN c0snA0A = AbstractC93744aC.A0A();
        Iterator it = c0snA00.iterator();
        while (it.hasNext()) {
            Fh0 fh0 = (Fh0) it.next();
            if (fh0.A01 == enumC28011By) {
                c0snA0A.add(fh0);
            }
        }
        Iterator it2 = c0snA0A.iterator();
        while (it2.hasNext()) {
            EWJ.A02(((Fh0) it2.next()).A02.A00);
        }
    }
}
