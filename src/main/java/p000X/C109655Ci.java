package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.5Ci */
/* loaded from: classes4.dex */
public final class C109655Ci implements InterfaceC163617kk {
    @Override // p000X.InterfaceC163617kk
    public /* bridge */ /* synthetic */ C1GB AKl(FbUserSession fbUserSession, C41681s6 c41681s6, E7D e7d, C79793nF c79793nF) {
        C109665Cj c109665Cj = (C109665Cj) e7d;
        C18P.A1I(c41681s6, c109665Cj);
        C154777Ko c154777Ko = new C154777Ko();
        C7KU c7ku = new C7KU(c154777Ko, c41681s6, 0, 0);
        String[] strArr = {"model"};
        c7ku.A03 = strArr;
        BitSet bitSetA1D = AbstractC93734aB.A1D(1);
        c7ku.A02 = bitSetA1D;
        c7ku.A01 = c154777Ko;
        c7ku.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c154777Ko.A00 = c109665Cj;
        bitSetA1D.set(0);
        AbstractC88894Cm.A01(bitSetA1D, strArr);
        c7ku.A0D();
        C154777Ko c154777Ko2 = c7ku.A01;
        C24750yX.A0C(c154777Ko2);
        return c154777Ko2;
    }

    @Override // p000X.InterfaceC163617kk
    public Class BH9() {
        return C109665Cj.class;
    }
}
