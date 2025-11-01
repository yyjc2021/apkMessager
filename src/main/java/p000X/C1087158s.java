package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.58s */
/* loaded from: classes4.dex */
public final class C1087158s implements InterfaceC163577kg {
    @Override // p000X.InterfaceC163577kg
    public /* bridge */ /* synthetic */ C1GB AJh(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC163557ke interfaceC163557ke) {
        C154817Ks c154817Ks = new C154817Ks();
        C7K0 c7k0 = new C7K0(c154817Ks, c41681s6, 0, 0);
        String[] strArr = {"fbUserSession", "model"};
        c7k0.A03 = strArr;
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        c7k0.A02 = bitSetA1D;
        c7k0.A01 = c154817Ks;
        c7k0.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c154817Ks.A00 = fbUserSession;
        bitSetA1D.set(0);
        c154817Ks.A01 = (C1087258t) interfaceC163557ke;
        AbstractC93744aC.A1F(c7k0, bitSetA1D, strArr, 1);
        return c7k0.A01;
    }

    @Override // p000X.InterfaceC163577kg
    public Class BH9() {
        return C1087258t.class;
    }
}
