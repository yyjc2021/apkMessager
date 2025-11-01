package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.5Ce */
/* loaded from: classes4.dex */
public final class C109615Ce implements InterfaceC163617kk {
    @Override // p000X.InterfaceC163617kk
    public /* bridge */ /* synthetic */ C1GB AKl(FbUserSession fbUserSession, C41681s6 c41681s6, E7D e7d, C79793nF c79793nF) {
        C109625Cf c109625Cf = (C109625Cf) e7d;
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, c41681s6);
        C24750yX.A0G(c109625Cf, 2);
        C25293Btu c25293Btu = new C25293Btu();
        C7KT c7kt = new C7KT(c25293Btu, c41681s6, 0, 0);
        String[] strArrA1b = AbstractC93744aC.A1b();
        c7kt.A03 = strArrA1b;
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        c7kt.A02 = bitSetA1D;
        c7kt.A01 = c25293Btu;
        c7kt.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c25293Btu.A00 = fbUserSession;
        bitSetA1D.set(0);
        c25293Btu.A01 = c109625Cf;
        AbstractC93744aC.A1G(c7kt, bitSetA1D, strArrA1b, zA0Q ? 1 : 0, 2);
        C25293Btu c25293Btu2 = c7kt.A01;
        C24750yX.A0C(c25293Btu2);
        return c25293Btu2;
    }

    @Override // p000X.InterfaceC163617kk
    public Class BH9() {
        return C109625Cf.class;
    }
}
