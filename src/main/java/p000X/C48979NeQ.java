package p000X;

import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: X.NeQ */
/* loaded from: classes9.dex */
public final class C48979NeQ implements InterfaceC161947hw {
    public final C0M4 A00;
    public final Set A01;

    public C48979NeQ() {
        Set setA0A = AbstractC272018e.A0A(379);
        C271818c c271818cA0G = AbstractC93744aC.A0G();
        this.A01 = setA0A;
        this.A00 = c271818cA0G;
    }

    @Override // p000X.InterfaceC161947hw
    public C2R7 AVk(String str, long j) {
        Set<C48975NeM> set = this.A01;
        if (set.isEmpty()) {
            C18960nH.A03(C48979NeQ.class, "No feature status reporters found; is this dead code?");
            return null;
        }
        C2R7 c2r7A0H = ECF.A0H(C18M.A00(1295));
        C38941mF c38941mF = C38941mF.A00;
        C2L6 c2l6A0w = AbstractC93734aB.A0w(c38941mF);
        C2L6 c2l6A0w2 = AbstractC93734aB.A0w(c38941mF);
        for (C48975NeM c48975NeM : set) {
            try {
                c2l6A0w.A0s("fpp_available", c48975NeM.BXT());
                C46839MSe c46839MSe = c48975NeM.A01;
                C3MW c3mw = new C3MW(AbstractC44810L6p.A05(c46839MSe.A00));
                c46839MSe.A02 = c3mw;
                HashMap map = c3mw.A05;
                C2L6 c2l6A0w3 = AbstractC93734aB.A0w(c38941mF);
                Iterator itA10 = AnonymousClass001.A10(map);
                while (itA10.hasNext()) {
                    AbstractC93764aE.A11(c2l6A0w3, itA10);
                }
                Iterator itA102 = AnonymousClass001.A10(c46839MSe.A02.A04);
                while (itA102.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA102);
                    String strA0j = AnonymousClass001.A0j(entryA13);
                    C77173i9 c77173i9A0W = AbstractC44810L6p.A0W(c2l6A0w3._nodeFactory);
                    c2l6A0w3._children.put(strA0j, c77173i9A0W);
                    Iterator it = ((ArrayList) entryA13.getValue()).iterator();
                    while (it.hasNext()) {
                        c77173i9A0W.A0i(AnonymousClass001.A0h(it));
                    }
                }
                String strA03 = c46839MSe.A02.A03();
                if (strA03 != null) {
                    c2l6A0w3.A0r("oxygen_preload_id", strA03);
                }
                c2l6A0w2.A0i(c2l6A0w3, "fpp_available");
            } catch (Throwable th) {
                C18N.A0I(this.A00).softReport(c48975NeM.getClass().toString(), th);
            }
        }
        c2r7A0H.A09(c2l6A0w, "features");
        c2r7A0H.A09(c2l6A0w2, "features_extra_data");
        c2r7A0H.A0G(ECE.A00(558), str.equals(ConstantsKt.CAMERA_ID_FRONT));
        return c2r7A0H;
    }
}
