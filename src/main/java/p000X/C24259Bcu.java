package p000X;

import android.content.res.Resources;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;

/* renamed from: X.Bcu, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24259Bcu extends C1H4 {
    public View.OnClickListener A00;
    public FbUserSession A01;
    public MigColorScheme A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C272118f.A01(68126);
        C29Y c29y = C29X.A02;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(C0RG.A00, AbstractC165607oQ.A0f(this.A02.BHB()), 2));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132031176);
        CAX cax = new CAX(CO9.A0H, 1.4204648f, false);
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A1J;
        String strA082 = AbstractC480029j.A08(c2h4A0V, 2132031174);
        String strA083 = AbstractC480029j.A08(c2h4A0V, 2132031173);
        C29V c29v = C29V.A09;
        C29T c29t = C29T.A0D;
        List listA10 = AbstractC22356AkH.A10(new BSR(enumC34131dQ, c29v, c29t, strA082, strA083, null), new BSR(EnumC34131dQ.A3A, c29v, c29t, AbstractC480029j.A08(c2h4A0V, 2132031178), AbstractC480029j.A08(c2h4A0V, 2132031175), null), new BSR(EnumC34131dQ.A14, c29v, c29t, AbstractC480029j.A08(c2h4A0V, 2132031180), AbstractC480029j.A08(c2h4A0V, 2132031179), null));
        BT7 bt7 = new BT7(DFH.A01(this, 85), null, AbstractC480029j.A08(c2h4A0V, 2132021612), null);
        Resources resourcesA0E = AbstractC22358AkJ.A0E(c2h4A0V.A00);
        C0DK c0dk = new C0DK(resourcesA0E);
        AbstractC22354AkF.A1A(c0dk, c2h4A0V, 2132031177);
        C26T c26tA0Y = AbstractC165607oQ.A0Y(new C25014Bp5(null, CJ9.A02, new BW5(bt7, cax, null, AbstractC22362AkN.A07(c0dk, resourcesA0E.getString(2132020522)), strA08, listA10, true, true), null, this.A02, false), c41681s6, c2h4A0V, c29xA0d);
        C22369AkV.A03(CO7.A0J, null, 206, 2, 113, 3);
        return c26tA0Y;
    }
}
