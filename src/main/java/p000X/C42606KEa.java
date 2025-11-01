package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: X.KEa, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42606KEa implements InterfaceC44310KuV {
    public final /* synthetic */ C41965Jsa A00;

    public C42606KEa(C41965Jsa c41965Jsa) {
        this.A00 = c41965Jsa;
    }

    @Override // p000X.InterfaceC44310KuV
    public void BkP(List list) {
        C41965Jsa c41965Jsa = this.A00;
        Set set = C41965Jsa.A0I;
        List list2 = c41965Jsa.A0C;
        if (list2 != null) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                L02 l02A14 = AbstractC36435HSq.A14(it);
                C118825ig c118825ig = c41965Jsa.A05;
                arrayListA0t.add(AbstractC42032JuC.A00(c118825ig, "NTTypeaheadSource").A09(c118825ig, "NTTypeaheadSource", l02A14.Aeo()));
            }
            JO6 jo6 = c41965Jsa.A03;
            String str = c41965Jsa.A09;
            InterfaceC44527Ky9 interfaceC44527Ky9 = (InterfaceC44527Ky9) jo6.A00.get(str);
            if (interfaceC44527Ky9 == null || interfaceC44527Ky9.BSw()) {
                return;
            }
            if (interfaceC44527Ky9.BYo()) {
                JO6.A00(jo6, str, arrayListA0t, false, true);
            } else {
                JO6.A00(jo6, str, arrayListA0t, false, false);
            }
        }
    }
}
