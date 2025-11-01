package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01892;

/* renamed from: X.EwO, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31958EwO extends C1H4 {
    public static final CallerContext A03 = CallerContext.A0B("GameSharePreviewComponentSpec");
    public FbUserSession A00;
    public C35451GsV A01;
    public MigColorScheme A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C53V c53vA01;
        C24750yX.A0G(c479229a, 0);
        C29Y c29y = C29X.A02;
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(1.0d);
        Integer num = C0RG.A01;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, new C61672qw(num, 1.0f, 1));
        Integer num2 = C0RG.A0C;
        C29X c29xA00 = C61672qw.A00(c29xA0d, num2, 1.0f, 1);
        Integer num3 = C0RG.A00;
        C29X c29xA002 = C61682qx.A00(c29xA00, num3, 1, jDoubleToRawLongBits);
        C35451GsV c35451GsV = this.A01;
        if (c35451GsV.A01 == num2) {
            c29xA002 = c29xA002.A00(C61682qx.A00(null, C0RG.A08, 0, AbstractC165627oS.A0B()));
        }
        Context contextA00 = AbstractC480329m.A00(c479229a);
        MigColorScheme migColorScheme = this.A02;
        C61692qy c61692qy = new C61692qy(num3, AbstractC203189kL.A00(contextA00, migColorScheme), 2);
        if (c29xA002 == c29y) {
            c29xA002 = null;
        }
        C29X c29xA0d2 = AbstractC165607oQ.A0d(c29xA002, c61692qy);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        C41681s6 c41681s62 = c2h4A00.A00;
        C53E c53eA06 = C53C.A06(c41681s62);
        c53eA06.A2P(c35451GsV.A00);
        c53eA06.A2T(A03);
        C53G c53gA0E = AbstractC165607oQ.A0E();
        c53gA0E.A02(C01892.external_share_image_placeholder);
        if (c35451GsV.A01 == num2) {
            c53eA06.A0p(56.0f);
            c53eA06.A0a(56.0f);
            c53vA01 = C53V.A05;
        } else {
            int iA02 = AbstractC81593qX.A02(18.0f);
            c53eA06.A0p(100.0f);
            float f = iA02;
            c53vA01 = C53U.A01(f, 0.0f, 0.0f, f);
        }
        ((HTF) c53gA0E).A05 = c53vA01;
        AbstractC165617oR.A18(c53eA06, c53gA0E);
        AbstractC165627oS.A1E(c53eA06, c2h4A00);
        C2HE c2heA0o = AbstractC165607oQ.A0o(c41681s62, false);
        c2heA0o.A2q(c35451GsV.A03);
        c2heA0o.A2d();
        c2heA0o.A2U();
        c2heA0o.A2p(migColorScheme);
        if (c35451GsV.A01 == num2) {
            c2heA0o.A2g(1);
        } else {
            c2heA0o.A2g(2);
        }
        c2heA0o.A2R();
        C2HE c2heA0o2 = AbstractC165607oQ.A0o(c41681s62, false);
        AbstractC22358AkJ.A1P(c2heA0o2, c35451GsV.A02);
        c2heA0o2.A2p(migColorScheme);
        c2heA0o2.A2g(2);
        c2heA0o2.A2R();
        C29X c29xA003 = C61682qx.A00(C61672qw.A00(null, num, 1.0f, 1), C0RG.A0G, 0, AbstractC480029j.A05(c2h4A00, EnumC45451zD.A04.sizeRes));
        C2H4 c2h4A002 = C1GB.A00(c41681s62);
        AbstractC93744aC.A1H(c2h4A002, c2heA0o);
        AbstractC93744aC.A1H(c2h4A002, c2heA0o2);
        c2h4A00.A00(C2H5.A0C(c41681s62, c2h4A002, c29xA003));
        return C2H5.A0Y(c41681s6, c2h4A00, c29xA0d2);
    }
}
