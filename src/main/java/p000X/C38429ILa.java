package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.ILa */
/* loaded from: classes8.dex */
public final class C38429ILa extends C1H4 {
    public View.OnClickListener A00;
    public View.OnClickListener A01;
    public FbUserSession A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        long jA06 = AbstractC22357AkI.A06();
        Integer num = C0RG.A08;
        C29X c29xA00 = C61682qx.A00(null, num, 0, jA06);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA002 = C61682qx.A00(null, num, 0, jA06);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        View.OnClickListener onClickListener = this.A01;
        if (onClickListener != null) {
            FbUserSession fbUserSession = this.A02;
            EnumC39829Iva enumC39829Iva = EnumC39829Iva.A06;
            EnumC39762IuV enumC39762IuV = EnumC39762IuV.A04;
            C24750yX.A0G(fbUserSession, 1);
            C38464IMj c38464IMj = new C38464IMj();
            c38464IMj.A02 = fbUserSession;
            c38464IMj.A00 = 2132031491;
            c38464IMj.A04 = enumC39829Iva;
            c38464IMj.A01 = onClickListener;
            c38464IMj.A03 = enumC39762IuV;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V2.A00(c38464IMj);
        }
        View.OnClickListener onClickListener2 = this.A00;
        if (onClickListener2 != null) {
            FbUserSession fbUserSession2 = this.A02;
            EnumC39829Iva enumC39829Iva2 = EnumC39829Iva.A06;
            EnumC39762IuV enumC39762IuV2 = EnumC39762IuV.A04;
            C24750yX.A0G(fbUserSession2, 1);
            C38464IMj c38464IMj2 = new C38464IMj();
            c38464IMj2.A02 = fbUserSession2;
            c38464IMj2.A00 = 2132018660;
            c38464IMj2.A04 = enumC39829Iva2;
            c38464IMj2.A01 = onClickListener2;
            c38464IMj2.A03 = enumC39762IuV2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V2.A00(c38464IMj2);
        }
        AbstractC22353AkE.A1J(c41681s62, c2h4A0V2, c2h4A0V, c29xA002);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA00);
    }
}
