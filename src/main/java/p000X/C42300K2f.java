package p000X;

import androidx.lifecycle.Observer;

/* renamed from: X.K2f */
/* loaded from: classes8.dex */
public final class C42300K2f implements Observer {

    /* renamed from: $t */
    public final int f2348$t;
    public final Object A00;

    public C42300K2f(Object obj, int i) {
        this.f2348$t = i;
        this.A00 = obj;
    }

    @Override // androidx.lifecycle.Observer
    public /* bridge */ /* synthetic */ void onChanged(Object obj) {
        C0X0 c0x0;
        switch (this.f2348$t) {
            case 0:
                EnumC40006IyV enumC40006IyV = (EnumC40006IyV) obj;
                C24750yX.A0G(enumC40006IyV, 0);
                ((C40295J8q) this.A00).A00(enumC40006IyV);
                return;
            case 1:
                if (AnonymousClass001.A1U(obj)) {
                    c0x0 = ((C38992Ie8) this.A00).A00;
                    break;
                } else {
                    return;
                }
            case 2:
                J0S j0s = (J0S) obj;
                C24750yX.A0G(j0s, 0);
                C38992Ie8.A00(j0s, (C38992Ie8) this.A00);
                return;
            case 3:
                if (AnonymousClass001.A1U(obj)) {
                    c0x0 = ((IR9) this.A00).A04;
                    break;
                } else {
                    return;
                }
            case 4:
                C24750yX.A0G(obj, 0);
                ((C2JG) this.A00).A03(obj);
                return;
            case 5:
                String strA0v = AbstractC22356AkH.A0v(obj);
                C41998JtT c41998JtT = (C41998JtT) this.A00;
                c41998JtT.A01 = strA0v;
                J0S j0s2 = (J0S) c41998JtT.A07.getValue();
                if (j0s2 instanceof C39051IfN) {
                    C39051IfN c39051IfN = (C39051IfN) j0s2;
                    C41998JtT.A03(c41998JtT, c39051IfN.A02, c39051IfN.A03);
                    return;
                }
                return;
            default:
                return;
        }
        if (c0x0 != null) {
            AbstractC26291Cb0.A00(c0x0);
        }
    }
}
