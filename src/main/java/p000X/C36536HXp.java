package p000X;

import java.util.ArrayList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.HXp, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36536HXp implements InterfaceC44570Kyq {
    public final C36529HXg A00;
    public final InterfaceC44570Kyq A01;
    public final C0K4 A02;

    public C36536HXp(C36529HXg c36529HXg, InterfaceC44570Kyq interfaceC44570Kyq) {
        C24750yX.A0G(c36529HXg, 2);
        this.A01 = interfaceC44570Kyq;
        this.A00 = c36529HXg;
        this.A02 = AnonymousClass016.A01(new C56252Rz4(this, 46));
    }

    @Override // p000X.InterfaceC44570Kyq
    public J95 Abx() {
        List list;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        InterfaceC44570Kyq interfaceC44570Kyq = this.A01;
        String strBL2 = interfaceC44570Kyq.BL2();
        C0K4 c0k4 = this.A02;
        C40185J3z c40185J3z = (C40185J3z) c0k4.getValue();
        if (c40185J3z != null && (list = c40185J3z.A02) != null) {
            arrayListA0t.addAll(list);
        }
        if (strBL2 != null && strBL2.length() != 0) {
            arrayListA0t.add(strBL2);
        }
        C40185J3z c40185J3z2 = (C40185J3z) c0k4.getValue();
        String strA0b = AbstractC10760Rg.A0b(c40185J3z2 != null ? c40185J3z2.A01 : null, C18O.A0j(":", arrayListA0t, null), '|');
        InterfaceC44570Kyq interfaceC44570KyqB4N = interfaceC44570Kyq.B4N();
        C24750yX.A0G(strA0b, 1);
        J95 j95 = new J95();
        j95.A01 = strA0b;
        j95.A00 = interfaceC44570KyqB4N;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return j95;
    }

    @Override // p000X.InterfaceC44570Kyq
    public String AxA() {
        String str;
        C40185J3z c40185J3z = (C40185J3z) this.A02.getValue();
        if (c40185J3z != null && (str = c40185J3z.A00) != null) {
            return str;
        }
        InterfaceC44570Kyq interfaceC44570KyqB4N = this.A01.B4N();
        if (interfaceC44570KyqB4N != null) {
            return interfaceC44570KyqB4N.AxA();
        }
        return null;
    }

    @Override // p000X.InterfaceC44570Kyq
    public InterfaceC44570Kyq B4N() {
        return this.A01.B4N();
    }

    @Override // p000X.InterfaceC44570Kyq
    public String BL2() {
        return this.A01.BL2();
    }

    @Override // p000X.InterfaceC44570Kyq
    public InterfaceC44570Kyq Bi1(InterfaceC44570Kyq interfaceC44570Kyq) {
        return new C36536HXp(this.A00, this.A01.Bi1(interfaceC44570Kyq));
    }
}
