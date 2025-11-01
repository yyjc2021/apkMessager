package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.5Dj */
/* loaded from: classes4.dex */
public final class C109925Dj implements InterfaceC163607kj {
    @Override // p000X.InterfaceC163607kj
    public /* bridge */ /* synthetic */ C1GB AKk(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC162297iV interfaceC162297iV, C5CH c5ch) {
        C109935Dk c109935Dk = (C109935Dk) interfaceC162297iV;
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, c41681s6);
        C24750yX.A0G(c109935Dk, 2);
        IVJ ivj = new IVJ();
        C154617Jy c154617Jy = new C154617Jy(ivj, c41681s6, 0, 0);
        String[] strArr = {"colorMapping", "date", "fbUserSession", "maxLines", "message", "shouldRecolorTimestamp", "textStyle"};
        c154617Jy.A03 = strArr;
        BitSet bitSetA1D = AbstractC93734aB.A1D(7);
        c154617Jy.A02 = bitSetA1D;
        c154617Jy.A01 = ivj;
        c154617Jy.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ivj.A01 = fbUserSession;
        bitSetA1D.set(2);
        ivj.A05 = c109935Dk.A04;
        bitSetA1D.set(4);
        ivj.A04 = c109935Dk.A03;
        bitSetA1D.set(zA0Q ? 1 : 0);
        ivj.A00 = c109935Dk.A00;
        bitSetA1D.set(3);
        ivj.A03 = c109935Dk.A02;
        bitSetA1D.set(6);
        ivj.A02 = c109935Dk.A01;
        bitSetA1D.set(0);
        ivj.A06 = c109935Dk.A05;
        AbstractC93744aC.A1G(c154617Jy, bitSetA1D, strArr, 5, 7);
        IVJ ivj2 = c154617Jy.A01;
        C24750yX.A0C(ivj2);
        return ivj2;
    }

    @Override // p000X.InterfaceC163607kj
    public Class BH9() {
        return C109935Dk.class;
    }
}
