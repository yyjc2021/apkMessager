package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.9KR, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9KR extends C1H4 {
    public FbUserSession A00;
    public C29X A01;
    public C9I4 A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C123295rH c123295rH;
        C24750yX.A0G(c479229a, 0);
        C9I4 c9i4 = this.A02;
        Boolean bool = c9i4.A02;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            int i = zBooleanValue ? 100 : -100;
            Integer num = C0RG.A0C;
            C125505vU c125505vU = new C125505vU(num, i);
            C125505vU c125505vU2 = new C125505vU(num, zBooleanValue ? -100 : 100);
            String strValueOf = String.valueOf(c9i4.A00.getType());
            EnumC51922Rv enumC51922Rv = AbstractC51872Rq.A04;
            C51932Rw c51932RwA00 = AbstractC51872Rq.A00(enumC51922Rv, strValueOf);
            AnonymousClass488 anonymousClass488 = C2IU.A07;
            c51932RwA00.A03(anonymousClass488);
            InterfaceC89594Fw interfaceC89594Fw = AbstractC51872Rq.A02;
            c51932RwA00.A02 = interfaceC89594Fw;
            c51932RwA00.A04(c125505vU);
            InterfaceC22286Aj6 interfaceC22286Aj6 = c9i4.A01;
            C51932Rw c51932RwA002 = AbstractC51872Rq.A00(enumC51922Rv, String.valueOf(interfaceC22286Aj6 != null ? interfaceC22286Aj6.getType() : 0));
            c51932RwA002.A03(anonymousClass488);
            c51932RwA002.A02 = interfaceC89594Fw;
            c51932RwA002.A05(c125505vU2);
            c123295rH = new C123295rH(c51932RwA00, c51932RwA002);
        } else {
            c123295rH = null;
        }
        C2S1.A00(c479229a, c123295rH);
        C28u c28u = C28u.STRETCH;
        C29Y c29y = C29X.A02;
        Integer num2 = C0RG.A01;
        C29X c29xA00 = C61672qw.A00(null, num2, 1.0f, 1).A00(this.A01);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        for (InterfaceC22286Aj6 interfaceC22286Aj62 : c9i4.A03) {
            if (C24750yX.areEqual(interfaceC22286Aj62, c9i4.A00)) {
                C29X c29xA002 = C61672qw.A00(null, num2, 1.0f, 1);
                C41681s6 c41681s62 = c2h4A0V.A00;
                C29X c29xA0X = AbstractC165627oS.A0X(c41681s62, c29xA002, EnumC51922Rv.LOCAL, String.valueOf(interfaceC22286Aj62.getType()));
                C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
                C41681s6 c41681s63 = c2h4A0V2.A00;
                C9PF c9pf = new C9PF();
                C195189Ir c195189Ir = new C195189Ir(c9pf, c41681s63, 0, 0);
                String[] strArr = {"fbUserSession", "plugin"};
                c195189Ir.A03 = strArr;
                BitSet bitSetA1D = AbstractC93734aB.A1D(2);
                c195189Ir.A02 = bitSetA1D;
                c195189Ir.A01 = c9pf;
                c195189Ir.A00 = c41681s63;
                bitSetA1D.clear();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c9pf.A00 = this.A00;
                bitSetA1D.set(0);
                c195189Ir.A0Y(1.0f);
                c9pf.A01 = interfaceC22286Aj62;
                AbstractC93744aC.A1G(c195189Ir, bitSetA1D, strArr, 1, 2);
                AbstractC165627oS.A1I(c195189Ir.A01, c41681s62, c2h4A0V2, c2h4A0V, c29xA0X);
            }
        }
        return C2H5.A0J(c41681s6, c2h4A0V, c29xA00, c28u, c28u);
    }
}
