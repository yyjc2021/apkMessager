package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.5Av */
/* loaded from: classes4.dex */
public final class C109265Av implements InterfaceC163587kh {
    @Override // p000X.InterfaceC163587kh
    public /* bridge */ /* synthetic */ C1GB AKi(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC162277iT interfaceC162277iT) {
        C32022Exi c32022Exi = new C32022Exi();
        C7KO c7ko = new C7KO(c32022Exi, c41681s6, 0, 0);
        String[] strArr = {"model"};
        c7ko.A03 = strArr;
        BitSet bitSetA1D = AbstractC93734aB.A1D(1);
        c7ko.A02 = bitSetA1D;
        c7ko.A01 = c32022Exi;
        c7ko.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c32022Exi.A00 = (C109275Aw) interfaceC162277iT;
        bitSetA1D.set(0);
        AbstractC88894Cm.A01(bitSetA1D, strArr);
        c7ko.A0D();
        return c7ko.A01;
    }

    @Override // p000X.InterfaceC163587kh
    public Class BH9() {
        return C109275Aw.class;
    }
}
