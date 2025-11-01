package p000X;

import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.google.common.collect.ImmutableList;

/* loaded from: classes6.dex */
public final class DNL implements C4KS {

    /* renamed from: $t */
    public final int f1254$t;
    public final Object A00;

    public DNL(Object obj, int i) {
        this.f1254$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C4KS
    public void CAG() {
        Object value;
        ImmutableList immutableListA01;
        switch (this.f1254$t) {
            case 0:
                B60.A02((B60) this.A00);
                break;
            case 1:
                C23155Ay7 c23155Ay7 = (C23155Ay7) this.A00;
                C0WC c0wc = c23155Ay7.A0E;
                BTN btn = (BTN) c0wc.getValue();
                InterfaceC60216UDy interfaceC60216UDyA00 = TSj.A00(C23155Ay7.A01(c23155Ay7));
                boolean z = btn.A01;
                C24750yX.A0G(interfaceC60216UDyA00, 1);
                AbstractC22356AkH.A1U(c0wc, new BTN(interfaceC60216UDyA00, 6, z));
                break;
            case 2:
                C23333B4d.A03((C23333B4d) this.A00);
                break;
            case 3:
                C23352B4y.A02((C23352B4y) this.A00);
                break;
            case 4:
                MigBottomSheetDialogFragment migBottomSheetDialogFragment = (MigBottomSheetDialogFragment) this.A00;
                CHG chg = MigBottomSheetDialogFragment.A00;
                AbstractC22362AkN.A1S(migBottomSheetDialogFragment);
                break;
            case 5:
                AbstractC272018e.A05(67974);
                C23148Ay0 c23148Ay0 = (C23148Ay0) this.A00;
                int iA08 = C18N.A08(C1CO.A0B(c23148Ay0.A00, 0), 36605121501666778L);
                if (!C23148Ay0.A00(c23148Ay0)) {
                    C0WC c0wc2 = c23148Ay0.A08;
                    do {
                        value = c0wc2.getValue();
                        immutableListA01 = c23148Ay0.A06.A01(iA08);
                        C24750yX.A0G(immutableListA01, 0);
                    } while (!c0wc2.AH4(value, new BTN(immutableListA01, false)));
                }
                break;
            default:
                C27791D4j c27791D4j = (C27791D4j) this.A00;
                c27791D4j.A08 = C27791D4j.A00(((C21D) C273418w.A0D(c27791D4j.A02)).A01(AbstractC22359AkK.A04(((C21D) C273418w.A0D(c27791D4j.A02)).A01)));
                C27791D4j.A01(c27791D4j);
                break;
        }
    }
}
