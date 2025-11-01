package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.59U */
/* loaded from: classes4.dex */
public final class C59U implements InterfaceC163577kg {
    @Override // p000X.InterfaceC163577kg
    public /* bridge */ /* synthetic */ C1GB AJh(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC163557ke interfaceC163557ke) {
        C25377Bvd c25377Bvd = new C25377Bvd();
        C154567Jt c154567Jt = new C154567Jt(c25377Bvd, c41681s6, 0, 0);
        String[] strArr = {"fbUserSession", "model"};
        c154567Jt.A03 = strArr;
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        c154567Jt.A02 = bitSetA1D;
        c154567Jt.A01 = c25377Bvd;
        c154567Jt.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c25377Bvd.A00 = fbUserSession;
        bitSetA1D.set(0);
        c25377Bvd.A01 = (C59V) interfaceC163557ke;
        AbstractC93744aC.A1F(c154567Jt, bitSetA1D, strArr, 1);
        return c154567Jt.A01;
    }

    @Override // p000X.InterfaceC163577kg
    public Class BH9() {
        return C59V.class;
    }
}
