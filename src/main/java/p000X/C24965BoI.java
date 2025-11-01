package p000X;

import android.net.Uri;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.BoI, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24965BoI extends C1H4 {
    public static final CallerContext A04 = CallerContext.A0B("UgcProfileCreationProfileImageComponent");
    public C45441zC A00;
    public BSa A01;
    public MigColorScheme A02;
    public boolean A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB c25154BrL;
        String str;
        C24750yX.A0G(c479229a, 0);
        BSa bSa = this.A01;
        Uri uriA04 = (bSa == null || (str = bSa.A07) == null) ? null : C0C4.A04(str);
        InterfaceC84623wX interfaceC84623wX = InterfaceC84623wX.A01;
        InterfaceC162197iL interfaceC162197iLA01 = uriA04 != null ? C5LL.A01(uriA04, null) : AbstractC22360AkL.A0M(this.A02.B7V());
        C29Y c29y = C29X.A02;
        C28u c28u = C28u.CENTER;
        Integer num = C0RG.A00;
        C29X c29xA01 = C61692qy.A01(null, num, c28u, 1);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(140.0d);
        Integer num2 = C0RG.A0C;
        C29X c29xA0I = AbstractC22363AkO.A0I(C61682qx.A00(C61682qx.A00(c29xA01, num2, 0, jDoubleToRawLongBits), num, 0, jDoubleToRawLongBits), EnumC45451zD.A03, 0);
        C53F c53fA0E = AbstractC22363AkO.A0E(interfaceC84623wX);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (bSa == null || bSa.A09) {
            c25154BrL = new C25154BrL(this.A00, 24.0f, 140.0f, this.A02.B7V());
        } else {
            C53E c53eA0L = AbstractC22360AkL.A0L(c53fA0E, interfaceC162197iLA01, c2h4A0V);
            c53eA0L.A0V(1.0f);
            c53eA0L.A2T(A04);
            c53eA0L.A0a(140.0f);
            AbstractC165617oR.A1L(c53eA0L, C29962E3d.A00(this, 13));
            c25154BrL = AbstractC22352AkD.A0F(c53eA0L);
            C24750yX.A0C(c25154BrL);
        }
        c2h4A0V.A00(c25154BrL);
        if (this.A03) {
            EnumC39841Ivm enumC39841Ivm = EnumC39841Ivm.A08;
            EnumC39751IuK enumC39751IuK = EnumC39751IuK.A03;
            C2GD c2gd = C2GD.ABSOLUTE;
            Integer num3 = C0RG.A0Y;
            C29X c29xA0O = AbstractC165637oT.A0O(AbstractC22361AkM.A0M(null, AbstractC165607oQ.A0t(num3, c2gd, 1), num3, 1.0f, 1), num2, 244.0d, 0);
            BtU btU = new BtU();
            btU.A03 = enumC39841Ivm;
            btU.A02 = enumC39751IuK;
            btU.A00 = 300L;
            btU.A04 = true;
            btU.A05 = true;
            btU.A01 = c29xA0O;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V.A00(btU);
        }
        return C2H5.A0Z(c41681s6, c2h4A0V, c29xA0I);
    }
}
