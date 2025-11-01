package p000X;

import android.text.SpannableString;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.BgN, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24474BgN extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public Function0 A02;
    public Function0 A03;
    public Function1 A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        MigColorScheme migColorScheme = this.A01;
        FbUserSession fbUserSession = this.A00;
        String strA08 = AbstractC480029j.A08(c479229a, 2132019533);
        C23031Avk c23031Avk = new C23031Avk(4, fbUserSession, c479229a, this);
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        C0DK c0dkA0H = AbstractC165637oT.A0H(c479229a.A06.A0C);
        AbstractC22354AkF.A1A(c0dkA0H, c479229a, C18N.A1X(interfaceC90164IoA08, 36322624322555061L) ? 2132019535 : 2132019534);
        c0dkA0H.A06(c23031Avk, "[[see-privacy-policy]]", AbstractC480029j.A08(c479229a, 2132019538), 33);
        SpannableString spannableStringA00 = c0dkA0H.A00();
        CAZ cazA00 = CAZ.A00(COA.A0O, null);
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A28;
        String strA082 = AbstractC480029j.A08(c479229a, 2132019531);
        C29V c29v = C29V.A09;
        C29T c29t = C29T.A0D;
        BW5 bw5 = new BW5(new BT7(DFG.A00(this, 40), DFJ.A01(fbUserSession, c479229a, this, 13), AbstractC480029j.A08(c479229a, 2132019536), AbstractC480029j.A08(c479229a, 2132019537)), cazA00, spannableStringA00, null, strA08, AbstractC22355AkG.A0w(BSR.A00(enumC34131dQ, c29v, c29t, strA082), BSR.A00(EnumC34131dQ.A6m, c29v, c29t, AbstractC480029j.A08(c479229a, 2132019532))), false, true);
        C29Y c29y = C29X.A02;
        return new C25014Bp5(AbstractC22360AkL.A0V(null, C22557Anc.A01(this, 45)), CJ9.A02, bw5, null, migColorScheme, false);
    }
}
