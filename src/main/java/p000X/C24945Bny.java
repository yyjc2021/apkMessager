package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bny, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24945Bny extends C1H4 {
    public FbUserSession A00;
    public BTP A01;
    public AbstractC26204CYl A02;
    public MigColorScheme A03;

    private final AnonymousClass271 A05(Drawable drawable, InterfaceC881248q interfaceC881248q, C29X c29x) {
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        C79083lw c79083lwA05 = C79073lv.A05(c2h4A0V.A00);
        c79083lwA05.A2T(this.A03);
        c79083lwA05.A2P(C5CC.A00(C0RG.A0N));
        c79083lwA05.A2S(drawable);
        c79083lwA05.A2U("");
        return AbstractC165617oR.A0J(c79083lwA05.A2O(), c41681s6AgU, c2h4A0V, c29x);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C2GD c2gd = C2GD.ABSOLUTE;
        Integer num = C0RG.A0Y;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, c2gd, 1));
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(84.0d);
        long jA0G = AbstractC165627oS.A0G();
        C29X c29xA00 = C61682qx.A00(C61682qx.A00(c29xA0d, C0RG.A0N, 1, jDoubleToRawLongBits), num, 1, jA0G);
        long jA0A = AbstractC22357AkI.A0A();
        Integer num2 = C0RG.A00;
        C29X c29xA002 = C61682qx.A00(c29xA00, num2, zA1b ? 1 : 0, jA0A);
        long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(92.0d);
        Integer num3 = C0RG.A0C;
        C29X c29xA0Y = AbstractC165627oS.A0Y(C61682qx.A00(c29xA002, num3, zA1b ? 1 : 0, jDoubleToRawLongBits2), num2, C22660ApM.A00(c479229a, this, 4));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA0Y2 = AbstractC22362AkN.A0Y(C61682qx.A00(null, num2, zA1b ? 1 : 0, jA0A), AbstractC165607oQ.A0s(num3, zA1b ? 1 : 0, jA0A), zA1b ? 1 : 0, jA0G);
        C22660ApM c22660ApMA00 = C22660ApM.A00(c2h4A0V, this, 5);
        Integer num4 = C0RG.A1G;
        C29X c29xA01 = C61692qy.A01(c29xA0Y2, num4, c22660ApMA00, 2);
        AbstractC165607oQ.A1O(c2h4A0V.A00);
        c2h4A0V.A00(A05(C86N.A00(EnumC78663l7.A13, num3, num2), c2h4A0V, c29xA01));
        return AbstractC165607oQ.A0Y(A05(C86N.A00(EnumC78663l7.A0s, num3, num2), c2h4A0V, C61692qy.A01(AbstractC22362AkN.A0X(C61682qx.A00(null, num2, zA1b ? 1 : 0, jA0A), AbstractC165607oQ.A0s(num3, zA1b ? 1 : 0, jA0A), zA1b ? 1 : 0, jA0G), num4, C22660ApM.A00(c2h4A0V, this, 6), 2)), c41681s6, c2h4A0V, c29xA0Y);
    }
}
