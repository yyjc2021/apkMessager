package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.5Ck */
/* loaded from: classes4.dex */
public final class C109675Ck implements InterfaceC163617kk {
    @Override // p000X.InterfaceC163617kk
    public /* bridge */ /* synthetic */ C1GB AKl(FbUserSession fbUserSession, C41681s6 c41681s6, E7D e7d, C79793nF c79793nF) {
        C154787Kp c154787Kp = new C154787Kp();
        C154487Jl c154487Jl = new C154487Jl(c154787Kp, c41681s6, 0, 0);
        String[] strArr = {"fbUserSession", "model"};
        c154487Jl.A03 = strArr;
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        c154487Jl.A02 = bitSetA1D;
        c154487Jl.A01 = c154787Kp;
        c154487Jl.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c154787Kp.A00 = fbUserSession;
        bitSetA1D.set(0);
        c154787Kp.A01 = (C109685Cl) e7d;
        AbstractC93744aC.A1F(c154487Jl, bitSetA1D, strArr, 1);
        return c154487Jl.A01;
    }

    @Override // p000X.InterfaceC163617kk
    public Class BH9() {
        return C109685Cl.class;
    }
}
