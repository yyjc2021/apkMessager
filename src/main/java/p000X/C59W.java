package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.59W */
/* loaded from: classes4.dex */
public final class C59W implements InterfaceC163577kg {
    @Override // p000X.InterfaceC163577kg
    public /* bridge */ /* synthetic */ C1GB AJh(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC163557ke interfaceC163557ke) {
        C25343Bv5 c25343Bv5 = new C25343Bv5();
        C7KR c7kr = new C7KR(c25343Bv5, c41681s6, 0, 0);
        String[] strArr = {"fbUserSession", "model"};
        c7kr.A03 = strArr;
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        c7kr.A02 = bitSetA1D;
        c7kr.A01 = c25343Bv5;
        c7kr.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c25343Bv5.A00 = fbUserSession;
        bitSetA1D.set(0);
        c25343Bv5.A01 = (AnonymousClass577) interfaceC163557ke;
        AbstractC93744aC.A1F(c7kr, bitSetA1D, strArr, 1);
        return c7kr.A01;
    }

    @Override // p000X.InterfaceC163577kg
    public Class BH9() {
        return AnonymousClass577.class;
    }
}
