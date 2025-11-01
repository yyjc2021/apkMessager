package p000X;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public final class KU2 implements Runnable {
    public static final String __redex_internal_original_name = "ActionChain$runNext$1";
    public final /* synthetic */ J8M A00;
    public final /* synthetic */ List A01;

    public KU2(J8M j8m, List list) {
        this.A01 = list;
        this.A00 = j8m;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Iterator it = this.A01.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            C03R c03rA12 = AbstractC22353AkE.A12(it);
            InterfaceC44569Kyp interfaceC44569Kyp = C36687Hba.A01;
            if (interfaceC44569Kyp == null) {
                this.A00.A00();
                break;
            }
            try {
                ((InterfaceC44628Kzm) c03rA12.first).ASV(interfaceC44569Kyp.AZ5(), interfaceC44569Kyp.Abs(), interfaceC44569Kyp.AgB());
            } catch (Exception e) {
                AbstractC36971HgL.A00(interfaceC44569Kyp.Abs(), "BloksNavigationRegistry", "Action execution threw exception.", e);
                this.A00.A00();
            }
        }
        J8M j8m = this.A00;
        if (j8m.A01.isEmpty()) {
            j8m.A00();
        }
    }
}
